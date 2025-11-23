<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.gestion_estudiantes.models.Estudiante" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Estudiantes</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 2rem; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        a.button { padding: 6px 10px; background: #1976d2; color: white; text-decoration: none; border-radius: 4px; }
    </style>
</head>
<body>
<h1>Gestión de Estudiantes</h1>
<p><a class="button" href="${pageContext.request.contextPath}/estudiantes?action=new">Registrar nuevo estudiante</a></p>

<%
    List<Estudiante> lista = (List<Estudiante>) request.getAttribute("lista");
    if (lista == null) { out.println("<p>No hay estudiantes.</p>"); }
    else {
%>
<table>
    <thead>
        <tr><th>ID</th><th>Nombre</th><th>Correo</th><th>Carrera</th><th>Acciones</th></tr>
    </thead>
    <tbody>
    <%
        for (Estudiante e : lista) {
    %>
        <tr>
            <td><%= e.getId() %></td>
            <td><%= e.getNombre() %></td>
            <td><%= e.getCorreo() %></td>
            <td><%= e.getCarrera() %></td>
            <td>
                <a href="${pageContext.request.contextPath}/estudiantes?action=edit&id=<%= e.getId() %>">Editar</a>
                |
                <a href="${pageContext.request.contextPath}/estudiantes?action=delete&id=<%= e.getId() %>" onclick="return confirm('Eliminar este estudiante?');">Eliminar</a>
            </td>
        </tr>
    <%
        }
    %>
    </tbody>
</table>
<% } %>
</body>
</html>
