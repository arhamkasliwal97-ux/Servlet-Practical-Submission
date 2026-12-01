package com.example.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/session")
public class SessionServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        session.setAttribute("user", "Asha");
        session.setMaxInactiveInterval(15 * 60);
        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().println("<p>Session user: " + session.getAttribute("user") + "</p>"
            + "<p>Session ID: " + session.getId() + "</p>"
            + "<p><a href='" + resp.encodeURL(req.getContextPath() + "/logout") + "'>Logout</a></p>");
    }
}
