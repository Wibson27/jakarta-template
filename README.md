# Jakarta EE 10 Template — Tomcat 10.1

A working reference template for Java Web development with live servlet demos.

## Stack
- Jakarta EE 10 (Servlet 6.0)
- Tomcat 10.1.x
- Maven
- Java 21

## Project Structure
```
src/
├── main/
│   ├── java/com/rifqi/demo/
│   │   ├── servlet/
│   │   │   ├── GetDemoServlet.java       → GET params demo
│   │   │   ├── PostDemoServlet.java      → POST form demo
│   │   │   ├── ParamsDemoServlet.java    → getParameterMap demo
│   │   │   ├── ForwardDemoServlet.java   → request forward
│   │   │   ├── ForwardResultServlet.java → forward target
│   │   │   ├── RedirectDemoServlet.java  → sendRedirect
│   │   │   ├── RedirectResultServlet.java→ redirect target
│   │   │   ├── CookieSetServlet.java     → set cookies
│   │   │   ├── CookieReadServlet.java    → read cookies
│   │   │   └── SessionDemoServlet.java   → HttpSession demo
│   │   └── filter/
│   │       ├── EncodingFilter.java       → UTF-8 encoding (runs first)
│   │       └── LoginFilter.java          → login interception (activate when needed)
│   ├── resources/
│   └── webapp/
│       ├── css/style.css
│       ├── images/
│       ├── js/
│       ├── WEB-INF/web.xml
│       └── index.jsp                     → demo homepage with links
└── test/
    ├── java/
    └── resources/
```

## How to Use for a New Project

1. Clone:
```bash
git clone https://github.com/YOUR_USERNAME/jakarta-template.git my-project
cd my-project
```

2. In `pom.xml` change `<artifactId>demo</artifactId>` to your project name

3. In `web.xml` change `com.rifqi.demo` to `com.rifqi.yourprojectname` in filter class names

4. Rename folder `src/main/java/com/rifqi/demo` to `com/rifqi/yourprojectname`
   - VSCode will prompt to update package declarations — click OK

5. Build:
```bash
mvn clean package
```

6. Deploy:
```bash
cp target/demo.war "D:/tomcat/apache-tomcat-10.1.52/webapps/"
```

7. Open: `http://localhost:9090/demo/`

## IMPORTANT — server.xml
Add `URIEncoding="UTF-8"` to Tomcat Connector for GET Chinese character support:
```xml
<Connector port="9090" protocol="HTTP/1.1"
           connectionTimeout="20000"
           redirectPort="8443"
           URIEncoding="UTF-8" />
```
