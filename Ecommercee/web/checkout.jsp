<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout</title>
</head>
<body>
    <h2>Checkout</h2>
    <form action="order" method="post">
        Address: <input type="text" name="address" required /><br/>
        Payment Method: <input type="text" name="paymentMethod" required /><br/>
        <input type="submit" value="Place Order"/>
    </form>
    <br/>
    <a href="cart.jsp">Back to Cart</a>
</body>
</html>
