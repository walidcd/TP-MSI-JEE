package fr.imt.TP.MSI.configuration;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class CustomFilter implements Filter {
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomFilter.class);

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        try {
            String uri = request.getRequestURI();
            if (isValidUri(uri)) {
                // Démo: si l'appel porte un header X-Dummy-User on le place dans le contexte
                String username = request.getHeader("X-Dummy-User");
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(username, null, List.of());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        } catch (Exception e) {
            LOGGER.error("Cannot set user authentication", e);
        }
        filterChain.doFilter(servletRequest, servletResponse);
    }

    private boolean isValidUri(String uri) {
        // À remplacer par une vraie règle
        return true;
    }

    public CustomFilter() {
    }
}
