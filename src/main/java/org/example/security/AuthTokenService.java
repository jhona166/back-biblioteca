package org.example.security;

import org.example.repository.modelo.User;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthTokenService {

    private static final Duration TTL = Duration.ofHours(12);

    private record Session(AuthUser user, Instant expiresAt) {}

    private final ConcurrentHashMap<String, Session> sessions = new ConcurrentHashMap<>();

    public String issueToken(User u) {
        String token = UUID.randomUUID().toString();
        AuthUser au = new AuthUser(
                u.getId(),
                u.getRol(),
                u.getCorreo(),
                u.getNombre(),
                u.getApellido()
        );
        sessions.put(token, new Session(au, Instant.now().plus(TTL)));
        return token;
    }

    public Optional<AuthUser> resolve(String token) {
        if (token == null || token.isBlank()) return Optional.empty();
        Session s = sessions.get(token);
        if (s == null) return Optional.empty();

        if (Instant.now().isAfter(s.expiresAt())) {
            sessions.remove(token);
            return Optional.empty();
        }
        return Optional.of(s.user());
    }

    public void revoke(String token) {
        if (token != null) sessions.remove(token);
    }
}