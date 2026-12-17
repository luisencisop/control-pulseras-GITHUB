package com.controlpulseras;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

public class CambioPasswordFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (auth != null && auth.getPrincipal() instanceof Usuario usuario
                && usuario.isDebeCambiarPassword()) {

            String ruta = request.getRequestURI();

            if (!ruta.equals("/cambiar-password.html")
                    && !ruta.equals("/api/cambiar-password")
                    && !ruta.equals("/api/csrf")
                    && !ruta.startsWith("/css/")
                    && !ruta.startsWith("/js/")
                    && !ruta.startsWith("/images/")
                    && !ruta.equals("/favicon.ico")) {

                response.sendRedirect("/cambiar-password.html");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}