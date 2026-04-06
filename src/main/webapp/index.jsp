<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Jakarta EE Demo</title>
    <link href="https://fonts.googleapis.com/css2?family=JetBrains+Mono:wght@400;700&family=Syne:wght@400;700;800&display=swap" rel="stylesheet">
    <style>
        :root {
            --bg: #0a0a0f;
            --surface: #13131a;
            --border: #2a2a3a;
            --accent: #6c63ff;
            --accent2: #ff6b6b;
            --accent3: #43e97b;
            --accent4: #f7b731;
            --accent5: #00d2ff;
            --text: #e8e8f0;
            --muted: #6b6b80;
            --mono: 'JetBrains Mono', monospace;
            --sans: 'Syne', sans-serif;
        }

        * { margin: 0; padding: 0; box-sizing: border-box; }

        body {
            background: var(--bg);
            color: var(--text);
            font-family: var(--sans);
            min-height: 100vh;
            padding: 60px 40px;
        }

        body::before {
            content: '';
            position: fixed;
            top: -50%;
            left: -50%;
            width: 200%;
            height: 200%;
            background: radial-gradient(ellipse at 20% 20%, #6c63ff11 0%, transparent 50%),
                        radial-gradient(ellipse at 80% 80%, #ff6b6b0a 0%, transparent 50%);
            pointer-events: none;
            z-index: 0;
        }

        .container {
            max-width: 900px;
            margin: 0 auto;
            position: relative;
            z-index: 1;
        }

        .header {
            margin-bottom: 60px;
        }

        .badge {
            display: inline-block;
            font-family: var(--mono);
            font-size: 0.7rem;
            color: var(--accent);
            border: 1px solid var(--accent);
            padding: 4px 12px;
            border-radius: 20px;
            margin-bottom: 20px;
            letter-spacing: 2px;
        }

        h1 {
            font-size: clamp(2rem, 5vw, 3.5rem);
            font-weight: 800;
            line-height: 1.1;
            margin-bottom: 16px;
        }

        h1 span {
            color: var(--accent);
        }

        .subtitle {
            color: var(--muted);
            font-family: var(--mono);
            font-size: 0.85rem;
            line-height: 1.6;
        }

        .section-title {
            font-family: var(--mono);
            font-size: 0.7rem;
            color: var(--muted);
            letter-spacing: 4px;
            text-transform: uppercase;
            margin-bottom: 20px;
            padding-bottom: 10px;
            border-bottom: 1px solid var(--border);
        }

        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
            gap: 16px;
            margin-bottom: 50px;
        }

        .card {
            background: var(--surface);
            border: 1px solid var(--border);
            border-radius: 12px;
            padding: 24px;
            text-decoration: none;
            color: var(--text);
            transition: all 0.2s ease;
            display: block;
            position: relative;
            overflow: hidden;
        }

        .card::before {
            content: '';
            position: absolute;
            top: 0; left: 0; right: 0;
            height: 2px;
            background: var(--card-color, var(--accent));
            transform: scaleX(0);
            transition: transform 0.2s ease;
        }

        .card:hover {
            border-color: var(--card-color, var(--accent));
            transform: translateY(-3px);
            box-shadow: 0 8px 30px rgba(0,0,0,0.4);
        }

        .card:hover::before { transform: scaleX(1); }

        .card-icon {
            font-size: 1.8rem;
            margin-bottom: 14px;
            display: block;
        }

        .card-title {
            font-weight: 700;
            font-size: 1rem;
            margin-bottom: 8px;
        }

        .card-desc {
            color: var(--muted);
            font-family: var(--mono);
            font-size: 0.75rem;
            line-height: 1.6;
        }

        .card-tag {
            display: inline-block;
            font-family: var(--mono);
            font-size: 0.65rem;
            padding: 3px 8px;
            border-radius: 4px;
            margin-top: 12px;
            background: #ffffff0a;
            color: var(--card-color, var(--accent));
            border: 1px solid var(--card-color, var(--accent));
            opacity: 0.8;
        }

        .footer-note {
            font-family: var(--mono);
            font-size: 0.75rem;
            color: var(--muted);
            text-align: center;
            padding-top: 30px;
            border-top: 1px solid var(--border);
        }

        .footer-note span { color: var(--accent); }
    </style>
</head>
<body>
<div class="container">

    <div class="header">
        <div class="badge">JAKARTA EE 10 · TOMCAT 10.1 · SERVLET 6.0</div>
        <h1>Servlet <span>Demo</span><br>Reference</h1>
        <p class="subtitle">A working reference template for Java Web development.<br>
        Click any card to see a live example with annotated source code.</p>
    </div>

    <p class="section-title">Paths</p>
    <div class="grid">
        <a href="demo/path" class="card" style="--card-color: #f7b731;">
            <span class="card-icon">🗺️</span>
            <div class="card-title">Path Demo</div>
            <div class="card-desc">"/" means different things for server vs browser. The #1 cause of 404s. Live image + redirect tests.</div>
            <span class="card-tag">getContextPath() · relative vs absolute</span>
        </a>
    </div>

    <p class="section-title">Request Handling</p>
    <div class="grid">
        <a href="demo/get" class="card" style="--card-color: #6c63ff;">
            <span class="card-icon">📥</span>
            <div class="card-title">GET Request</div>
            <div class="card-desc">Read URL parameters with getParameter(). Handles single and multiple values.</div>
            <span class="card-tag">@WebServlet("/demo/get")</span>
        </a>
        <a href="demo/post" class="card" style="--card-color: #ff6b6b;">
            <span class="card-icon">📤</span>
            <div class="card-title">POST Request</div>
            <div class="card-desc">Handle form submissions. Includes setCharacterEncoding for Chinese text safety.</div>
            <span class="card-tag">@WebServlet("/demo/post")</span>
        </a>
        <a href="demo/params" class="card" style="--card-color: #f7b731;">
            <span class="card-icon">📋</span>
            <div class="card-title">All Parameters</div>
            <div class="card-desc">getParameterMap() to read all params at once. Useful for debugging.</div>
            <span class="card-tag">@WebServlet("/demo/params")</span>
        </a>
    </div>

    <p class="section-title">Navigation</p>
    <div class="grid">
        <a href="demo/forward" class="card" style="--card-color: #43e97b;">
            <span class="card-icon">➡️</span>
            <div class="card-title">Request Forward</div>
            <div class="card-desc">Server-side jump. URL stays the same, request scope is shared with target.</div>
            <span class="card-tag">getRequestDispatcher().forward()</span>
        </a>
        <a href="demo/redirect" class="card" style="--card-color: #00d2ff;">
            <span class="card-icon">↩️</span>
            <div class="card-title">Redirect</div>
            <div class="card-desc">Tells browser to go to a new URL. Address bar changes. Two separate requests.</div>
            <span class="card-tag">response.sendRedirect()</span>
        </a>
    </div>

    <p class="section-title">State Management</p>
    <div class="grid">
        <a href="demo/cookie/set" class="card" style="--card-color: #fd79a8;">
            <span class="card-icon">🍪</span>
            <div class="card-title">Cookie — Set</div>
            <div class="card-desc">Create a cookie and send it to the browser. Stored client-side.</div>
            <span class="card-tag">new Cookie() + response.addCookie()</span>
        </a>
        <a href="demo/cookie/read" class="card" style="--card-color: #fd79a8;">
            <span class="card-icon">🔍</span>
            <div class="card-title">Cookie — Read</div>
            <div class="card-desc">Read cookies sent back by the browser on subsequent requests.</div>
            <span class="card-tag">request.getCookies()</span>
        </a>
        <a href="demo/session" class="card" style="--card-color: #a29bfe;">
            <span class="card-icon">🗄️</span>
            <div class="card-title">Session</div>
            <div class="card-desc">Store data server-side across multiple requests. Tracked via JSESSIONID cookie.</div>
            <span class="card-tag">request.getSession()</span>
        </a>
    </div>

    <div class="footer-note">
        Jakarta EE 10 · Tomcat 10.1 · Java 21 · Maven ·
        <span>com.rifqi.demo</span>
    </div>

</div>
</body>
</html>
