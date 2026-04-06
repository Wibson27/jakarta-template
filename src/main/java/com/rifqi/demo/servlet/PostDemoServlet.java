package com.rifqi.demo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * POST Demo — shows how to handle form submissions
 *
 * doGet  → renders the HTML form
 * doPost → processes the submitted form data
 *
 * Key rule: ALWAYS call request.setCharacterEncoding("UTF-8")
 *           BEFORE any getParameter() call, or Chinese text will be garbled.
 */
@WebServlet("/demo/post")
public class PostDemoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>POST Demo</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#ff6b6b;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#ff6b6b;}
              .form-box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:30px;margin:20px 0;}
              label{display:block;color:#6b6b80;font-size:0.75rem;letter-spacing:2px;text-transform:uppercase;margin-bottom:6px;margin-top:16px;}
              input[type=text],input[type=password]{width:100%;background:#0a0a0f;border:1px solid #2a2a3a;border-radius:8px;padding:12px;color:#e8e8f0;font-family:'JetBrains Mono',monospace;font-size:0.9rem;outline:none;}
              input:focus{border-color:#ff6b6b;}
              button{margin-top:20px;padding:12px 30px;background:#ff6b6b;border:none;border-radius:8px;color:#0a0a0f;font-family:'Syne',sans-serif;font-weight:700;font-size:1rem;cursor:pointer;}
              button:hover{background:#ff4757;}
              .note{color:#6b6b80;font-size:0.75rem;margin-top:20px;line-height:1.8;}
            </style>
            </head><body>
            <a href="../" class="back">← back to index</a>
            <h1>POST Request Demo</h1>
            <p style="color:#6b6b80;margin-bottom:20px;">Submit this form to see how doPost() handles the data.</p>
            <div class="form-box">
              <form action="post" method="post">
                <label>Username</label>
                <input type="text" name="username" placeholder="try some Chinese text: 张三">
                <label>Password</label>
                <input type="password" name="password" placeholder="any password">
                <button type="submit">Submit POST →</button>
              </form>
            </div>
            <div class="note">
              ⚠️ Key rule: request.setCharacterEncoding("UTF-8") must be called<br>
              BEFORE getParameter() or Chinese text will be garbled in POST.
            </div>
            </body></html>
            """);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // MUST be called before any getParameter() — fixes Chinese POST garbling
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        PrintWriter out = response.getWriter();
        out.println("""
            <!DOCTYPE html><html><head>
            <meta charset="UTF-8"><title>POST Result</title>
            <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono&family=Syne:wght@700;800&display=swap" rel="stylesheet">
            <style>
              body{background:#0a0a0f;color:#e8e8f0;font-family:'JetBrains Mono',monospace;padding:40px;max-width:800px;margin:0 auto;}
              h1{font-family:'Syne',sans-serif;font-size:2rem;color:#ff6b6b;margin-bottom:8px;}
              .back{color:#6b6b80;font-size:0.8rem;text-decoration:none;display:block;margin-bottom:30px;}
              .back:hover{color:#ff6b6b;}
              .box{background:#13131a;border:1px solid #2a2a3a;border-radius:12px;padding:24px;margin:20px 0;}
              .label{color:#6b6b80;font-size:0.75rem;letter-spacing:3px;text-transform:uppercase;margin-bottom:8px;}
              .value{color:#43e97b;font-size:1.1rem;}
              .code{color:#f7b731;font-size:0.85rem;}
            </style>
            </head><body>
            <a href="post" class="back">← try again</a>
            <h1>POST Received</h1>
            """);

        out.println("<div class='box'><div class='label'>username</div><div class='value'>" + username + "</div></div>");
        out.println("<div class='box'><div class='label'>password</div><div class='value'>" + password + "</div></div>");
        out.println("<div class='box'><div class='label'>how it works</div><code class='code'>" +
            "request.setCharacterEncoding(\"UTF-8\"); // FIRST<br>" +
            "String username = request.getParameter(\"username\");<br>" +
            "String password = request.getParameter(\"password\");" +
            "</code></div>");
        out.println("</body></html>");
    }

}
