package com.example.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Cookie cookie = new Cookie("username", "asha");
        cookie.setMaxAge(7 * 24 * 60 * 60);
        cookie.setPath(req.getContextPath().isEmpty() ? "/" : req.getContextPath());
        cookie.setHttpOnly(true);
        resp.addCookie(cookie);
        resp.setContentType("text/html;charset=UTF-8");
        var out = resp.getWriter();
        out.println("<p>Cookie created. Refresh to read it:</p>");
        Cookie[] cookies = req.getCookies();
        if (cookies != null) for (Cookie c : cookies)
            if ("username".equals(c.getName())) out.println("<p>Welcome back " + c.getValue() + "</p>");
        out.println("<p><a href='delete-cookie'>Delete cookie</a></p>");
    }
}
