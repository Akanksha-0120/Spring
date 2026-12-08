<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Leave Application Form</title>
</head>
<body>

<h1>Employee Leave Application Form</h1>

<form action="submitForm" method="post">

  <label>Employee Id :</label>
  <input type="number" name="empId" required>
  <br><br>
  
  <label>Employee Name :</label>
  <input type="text" name="empName" required>
  <br><br>
  
  <label>Employee Email Id :</label>
  <input type="email" name="email" required>
  <br><br>

  <label>Department :</label>
  <select name="department" required>
     <option value="">----Select Department--</option>
     <option value="Java Development">Java Development</option>
     <option value="Python Development">Python Development</option>
     <option value="Testing">Testing</option>
     <option value="Human Resources">Human Resources</option>
     <option value="Administration">Administration</option>
  </select>
   <br><br>
   
  <label>Leave Type:</label>
  <select name="leaveType" required>
      <option value="">-- Select Leave Type --</option>
      <option value="Casual Leave">Casual Leave</option>
      <option value="Sick Leave">Sick Leave</option>
      <option value="Earned Leave">Earned Leave</option>
      <option value="Maternity Leave">Maternity Leave</option>
    </select>
     <br><br>
     
    <label>From Date :</label>
    <input type="date" name="fromDate" required>
    <br><br>
    
    <label>To Date :</label>
    <input type="date" name="toDate" required>
    <br><br>
    
    <label>Reason For Leave :</label>
    <br>
    <textarea name="reason" rows="4" cols="30" required></textarea>
    <br><br>
    
    <input type="submit">
  
</form>

</body>
</html>