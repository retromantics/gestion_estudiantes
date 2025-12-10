# Gestión de Estudiantes - Java EE (Servlet + JSP + DAO)

## Descripción

Aplicación web de ejemplo para realizar operaciones CRUD sobre la entidad `Estudiante`. Usa JSP para las vistas, Servlets para controladores y un DAO para acceso a MySQL.

## Funcionalidades
- Registrar nuevos estudiantes con nombre, apellido, correo y curso.
- Editar información de estudiantes existentes.
- Eliminar estudiantes.
- Visualizar lista completa de estudiantes.
- Buscar estudiantes por nombre o curso.

## Tecnologías utilizadas
- [Lenguaje/Framework del backend: PHP / Node.js / etc.]
- [Base de datos: MySQL / SQLite / MongoDB / etc.]
- HTML, CSS, JavaScript


## Estructura del proyecto

- `src/main/java/com/gestion_estudiantes/models` - Clase `Estudiante`.
- `src/main/java/com/gestion_estudiantes/utils` - `ConexionBD` .
- `src/main/java/com/gestion_estudiantes/dao` - `EstudianteDAO`.
- `src/main/java/com/gestion_estudiantes/controllers` - `EstudianteServlet`.
- `src/main/webapp` - JSPs y `index.jsp`.
- `src/main/webapp/WEB-INF/web.xml` - Configuración web.
- `db/create_db.sql` - Script de creación de la base de datos.

## Requisitos

- JDK 8 o superior.
- Apache Tomcat 8/9/10.
- MySQL (o adaptar la URL y driver para PostgreSQL).
- Driver JDBC de MySQL (`mysql-connector-java`) en el classpath (por ejemplo, en `WEB-INF/lib` si no usas un gestor como Maven).

## Cómo compilar y desplegar (sin Maven)

1. Ajusta las credenciales en `ConexionBD.java` (URL, USER, PASS).
2. Compila las clases Java:
   ```
   javac -d out -classpath /ruta/a/servlet-api.jar src/main/java/com/gestion_estudiantes/models/*.java src/main/java/com/gestion_estudiantes/dao/*.java src/main/java/com/gestion_estudiantes/controllers/*.java
   ```
3. Copia las carpetas `WEB-INF` y `*.jsp` a `out` conservando la estructura y crea el `.war`:
   ```
   jar -cvf gestion_estudiantes.war -C out/ .
   ```
4. Despliega `gestion_estudiantes.war` en Tomcat (carpeta `webapps/`).

## Con Maven (recomendado)

Puedes convertir este proyecto a un proyecto Maven agregando un `pom.xml` con dependencias de `jakarta.platform` ,`jakarta.servlet.jsp.jstl` y `mysql-connector-java` y empaquetando con `mvn package`.

## Notas de seguridad y mejoras

- Nunca dejes credenciales en código en producción; usar JNDI o variables de entorno.
- Validaciones del lado servidor y cliente.
- Manejo de excepciones y mensajes de error más detallados.

## Entregables incluidos en este zip

- Código fuente Java.
- JSPs.
- `web.xml`.
- Script SQL `resources/db.sql`.
- `README.md`.
