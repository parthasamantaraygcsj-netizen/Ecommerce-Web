package com.ecommerce.controller;

import com.ecommerce.util.DBUtil;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

public class UserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        if(action.equals("/register")) {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String phone = request.getParameter("phone");
            try(Connection conn = DBUtil.getConnection()) {
                PreparedStatement ps = conn.prepareStatement("INSERT INTO users(name,email,password_hash,phone) VALUES(?,?,?,?)");
                ps.setString(1,name);
                ps.setString(2,email);
                ps.setString(3,password);
                ps.setString(4,phone);
                ps.executeUpdate();
            } catch(Exception e) {
                e.printStackTrace();
            }
            response.sendRedirect("login.jsp");
        }
        else if(action.equals("/login")) {
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            try(Connection conn = DBUtil.getConnection()) {
                PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE email=? AND password_hash=?");
                ps.setString(1,email);
                ps.setString(2,password);
                ResultSet rs = ps.executeQuery();
                if(rs.next()) {
                    HttpSession session = request.getSession();
                    session.setAttribute("user_id",rs.getInt("id"));
                    session.setAttribute("user_name",rs.getString("name"));
                    response.sendRedirect("index.jsp");
                } else {
                    response.sendRedirect("login.jsp");
                }
            } catch(Exception e) {
                e.printStackTrace();
            }
        }
    }
}
