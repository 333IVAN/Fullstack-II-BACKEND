# Bibliotecas y herramientas utilizadas para el desarrollo del proyecto.

**Spring Boot**: Actúa como el punto único de entrada a la arquitectura de microservicios. Se encarga de enrutar las peticiones HTTP externas hacia microservicios internos, manejar la seguridad compartida, filtros y balanceo de carga.

**Spring Boot Starter Security**: Habilita el ecosistema de seguridad de Spring. Se encarga de proteger las rutas de APIs, interceptar peticiones HTTP no autorizadas y proveer utilidades clave como passwordEncoder para encriptar contraseñas.

**Spring Web**: Genera automáticamente la interfaz gráfica de Swagger UI en el Gateway. Permite visualizar y probar de forma interactiva los endpoints de la API desde el navegador. Utiliza la variante webflux porque Spring Cloud Gateway corre nativamente sobre programación reactiva (Netty en lugar de Tomcat tradicional).

**Spring Data JPA**: Incluye herramientas y librerías como JUnit 5, Mockito, AssertJ y Hamcrest para validar filtros y reglas de enrutamiento. 

**Spring WebFlux (WebClient)**: Es el cliente HTTP moderno y reactivo de Spring. 

**Spring Boot Starter Validation**: Añade soporte para validar los datos que recibe la API antes de procesarlos utilizando anotaciones en las entidades o DTOs (como @NotBlank, @NotNull, o @Positive).

**Spring Boot Starter Test**: Agrupa todas las herramientas necesarias como JUnit y Mockito para probar el comportamiento de tus controladores y servicios sin afectar el código que va a producción.

**JJWT API, Impl y Jackson**: Un conjunto de tres librerías especializadas en JSON Web Tokens (JWT). Se encargan de la lógica para generar, firmar y validar digitalmente los tokens de seguridad que le entregas a tus usuarios cuando inician sesión.

**MySQL Driver**: Actúa como el traductor oficial entre tu aplicación Java y el motor de la base de datos MySQL. Implementa la especificación JDBC (Java Database Connectivity). Cuando Spring/Hibernate quiere hacer un SELECT o un INSERT, se lo comunica al Driver; este traduce esas instrucciones al protocolo de red nativo que entiende MySQL, viaja por la red hacia el servidor de base de datos, ejecuta la consulta y traduce los resultados binarios de vuelta a objetos y registros legibles por Java.

**MySQL Connector/J**: El driver oficial que traduce las órdenes de código Java en consultas que el motor de bases de datos MySQL puede entender.

**Lombok**: Es una biblioteca que actúa durante la fase de compilación del proyecto. Funciona leyendo las anotaciones que pones en las clases (como @Data, @Getter, @NoArgsConstructor) y genera automáticamente en el archivo .class final todo el código repetitivo no escrito, como los métodos Getters, Setters, toString(), equals() y constructores. Esto mantiene los archivos .java sumamente limpios y legibles.

**Swagger OpenAPI**: Funciona como un documentador e inspector automatizado de APIs. Durante el arranque de la aplicación, esta biblioteca escanea los @RestController y @PostMapping/@GetMapping para leer las rutas, parámetros y estructuras de los JSON que reciben o devuelven. Con esa información, genera un archivo JSON estandarizado (especificación OpenAPI) y levanta una página web interactiva (Swagger UI) donde cualquier desarrollador puede visualizar y probar los endpoints de tu sistema en tiempo real.

**Maven**: Herramienta de automatización y gestión de proyectos para Java. Su función principal es leer un archivo de configuración pom.xml para realizar automáticamente tres tareas: descargar las bibliotecas de internet (gestión de dependencias), compilar y probar el código (ciclo de vida de construcción), y empaquetar el proyecto en un archivo ejecutable (como un .jar).

#Herramientas de instalación##
                                                                                                                               
-**Java JDK 21**
-**Apache Maven 3.9 o superior**
-**MySQL Server**
-**Git**
-**Visual Studio Code**

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Rutas para registro y manipulación de datos en APIs REST

## 1. Autenticador
                                                                    
*Registra a un usuario y automáticamente encripta su contraseña con el método passwordEncoder.encode(request.getContrasena())*

POST -> http://localhost:9090/auth/register
{
  "rut": "",
  "correo": "@email.com",
  "contrasena": ""
}


*Inicia sesión de un usuario con credenciales válidas en la base de datos devolviendo el token por medio de JWT.*

POST -> http://localhost:9090/auth/login
{
  "rut": "",
  "contrasena": ""
}

**Cuenta almacenada en la base de datos para testear login:**
RUT: 12345678-1
Contraseña: contrasenia

*Se le asigna automáticamente rol id 1 que corresponde a usuario básico(ROLE_USER) a todo usuario registrado.*

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 2. Usuarios y direcciones

*El ingreso de comunas se puede hacer por medio del sistema o hacer INSERTs directos a la base de datos.*

POST -> http://localhost:9090/comunas
{
  "nombre": "Maipú"
}

*Ingreso de direcciones.*
**!!! Debe estar poblada la tabla comuna !!!**

POST -> http://localhost:9090/direcciones
{
  "calle": "Avenida Pajaritos",
  "numeracion": 1024,
  "comuna": {
    "id": 1
  }
}

*Ingreso de roles.*

ROL(Rol)
POST -> http://localhost:9090/roles
PUT -> http://localhost:9090/roles/{id del rol}

{
  "descripcion": ""
}

*Permite registro de usuarios sin contraseña(por ende el campo contraseña es nullable), se utiliza principalente para las donaciones de usuarios invitados sin registro previo*
**!!! Se deben registrar roles o tener roles en la base de datos antes de registrar/crear usuarios. !!!**

USUARIO(Usuario)
POST -> http://localhost:9090/usuarios
PUT -> http://localhost:9090/usuarios/{id de usuario}
{
  "rut": "",
  "dv": "",
  "pnombre": "",
  "snombre": "",
  "appaterno": "",
  "apmaterno": "",
  "telefono": "",
  "correo": "@email.com",
  "direccionId": 0,
  "contrasena": ""
}


*Tabla intermedia para asignación de roles, un usuario puede tener varios roles asignados. Por defecto el usuario recibe rol Invitado por medio del frontend al hacer una donación por medio de formulario sin acceder o crearse cuenta.*

ROLES DE USUARIO(UsuarioRol)
POST -> http://localhost:9090/usuariorol?usuarioId=1&rolId=2
PUT -> http://localhost:9090/usuariorol/1?nuevoRolId=3 
Listar por rol(GET) -> http://localhost:9090/usuariorol/rol/{id del rol}


------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 3. Donación y ticket                               

*Ingreso de tipos de insumo para el formulario de donación, se podría haber realizado como un Enum pero elegimos esta manera para asegurar más escalabilidad.*

INSUMO(Insumo)
POST http://localhost:9090/insumos
{
  "descripcion": "Ropa"
}

*Registro de donaciones.*
**!!! Se debe poblar la table Insumo antes de enviar una donación. !!!*

DONACION(Insumo)
POST -> http://localhost:9090/donaciones
PUT -> http://localhost:9090/donaciones/{id de donacion}
Listar por donante(GET) -> http://localhost:9090/donaciones/donante/{id de donante}
Listar por insumo(GET) -> http://localhost:9090/donaciones/insumo/{id de insumo}
{
  "cantidad": 0,
  "descripcion": "",
  "fechadonacion": "YYYY-MM-DD",
  "usuarioId": 0,
  "insumoId": 0
}
                                

*Crea un ticket de donación que relaciona a la donacion con el donante y el encargado de revisarla para su cambio de estado.*
*El estado id 1 pertenece a PENDIENTE, el 2 a APROBADA, el 3 REALIZADA y el 4 CANCELADA, estos estados se usarán para la manipulación del inventario y sus contenidos a future.*
**!!! Para crear un ticket deben existir usuarios y donaciones previamente en la base de datos. !!!**

POST, GET -> http://localhost:9090/tickets
PUT, DELETE -> http://localhost:9090/tickets/{id de ticket}
Filtrar por voluntario asignado(GET) -> http://localhost:9090/tickets/voluntario/{id de voluntario asignado}
Filtrar por donante(GET) -> http://localhost:9090/tickets/donante/{id de donante}

{
  "estado": 0,
  "donanteId": 0,
  "voluntarioId": 0,
  "donacionId": 0
}


------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 4. Adopción

*Ingreso de animales*

MASCOTA(Mascota)
POST http://localhost:8085/mascotas
{
  "nombre": "",
  "especie": "",
  "raza": "",
  "peso": 0.0,
  "edad": 0,
  "coordinadorId": 0
}

*Ingreso de adopciones*

ADOPCION(Adopcion)
POST http://localhost:9090/adopciones
PUT http://localhost:9090/adopciones/{id de adopcion}
LISTAR POR ADOPTANTE http://localhost:9090/adopciones/adoptante/{id de adoptante}
LISTAR POR VOLUNTARIO http://localhost:9090/adopciones/adoptante/{id de voluntario}

{
  "fechaAdopcion": "YYYY-MM-DD",
  "mascotaId": 0,
  "adoptanteId": 0,
  "voluntarioId": 0
}

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 5. Eventos
 
*Creación de campañas y eventos.*
                                              
POST,GET -> http://localhost:9090/campanias
PUT -> http://localhost:9090/campanias/{id de campaña}
LISTAR POR MES http://localhost:8086/campanias/mes/{numero de mes(01-12)}
LISTAR POR AÑO http://localhost:8086/campanias/anio/{numero de año}
{
  "descripcion": "Campaña de invierno 2026",
  "fechaIni": "YYYY-MM-DD",
  "fechaFin": "YYYY-MM-DD",
  "idAdministrador": 1,
  "idCoordinador1": 0
}

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 6. Inventario

*Inventario se carga de registrar insumos de donaciones realizadas.*
**!!! Deben haber insumos registrados !!!**

POST, GET -> http://localhost:9090/inventarios
GET{id}, PUT -> http://localhost:9090/inventarios/{id}
Flitrar por tipo de insumo(GET) -> http://localhost:9090/inventarios/insumo/{id de tipo de insumo}
{
  "insumoId": 0,
  "descripcion": "",
  "unidad": "",
  "stock": 0
}

*Registra movimientos de inventario para la trazabilidad de ingreso y salida de insumos.*
**!!! Deben haber registros de inventario !!!**

POST, GET -> http://localhost:9090/movimientos
Obtiene el historial completo de movimientos asociados a un registro específico de inventario(GET) -> http://localhost:9090/movimientos-inventario/inventario/{inventarioId}
Filtra y devuelve todos los movimientos según ingreso o salida(GET) -> http://localhost:9090/movimientos-inventario/tipo/{tipo}
Obtiene todos los movimientos de inventario que fueron gatillados por una donación específica(GET) -> http://localhost:9090/movimientos-inventario/donacion/{donacionId}

{
  "tipo": "",
  "cantidad": 0,
  "fechaMovimiento": "YYYY-MM-DD",
  "descripcion": "",
  "inventarioId": 0,
  "donacionId": 0
}

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 7. Notificación                                                         

*Registra notificaciones enviadas a un usuario sobre la actualización de estado de sus solicitudes.*

POST, GET -> http://localhost:9090/notificaciones
Busca y obtiene los detalles de una notificación(GET) -> http://localhost:9090/notificaciones/{id}
PUT -> http://localhost:9090/notificaciones/{id}
Modifica el estado de una notificación específica para marcarla como leída(PUT) -> http://localhost:9090/notificaciones/{id}/leida
DELETE -> http://localhost:9090/notificaciones/{id}
Obtiene todas las notificaciones asociadas a un usuario específico(GET) -> http://localhost:9090/notificaciones/usuario/{usuarioId}
Filtra y devuelve las notificaciones según su estado de lectura true o false(GET) -> http://localhost:9090/notificaciones/estado/{leida}

{
  "titulo": "",
  "mensaje": "",
  "fechaCreacion": "YYYY-MM-DD",
  "leida": false,
  "usuarioId": 0
}

------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

## 8. Sucursal

*Registro de sucursales de entrega para mostrar puntos de entrega disponibles en el sitio web.*

POST, GET -> http://localhost:9090/sucursales
Busca y obtiene los detalles de una sucursal específica(GET) -> http://localhost:9090/sucursales/{id}
PUT -> http://localhost:9090/sucursales/{id}
DELETE -> http://localhost:9090/sucursales/{id}
Obtiene todas las sucursales asociadas a una dirección(GET) -> http://localhost:9090/sucursales/direccion/{direccionId}
{
  "nombre": "",
  "telefono": "",
  "correo": "@email.com",
  "direccionId": 0
}
