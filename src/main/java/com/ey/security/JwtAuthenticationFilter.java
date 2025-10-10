//package com.ey.security;
// 
//import com.ey.security.JwtUtil;
//
//import jakarta.servlet.FilterChain;
//
//import jakarta.servlet.ServletException;
//
//import jakarta.servlet.http.HttpServletRequest;
//
//import jakarta.servlet.http.HttpServletResponse;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//
//import org.springframework.security.core.context.SecurityContextHolder;
//
//import org.springframework.security.core.userdetails.UserDetails;
//
//import org.springframework.security.core.userdetails.UserDetailsService;
//
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//
//import org.springframework.stereotype.Component;
//
//import org.springframework.web.filter.OncePerRequestFilter;
// 
//import java.io.IOException;
// 
//@Component
//
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
// 
//    @Autowired
//
//    private JwtUtil jwtUtil;
// 
//    @Autowired
//
//    private UserDetailsService userDetailsService;
// 
//    @Override
//
//    protected void doFilterInternal(
//
//            HttpServletRequest request,
//
//            HttpServletResponse response,
//
//            FilterChain filterChain
//
//    ) throws ServletException, IOException {
// 
//        final String authHeader = request.getHeader("Authorization");
//
//        final String jwt;
//
//        final String userEmail;
// 
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//
//            filterChain.doFilter(request, response);
//
//            return;
//
//        }
// 
//        jwt = authHeader.substring(7);
//
//        userEmail = jwtUtil.extractUsername(jwt);
// 
//        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//
//            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);
// 
//            if (jwtUtil.validateToken(jwt, userDetails)) {
//
//                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//
//                        userDetails,
//
//                        null,
//
//                        userDetails.getAuthorities()
//
//                );
//
//                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//
//            }
//
//        }
// 
//        filterChain.doFilter(request, response);
//
//    }
//
//}
// 
package com.ey.security;
 
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
 
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
 
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;
 
    public JwtAuthenticationFilter(JwtUtil jwtUtil, UserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }
 
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
 
        final String authHeader = request.getHeader("Authorization");
        String token = null;
        if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }
 
        try {
            if (token != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                // extract username (subject/email)
                String username = jwtUtil.extractUsername(token);
 
                if (username != null) {
                    // load user details (so any additional checks pass)
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
 
                    // validate token
                    if (jwtUtil.validateToken(token, userDetails)) {
 
                        // extract authorities from token claim (expect list like ["ROLE_ADMIN"])
                        List<String> authorities = jwtUtil.extractAuthorities(token);
                        Collection<SimpleGrantedAuthority> granted = (authorities == null)
                                ? List.of()
                                : authorities.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
 
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(userDetails, null, granted);
 
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                }
            }
        } catch (Exception ex) {
            // log and continue (don't break the filter chain)
            logger.error("Failed to set authentication from JWT: " + ex.getMessage(), ex);
        }
 
        filterChain.doFilter(request, response);
    }
}
 