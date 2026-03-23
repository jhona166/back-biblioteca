package org.example.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final AuthTokenService tokenService;

    public AuthInterceptor(AuthTokenService tokenService) {
        this.tokenService = tokenService;
    }

    private String extractBearer(String header) {
        if (header == null) return null;
        String h = header.trim();
        if (!h.toLowerCase().startsWith("bearer ")) return null;
        return h.substring(7).trim();
    }

    private void unauthorized(HttpServletResponse res, String msg) throws Exception {
        res.setStatus(401);
        res.setContentType("text/plain; charset=UTF-8");
        res.getOutputStream().write(msg.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String path = req.getRequestURI();
        String method = req.getMethod();

        // preflight cors
        if ("OPTIONS".equalsIgnoreCase(method)) return true;

        // ✅ públicos
        if ("/api/usuarios/login".equals(path) && "POST".equalsIgnoreCase(method)) return true;
        if ("/api/usuarios".equals(path) && "POST".equalsIgnoreCase(method)) return true;

        // ✅ protegido por token
        String token = extractBearer(req.getHeader("Authorization"));
        if (token == null) {
            unauthorized(res, "No autorizado (sin token)");
            return false;
        }

        Optional<AuthUser> user = tokenService.resolve(token);
        if (user.isEmpty()) {
            unauthorized(res, "Token inválido o expirado");
            return false;
        }

        req.setAttribute(AuthContext.REQ_ATTR_USER, user.get());
        return true;
    }
}