<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.gestion_estudiantes.models.Estudiante" %>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Editar Estudiante</title>
</head>
<body>
<h2>Editar Estudiante</h2>
<%
    Estudiante e = (Estudiante) request.getAttribute("estudiante");
    if (e == null) {
%>
    <p>Estudiante no encontrado.</p>
    <p><a href="${pageContext.request.contextPath}/estudiantes">Volver</a></p>
<%
    } else {
%>
<form action="${pageContext.request.contextPath}/estudiantes" method="post">
    <input type="hidden" name="action" value="update" />
    <input type="hidden" name="id" value="<%= e.getId() %>" />
    <label>Nombre:<br/><input type="text" name="nombre" value="<%= e.getNombre() %>" required /></label><br/><br/>
    <label>Correo:<br/><input type="email" name="correo" value="<%= e.getCorreo() %>" required /></label><br/><br/>
    <label>Carrera:<br/><input type="text" name="carrera" value="<%= e.getCarrera() %>" required /></label><br/><br/>
    <button type="submit">Actualizar</button>
</form>
<p><a href="${pageContext.request.contextPath}/estudiantes">Volver</a></p>
<%
    }
%>
</body>
</html>
