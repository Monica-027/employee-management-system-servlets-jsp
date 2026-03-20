<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert Employee</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
</head>

<body class="bg-light">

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

					<div class="card-header text-center bg-primary text-white">
						<h4>Add Employee</h4>
					</div>

					<div class="card-body">

						<form action="addEmployee" method="post">

							<div class="mb-3">
								<label class="form-label">Name</label> <input type="text"
									name="name" class="form-control"
									placeholder="Enter employee name" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Email</label> <input type="email"
									name="email" class="form-control" placeholder="Enter email"
									required>
							</div>

							<div class="mb-3">
								<label class="form-label">Phone</label> <input type="tel"
									name="phone" class="form-control"
									placeholder="Enter Mobile Number" pattern="[0-9]{10}" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Department</label> <input type="text"
									name="department" class="form-control"
									placeholder="Enter department" required>
							</div>

							<div class="mb-3">
								<label class="form-label">Salary</label> <input type="number"
									name="salary" class="form-control" placeholder="Enter salary"
									required>
							</div>

							<div class="d-grid">
								<button type="submit" class="btn btn-success">Add
									Employee</button>
							</div>

						</form>

					</div>

				</div>

			</div>

		</div>

	</div>
</body>
</html>