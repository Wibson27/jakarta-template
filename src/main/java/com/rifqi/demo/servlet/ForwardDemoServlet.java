package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Forward Demo — demonstrates request.getRequestDispatcher().forward()
 *
 * Key facts about forwarding:
 * - Server-side only, the browser never knows it happened
 * - URL in address bar stays as /demo/forward (does NOT change)
 * - request scope is SHARED — attributes set here are readable in the target
 * - Target must be an internal resource (JSP, another Servlet)
 *
 * This servlet sets an attribute then forwards to /demo/forward-result
 */
@WebServlet("/demo/forward")
public class ForwardDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set data in request scope — will be readable after forward
        request.setAttribute("message", "This message was set in ForwardDemoServlet and forwarded!");
        request.setAttribute("timestamp", new java.util.Date().toString());
        request.setAttribute("fromServlet", "ForwardDemoServlet");

        // Forward to another servlet internally
        // Browser URL stays as /demo/forward — it doesn't know this happened
        request.getRequestDispatcher("/demo/forward-result").forward(request, response);
    }

}
