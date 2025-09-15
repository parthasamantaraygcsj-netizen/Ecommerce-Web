<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Home - E-Commerce</title>
    <style>
        /* Same styling as before */
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #ffe0b2, #ffcc80);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .home-card {
            background-color: #ffffff;
            padding: 50px;
            border-radius: 15px;
            box-shadow: 0 10px 20px rgba(0,0,0,0.2);
            text-align: center;
            width: 400px;
        }
        h1 { color: #e65100; margin-bottom: 40px; }
        .home-card a {
            display: inline-block;
            margin: 10px 15px;
            padding: 12px 25px;
            text-decoration: none;
            color: #ffffff;
            background-color: #e65100;
            border-radius: 8px;
            font-weight: bold;
            transition: background-color 0.3s;
        }
        .home-card a:hover { background-color: #bf360c; }
        @media (max-width: 450px) {
            .home-card { width: 90%; padding: 30px; }
            .home-card a { display: block; margin: 10px auto; width: 80%; }
        }
    </style>
</head>
<body>
    <div class="home-card">
        <h1>Welcome to E-Commerce</h1>
        <a href="login.jsp">Login</a>
        <a href="register.jsp">Register</a>
        <a href="products">View Products</a> <!-- Updated to servlet URL -->
    </div>
</body>
</html>
