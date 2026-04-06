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
 * Cookie Set Demo — creates a cookie and sends it to the browser
 *
 * After visiting this page, check browser DevTools → Application → Cookies
 * You'll see "demoUser" and "theme" cookies stored there.
 *
 * Then visit /demo/cookie/read to see them being read back.
 */
@WebServlet("/demo/cookie/set")
public class CookieSetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Create a cookie with name and value
        Cookie userCookie = new Cookie("demoUser", "Rifqi");
        userCookie.setMaxAge(60 * 60);  // expires in 1 hour (in seconds)
        userCookie.setPath("/");        // accessible from all paths

        Cookie themeCookie = new Cookie("theme", "dark");
        themeCookie.setMaxAge(60 * 60 * 24 * 7); // expires in 7 days
        themeCookie.setPath("/");

        // Send cookies to browser via response headers
        response.addCookie(userCookie);
        response.addCookie(themeCookie);

        PrintWriter out = response.getWriter();
        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>Cookie Set</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#fd79a8;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#fd79a8;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;font-size:1rem;}
              .next{display:inline-block;margin-top:20px;padding:12px 24px;background:#fd79a8;color:#0a0a0f;border-radius:8px;text-decoration:none;font-family:'Syne',sans-serif;font-weight:700;}
              .next:hover{background:#ff6b9d;}
              .code{color:#f7b731;font-size:0.82rem;line-height:1.8;}
              .highlight{background:#1a1a2e;border:1px solid #fd79a833;border-radius:8px;padding:16px;margin-top:20px;}
            </style>
            </head><body>
            <a href="../../" class="back">← back to index</a>
            <h1>Cookie Set ✓</h1>
            <p style="color:#6b6b80;margin-bottom:20px;">Two cookies have been sent to your browser. Open DevTools (F12) → Application → Cookies to see them.</p>
            """);

        out.println("<div class='box'><div class='label'>demoUser cookie</div><div class='value'>Rifqi — expires in 1 hour</div></div>");
        out.println("<div class='box'><div class='label'>theme cookie</div><div class='value'>dark — expires in 7 days</div></div>");

        out.println("<div class='highlight'><code class='code'>" +
            "Cookie userCookie = new Cookie(\"demoUser\", \"Rifqi\");<br>" +
            "userCookie.setMaxAge(60 * 60);  // seconds<br>" +
            "userCookie.setPath(\"/\");<br>" +
            "response.addCookie(userCookie); // sends to browser" +
            "</code></div>");

        out.println("<a href='read' class='next'>Read cookies back →</a>");
        out.println("</body></html>");
    }

}
