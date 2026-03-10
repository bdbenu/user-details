package com.users.user.user_details.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;
@Component
public class LoggingFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        String requestId = UUID.randomUUID().toString();

        filterChain.doFilter(request,response);

        long latency = System.currentTimeMillis() - start;

        System.out.println("RequestId="+requestId+
                " URL="+request.getRequestURI()+
                " Latency="+latency+"ms");
    }
}
