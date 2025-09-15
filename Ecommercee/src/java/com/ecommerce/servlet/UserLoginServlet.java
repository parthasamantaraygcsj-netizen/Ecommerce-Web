package com.ecommerce.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class UserLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form parameters
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // For now: hardcoded login validation (replace with DB later)
        if("test@example.com".equals(email) && "1234".equals(password)) {

            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("userEmail", email);

            // Styled login success page
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<!DOCTYPE html>");
            response.getWriter().println("<html>");
            response.getWriter().println("<head>");
            response.getWriter().println("<title>Login Success</title>");
            response.getWriter().println("<style>");
            response.getWriter().println("body {");
            response.getWriter().println("  font-family: Arial, sans-serif;");
            response.getWriter().println("  background: linear-gradient(135deg, #ffecb3, #ffe082);");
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
            response.getWriter().println("h2 { color: #f57f17; margin-bottom: 20px; }");
            response.getWriter().println("p { color: #555; margin: 10px 0; }");
            response.getWriter().println("a { display: inline-block; margin-top: 20px; text-decoration: none; padding: 10px 20px; background-color: #f57f17; color: #fff; border-radius: 8px; font-weight: bold; transition: background-color 0.3s; }");
            response.getWriter().println("a:hover { background-color: #e65100; }");
            response.getWriter().println("</style>");
            response.getWriter().println("</head>");
            response.getWriter().println("<body>");
            response.getWriter().println("<div class='card'>");
            response.getWriter().println("<h2>Login Successful!</h2>");
            response.getWriter().println("<p>Welcome, " + email + "</p>");
            response.getWriter().println("<a href='products'>View Products</a>");
            response.getWriter().println("</div>");
            response.getWriter().println("</body>");
            response.getWriter().println("</html>");

        } else {
            // Login failed
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<html><body>");
            response.getWriter().println("<h2>Login Failed!</h2>");
            response.getWriter().println("<a href='login.jsp'>Try Again</a>");
            response.getWriter().println("</body></html>");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}
