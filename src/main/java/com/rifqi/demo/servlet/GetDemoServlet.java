package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * GET Demo — shows how to read URL parameters
 *
 * Try these URLs:
 *   /demo/get                        → no params
 *   /demo/get?name=Rifqi             → single param
 *   /demo/get?name=Rifqi&age=20      → multiple params
 *   /demo/get?hobby=gaming&hobby=coding  → same name, multiple values
 */
@WebServlet("/demo/get")
public class GetDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Read single values
        String name = request.getParameter("name");       // null if not provided
        String age  = request.getParameter("age");

        // Read multiple values (e.g. checkboxes: ?hobby=gaming&hobby=coding)
        String[] hobbies = request.getParameterValues("hobby");

        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8">
            <title>GET Demo</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#6c63ff;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#6c63ff;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:20px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;font-size:1.1rem;}
              .null{color:#ff6b6b;}
              .section{color:#6c63ff;font-size:0.7rem;letter-spacing:4px;text-transform:uppercase;margin:30px 0 15px;}
              .try-url{background:#0d0d15;border:1px solid #2a2a3a;border-radius:8px;padding:16px;margin:8px 0;}
              .try-url a{color:#00d2ff;text-decoration:none;}
              .try-url a:hover{text-decoration:underline;}
              .code{color:#f7b731;font-size:0.85rem;display:block;margin-top:8px;}
            </style>
            </head><body>
            <a href="../" class="back">← back to index</a>
            <h1>GET Request Demo</h1>
            <p style="color:#6b6b80;margin-bottom:30px;">Reading URL parameters with request.getParameter()</p>
            """);

        // Show results
        out.println("<div class='box'>");
        out.println("<div class='label'>name</div>");
        out.println("<div class='value'>" + (name != null ? name : "<span class='null'>null — not provided</span>") + "</div>");
        out.println("</div>");

        out.println("<div class='box'>");
        out.println("<div class='label'>age</div>");
        out.println("<div class='value'>" + (age != null ? age : "<span class='null'>null — not provided</span>") + "</div>");
        out.println("</div>");

        out.println("<div class='box'>");
        out.println("<div class='label'>hobbies (getParameterValues)</div>");
        if (hobbies != null) {
            for (String h : hobbies) {
                out.println("<div class='value'>• " + h + "</div>");
            }
        } else {
            out.println("<div class='null'>null — not provided</div>");
        }
        out.println("</div>");

        // Show code
        out.println("<p class='section'>Source Code</p>");
        out.println("<div class='box'><code class='code'>" +
            "String name = request.getParameter(\"name\");<br>" +
            "String age  = request.getParameter(\"age\");<br>" +
            "String[] hobbies = request.getParameterValues(\"hobby\");" +
            "</code></div>");

        // Try these URLs
        out.println("<p class='section'>Try These URLs</p>");
        out.println("<div class='try-url'><a href='get?name=Rifqi&age=20'>?name=Rifqi&age=20</a></div>");
        out.println("<div class='try-url'><a href='get?hobby=gaming&hobby=coding&hobby=blender'>?hobby=gaming&hobby=coding&hobby=blender</a></div>");
        out.println("<div class='try-url'><a href='get'>no params</a></div>");

        out.println("</body></html>");
    }

}
