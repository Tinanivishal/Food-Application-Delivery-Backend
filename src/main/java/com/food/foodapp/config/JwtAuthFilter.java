    package com.food.foodapp.config;


    import com.food.foodapp.security.JWTService;
    import com.food.foodapp.service.UserDetailsServiceImpl;
    import jakarta.servlet.FilterChain;
    import jakarta.servlet.ServletException;
    import jakarta.servlet.http.HttpServletRequest;
    import jakarta.servlet.http.HttpServletResponse;
    import org.slf4j.LoggerFactory;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.core.context.SecurityContextHolder;
    import org.springframework.security.core.userdetails.UserDetails;
    import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
    import org.springframework.stereotype.Component;
    import org.springframework.web.filter.OncePerRequestFilter;

    import java.io.IOException;
    import java.util.logging.Logger;

    @Component
    public class JwtAuthFilter extends OncePerRequestFilter {

        @Autowired
        private JWTService jwtService;

        @Autowired
        private UserDetailsServiceImpl userDetailsService;

        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, IOException {

            System.out.println("=== JWT FILTER START ===");
            System.out.println("Request URI: " + request.getRequestURI());

            try {
                String authHeader = request.getHeader("Authorization");
                System.out.println("Auth Header: " + authHeader);

                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    System.out.println("No Bearer token found");
                    filterChain.doFilter(request, response);
                    return;
                }

                String jwt = authHeader.substring(7);
                System.out.println("JWT Token: " + jwt);

                String username = jwtService.extractUsername(jwt);
                System.out.println("Extracted Username: " + username);

                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    System.out.println("Loading user details...");
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    System.out.println("User details loaded: " + userDetails.getUsername());

                    if (jwtService.isTokenValid(jwt, userDetails)) {
                        System.out.println("Token is valid");

                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        userDetails,
                                        null,
                                        userDetails.getAuthorities());

                        authToken.setDetails(
                                new WebAuthenticationDetailsSource().buildDetails(request));

                        SecurityContextHolder.getContext().setAuthentication(authToken);
                        System.out.println("Authentication set successfully");
                    } else {
                        System.out.println("Token validation failed");
                        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid token");
                        return;
                    }
                }
            } catch (Exception e) {
                System.err.println("JWT Processing Error: " + e.getMessage());
                e.printStackTrace();
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authentication failed");
                return;
            }

            System.out.println("=== JWT FILTER END ===");
            filterChain.doFilter(request, response);
        }
    }