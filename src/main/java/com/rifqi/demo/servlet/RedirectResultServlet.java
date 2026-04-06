package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Redirect Result — landing page after the redirect
 *
 * This is a completely new request — no data from RedirectDemoServlet survives here.
 */
@WebServlet("/demo/redirect-result")
public class RedirectResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // This will be null because redirect = new request, no shared scope
        String lostAttr = (String) request.getAttribute("lostAttribute");

        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>Redirect Result</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#00d2ff;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#00d2ff;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:16px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;}
              .null{color:#ff6b6b;}
              .highlight{background:#1a1a2e;border:1px solid #00d2ff33;border-radius:8px;padding:16px;margin-top:20px;}
              .code{color:#f7b731;font-size:0.82rem;line-height:1.8;}
              table{width:100%;border-collapse:collapse;margin-top:10px;}
              th{text-align:left;color:#6b6b80;font-size:0.7rem;letter-spacing:2px;padding:8px;border-bottom:1px solid #2a2a3a;}
              td{padding:10px 8px;border-bottom:1px solid #1a1a25;font-size:0.85rem;}
              .yes{color:#43e97b;} .no{color:#ff6b6b;}
            </style>
            </head><body>
            <a href="../" class="back">← back to index</a>
            <h1>Redirect Result</h1>
            <p style="color:#6b6b80;margin-bottom:20px;">You arrived here via redirect. Check your browser URL — it now shows <b style="color:#00d2ff">/demo/redirect-result</b>.</p>
            """);

        out.println("<div class='box'><div class='label'>lostAttribute (set before redirect)</div>" +
            "<div class='null'>null — redirect creates a new request, attributes don't survive</div></div>");

        out.println("<div class='box'>");
        out.println("<div class='label'>Forward vs Redirect Comparison</div>");
        out.println("<table>");
        out.println("<tr><th>Feature</th><th>Forward</th><th>Redirect</th></tr>");
        out.println("<tr><td>Requests</td><td class='yes'>1 request</td><td class='no'>2 requests</td></tr>");
        out.println("<tr><td>URL changes?</td><td class='no'>No</td><td class='yes'>Yes</td></tr>");
        out.println("<tr><td>Request scope shared?</td><td class='yes'>Yes</td><td class='no'>No</td></tr>");
        out.println("<tr><td>External URLs?</td><td class='no'>No</td><td class='yes'>Yes</td></tr>");
        out.println("<tr><td>After POST login?</td><td>Sometimes</td><td class='yes'>Preferred (PRG)</td></tr>");
        out.println("</table></div>");

        out.println("<div class='highlight'><code class='code'>" +
            "// Redirect (this demo):<br>" +
            "response.sendRedirect(request.getContextPath() + \"/demo/redirect-result\");<br><br>" +
            "// Forward (other demo):<br>" +
            "request.getRequestDispatcher(\"/demo/forward-result\").forward(request, response);" +
            "</code></div>");

        out.println("</body></html>");
    }

}
