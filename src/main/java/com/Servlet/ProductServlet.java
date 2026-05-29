package com.Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.model.Product;

// Đăng ký mapping nhận mọi request bắt đầu bằng /product/
@WebServlet(urlPatterns = {"/product/*"})
public class ProductServlet extends HttpServlet {
    
    // Sử dụng static ArrayList để giả lập dữ liệu tồn tại trong suốt vòng đời ứng dụng
    private static List<Product> listProducts = new ArrayList<>();

    @Override
    public void init() throws ServletException {
        // Khởi tạo sẵn một vài sản phẩm mẫu
        if(listProducts.isEmpty()) {
            listProducts.add(new Product(1, "Laptop Dell G15", 20000000.0));
            listProducts.add(new Product(2, "iPhone 15 Pro", 28000000.0));
            listProducts.add(new Product(3, "Bàn phím cơ AKKO", 1500000.0));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String pathInfo = request.getPathInfo(); // Lấy phần sau /product

        if (pathInfo == null || pathInfo.equals("/") || pathInfo.equals("/index")) {
            renderIndexHtml(request, response);
        } else if (pathInfo.equals("/create")) {
            renderCreateFormHtml(request, response);
        } else if (pathInfo.startsWith("/edit/")) {
            renderEditHtml(request, response, pathInfo);
        } else if (pathInfo.startsWith("/delete/")) {
            handleDeleteProduct(request, response, pathInfo);
        } else {
            response.getWriter().println("<h1>404 - Hành động không hợp lệ</h1>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.equals("/create")) {
            // Xử lý thêm sản phẩm mới vào list
            Integer id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            Double price = Double.parseDouble(request.getParameter("price"));
            
            listProducts.add(new Product(id, name, price));
            // Thêm xong, điều hướng về trang danh sách
            response.sendRedirect(request.getContextPath() + "/product/index");
        }
    }

    // 1. Hiển thị danh sách sản phẩm
    private void renderIndexHtml(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        out.println("<h2>Danh sách sản phẩm</h2>");
        out.println("<p><a href='" + request.getContextPath() + "/product/create'>[+] Thêm sản phẩm mới</a></p>");
        out.println("<table border='1' cellpadding='8' style='border-collapse:collapse; width:50%;'>");
        out.println("<tr><th>ID</th><th>Tên sản phẩm</th><th>Giá tiền</th><th>Hành động</th></tr>");
        
        for (Product p : listProducts) {
            out.println("<tr>");
            out.println("<td>" + p.getId() + "</td>");
            out.println("<td>" + p.getName() + "</td>");
            out.println("<td>" + String.format("%,.0f VNĐ", p.getPrice()) + "</td>");
            out.println("<td>");
            out.println("<a href='" + request.getContextPath() + "/product/edit/" + p.getId() + "'>Sửa</a> | ");
            out.println("<a href='" + request.getContextPath() + "/product/delete/" + p.getId() + "' onclick='return confirm(\"Chắc chắn xóa?\")'>Xóa</a>");
            out.println("</td>");
            out.println("</tr>");
        }
        out.println("</table>");
    }

    // 2. Hiển thị form tạo mới sản phẩm
    private void renderCreateFormHtml(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PrintWriter out = response.getWriter();
        out.println("<h2>Thêm sản phẩm mới</h2>");
        out.println("<form action='" + request.getContextPath() + "/product/create' method='POST'>");
        out.println("ID: <input type='number' name='id' required><br><br>");
        out.println("Tên: <input type='text' name='name' required><br><br>");
        out.println("Giá: <input type='number' name='price' required><br><br>");
        out.println("<button type='submit'>Lưu lại</button>");
        out.println("</form>");
        out.println("<br><a href='" + request.getContextPath() + "/product/index'>Quay lại danh sách</a>");
    }

    // 3. Lấy ID từ URL và hiển thị thông tin sản phẩm cần sửa
    private void renderEditHtml(HttpServletRequest request, HttpServletResponse response, String pathInfo) throws IOException {
        PrintWriter out = response.getWriter();
        // Giải thích cách parse path variable nằm ở mục bên dưới lý thuyết
        String[] parts = pathInfo.split("/");
        Integer id = Integer.parseInt(parts[2]); 
        
        Product productFound = null;
        for(Product p : listProducts) {
            if(p.getId().equals(id)) { productFound = p; break; }
        }

        if (productFound != null) {
            out.println("<h2>Thông tin chi tiết sản phẩm cần chỉnh sửa</h2>");
            out.println("<p><b>Mã sản phẩm:</b> " + productFound.getId() + "</p>");
            out.println("<p><b>Tên sản phẩm:</b> " + productFound.getName() + "</p>");
            out.println("<p><b>Giá hiện tại:</b> " + String.format("%,.0f VNĐ", productFound.getPrice()) + "</p>");
            out.println("<p style='color:blue;'><i>Lưu ý: Lab yêu cầu chỉ hiển thị thông tin sản phẩm dựa trên id lấy từ URL.</i></p>");
        } else {
            out.println("<h3>Không tìm thấy sản phẩm có ID: " + id + "</h3>");
        }
        out.println("<a href='" + request.getContextPath() + "/product/index'>Quay lại danh sách</a>");
    }

    // 4. Xóa sản phẩm khỏi list tĩnh
    private void handleDeleteProduct(HttpServletRequest request, HttpServletResponse response, String pathInfo) throws IOException {
        String[] parts = pathInfo.split("/");
        Integer id = Integer.parseInt(parts[2]);

        listProducts.removeIf(p -> p.getId().equals(id));
        // Xóa xong quay trở lại trang danh sách sản phẩm
        response.sendRedirect(request.getContextPath() + "/product/index");
    }
}