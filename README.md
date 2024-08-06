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

### Experiencia personal
Voy a comentar a modo personal mi experiencia con el proyecto para intentar dar entender mi punto de vista con el desarrollo.
Desde el comienzo pense el proyecto desde la perspectiva de un preceptor, o un docente que tiene que tomar la asistencia diaria. 
Creo que serian estos roles los primeros interesados en una api de este estilo.
Crei que eran necesario métodos que tomen grupalmente la asistencia. para facilitar el trabajo de los mismo. por este motivo cree los métodos:
Poner a todos presentes. Estos métodos buscan todos los usuarios con role student que esten habilitados al momento de ejecutarlos.
También el método justificar a todos, que recibe el justificativo correspondiente (los mismos están guardados en una tabla de tipo enum para relacionarlos a la asistencia de tipo: RAIN, SICK, PAPERWORK, SEE_DOCTOR).
En este ultimo metodo comentado, se me había ocurrido agregar un check no obligatorio, como parametro, para utilizar la api externa que controla si existe lluvia para el dia actual, pero se empezó a cargar de lógica el método y no me parecio necesario, ya que tranquilamente podría hacer 2 métodos separados que cada uno haga, la justificación completa de todos los alumnos por un lado y otro que verifique si llueve por medio de la api externa y permita justificar, con "lluvia" en caso de que exista, a todos los alumnos.
También cree el método que recibe una lista de lo que serian las asistencias, ya que pienso que si se cargan desde una planilla, seria mejor enviar la lista completa y no estar enviando de a 1. Pero también esta creado la asistencia para que se haga por alumno y día, y la actualización y borrado de las mismas en caso de ser necesarias.
Se intento agregar controles para los tipos de datos, y también se intento controlar la existencia de los objetos al momento de crearlos, para evitar duplicidad

El proyecto se pensó para que cada servicio tenga una única responsabilidad.
Se agrego también controles de errores por medio de handlers customizados que capturaran las exepciones y también se personalizaron las excepciones mas recurrentes.

Se creo la tabla de usuarios que concentra a todos los usuarios de la api, se diferencian gracias a su tabla relacionada de roles. Por medio de estos se puede restringir a los distintos usuarios a las diferentes partes de la API.

Los datos enum fueron creados para simplificar y agilizar este desarrollo.

Para la autorización y autenticación del usuario se utilizo la dependencia de spring-boot-starter-security.

Se utilizo H2, una base de datos relacional en memoria, proporcionada por Spring boot. en principio crei que seria mas agil utilizarla, pero a medida que fueron pasando los dias, me di cuenta que las pruebas se me hacian mas largas ya que tenia que cargar varios datos antes de probar algunos metodos, por lo que creo que para hacer cosas mas chicas es buena, pero si se requieren de varios datos en bd, seria mejor trabajar con algo que persista los datos.
Ademas una base en memoria sirve solo para probar una aplicación, de hacerse algúna api de este estilo para ambientes productivos, siempre es recomendable persistir los datos en una base de datos, para mejorar la calidad y el control del producto y darle robustes.

API del tiempo utilizada:
https://api.openweathermap.org
