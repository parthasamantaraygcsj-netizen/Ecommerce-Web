package com.ecommerce.servlet;

import com.ecommerce.model.Product;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProductServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Example: Hardcoded product list (replace with DB later)
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", "High-performance laptop", 1200.00));
        products.add(new Product(2, "Smartphone", "Latest Android smartphone", 700.00));
        products.add(new Product(3, "Headphones", "Noise-cancelling headphones", 150.00));

        // Set products as request attribute
        request.setAttribute("products", products);

        // Forward to product.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("product.jsp");
        dispatcher.forward(request, response);
    }
}
