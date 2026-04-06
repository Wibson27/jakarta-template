package com.rifqi.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Login Filter — intercepts requests and checks if user is logged in
 *
 * HOW TO ACTIVATE:
 * Uncomment the LoginFilter block in web.xml (already prepared there).
 * Make sure it's declared AFTER EncodingFilter in web.xml.
 *
 * HOW IT WORKS:
 * 1. Checks if the request URL is in the whitelist (login page, static files)
 * 2. If not whitelisted, checks session for "loginUser" attribute
 * 3. If logged in → let through
 * 4. If not logged in → redirect to login page
 *
 * COMMON PITFALL: if login.html or /login are not in the whitelist,
 * the browser gets stuck in an infinite redirect loop.
 */
public class LoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req  = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        // WHITELIST — always allow through without login check
        // Add any public pages, static resources here
        if (uri.contains("login.html")
                || uri.contains("/login")
                || uri.contains("/css/")
                || uri.contains("/js/")
                || uri.contains("/images/")
                || uri.contains("/demo/")) {  // allow all demo pages through
            chain.doFilter(request, response);
            return;
        }

        // Check login state in session
        Object loginUser = req.getSession().getAttribute("loginUser");
        if (loginUser != null) {
            chain.doFilter(request, response);
        } else {
            // Not logged in — redirect to login page
            resp.sendRedirect(req.getContextPath() + "/login.html");
        }
    }

}
