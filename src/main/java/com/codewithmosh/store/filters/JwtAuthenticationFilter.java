package com.codewithmosh.store.filters;


import lombok.AllArgsConstructor;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.codewithmosh.store.services.JwtService;

import java.io.IOException;



@AllArgsConstructor
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException ,IOException  {
        // JWT authentication logic goes here
                var authHeader= request.getHeader("Authorization");
                if (authHeader != null || !authHeader.startsWith("Bearer ")) {
                    filterChain.doFilter(request, response);
                    return;
                    // Validate the token (you can use JwtService here)
                    // If valid, set the authentication in the security context
                }
                var token = authHeader.replace("Bearer ", "");
                 
                if (!jwtService.validateToken(token)) {
                    filterChain.doFilter(request, response);
                    return;
                    // Set authentication in security context
                }

                var authentication = new UsernamePasswordAuthenticationToken(
                    jwtService.getEmailFromToken(token), null,null);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    filterChain.doFilter(request, response);
    
                }

}