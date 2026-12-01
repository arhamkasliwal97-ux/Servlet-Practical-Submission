package com.example.servlet;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/context")
public class ContextServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ServletContext ctx = getServletContext();
        resp.setContentType("text/html;charset=UTF-8");
        String app = ctx.getInitParameter("appName");
        var out = resp.getWriter();
        out.println("<p>Application: " + app + "</p>");
        out.println("<p>Server: " + ctx.getServerInfo() + "</p>");
        out.println("<p>Context path: " + ctx.getContextPath() + "</p>");
        ctx.log("ContextServlet was called");
    }
}
