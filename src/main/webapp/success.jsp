<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Result</title>
</head>
<body style="font-family: Arial; text-align: center; margin-top: 50px;">

    <h2 style="color: green;">Registration Successful!</h2>
    
    <!-- This reads the data the Servlet sent -->
    <p><strong>First Name:</strong> ${fname}</p>
    <p><strong>Second Name:</strong> ${sname}</p>
    <p><strong>Email:</strong> ${email}</p>
    
    <br>
    <a href="index.html">Register Again</a>

</body>
</html>