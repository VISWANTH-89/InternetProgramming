<%-- 
    Document   : ex8
    Created on : Aug 31, 2026, 2:08:09 PM
    Author     : 24ucs089
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Registration Details</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #ffffff;
            margin: 40px;
        }
        .container {
            width: 450px;
            background: #ffffff;
            padding: 20px;
            border: 1px solid #cccccc;
            margin: auto;
        }
        h2 {
            text-align: center;
            color: #333333;
        }
        table {
            width: 100%;
            margin-top: 15px;
            border-collapse: collapse;
        }
        th, td {
            padding: 10px;
            border: 1px solid #dddddd;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
        .invalid {
            color: red;
            font-weight: bold;
            font-size: 12px;
        }
        .btn {
            display: block;
            width: 100%;
            padding: 10px;
            background-color: #6c757d;
            color: white;
            text-align: center;
            text-decoration: none;
            margin-top: 20px;
            box-sizing: border-box;
        }
        .btn:hover {
            background-color: #5a6268;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Submitted Registration Details</h2>
    
    <%
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String creditCard = request.getParameter("creditCard");
        String city = request.getParameter("city");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        boolean isUsernameValid = (username != null && username.matches("^[a-zA-Z0-9_]{5,15}$"));
        boolean isCityValid = (city != null && city.matches("^[a-zA-Z0-9_]{5,15}$"));
    %>

    <table>
        <tr>
            <th>Field</th>
            <th>Value</th>
        </tr>
        <tr>
            <td><strong>Username</strong></td>
            <td>
                <%= username %>
                <% if (!isUsernameValid) { %>
                    <br><span class="invalid">Invalid: must be 5-15 chars, letters, numbers, underscores</span>
                <% } %>
            </td>
        </tr>
        <tr>
            <td><strong>Password</strong></td>
            <td><%= password %></td>
        </tr>
        <tr>
            <td><strong>Full Name</strong></td>
            <td><%= fullName %></td>
        </tr>
        <tr>
            <td><strong>Credit Card Number</strong></td>
            <td><%= creditCard %></td>
        </tr>
        <tr>
            <td><strong>City</strong></td>
            <td>
                <%= city %>
                <% if (!isCityValid) { %>
                    <br><span class="invalid">Invalid: must be 5-15 chars, letters, numbers, underscores</span>
                <% } %>
            </td>
        </tr>
        <tr>
            <td><strong>Email</strong></td>
            <td><%= email %></td>
        </tr>
        <tr>
            <td><strong>Phone Number</strong></td>
            <td><%= phone %></td>
        </tr>
    </table>

    <a href="index.html" class="btn">Back to Form</a>
</div>

</body>
</html>