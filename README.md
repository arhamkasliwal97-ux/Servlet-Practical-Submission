# Servlet Practical Submission

Maven web application arranged in a clean package structure, following the project-layout style in the supplied notes.

## Folder structure

```text
Servlet_Practical_Submission/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/example/
        │       ├── model/       (reserved for model classes)
        │       ├── listener/    AppListener.java
        │       ├── filter/      AuthFilter.java, LogFilter.java
        │       └── servlet/     individual servlet examples
        └── webapp/
            ├── index.html
            ├── login.html
            ├── register.html
            ├── notfound.html
            └── WEB-INF/
                └── web.xml
```

## Included 15 core examples
1. HelloServlet
2. LifeCycleServlet
3. InfoServlet
4. GreetingConfigServlet
5. ContextServlet
6. AttributeScopesServlet
7. ForwardServlet
8. IncludeServlet
9. RegisterServlet (GET/POST)
10. VisitServlet (session counter)
11. CookieServlet
12. SessionServlet
13. UrlRewriteServlet
14. AuthFilter
15. LogFilter

Supporting classes: AppListener, TargetServlet, HeaderServlet, LogoutServlet, DeleteCookieServlet.

## Run
Requirements: JDK 17+, Maven, and Apache Tomcat 10.1+.

From this folder run:

```bash
mvn clean package
```

Deploy `target/ServletPractice.war` to Tomcat's `webapps` folder, start Tomcat, then open:

`http://localhost:8080/ServletPractice/`

The examples use `jakarta.servlet.*` and therefore require Tomcat 10.1+.
