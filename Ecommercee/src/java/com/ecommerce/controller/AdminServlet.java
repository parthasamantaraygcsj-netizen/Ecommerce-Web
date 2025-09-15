package com.ecommerce.controller;

import com.ecommerce.util.DBUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try(Connection conn = DBUtil.getConnection()) {
            Statement stmt = conn.createStatement();
            if(action.equals("/dashboard")) {
                ResultSet users = stmt.executeQuery("SELECT COUNT(*) FROM users");
                users.next();
                request.setAttribute("userCount", users.getInt(1));
                ResultSet products = stmt.executeQuery("SELECT COUNT(*) FROM products");
                products.next();
                request.setAttribute("productCount", products.getInt(1));
                RequestDispatcher rd = request.getRequestDispatcher("admin/dashboard.jsp");
                rd.forward(request, response);
            }
            if(action.equals("/manage-products")) {
                ResultSet products = stmt.executeQuery("SELECT * FROM products");
                request.setAttribute("products", products);
                RequestDispatcher rd = request.getRequestDispatcher("admin/manage-products.jsp");
                rd.forward(request, response);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
