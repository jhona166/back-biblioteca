package org.example.service;

import org.example.dto.OpenAlexPaperDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class OpenAlexImportService {

    private static final String BASE_URL = "https://api.openalex.org/works";
    private static final String FIELD_FILTER = "primary_topic.field.id:fields/25|fields/22";
    private static final long CACHE_SECONDS = 600;
    private static final int CREDIT_THRESHOLD = 5;

    private static final String DEFAULT_SELECT = String.join(",",
            "id",
            "display_name",
            "publication_year",
            "publication_date",
            "doi",
            "type",
            "relevance_score",
            "cited_by_count",
            "open_access",
            "primary_location",
            "best_oa_location",
            "authorships"
    );

    private static final Set<String> STOPWORDS = Set.of(
            "de", "la", "el", "los", "las", "y", "o", "en", "para", "por", "con", "sin", "del",
            "a", "an", "the", "and", "or", "of", "in", "on", "for", "to", "from", "by", "with"
    );

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${openalex.api-key:}")
    private String apiKey;

    private final Map<String, CacheEntry> cache = new ConcurrentHashMap<>();
    private volatile Integer lastKnownRemainingCredits = null;

    public Map<String, Object> buscarInteligente(String query,
                                                 Integer page,
                                                 Integer perPage,
                                                 Integer fromYear,
                                                 Integer toYear,
                                                 Boolean onlyOpenAccess,
                                                 Boolean onlyWithPdf,
                                                 String type,
                                                 String sort) {

        String cleanQuery = normalizeSpaces(query);
        int safePage = (page == null || page < 1) ? 1 : page;
        int safePerPage = 20;
        //int safePerPage = (perPage == null || perPage < 1) ? 20 : Math.min(perPage, 20);
        String effectiveSort = StringUtils.hasText(sort) ? sort.trim().toLowerCase() : "relevance";

        if (!StringUtils.hasText(cleanQuery)) {
            return Map.of(
                    "items", List.of(),
                    "page", safePage,
                    "perPage", safePerPage,
                    "total", 0,
                    "hasNext", false,
                    "mode", "empty",
                    "remainingCredits", lastKnownRemainingCredits
            );
        }

        String cacheKey = buildCacheKey(cleanQuery, fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, effectiveSort);
        CacheEntry cached = cache.get(cacheKey);
        if (cached != null && !cached.isExpired()) {
            Map<String, Object> paged = paginate(cached.items, safePage, safePerPage);
            paged.put("mode", cached.mode);
            paged.put("remainingCredits", lastKnownRemainingCredits);
            return paged;
        }

        boolean lowCreditMode = lastKnownRemainingCredits != null && lastKnownRemainingCredits <= CREDIT_THRESHOLD;

        List<OpenAlexPaperDto> items;
        String mode;

        if (lowCreditMode) {
            items = buscarModoSimple(cleanQuery, fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, effectiveSort);
            mode = "simple";
        } else {
            items = buscarModoModerado(cleanQuery, fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, effectiveSort);
            mode = "moderate";
        }

        cache.put(cacheKey, new CacheEntry(items, Instant.now().plusSeconds(CACHE_SECONDS), mode));

        Map<String, Object> paged = paginate(items, safePage, safePerPage);
        paged.put("mode", mode);
        paged.put("remainingCredits", lastKnownRemainingCredits);
        return paged;
    }

    private List<OpenAlexPaperDto> buscarModoModerado(String query,
                                                      Integer fromYear,
                                                      Integer toYear,
                                                      Boolean onlyOpenAccess,
                                                      Boolean onlyWithPdf,
                                                      String type,
                                                      String sort) {

        Map<String, CandidateWork> merged = new LinkedHashMap<>();

        addPagedResults(
                merged,
                query,
                null,
                fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, sort,
                5, 20,
                100,
                false
        );

        if (merged.size() < 40) {
            String fallback = buildLooseQuery(query);
            if (StringUtils.hasText(fallback) && !fallback.equalsIgnoreCase(query)) {
                addPagedResults(
                        merged,
                        fallback,
                        null,
                        fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, sort,
                        3, 20,
                        75,
                        false
                );
            }
        }

        String authorCandidate = extractPossibleAuthor(query);
        if (StringUtils.hasText(authorCandidate) && merged.size() < 100) {
            addPagedResults(
                    merged,
                    null,
                    "authorships.author.display_name.search:" + authorCandidate,
                    fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, sort,
                    2, 20,
                    70,
                    true
            );
        }

        return merged.values().stream()
                .sorted(Comparator.comparingDouble(CandidateWork::score).reversed())
                .limit(100)
                .map(c -> toDto(c.raw(), c.score()))
                .collect(Collectors.toList());
    }

    private List<OpenAlexPaperDto> buscarModoSimple(String query,
                                                    Integer fromYear,
                                                    Integer toYear,
                                                    Boolean onlyOpenAccess,
                                                    Boolean onlyWithPdf,
                                                    String type,
                                                    String sort) {

        Map<String, CandidateWork> merged = new LinkedHashMap<>();

        addPagedResults(
                merged,
                query,
                null,
                fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, sort,
                5, 20,
                100,
                false
        );

        String authorCandidate = extractPossibleAuthor(query);
        if (merged.size() < 60 && StringUtils.hasText(authorCandidate)) {
            addPagedResults(
                    merged,
                    null,
                    "authorships.author.display_name.search:" + authorCandidate,
                    fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, sort,
                    2, 20,
                    65,
                    true
            );
        }

        return merged.values().stream()
                .sorted(Comparator.comparingDouble(CandidateWork::score).reversed())
                .limit(100)
                .map(c -> toDto(c.raw(), c.score()))
                .collect(Collectors.toList());
    }
    private void addPagedResults(Map<String, CandidateWork> merged,
                                 String search,
                                 String extraFilter,
                                 Integer fromYear,
                                 Integer toYear,
                                 Boolean onlyOpenAccess,
                                 Boolean onlyWithPdf,
                                 String type,
                                 String sort,
                                 int maxPages,
                                 int perPage,
                                 int baseWeight,
                                 boolean authorSearch) {

        for (int currentPage = 1; currentPage <= maxPages && merged.size() < 100; currentPage++) {
            ApiResponse response = doRequest(
                    buildSearchUrl(search, extraFilter, fromYear, toYear, onlyOpenAccess, onlyWithPdf, type, sort, perPage, currentPage)
            );

            if (response.results().isEmpty()) {
                break;
            }

            addScoredResults(merged, response.results(), search != null ? search : extraFilter, baseWeight, sort, authorSearch);

            if (response.results().size() < perPage) {
                break;
            }
        }
    }
    private void addScoredResults(Map<String, CandidateWork> merged,
                                  List<Map<String, Object>> results,
                                  String originalQuery,
                                  int baseWeight,
                                  String sort,
                                  boolean authorSearch) {

        int rank = 0;
        for (Map<String, Object> work : results) {
            rank++;
            String id = asString(work.get("id"));
            if (!StringUtils.hasText(id)) continue;

            double score = computeScore(work, originalQuery, baseWeight, rank, sort, authorSearch);
            CandidateWork incoming = new CandidateWork(work, score);

            CandidateWork current = merged.get(id);
            if (current == null || incoming.score > current.score) {
                merged.put(id, incoming);
            }
        }
    }

    private double computeScore(Map<String, Object> work,
                                String originalQuery,
                                int baseWeight,
                                int rank,
                                String sort,
                                boolean authorSearch) {

        String normalizedQuery = normalizedForCompare(originalQuery);
        String title = normalizedForCompare(asString(work.get("display_name")));
        String authorsJoined = normalizedForCompare(String.join(" ", resolveAuthors(work)));

        Set<String> queryTokens = usefulTokens(originalQuery);
        Set<String> titleTokens = usefulTokens(title);
        Set<String> authorTokens = usefulTokens(authorsJoined);

        int titleOverlap = overlap(queryTokens, titleTokens);
        int authorOverlap = overlap(queryTokens, authorTokens);

        double score = baseWeight;

        if (!normalizedQuery.isBlank() && title.equals(normalizedQuery)) score += 120;
        if (!normalizedQuery.isBlank() && title.startsWith(normalizedQuery)) score += 60;
        if (!normalizedQuery.isBlank() && title.contains(normalizedQuery)) score += 45;

        score += titleOverlap * 18.0;
        score += authorOverlap * 10.0;

        if (authorSearch && authorOverlap > 0) score += 20;

        Number relevance = asNumber(work.get("relevance_score"));
        if (relevance != null) score += relevance.doubleValue() * 8.0;

        Number citedBy = asNumber(work.get("cited_by_count"));
        if (citedBy != null) score += Math.min(18.0, Math.log10(citedBy.doubleValue() + 1) * 6.0);

        Number year = asNumber(work.get("publication_year"));
        if (year != null && "newest".equals(sort)) score += Math.max(0, year.doubleValue() - 2000);
        if (year != null && "cited".equals(sort)) score += Math.min(10.0, Math.max(0, year.doubleValue() - 2015));

        if (hasPdf(work)) score += 6;
        if (Boolean.TRUE.equals(isOpenAccess(work))) score += 4;

        score += Math.max(0, 20 - rank);
        return score;
    }

    private String buildSearchUrl(String search,
                                  String extraFilter,
                                  Integer fromYear,
                                  Integer toYear,
                                  Boolean onlyOpenAccess,
                                  Boolean onlyWithPdf,
                                  String type,
                                  String sort,
                                  int perPage,
                                  int page) {

        List<String> filters = new ArrayList<>();
        filters.add(FIELD_FILTER);

        if (StringUtils.hasText(extraFilter)) filters.add(extraFilter);
        if (fromYear != null) filters.add("from_publication_date:" + fromYear + "-01-01");
        if (toYear != null) filters.add("to_publication_date:" + toYear + "-12-31");
        if (Boolean.TRUE.equals(onlyOpenAccess)) filters.add("open_access.is_oa:true");
        if (Boolean.TRUE.equals(onlyWithPdf)) filters.add("has_fulltext:true");
        if (StringUtils.hasText(type)) filters.add("type:" + type.trim().toLowerCase());

        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("per_page", perPage)
                .queryParam("page", page)
                .queryParam("select", DEFAULT_SELECT)
                .queryParam("filter", String.join(",", filters));

        if (StringUtils.hasText(search)) {
            builder.queryParam("search", search);
        }

        switch (sort == null ? "relevance" : sort) {
            case "newest" -> builder.queryParam("sort", "publication_date:desc");
            case "cited" -> builder.queryParam("sort", "cited_by_count:desc");
            default -> builder.queryParam("sort", "relevance_score:desc");
        }

        if (StringUtils.hasText(apiKey)) {
            builder.queryParam("api_key", apiKey);
        }

        return builder.build(false).toUriString();
    }

    private ApiResponse doRequest(String url) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));

            HttpEntity<Void> entity = new HttpEntity<>(headers);
            ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

            HttpHeaders responseHeaders = response.getHeaders();
            updateCreditsFromHeaders(responseHeaders);

            Map<String, Object> body = response.getBody();
            List<Map<String, Object>> results = castResults(body == null ? null : body.get("results"));
            return new ApiResponse(results);

        } catch (Exception e) {
            System.out.println("Error OpenAlex: " + e.getMessage());
            return new ApiResponse(List.of());
        }
    }

    private void updateCreditsFromHeaders(HttpHeaders headers) {
        Integer remaining = parseIntegerHeader(headers, "X-RateLimit-Remaining");
        if (remaining == null) {
            remaining = parseIntegerHeader(headers, "x-ratelimit-remaining");
        }
        if (remaining != null) {
            lastKnownRemainingCredits = remaining;
        }
    }

    private Integer parseIntegerHeader(HttpHeaders headers, String name) {
        String value = headers.getFirst(name);
        if (!StringUtils.hasText(value)) return null;
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Map<String, Object> paginate(List<OpenAlexPaperDto> items, int page, int perPage) {
        int total = items.size();
        int fromIndex = Math.min((page - 1) * perPage, total);
        int toIndex = Math.min(fromIndex + perPage, total);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("items", items.subList(fromIndex, toIndex));
        response.put("page", page);
        response.put("perPage", perPage);
        response.put("total", total);
        response.put("hasNext", toIndex < total);
        return response;
    }

    private OpenAlexPaperDto toDto(Map<String, Object> work, double score) {
        OpenAlexPaperDto dto = new OpenAlexPaperDto();

        dto.setId(asString(work.get("id")));
        dto.setTitle(asString(work.get("display_name")));

        Number yearObj = asNumber(work.get("publication_year"));
        dto.setYear(yearObj == null ? null : yearObj.intValue());

        dto.setPublicationDate(asString(work.get("publication_date")));
        dto.setDoi(cleanDoi(asString(work.get("doi"))));
        dto.setType(asString(work.get("type")));

        Number citedBy = asNumber(work.get("cited_by_count"));
        dto.setCitedByCount(citedBy == null ? null : citedBy.intValue());

        Number relevance = asNumber(work.get("relevance_score"));
        dto.setRelevanceScore(relevance != null ? relevance.doubleValue() : score);

        dto.setOpenAccess(isOpenAccess(work));
        dto.setLandingPageUrl(resolveLandingUrl(work));
        dto.setPdfUrl(resolvePdfUrl(work));
        dto.setSourceName(resolveSourceName(work));
        dto.setAuthors(resolveAuthors(work));

        return dto;
    }

    private String resolveLandingUrl(Map<String, Object> work) {
        Object primaryLocationObj = work.get("primary_location");
        if (primaryLocationObj instanceof Map<?, ?> loc) {
            String landing = asString(loc.get("landing_page_url"));
            if (StringUtils.hasText(landing)) return landing;
        }
        return asString(work.get("id"));
    }

    private String resolvePdfUrl(Map<String, Object> work) {
        Object primaryLocationObj = work.get("primary_location");
        if (primaryLocationObj instanceof Map<?, ?> loc) {
            String pdf = asString(loc.get("pdf_url"));
            if (StringUtils.hasText(pdf)) return pdf;
        }

        Object bestObj = work.get("best_oa_location");
        if (bestObj instanceof Map<?, ?> best) {
            String pdf = asString(best.get("pdf_url"));
            if (StringUtils.hasText(pdf)) return pdf;
        }

        return null;
    }

    private String resolveSourceName(Map<String, Object> work) {
        Object primaryLocationObj = work.get("primary_location");
        if (primaryLocationObj instanceof Map<?, ?> loc) {
            Object sourceObj = loc.get("source");
            if (sourceObj instanceof Map<?, ?> source) {
                return asString(source.get("display_name"));
            }
        }
        return null;
    }

    private Boolean isOpenAccess(Map<String, Object> work) {
        Object oaObj = work.get("open_access");
        if (oaObj instanceof Map<?, ?> oa) {
            Object isOa = oa.get("is_oa");
            if (isOa instanceof Boolean b) return b;
        }
        return null;
    }

    private boolean hasPdf(Map<String, Object> work) {
        return StringUtils.hasText(resolvePdfUrl(work));
    }

    private List<String> resolveAuthors(Map<String, Object> work) {
        Object authorshipsObj = work.get("authorships");
        if (!(authorshipsObj instanceof List<?> list)) return List.of();

        List<String> authors = new ArrayList<>();
        for (Object item : list) {
            if (!(item instanceof Map<?, ?> authorship)) continue;
            Object authorObj = authorship.get("author");
            if (!(authorObj instanceof Map<?, ?> author)) continue;

            String name = asString(author.get("display_name"));
            if (StringUtils.hasText(name)) authors.add(name);
            if (authors.size() >= 5) break;
        }
        return authors;
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> castResults(Object resultsObj) {
        if (resultsObj instanceof List<?> list) {
            return list.stream()
                    .filter(Map.class::isInstance)
                    .map(item -> (Map<String, Object>) item)
                    .collect(Collectors.toList());
        }
        return List.of();
    }

    private String extractPossibleAuthor(String query) {
        String normalized = normalizeSpaces(query);

        if (normalized.toLowerCase(Locale.ROOT).startsWith("author:")) {
            return normalizeSpaces(normalized.substring(7));
        }

        if (normalized.toLowerCase(Locale.ROOT).startsWith("autor:")) {
            return normalizeSpaces(normalized.substring(6));
        }

        return normalized.split(",").length > 1 ? normalizeSpaces(normalized.split(",")[0]) : normalized;
    }

    private String buildLooseQuery(String query) {
        Set<String> tokens = usefulTokens(query);
        return tokens.stream().limit(4).collect(Collectors.joining(" "));
    }

    private String buildCacheKey(String query,
                                 Integer fromYear,
                                 Integer toYear,
                                 Boolean onlyOpenAccess,
                                 Boolean onlyWithPdf,
                                 String type,
                                 String sort) {
        return String.join("|",
                normalizeSpaces(query),
                String.valueOf(fromYear),
                String.valueOf(toYear),
                String.valueOf(onlyOpenAccess),
                String.valueOf(onlyWithPdf),
                String.valueOf(type),
                String.valueOf(sort)
        );
    }

    private String cleanDoi(String doi) {
        if (!StringUtils.hasText(doi)) return null;
        return doi.replaceFirst("^https?://doi.org/", "");
    }

    private String normalizeSpaces(String value) {
        return value == null ? "" : value.trim().replaceAll("\\s+", " ");
    }

    private String normalizedForCompare(String value) {
        return normalizeSpaces(value)
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^\\p{L}\\p{Nd}\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private Set<String> usefulTokens(String text) {
        if (!StringUtils.hasText(text)) return Set.of();
        return Arrays.stream(normalizedForCompare(text).split(" "))
                .filter(token -> token.length() > 2)
                .filter(token -> !STOPWORDS.contains(token))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private int overlap(Set<String> a, Set<String> b) {
        int count = 0;
        for (String token : a) {
            if (b.contains(token)) count++;
        }
        return count;
    }

    private String asString(Object value) {
        return value == null ? null : String.valueOf(value);
    }

    private Number asNumber(Object value) {
        return value instanceof Number n ? n : null;
    }

    private record CandidateWork(Map<String, Object> raw, double score) {}
    private record ApiResponse(List<Map<String, Object>> results) {}
    private record CacheEntry(List<OpenAlexPaperDto> items, Instant expiresAt, String mode) {
        boolean isExpired() {
            return Instant.now().isAfter(expiresAt);
        }
    }
}