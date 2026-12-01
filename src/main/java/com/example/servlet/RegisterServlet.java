package com.example.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/register.html");
    }
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String city = req.getParameter("city");
        String[] skills = req.getParameterValues("skill");
        resp.setContentType("text/html;charset=UTF-8");
        var out = resp.getWriter();
        out.println("<h2>Registration Details</h2>");
        out.println("<p>Name: " + safe(name) + "</p>");
        out.println("<p>Gender: " + safe(gender) + "</p>");
        out.println("<p>City: " + safe(city) + "</p>");
        out.println("<p>Skills: " + (skills == null ? "none" : safe(String.join(", ", skills))) + "</p>");
    }
    private String safe(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")
                .replace("\"","&quot;").replace("'","&#x27;");
    }
}
