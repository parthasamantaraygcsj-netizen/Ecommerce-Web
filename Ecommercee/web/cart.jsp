<%@ page import="java.util.*, com.ecommerce.model.CartItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Your Cart</title>
</head>
<body>
    <h2>Your Shopping Cart</h2>
    <%
        List<CartItem> cartItems = (List<CartItem>) session.getAttribute("cartItems");
        if (cartItems != null && !cartItems.isEmpty()) {
    %>
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>Product</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Total</th>
        </tr>
        <%
            double grandTotal = 0.0;
            for (CartItem item : cartItems) {
                double total = item.getProduct().getPrice() * item.getQuantity();
                grandTotal += total;
        %>
        <tr>
            <td><%= item.getProduct().getName() %></td>
            <td>$<%= item.getProduct().getPrice() %></td>
            <td><%= item.getQuantity() %></td>
            <td>$<%= total %></td>
        </tr>
        <%
            }
        %>
        <tr>
            <td colspan="3" align="right"><b>Grand Total:</b></td>
            <td>$<%= grandTotal %></td>
        </tr>
    </table>
    <br/>
    <form action="checkout.jsp" method="get">
        <input type="submit" value="Proceed to Checkout"/>
    </form>
    <%
        } else {
    %>
    <p>Your cart is empty.</p>
    <%
        }
    %>
    <br/>
    <a href="product.jsp">Continue Shopping</a>
</body>
</html>
