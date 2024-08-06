# asistencia-gestion-api

### Tecnologias utilizadas
Aplicacion basada en el Framework: Spring Boot v3.3.2.RELEASE. Ultima version estable.
- Lenguaje de programacion: java, con openjdk 18
- Connector base de datos: H2
- Manejador de dependencias: Maven 

### Objetivo: Resumen de la problemática
 En una escuela rural se desea automatizar la gestión de asistencia diaria de los alumnos. Para esto te proponemos pensar y diseñar una solución de arquitectura de software que cumpla con dicho propósito.

El sistema aun no cuenta con el registro de usuarios. por lo que se probeen 4 usuarios de prueba, con los diferentes roles que podran utilizar dicha API:
user names: admin, student, preceptor, teacher.
password: password123

Luego de levantar la aplicacion se puede ingresar a la ruta de logueo ingresando a http://localhost:8080/login
y si se desea desloguear el usuario se puede hacer ingresando a la siguiente url http://localhost:8080/login?logout  
Tambien se agrega SWAGGER para documentar la API y poder facilitar las pruebas de la misma, se puede acceder a traves de la siguiente url:
http://localhost:8080/swagger-ui/index.html
