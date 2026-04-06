package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

/**
 * Params Demo — dumps ALL request parameters using getParameterMap()
 * Useful for debugging forms.
 *
 * Try: /demo/params?a=1&b=2&c=hello&c=world
 */
@WebServlet("/demo/params")
public class ParamsDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Map<String, String[]> params = request.getParameterMap();

        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>All Params</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#f7b731;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#f7b731;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .key{color:#f7b731;font-size:0.9rem;}
              .val{color:#43e97b;margin-left:20px;}
              .empty{color:#6b6b80;}
              .try-url{background:#0d0d15;border:1px solid #2a2a3a;border-radius:8px;padding:12px;margin:8px 0;}
              .try-url a{color:#00d2ff;text-decoration:none;}
              .section{color:#f7b731;font-size:0.7rem;letter-spacing:4px;text-transform:uppercase;margin:30px 0 15px;}
            </style>
            </head><body>
            <a href="../" class="back">← back to index</a>
            <h1>All Parameters</h1>
            <p style="color:#6b6b80;margin-bottom:30px;">getParameterMap() returns every param. Good for debugging.</p>
            """);

        out.println("<div class='box'>");
        if (params.isEmpty()) {
            out.println("<span class='empty'>No parameters — try adding some to the URL below.</span>");
        } else {
            for (Map.Entry<String, String[]> entry : params.entrySet()) {
                out.println("<div><span class='key'>" + entry.getKey() + "</span>");
                for (String v : entry.getValue()) {
                    out.println("<div class='val'>→ " + v + "</div>");
                }
                out.println("</div><br>");
            }
        }
        out.println("</div>");

        out.println("<p class='section'>Try These</p>");
        out.println("<div class='try-url'><a href='params?a=1&b=2&c=hello'>?a=1&b=2&c=hello</a></div>");
        out.println("<div class='try-url'><a href='params?name=Rifqi&hobby=gaming&hobby=coding'>?name=Rifqi&hobby=gaming&hobby=coding</a></div>");

        out.println("</body></html>");
    }

}
