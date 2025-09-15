<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
    <style>
        /* Center everything and set background */
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #ffecb3, #ffe0b2);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        /* Card style for the form */
        .login-card {
            background-color: #ffffff;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 20px rgba(0,0,0,0.2);
            width: 350px;
            text-align: center;
        }

        h2 {
            color: #e65100;
            margin-bottom: 30px;
        }

        /* Inputs styling */
        input[type="email"], input[type="password"] {
            width: 90%;
            padding: 12px;
            margin: 12px 0;
            border-radius: 8px;
            border: 1px solid #ccc;
            box-sizing: border-box;
        }

        /* Submit button styling */
        input[type="submit"] {
            background-color: #e65100;
            color: #fff;
            border: none;
            padding: 12px 25px;
            border-radius: 8px;
            cursor: pointer;
            font-weight: bold;
            margin-top: 15px;
            width: 95%;
        }

        input[type="submit"]:hover {
            background-color: #bf360c;
        }

        /* Link styling */
        a {
            display: inline-block;
            margin-top: 20px;
            color: #e65100;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }

        /* Responsive adjustments */
        @media (max-width: 400px) {
            .login-card {
                width: 90%;
                padding: 20px;
            }

            input[type="email"], input[type="password"], input[type="submit"] {
                width: 100%;
            }
        }
    </style>
</head>
<body>
    <div class="login-card">
        <h2>User Login</h2>
        <form action="user/login" method="post">
            <input type="email" name="email" placeholder="Email" required /><br/>
            <input type="password" name="password" placeholder="Password" required /><br/>
            <input type="submit" value="Login"/>
        </form>
        <a href="index.jsp">Back to Home</a>
    </div>
</body>
</html>
