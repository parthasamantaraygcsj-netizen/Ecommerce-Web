package com.ecommerce.controller;

import com.ecommerce.util.DBUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class CartServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        Integer userId = (Integer)session.getAttribute("user_id");
        if(userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        try(Connection conn = DBUtil.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM carts WHERE user_id="+userId);
            int cartId;
            if(rs.next()) {
                cartId = rs.getInt("id");
            } else {
                PreparedStatement ps = conn.prepareStatement("INSERT INTO carts(user_id) VALUES(?)", Statement.RETURN_GENERATED_KEYS);
                ps.setInt(1,userId);
                ps.executeUpdate();
                ResultSet keys = ps.getGeneratedKeys();
                keys.next();
                cartId = keys.getInt(1);
            }
            if(action.equals("add")) {
                int productId = Integer.parseInt(request.getParameter("product_id"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                PreparedStatement ps = conn.prepareStatement("INSERT INTO cart_items(cart_id,product_id,quantity) VALUES(?,?,?)");
                ps.setInt(1,cartId);
                ps.setInt(2,productId);
                ps.setInt(3,quantity);
                ps.executeUpdate();
            }
            response.sendRedirect("cart.jsp");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
