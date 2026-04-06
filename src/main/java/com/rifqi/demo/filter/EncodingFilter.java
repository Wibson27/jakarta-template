package com.rifqi.demo.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

/**
 * Encoding Filter — runs on EVERY request
 *
 * Always placed first in the filter chain.
 * Sets UTF-8 encoding before any servlet reads parameters,
 * preventing Chinese text from being garbled in POST requests.
 *
 * NOTE: For GET parameter encoding, also add URIEncoding="UTF-8"
 * to the Connector in Tomcat's conf/server.xml
 */
// @WebFilter annotation is commented out because web.xml controls order
// If you use @WebFilter here AND declare in web.xml, it runs twice
// Recommendation: use web.xml declaration only (already configured there)
// @WebFilter("/*")
public class EncodingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // MUST be set before any getParameter() call
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        chain.doFilter(request, response);
    }

}
