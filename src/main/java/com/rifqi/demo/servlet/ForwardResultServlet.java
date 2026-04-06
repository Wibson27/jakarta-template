package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Forward Result — receives the forwarded request from ForwardDemoServlet
 *
 * Notice: request.getAttribute() works here because forward shares request scope.
 * If you visit /demo/forward-result directly, attributes will be null.
 */
@WebServlet("/demo/forward-result")
public class ForwardResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Read attributes passed from ForwardDemoServlet
        String message    = (String) request.getAttribute("message");
        String timestamp  = (String) request.getAttribute("timestamp");
        String fromServlet = (String) request.getAttribute("fromServlet");

        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>Forward Result</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#43e97b;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#43e97b;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;font-size:1rem;line-height:1.6;}
              .null{color:#ff6b6b;}
              .highlight{background:#1a1a2e;border:1px solid #43e97b33;border-radius:8px;padding:16px;margin-top:20px;}
              .code{color:#f7b731;font-size:0.82rem;line-height:1.8;}
            </style>
            </head><body>
            """);

        out.println("<a href='../'>← back to index</a>");  // Note: no class since style is inline above
        out.println("<br><br>");
        out.println("<h1>Forward Result</h1>");
        out.println("<p style='color:#6b6b80;margin-bottom:20px;'>You are now in ForwardResultServlet.<br>Check your browser URL — it still shows <b style='color:#43e97b'>/demo/forward</b>, not /demo/forward-result.</p>");

        out.println("<div class='box'><div class='label'>message (from request scope)</div><div class='value'>" +
            (message != null ? message : "<span class='null'>null — you visited this directly, not via forward</span>") + "</div></div>");
        out.println("<div class='box'><div class='label'>from servlet</div><div class='value'>" +
            (fromServlet != null ? fromServlet : "<span class='null'>null</span>") + "</div></div>");
        out.println("<div class='box'><div class='label'>timestamp</div><div class='value'>" +
            (timestamp != null ? timestamp : "<span class='null'>null</span>") + "</div></div>");

        out.println("<div class='highlight'><code class='code'>" +
            "// In ForwardDemoServlet:<br>" +
            "request.setAttribute(\"message\", \"...\");<br>" +
            "request.getRequestDispatcher(\"/demo/forward-result\").forward(request, response);<br><br>" +
            "// In ForwardResultServlet (here):<br>" +
            "String message = (String) request.getAttribute(\"message\"); // works!" +
            "</code></div>");

        out.println("</body></html>");
    }

}
