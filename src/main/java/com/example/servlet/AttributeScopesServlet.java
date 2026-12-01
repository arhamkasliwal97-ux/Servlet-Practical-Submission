package com.example.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/attributes")
public class AttributeScopesServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setAttribute("message", "Hello from request scope");
        req.getSession().setAttribute("user", "Asha");
        getServletContext().setAttribute("visitors", 100);
        resp.setContentType("text/html;charset=UTF-8");
        var out = resp.getWriter();
        out.println("<p>Request attribute: " + req.getAttribute("message") + "</p>");
        out.println("<p>Session attribute: " + req.getSession().getAttribute("user") + "</p>");
        out.println("<p>Application attribute: " + getServletContext().getAttribute("visitors") + "</p>");
    }
}
