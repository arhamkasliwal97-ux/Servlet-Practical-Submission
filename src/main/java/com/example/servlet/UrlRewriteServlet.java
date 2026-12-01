package com.example.servlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/rewrite")
public class UrlRewriteServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        String url = resp.encodeURL(req.getContextPath() + "/visit");
        resp.getWriter().println("<p>Encoded session-aware link: <a href='" + url + "'>Visit counter</a></p>");
    }
}
