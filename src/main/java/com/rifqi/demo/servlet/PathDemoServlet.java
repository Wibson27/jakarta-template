package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Path Demo — the most critical and confusing concept in Java Web
 *
 * THE GOLDEN RULE:
 * The slash "/" means different things depending on WHO resolves it.
 *
 * ✅ SERVER resolves "/" (forward, web.xml):
 *    "/" = project root → NO need to add project name
 *    e.g. getRequestDispatcher("/result.html") → correct
 *
 * ❌ BROWSER resolves "/" (redirect, HTML src/href):
 *    "/" = server root (the port) → MUST add project name
 *    e.g. sendRedirect("/index.html") → 404! missing /demo
 *    e.g. sendRedirect(contextPath + "/index.html") → correct
 *
 * This servlet shows both cases live.
 */
@WebServlet("/demo/path")
public class PathDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // These are important values to understand
        String contextPath  = request.getContextPath();    // e.g. /demo
        String servletPath  = request.getServletPath();    // e.g. /demo/path
        String requestURI   = request.getRequestURI();     // e.g. /demo/demo/path
        String serverName   = request.getServerName();     // e.g. localhost
        int    serverPort   = request.getServerPort();     // e.g. 9090

        String action = request.getParameter("action");

        // Demonstrate a CORRECT redirect using contextPath
        if ("redirect-correct".equals(action)) {
            response.sendRedirect(contextPath + "/demo/path");
            return;
        }

        // Demonstrate a WRONG redirect (missing context path)
        if ("redirect-wrong".equals(action)) {
            // This will cause 404 — browser goes to localhost:9090/demo/path
            // which is the SERVER root, not the project root
            response.sendRedirect("/demo/path");
            return;
        }

        // Demonstrate a CORRECT forward using just "/" (server resolves it)
        if ("forward".equals(action)) {
            request.setAttribute("forwardMsg", "Forwarded correctly! Server resolved '/' as project root.");
            request.getRequestDispatcher("/demo/path").forward(request, response);
            return;
        }

        String forwardMsg = (String) request.getAttribute("forwardMsg");

        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>Path Demo</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:900px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#f7b731;margin-bottom:8px;}
              h2{font-family:'Syne',sans-serif;font-size:1.2rem;margin:30px 0 12px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#f7b731;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .label{color:#6b6b80;font-size:0.72rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;font-size:0.9rem;word-break:break-all;}
              .rule{border-radius:10px;padding:20px;margin:12px 0;}
              .rule.server{background:#0a1a0a;border:2px solid #43e97b;}
              .rule.browser{background:#1a0a0a;border:2px solid #ff6b6b;}
              .rule-title{font-family:'Syne',sans-serif;font-weight:700;font-size:1rem;margin-bottom:10px;}
              .rule.server .rule-title{color:#43e97b;}
              .rule.browser .rule-title{color:#ff6b6b;}
              .code{color:#f7b731;font-size:0.82rem;line-height:1.9;}
              .comment{color:#6b6b80;}
              .btn{display:inline-block;padding:10px 20px;border-radius:8px;text-decoration:none;font-family:'Syne',sans-serif;font-weight:700;font-size:0.85rem;margin:6px 6px 6px 0;}
              .btn-green{background:#43e97b;color:#0a0a0f;}
              .btn-red{background:#ff6b6b33;border:1px solid #ff6b6b;color:#ff6b6b;}
              .btn-blue{background:#6c63ff33;border:1px solid #6c63ff;color:#6c63ff;}
              .success-msg{background:#0a2a0a;border:1px solid #43e97b;border-radius:8px;padding:14px;color:#43e97b;margin:16px 0;}
              .section{color:#f7b731;font-size:0.7rem;letter-spacing:4px;text-transform:uppercase;margin:30px 0 12px;padding-bottom:8px;border-bottom:1px solid #2a2a3a;}
              table{width:100%;border-collapse:collapse;margin-top:10px;}
              th{text-align:left;color:#6b6b80;font-size:0.7rem;letter-spacing:2px;padding:8px;border-bottom:1px solid #2a2a3a;}
              td{padding:10px 8px;border-bottom:1px solid #1a1a25;font-size:0.82rem;vertical-align:top;}
              .yes{color:#43e97b;} .no{color:#ff6b6b;}
            </style>
            </head><body>
            <a href="../" class="back">← back to index</a>
            <h1>Path Demo</h1>
            <p style="color:#6b6b80;margin-bottom:24px;">The most common source of 404 errors in Java Web. "/" means different things depending on who resolves it.</p>
            """);

        // Show forwarded message if any
        if (forwardMsg != null) {
            out.println("<div class='success-msg'>✅ " + forwardMsg + "</div>");
        }

        // THE GOLDEN RULE
        out.println("<p class='section'>The Golden Rule</p>");
        out.println("<div class='rule server'><div class='rule-title'>✅ Server resolves \"/\" → project root</div>");
        out.println("<code class='code'>");
        out.println("<span class='comment'>// Forward — server handles this, \"/\" = /demo (your project)</span><br>");
        out.println("request.getRequestDispatcher(\"/result.html\").forward(request, response);<br><br>");
        out.println("<span class='comment'>// web.xml filter mapping — server reads this</span><br>");
        out.println("&lt;url-pattern&gt;/*&lt;/url-pattern&gt; <span class='comment'>// correct, no project name needed</span>");
        out.println("</code></div>");

        out.println("<div class='rule browser'><div class='rule-title'>❌ Browser resolves \"/\" → server root (port only)</div>");
        out.println("<code class='code'>");
        out.println("<span class='comment'>// WRONG redirect — browser goes to localhost:9090/ NOT localhost:9090/demo/</span><br>");
        out.println("response.sendRedirect(\"/index.html\"); <span class='comment'>// 404!</span><br><br>");
        out.println("<span class='comment'>// WRONG HTML tag — browser resolves from server root</span><br>");
        out.println("&lt;img src=\"/images/logo.png\"&gt; <span class='comment'>// 404! missing /demo</span><br><br>");
        out.println("<span class='comment'>// CORRECT — always use contextPath for browser-side</span><br>");
        out.println("response.sendRedirect(request.getContextPath() + \"/index.html\"); <span class='comment'>// ✅</span><br>");
        out.println("&lt;img src=\"${pageContext.request.contextPath}/images/logo.png\"&gt; <span class='comment'>// ✅ in JSP</span>");
        out.println("</code></div>");

        // Live path values for this request
        out.println("<p class='section'>Your Request Path Values (Live)</p>");
        out.println("<div class='box'><div class='label'>getContextPath() — your project name, use this in redirects</div><div class='value'>" + contextPath + "</div></div>");
        out.println("<div class='box'><div class='label'>getServletPath() — path of this servlet</div><div class='value'>" + servletPath + "</div></div>");
        out.println("<div class='box'><div class='label'>getRequestURI() — full URI</div><div class='value'>" + requestURI + "</div></div>");
        out.println("<div class='box'><div class='label'>server:port — the server root that \"/\" points to in browser context</div><div class='value'>" + serverName + ":" + serverPort + "</div></div>");

        // Relative vs Absolute
        out.println("<p class='section'>Relative vs Absolute Paths</p>");
        out.println("<div class='box'><table>");
        out.println("<tr><th>Type</th><th>Example</th><th>Stable?</th><th>Recommended?</th></tr>");
        out.println("<tr><td>Relative (same dir)</td><td class='code'>images/logo.png</td><td class='yes'>Only if same dir</td><td>⚠️ Fragile</td></tr>");
        out.println("<tr><td>Relative (up one)</td><td class='code'>../images/logo.png</td><td class='no'>Breaks on move</td><td class='no'>❌ Avoid</td></tr>");
        out.println("<tr><td>Absolute with contextPath</td><td class='code'>${pageContext.request.contextPath}/images/logo.png</td><td class='yes'>Always</td><td class='yes'>✅ Best</td></tr>");
        out.println("<tr><td>Hard-coded absolute</td><td class='code'>/demo/images/logo.png</td><td class='no'>Breaks if renamed</td><td class='no'>❌ Never</td></tr>");
        out.println("</table></div>");

        // Image path demo
        out.println("<p class='section'>Image Path Live Demo</p>");
        out.println("<div class='box'>");
        out.println("<div class='label'>Correct — using contextPath in JSP expression</div>");
        out.println("<img src='" + contextPath + "/images/path-test.png' alt='test image' style='max-width:200px;margin:10px 0;display:block;border:2px solid #43e97b;border-radius:8px;' onerror=\"this.style.border='2px solid #ff6b6b';this.alt='Image not found — place path-test.png in webapp/images/'\">");
        out.println("<code class='code' style='font-size:0.75rem;color:#6b6b80;'>src='" + contextPath + "/images/path-test.png'</code>");
        out.println("</div>");

        // Live test buttons
        out.println("<p class='section'>Live Tests</p>");
        out.println("<div class='box'>");
        out.println("<div class='label'>Redirect Tests — watch your address bar</div><br>");
        out.println("<a href='path?action=redirect-correct' class='btn btn-green'>✅ Correct Redirect (with contextPath)</a>");
        out.println("<a href='path?action=redirect-wrong' class='btn btn-red'>❌ Wrong Redirect (missing contextPath)</a>");
        out.println("<a href='path?action=forward' class='btn btn-blue'>➡️ Forward (server resolves /)</a>");
        out.println("</div>");

        out.println("</body></html>");
    }

}
