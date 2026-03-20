<%@page import="com.ems.model.Employee"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Employee</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
</head>
<body>
<%Employee emp = (Employee)request.getAttribute("emp"); %>
<nav class="navbar navbar-expand-lg bg-primary">
  <div class="container">
    <h3 class="mx-auto text-white fw-bold">
      Employee Management System
    </h3>
  </div>
</nav>
<div class="container mt-5">

<div class="row justify-content-center">

<div class="col-md-6">

<div class="card shadow">

<div class="card-header bg-warning text-center">
<h4>Update Employee</h4>
</div>

<div class="card-body">

<form action="updateEmployee" method="post">

<div class="mb-3">
<label class="form-label">Employee ID</label>
<input type="number" class="form-control" name="eid" value="${emp.getEid() }" readonly>
</div>

<div class="mb-3">
<label class="form-label">Name</label>
<input type="text" class="form-control" name="name" value="${emp.getName()}" required>
</div>

<div class="mb-3">
<label class="form-label">Email</label>
<input type="email" class="form-control" name="email" value="${emp.getEmail()}" required>
</div>

<div class="mb-3">
<label class="form-label">Phone</label> 
<input type="tel" name="phone" class="form-control" value="${emp.getPhone()}" pattern="[0-9]{10}" required>
</div>

<div class="mb-3">
<label class="form-label">Department</label>
<input type="text" class="form-control" name="department" value="${emp.getDepartment()}"  required>
</div>


<div class="mb-3">
<label class="form-label">Salary</label>
<input type="number" class="form-control" name="salary" value="${emp.getSalary()}"  required>
</div>

<div class="d-grid">
<button type="submit" class="btn btn-warning">Update Employee</button>
</div>

</form>

</div>

</div>

</div>

</div>

</div>
</body>
</html>