package com.ecommerce.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UserRegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form parameters
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        // Set content type
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html>");
        response.getWriter().println("<head>");
        response.getWriter().println("<title>Registration Success</title>");
        response.getWriter().println("<style>");
        response.getWriter().println("body {");
        response.getWriter().println("  font-family: Arial, sans-serif;");
        response.getWriter().println("  background: linear-gradient(135deg, #e0f7fa, #b2ebf2);");
        response.getWriter().println("  display: flex;");
        response.getWriter().println("  justify-content: center;");
        response.getWriter().println("  align-items: center;");
        response.getWriter().println("  height: 100vh;");
        response.getWriter().println("  margin: 0;");
        response.getWriter().println("}");
        response.getWriter().println(".card {");
        response.getWriter().println("  background-color: #ffffff;");
        response.getWriter().println("  padding: 40px;");
        response.getWriter().println("  border-radius: 15px;");
        response.getWriter().println("  box-shadow: 0 10px 20px rgba(0,0,0,0.2);");
        response.getWriter().println("  text-align: center;");
        response.getWriter().println("  width: 400px;");
        response.getWriter().println("}");
        response.getWriter().println("h2 { color: #00796b; margin-bottom: 20px; }");
        response.getWriter().println("p { color: #555; margin: 10px 0; }");
        response.getWriter().println("a { display: inline-block; margin-top: 20px; text-decoration: none; padding: 10px 20px; background-color: #00796b; color: #fff; border-radius: 8px; font-weight: bold; transition: background-color 0.3s; }");
        response.getWriter().println("a:hover { background-color: #004d40; }");
        response.getWriter().println("</style>");
        response.getWriter().println("</head>");
        response.getWriter().println("<body>");
        response.getWriter().println("<div class='card'>");
        response.getWriter().println("<h2>Registration Successful!</h2>");
        response.getWriter().println("<p><strong>Name:</strong> " + name + "</p>");
        response.getWriter().println("<p><strong>Email:</strong> " + email + "</p>");
        response.getWriter().println("<p><strong>Phone:</strong> " + phone + "</p>");
        response.getWriter().println("<a href='index.jsp'>Back to Home</a>");
        response.getWriter().println("</div>");
        response.getWriter().println("</body>");
        response.getWriter().println("</html>");
    }

    // Optional GET handler
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }
}
