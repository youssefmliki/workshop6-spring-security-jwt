package com.example.studentapi.security;

import com.example.studentapi.service.UserDetailsServiceImpl;
import com.example.studentapi.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)
            throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        String token = null;
        String username = null;

        if (header != null && header.startsWith("Bearer ")) {
            token = header.substring(7);
            try {
                username = jwtUtil.extractUsername(token);
            } catch (Exception e) {
                // Invalid token, continue without authentication
            }
        }

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                // Validate token first
                if (jwtUtil.validateToken(token)) {
                    var userDetails = userDetailsService.loadUserByUsername(username);
                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails, null, userDetails.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                    System.out.println("DEBUG: User authenticated: " + username + " with authorities: " + userDetails.getAuthorities());
                } else {
                    System.out.println("DEBUG: Token validation failed for user: " + username);
                }
            } catch (Exception e) {
                System.out.println("DEBUG: Error authenticating user: " + e.getMessage());
                e.printStackTrace();
                // User not found or invalid token, continue without authentication
            }
        } else {
            if (header == null) {
                System.out.println("DEBUG: No Authorization header found");
            } else if (username == null) {
                System.out.println("DEBUG: No username extracted from token");
            }
        }

        chain.doFilter(request, response);
    }
}

