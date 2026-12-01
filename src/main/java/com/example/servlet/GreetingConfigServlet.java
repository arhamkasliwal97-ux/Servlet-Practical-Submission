package com.example.servlet;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns="/greet",
    initParams=@WebInitParam(name="greeting", value="Welcome"))
public class GreetingConfigServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        String greeting = getServletConfig().getInitParameter("greeting");
        resp.getWriter().println(greeting + "!");
    }
}
