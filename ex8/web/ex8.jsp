<%--  
    Document    : ex8 
    Created on  : 2 Sep, 2026, 10:23:06 AM 
    Author      : Viswanth T 
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Registration Details</title>
</head>
<body>

<h2>User Registration Details</h2>

<% 
    String username = request.getParameter("username"); 
    String password = request.getParameter("password"); 
    String name = request.getParameter("name"); 
    String creditcard = request.getParameter("creditcard"); 
    String email = request.getParameter("email"); 
    String phone = request.getParameter("phone"); 
%>

<p><strong>User Name:</strong> <%= username %></p>

<p><strong>Password:</strong> <%= password %></p>

<p><strong>Name:</strong> <%= name %></p>

<p><strong>Credit Card Number:</strong> <%= creditcard %></p>

<p><strong>Email:</strong> <%= email %></p>

<p><strong>Phone Number:</strong> <%= phone %></p>

</body>
</html>
