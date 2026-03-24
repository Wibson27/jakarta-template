# Jakarta EE 10 Template — Tomcat 10.1

Template project for Java Web development with Tomcat 10.1.

## Stack
- Jakarta EE 10 (Servlet 6.0)
- Tomcat 10.1.x
- Maven
- Java 21

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   └── com/example/demo/
│   │       ├── servlet/
│   │       │   └── HelloServlet.java
│   │       └── filter/
│   │           ├── EncodingFilter.java   ← always runs first
│   │           └── LoginFilter.java      ← activate when needed
│   ├── resources/
│   └── webapp/
│       ├── css/style.css
│       ├── images/
│       ├── js/
│       ├── WEB-INF/web.xml
│       └── index.jsp
└── test/
    ├── java/
    └── resources/
```

## How to Use for a New Project

1. Clone this repo:
```bash
git clone https://github.com/YOUR_USERNAME/jakarta-template.git my-new-project
cd my-new-project
```

2. Open `pom.xml` and change:
   - `<groupId>` → e.g. `com.rifqi`
   - `<artifactId>` → your project name e.g. `web03`

3. Rename the java package folder from `com/example/demo` to match your groupId

4. Build:
```bash
mvn clean package
```

5. Deploy to Tomcat:
```bash
copy target\demo-1.0-SNAPSHOT.war "D:\tomcat\apache-tomcat-10.1.52\webapps\"
```

## IMPORTANT — Add URIEncoding to Tomcat server.xml
For Chinese characters in GET requests to work correctly,
open Tomcat's `conf/server.xml` and add `URIEncoding="UTF-8"` to the Connector:

```xml
<Connector port="9090" protocol="HTTP/1.1"
           connectionTimeout="20000"
           redirectPort="8443"
           URIEncoding="UTF-8" />
```

## Filter Order
EncodingFilter is declared before LoginFilter in web.xml on purpose.
Encoding must be set before any login checks read request parameters.
