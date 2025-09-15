<%@ page import="java.util.*, com.ecommerce.model.Product" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Products</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #c8e6c9, #a5d6a7);
            margin: 0;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #2e7d32;
            margin-bottom: 40px;
        }

        /* Container for all products */
        .products-container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 20px;
        }

        /* Individual product card */
        .product-card {
            background-color: #ffffff;
            border-radius: 15px;
            box-shadow: 0 6px 15px rgba(0,0,0,0.2);
            padding: 20px;
            width: 250px;
            text-align: center;
            transition: transform 0.2s;
        }

        .product-card:hover {
            transform: scale(1.05);
        }

        .product-card h3 {
            color: #2e7d32;
            margin-bottom: 15px;
        }

        .product-card p {
            color: #555;
            margin: 8px 0;
        }

        .product-card input[type="number"] {
            width: 60px;
            padding: 5px;
            border-radius: 5px;
            border: 1px solid #ccc;
            margin-right: 10px;
        }

        .product-card input[type="submit"] {
            background-color: #2e7d32;
            color: #fff;
            border: none;
            padding: 8px 15px;
            border-radius: 8px;
            cursor: pointer;
            font-weight: bold;
            transition: background-color 0.3s;
        }

        .product-card input[type="submit"]:hover {
            background-color: #1b5e20;
        }

        /* Back to home link */
        .back-link {
            display: block;
            text-align: center;
            margin-top: 40px;
            color: #2e7d32;
            text-decoration: none;
            font-weight: bold;
        }

        .back-link:hover {
            text-decoration: underline;
        }

        /* Responsive adjustments */
        @media (max-width: 600px) {
            .products-container {
                flex-direction: column;
                align-items: center;
            }
        }
    </style>
</head>
<body>
    <h2>Product Catalog</h2>
    <div class="products-container">
    <%
        List<Product> products = (List<Product>) request.getAttribute("products");
        if (products != null && !products.isEmpty()) {
            for (Product product : products) {
    %>
        <div class="product-card">
            <h3><%= product.getName() %></h3>
            <p><strong>Description:</strong> <%= product.getDescription() %></p>
            <p><strong>Price:</strong> $<%= product.getPrice() %></p>
            <form action="cart" method="post">
                <input type="hidden" name="productId" value="<%= product.getId() %>" />
                Quantity: <input type="number" name="quantity" value="1" min="1" required />
                <input type="submit" value="Add to Cart"/>
            </form>
        </div>
    <%
            }
        } else {
    %>
        <p style="text-align:center; color:#555;">No products available.</p>
    <%
        }
    %>
    </div>
    <a class="back-link" href="index.jsp">Back to Home</a>
</body>
</html>
