package org.example.dto;

public class OpenAlexPaperDto {

    private String title;
    private Integer year;
    private String doi;
    private String landingPageUrl;
    private String pdfUrl;

    public OpenAlexPaperDto() {
    }

    public OpenAlexPaperDto(String title, Integer year, String doi,
                            String landingPageUrl, String pdfUrl) {
        this.title = title;
        this.year = year;
        this.doi = doi;
        this.landingPageUrl = landingPageUrl;
        this.pdfUrl = pdfUrl;
    }

    // Getters y Setters

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getDoi() {
        return doi;
    }

    public void setDoi(String doi) {
        this.doi = doi;
    }

    public String getLandingPageUrl() {
        return landingPageUrl;
    }

    public void setLandingPageUrl(String landingPageUrl) {
        this.landingPageUrl = landingPageUrl;
    }

    public String getPdfUrl() {
        return pdfUrl;
    }

    public void setPdfUrl(String pdfUrl) {
        this.pdfUrl = pdfUrl;
    }
}
