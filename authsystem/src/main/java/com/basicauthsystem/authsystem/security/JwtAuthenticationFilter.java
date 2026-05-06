package com.basicauthsystem.authsystem.security;

import com.basicauthsystem.authsystem.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;


@Component
@RequiredArgsConstructor

public class JwtAuthenticationFilter extends OncePerRequestFilter {


   private final  JwtService jwtService;

   @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

       String authHolder =  request.getHeader("Authorization");
       if(authHolder != null && !authHolder.startsWith("Bearer ")){
           filterChain.doFilter(request,response);
           return;
       }

       String token = authHolder.substring(7);

       String email = jwtService.extractEmail(token);
       String role = jwtService.extractRole(token);

       if (email != null &&
               SecurityContextHolder.getContext().getAuthentication() == null) {

           UsernamePasswordAuthenticationToken authenticationToken =
                   new UsernamePasswordAuthenticationToken(
                           email,
                           null,
                           List.of(new SimpleGrantedAuthority("ROLE_" + role))
                   );

           authenticationToken.setDetails(
                   new WebAuthenticationDetailsSource().buildDetails(request)
           );

           SecurityContextHolder.getContext()
                   .setAuthentication(authenticationToken);
       }

       filterChain.doFilter(request, response);

   }

}
