<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <style>
        /* Center everything and set background */
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #e0f7fa, #b2ebf2);
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        /* Card style for the form */
        .register-card {
            background-color: #ffffff;
            padding: 40px;
            border-radius: 15px;
            box-shadow: 0 10px 20px rgba(0,0,0,0.2);
            width: 400px;
            text-align: center;
        }

        h2 {
            color: #00796b;
            margin-bottom: 30px;
        }

        /* Inputs styling */
        input[type="text"], input[type="email"], input[type="password"] {
            width: 90%;
            padding: 12px;
            margin: 12px 0;
            border-radius: 8px;
            border: 1px solid #ccc;
            box-sizing: border-box;
        }

        /* Submit button styling */
        input[type="submit"] {
            background-color: #00796b;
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
            background-color: #004d40;
        }

        /* Link styling */
        a {
            display: inline-block;
            margin-top: 20px;
            color: #00796b;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }

        /* Responsive adjustments */
        @media (max-width: 450px) {
            .register-card {
                width: 90%;
                padding: 20px;
            }

            input[type="text"], input[type="email"], input[type="password"], input[type="submit"] {
                width: 100%;
            }
        }
    </style>
</head>
<body>
    <div class="register-card">
        <h2>User Registration</h2>
        <form action="user/register" method="post">
            <input type="text" name="name" placeholder="Name" required /><br/>
            <input type="email" name="email" placeholder="Email" required /><br/>
            <input type="password" name="password" placeholder="Password" required /><br/>
            <input type="text" name="phone" placeholder="Phone" /><br/>
            <input type="submit" value="Register"/>
        </form>
        <a href="index.jsp">Back to Home</a>
    </div>
</body>
</html>
