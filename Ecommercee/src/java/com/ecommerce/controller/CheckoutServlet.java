package com.ecommerce.controller;

import com.ecommerce.util.DBUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class CheckoutServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer)session.getAttribute("user_id");
        if(userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        try(Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id FROM carts WHERE user_id="+userId);
            if(rs.next()) {
                int cartId = rs.getInt("id");
                ResultSet items = stmt.executeQuery("SELECT product_id, quantity FROM cart_items WHERE cart_id="+cartId);
                double total = 0;
                while(items.next()) {
                    int productId = items.getInt("product_id");
                    int quantity = items.getInt("quantity");
                    ResultSet p = stmt.executeQuery("SELECT price FROM products WHERE id="+productId);
                    p.next();
                    total += p.getDouble("price") * quantity;
                }
                PreparedStatement orderPs = conn.prepareStatement("INSERT INTO orders(user_id,total,status) VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS);
                orderPs.setInt(1,userId);
                orderPs.setDouble(2,total);
                orderPs.setString(3,"PLACED");
                orderPs.executeUpdate();
                ResultSet orderKeys = orderPs.getGeneratedKeys();
                orderKeys.next();
                int orderId = orderKeys.getInt(1);
                ResultSet items2 = stmt.executeQuery("SELECT product_id, quantity FROM cart_items WHERE cart_id="+cartId);
                while(items2.next()) {
                    int productId = items2.getInt("product_id");
                    int quantity = items2.getInt("quantity");
                    ResultSet p = stmt.executeQuery("SELECT price FROM products WHERE id="+productId);
                    p.next();
                    double price = p.getDouble("price");
                    PreparedStatement itemPs = conn.prepareStatement("INSERT INTO order_items(order_id,product_id,quantity,price) VALUES(?,?,?,?)");
                    itemPs.setInt(1,orderId);
                    itemPs.setInt(2,productId);
                    itemPs.setInt(3,quantity);
                    itemPs.setDouble(4,price);
                    itemPs.executeUpdate();
                }
                stmt.executeUpdate("DELETE FROM cart_items WHERE cart_id="+cartId);
                conn.commit();
            }
            response.sendRedirect("order-success.jsp");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
