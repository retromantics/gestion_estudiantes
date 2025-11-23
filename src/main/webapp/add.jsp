<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Registrar Estudiante</title>
</head>
<body>
<h2>Registrar Estudiante</h2>
<form action="${pageContext.request.contextPath}/estudiantes" method="post">
    <input type="hidden" name="action" value="create" />
    <label>Nombre:<br/><input type="text" name="nombre" required /></label><br/><br/>
    <label>Correo:<br/><input type="email" name="correo" required /></label><br/><br/>
    <label>Carrera:<br/><input type="text" name="carrera" required /></label><br/><br/>
    <button type="submit">Guardar</button>
</form>
<p><a href="${pageContext.request.contextPath}/estudiantes">Volver</a></p>
</body>
</html>
