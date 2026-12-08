<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

 <h1>Your Leave Request Has Been Submitted Successfully!</h1>

    <h2>Employee Leave Details</h2>

    <p>Employee ID: ${employee.empId}</p>

    <p>Employee Name: ${employee.empName}</p>

    <p>Email: ${employee.email}</p>

    <p>Department: ${employee.department}</p>

    <p>Leave Type: ${employee.leaveType}</p>

    <p>From Date: ${employee.fromDate}</p>

    <p>To Date: ${employee.toDate}</p>

    <p>Reason for Leave: ${employee.reason}</p>

    <br>

    <a href="home">Return to Employee Home Page</a>

</body>
</html>