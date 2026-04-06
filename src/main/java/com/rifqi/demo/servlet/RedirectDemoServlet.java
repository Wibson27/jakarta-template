package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Redirect Demo — demonstrates response.sendRedirect()
 *
 * Key facts about redirection:
 * - Browser receives 302 response and makes a SECOND request to the new URL
 * - URL in address bar CHANGES to the new location
 * - Request scope is NOT shared — attributes set here are lost
 * - Can redirect to external URLs (e.g. https://google.com)
 * - Use after successful form POST to prevent re-submission on refresh (PRG pattern)
 *
 * Visit /demo/redirect to be redirected to /demo/redirect-result
 */
@WebServlet("/demo/redirect")
public class RedirectDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // This attribute will NOT be visible after redirect (unlike forward)
        request.setAttribute("lostAttribute", "You won't see this after redirect!");

        // Tell browser to go to a new URL — browser makes a brand new request
        // Notice the URL in your address bar WILL change to /demo/redirect-result
        response.sendRedirect(request.getContextPath() + "/demo/redirect-result");
    }

}
