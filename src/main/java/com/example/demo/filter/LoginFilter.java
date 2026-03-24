package com.example.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

// HOW TO ACTIVATE:
// 1. Add @WebFilter("/*") annotation, OR declare in web.xml AFTER EncodingFilter
// 2. Adjust the whitelist URIs to match your project's login page paths
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        // WHITELIST — these paths are always allowed through without login check
        // Add any public resources here to avoid redirect loops
        if (uri.contains("login.html")
                || uri.contains("/login")
                || uri.contains("/css/")
                || uri.contains("/js/")
                || uri.contains("/images/")) {
            chain.doFilter(request, response);
            return;
        }

        // Check if user is logged in
        Object loginUser = req.getSession().getAttribute("loginUser");
        if (loginUser != null) {
            chain.doFilter(request, response);
        } else {
            resp.sendRedirect(req.getContextPath() + "/login.html");
        }
    }

}
