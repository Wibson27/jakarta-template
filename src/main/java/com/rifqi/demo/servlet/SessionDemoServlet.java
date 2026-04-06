package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Session Demo — demonstrates HttpSession
 *
 * Session stores data SERVER-SIDE across multiple requests from the same user.
 * The browser only stores a JSESSIONID cookie to identify which session belongs to it.
 *
 * Each time you visit this page, the visit counter increments.
 * Even if you open a new tab, the counter persists (same session).
 * If you clear cookies or use incognito, the counter resets (new session).
 *
 * Visit counter logic:
 * ?action=reset → invalidates the session
 * anything else → increments counter and shows session info
 */
@WebServlet("/demo/session")
public class SessionDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");

        // Invalidate session if reset requested
        if ("reset".equals(action)) {
            request.getSession().invalidate();
            response.sendRedirect(request.getContextPath() + "/demo/session");
            return;
        }

        // Get or create session
        HttpSession session = request.getSession();

        // Increment visit counter stored in session
        Integer visits = (Integer) session.getAttribute("visitCount");
        if (visits == null) visits = 0;
        visits++;
        session.setAttribute("visitCount", visits);

        // Store first visit time
        if (session.getAttribute("firstVisit") == null) {
            session.setAttribute("firstVisit", new java.util.Date().toString());
        }

        String firstVisit = (String) session.getAttribute("firstVisit");
        String sessionId  = session.getId();
        long creationTime = session.getCreationTime();
        int maxInactive   = session.getMaxInactiveInterval(); // seconds

        PrintWriter out = response.getWriter();
        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>Session Demo</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#a29bfe;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#a29bfe;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;font-size:1rem;line-height:1.6;}
              .big{font-size:3rem;color:#a29bfe;font-family:'Syne',sans-serif;font-weight:800;}
              .highlight{background:#1a1a2e;border:1px solid #a29bfe33;border-radius:8px;padding:16px;margin-top:20px;}
              .code{color:#f7b731;font-size:0.82rem;line-height:1.8;}
              .sessionid{color:#a29bfe;word-break:break-all;font-size:0.8rem;}
              .actions{display:flex;gap:12px;margin-top:20px;}
              .btn{padding:10px 20px;border-radius:8px;text-decoration:none;font-family:'Syne',sans-serif;font-weight:700;font-size:0.9rem;}
              .btn-refresh{background:#a29bfe;color:#0a0a0f;}
              .btn-reset{background:#ff6b6b33;border:1px solid #ff6b6b;color:#ff6b6b;}
              .btn:hover{opacity:0.8;}
            </style>
            </head><body>
            """);

        out.println("<a href='../'>← back to index</a><br><br>");
        out.println("<h1>Session Demo</h1>");
        out.println("<p style='color:#6b6b80;margin-bottom:20px;'>Data stored server-side. Only JSESSIONID cookie in browser.</p>");

        out.println("<div class='box'><div class='label'>Visit Count (this session)</div><div class='big'>" + visits + "</div></div>");
        out.println("<div class='box'><div class='label'>Session ID (JSESSIONID value)</div><div class='sessionid'>" + sessionId + "</div></div>");
        out.println("<div class='box'><div class='label'>First Visit</div><div class='value'>" + firstVisit + "</div></div>");
        out.println("<div class='box'><div class='label'>Max Inactive Interval</div><div class='value'>" + maxInactive + " seconds (" + (maxInactive/60) + " minutes)</div></div>");

        out.println("<div class='actions'>");
        out.println("<a href='session' class='btn btn-refresh'>Refresh (increment)</a>");
        out.println("<a href='session?action=reset' class='btn btn-reset'>Reset Session</a>");
        out.println("</div>");

        out.println("<div class='highlight'><code class='code'>" +
            "HttpSession session = request.getSession();<br>" +
            "session.setAttribute(\"visitCount\", visits);<br>" +
            "Integer visits = (Integer) session.getAttribute(\"visitCount\");<br>" +
            "session.invalidate(); // destroys session (logout)<br>" +
            "session.setMaxInactiveInterval(60 * 30); // 30 min timeout" +
            "</code></div>");

        out.println("</body></html>");
    }

}
