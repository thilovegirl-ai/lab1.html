package com.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = {"/home/index", "/home/about", "/home/contact"})
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String servletPath = request.getServletPath();
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Home Servlet</title></head>");
        out.println("<body>");

        // Kiểm tra đường dẫn URL bằng switch-case
        switch (servletPath) {
            case "/home/index":
                out.println("<h1>Welcome to Home Page</h1>");
                break;
            case "/home/about":
                out.println("<h1>About Us Page</h1>");
                break;
            case "/home/contact":
                out.println("<h1>Contact Page</h1>");
                break;
            default:
                out.println("<h1>404 - Page Not Found</h1>");
                break;
        }

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/plain;charset=UTF-8");
        // Trả về chuỗi thuần túy theo yêu cầu khi gọi bằng POST
        response.getWriter().write("POST method is called");
    }
}