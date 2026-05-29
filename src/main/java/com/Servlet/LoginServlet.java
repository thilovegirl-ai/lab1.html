package com.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = {"/login/form", "/login/check"})
public class LoginServlet extends HttpServlet {

    // 1. GET: Hiển thị form HTML khi truy cập /login/form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Login Form</title></head>");
        out.println("<body>");
        out.println("<h2>Login Form</h2>");
        // Form này sẽ submit bằng phương thức POST tới địa chỉ /login/check
        out.println("<form action='" + request.getContextPath() + "/login/check' method='POST'>");
        
        out.println("<p>Username: <input type='text' name='username'></p>");
        out.println("<p>Password: <input type='password' name='password'></p>");
        
        out.println("<p>Gender: ");
        out.println("<input type='radio' name='gender' value='Male' checked> Male ");
        out.println("<input type='radio' name='gender' value='Female'> Female");
        out.println("</p>");
        
        out.println("<p>Hobbies:<br>");
        out.println("<input type='checkbox' name='hobbies' value='Reading'> Reading<br>");
        out.println("<input type='checkbox' name='hobbies' value='Coding'> Coding<br>");
        out.println("<input type='checkbox' name='hobbies' value='Music'> Music");
        out.println("</p>");
        
        out.println("<p>City: ");
        out.println("<select name='city'>");
        out.println("<option value='Da Nang'>Đà Nẵng</option>");
        out.println("<option value='Ha Noi'>Hà Nội</option>");
        out.println("<option value='Ho Chi Minh'>Hồ Chí Minh</option>");
        out.println("</select>");
        out.println("</p>");
        
        out.println("<button type='submit'>Submit</button>");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }

    // 2. POST: Đọc dữ liệu và kiểm tra logic khi submit tới /login/check
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Đọc dữ liệu từ Form
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");
        String city = request.getParameter("city");
        
        // Đọc nhiều checkbox sử dụng getParameterValues()
        String[] hobbies = request.getParameterValues("hobbies");

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Result</title></head>");
        out.println("<body>");

        // Logic kiểm tra password
        if (password == null || !password.equals("123")) {
            out.println("<h2 style='color:red;'>Báo lỗi: Mật khẩu không chính xác! (Phải là 123)</h2>");
            out.println("<a href='" + request.getContextPath() + "/login/form'>Quay lại Form</a>");
        } else {
            out.println("<h2 style='color:green;'>Đăng nhập thành công! Dữ liệu đã nhận:</h2>");
            // In ra dữ liệu dạng bảng HTML
            out.println("<table border='1' cellpadding='8' style='border-collapse: collapse;'>");
            out.println("<tr><th>Trường (Field)</th><th>Giá trị (Value)</th></tr>");
            out.println("<tr><td>Username</td><td>" + username + "</td></tr>");
            out.println("<tr><td>Password</td><td>" + password + "</td></tr>");
            out.println("<tr><td>Gender</td><td>" + gender + "</td></tr>");
            
            // Kiểm tra null khi checkbox không được chọn
            out.println("<tr><td>Hobbies</td><td>");
            if (hobbies != null && hobbies.length > 0) {
                out.println(String.join(", ", hobbies));
            } else {
                out.println("<span style='color:gray;'>Không chọn sở thích nào</span>");
            }
            out.println("</td></tr>");
            
            out.println("<tr><td>City</td><td>" + city + "</td></tr>");
            out.println("</table>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}