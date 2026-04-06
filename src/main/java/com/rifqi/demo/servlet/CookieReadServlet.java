package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Cookie Read Demo — reads all cookies sent by the browser
 *
 * Visit /demo/cookie/set first to create some cookies,
 * then come here to see them being read.
 *
 * If you visit this directly without setting cookies first,
 * getCookies() may return null or only show browser default cookies.
 */
@WebServlet("/demo/cookie/read")
public class CookieReadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Get ALL cookies from the browser request
        Cookie[] cookies = request.getCookies();

        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>Cookie Read</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#fd79a8;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#fd79a8;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .cookie-row{display:flex;gap:20px;padding:10px 0;border-bottom:1px solid #2a2a3a;}
              .cookie-row:last-child{border-bottom:none;}
              .cname{color:#fd79a8;min-width:140px;}
              .cval{color:#43e97b;}
              .null{color:#ff6b6b;}
              .highlight{background:#1a1a2e;border:1px solid #fd79a833;border-radius:8px;padding:16px;margin-top:20px;}
              .code{color:#f7b731;font-size:0.82rem;line-height:1.8;}
              .set-link{display:inline-block;margin-top:16px;color:#00d2ff;text-decoration:none;}
              .set-link:hover{text-decoration:underline;}
            </style>
            </head><body>
            <a href="../../" class="back">← back to index</a>
            <h1>Cookie Read</h1>
            <p style="color:#6b6b80;margin-bottom:20px;">All cookies sent by your browser for this domain.</p>
            """);

        out.println("<div class='box'>");
        if (cookies == null || cookies.length == 0) {
            out.println("<div class='null'>No cookies found. <a href='set' style='color:#fd79a8;'>Set some first →</a></div>");
        } else {
            for (Cookie c : cookies) {
                out.println("<div class='cookie-row'>");
                out.println("<span class='cname'>" + c.getName() + "</span>");
                out.println("<span class='cval'>" + c.getValue() + "</span>");
                out.println("</div>");
            }
        }
        out.println("</div>");

        out.println("<div class='highlight'><code class='code'>" +
            "Cookie[] cookies = request.getCookies(); // may be null!<br>" +
            "if (cookies != null) {<br>" +
            "&nbsp;&nbsp;for (Cookie c : cookies) {<br>" +
            "&nbsp;&nbsp;&nbsp;&nbsp;System.out.println(c.getName() + \" = \" + c.getValue());<br>" +
            "&nbsp;&nbsp;}<br>" +
            "}" +
            "</code></div>");

        out.println("<a href='set' class='set-link'>← Set cookies again</a>");
        out.println("</body></html>");
    }

}
