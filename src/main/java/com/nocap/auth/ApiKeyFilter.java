package com.nocap.auth;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ApiKeyFilter implements Filter {

    private final ApiKeyRepository repository;

    public ApiKeyFilter(ApiKeyRepository repository) {
        this.repository = repository;
    }

    @Override
public void doFilter(
        ServletRequest request,
        ServletResponse response,
        FilterChain chain
) throws IOException, ServletException {

    HttpServletRequest req = (HttpServletRequest) request;
    String path = req.getRequestURI();

    // ✅ Allow infra endpoints
    if (path.startsWith("/h2-console")
            || path.startsWith("/actuator")
            || path.startsWith("/error")) {
        chain.doFilter(request, response);
        return;
    }

    String apiKey = req.getHeader("X-API-Key");

    if (apiKey == null) {
        ((HttpServletResponse) response).sendError(401, "API key required");
        return;
    }

    ApiKey key = repository.findById(apiKey).orElse(null);
    if (key == null) {
        ((HttpServletResponse) response).sendError(403, "Invalid API key");
        return;
    }

    if (!key.canConsume()) {
        ((HttpServletResponse) response).sendError(
                429, "Daily quota exceeded"
        );
        return;
    }

    key.consume();
    repository.save(key);

    request.setAttribute("plan", key.getPlan());

    chain.doFilter(request, response);
}


    }

