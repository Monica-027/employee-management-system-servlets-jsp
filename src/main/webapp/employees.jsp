<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="com.ems.model.Employee"%>
<html>
<title>Employee Management System</title>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<style>
.search-box {
	position: relative;
	width: 350px;
}

.search-box input {
	width: 100%;
	padding: 10px 110px 10px 40px;
	border: 1px solid #ccc;
	border-radius: 6px;
}

.search-box i {
	position: absolute;
	left: 12px;
	top: 50%;
	transform: translateY(-50%);
	color: gray;
}

.search-box button {
	position: absolute;
	right: 4px;
	top: 4px;
	bottom: 4px;
}

.toast-msg {
	position: fixed;
	bottom: 10px;
	right: 20px;
	padding: 5px;
	min-width: 250px;
	max-width: 300px;
	z-index: 1000;
}
</style>
</head>
<body>
	<nav class="navbar navbar-expand-lg bg-primary">
		<div class="container">
			<h3 class="mx-auto text-white">Employee Management System</h3>
		</div>
	</nav>
	<div class="container mt-3">
		<div class="d-flex justify-content-between align-items-center">

			<div class="d-flex gap-2">
				<!-- Add Employee Button -->
				<a href="add.jsp">
					<button type="button" class="btn btn-success">
						<i class="bi bi-plus"></i> Add Employee
					</button>
				</a> <a href="viewEmployees"><button type="button"
						class="btn btn-primary">Show All Employees</button></a>
			</div>
			<!-- Search Bar (Right) -->
			<form action="searchEmployee"
				class="d-flex">
				<div class="search-box">

					<i class="bi bi-search"></i> <input type="text" name="searchValue"
						placeholder="Search By Eid or Name">

					<button type="submit" class="btn btn-success">Search</button>

				</div>

			</form>

		</div>
	</div>
	<!-- Getting redirected data from viewEmployeeServlet  used request instead of req in servlet-->
	<%
	List<Employee> emps = (List<Employee>) request.getAttribute("employees");
	String success = (String) session.getAttribute("success");
	String error = (String) session.getAttribute("error");
	%>
	<%
	if (success != null) {
	%>
	<div id="msg" class="alert alert-success text-center  toast-msg">
		<%=success%>
	</div>
	<script>
    setTimeout(() => {
        let msg = document.getElementById("msg");
        msg.style.transition = "opacity 0.5s ease";
        msg.style.opacity = "0";
    }, 1500);

    setTimeout(() => {
        document.getElementById("msg").style.display = "none";
    }, 2000);
    </script>

	<%
	session.removeAttribute("success");
	} else if (error != null) {
	%>
	<div id="err" class="alert alert-danger text-center toast-msg">
		<%=error%>
	</div>

	<script>
    setTimeout(() => {
        let err = document.getElementById("err");
        err.style.transition = "opacity 0.5s ease";
        err.style.opacity = "0";
    }, 1500);

    setTimeout(() => {
        document.getElementById("err").style.display = "none";
    }, 2000);
    </script>

	<%
	session.removeAttribute("error");
	}
	%>

	<div class="table-container mt-3">
		<h5 class="text-center fw-bold">Employees</h5>
		<table
			class="table caption-top table-hover table-striped table-bordered mx-auto"
			style="width: 85%">
			<thead class="text-center">
				<tr>
					<th scope="col">ID</th>
					<th scope="col">Name</th>
					<th scope="col">Email</th>
					<th scope="col">Phone</th>
					<th scope="col">Department</th>
					<th scope="col">Salary</th>
					<th scope="col">Action</th>
				</tr>
			</thead>
			<tbody class="text-center">
				<%
				if (emps != null && !emps.isEmpty()) {
					for (Employee e : emps) {
				%>
				<tr>
					<td><%=e.getEid()%></td>
					<td><%=e.getName()%></td>
					<td><%=e.getEmail()%></td>
					<td><%=e.getPhone()%></td>
					<td><%=e.getDepartment()%></td>
					<td><%=e.getSalary()%></td>
					<td><a href="updateEmployee?eid=<%=e.getEid()%>"
						class="text-decoration-none">
							<button type="button" class="btn btn-success">
								<i class="bi bi-pencil"></i> Edit
							</button>
					</a> <a href="deleteEmployee?eid=<%=e.getEid()%>"
						class="text-decoration-none">
							<button type="button" class="btn btn-danger"
								onclick="return confirm('Are you sure you want to delete this employee?');">
								<i class="bi bi-trash"></i> Delete
							</button>
					</a></td>
				</tr>
				<%
				}
				} else {
				%>
				<tr>
					<td colspan="7" class="text-center text-danger fw-bold fs-3 py-3">No
						Employees Found</td>
				</tr>
				<%
				}
				%>
			</tbody>
		</table>
	</div>

</body>
</html>
