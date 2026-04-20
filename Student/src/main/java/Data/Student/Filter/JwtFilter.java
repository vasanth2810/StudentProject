package Data.Student.Filter;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.startsWith("/swagger-ui") ||
            path.startsWith("/v3/api-docs") ||
            path.startsWith("/webjars") ||
            path.equals("/api/auth/login") ||
            path.equals("/api/auth/register");
    }

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
                                        
         //  ADD THIS - Debug log
        System.out.println("=== JwtFilter triggered for: " + request.getServletPath());
        String authHeader = request.getHeader("Authorization");
        System.out.println("=== Auth Header: " + authHeader);

        // if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        //     System.out.println("=== No token found!");
        //     response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        //     response.setContentType("application/json");
        //     response.getWriter().write("{\"status\":401,\"message\":\"Missing or invalid Authorization header\"}");
        //     return;
        // if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        //     System.out.println("=== No token found!");
        //     response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        //     response.setContentType("application/json");
        //     response.getWriter().write("{\"status\":401,\"message\":\"Missing Authorization header\"}");
        //     response.getWriter().flush();
        //     return;
        // }
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    //filterChain.doFilter(request, response); // allow request
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    response.setContentType("application/json");
    response.getWriter().write("{\"status\":401,\"message\":\"Missing Authorization header\"}");
    return;
}

        String token = authHeader.substring(7);

        if (!jwtUtil.isTokenValid(token)) {
            System.out.println("=== Token invalid!");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            response.getWriter().write("{\"status\":401,\"message\":\"Invalid or expired token\"}");
            response.getWriter().flush();
            return;
        }

        String username = jwtUtil.extractUsername(token);
        System.out.println("=== Username extracted: " + username);

        UsernamePasswordAuthenticationToken authentication =
            new UsernamePasswordAuthenticationToken(
                username,
                null,
                List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );

        var context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
        System.out.println("=== Authentication set successfully!");

        filterChain.doFilter(request, response);
    }
}
