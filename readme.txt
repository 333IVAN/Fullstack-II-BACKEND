----------------------------------------------------------------------------------------------------------------

//////////////////////////////////////////////service-auth//////////////////////////////////////////////

AUTH

REGISTRAR
POST: http://localhost:9090/auth/register
{
  "rut": "19876543-2",
  "correo": "test.automatico@kiwi.com",
  "contrasena": "segura2026"
}


LOGIN
POST: http://localhost:9090/auth/login
{
  "rut": "",
  "contrasena": ""
}

Se le asigna automáticamente rol id 1 que corresponde a usuario básico(ROLE_USER) a todo usuario registrado.

--------------------------------------------------------------------------------------------------------------

//////////////////////////////////////////////service-usuario//////////////////////////////////////////////

ROL(Rol)
POST http://localhost:8082/roles
PUT http://localhost:8082/roles/{id del rol}

{
  "descripcion": ""
}

!!! Se deben registrar roles o tener roles en la base de datos antes de registrar/crear usuarios. !!!

USUARIO(Usuario)
POST http://localhost:8082/usuarios
PUT http://localhost:8082/usuarios/{id de usuario}
{
  "rut": "65584754",
  "dv": "k",
  "pnombre": "",
  "snombre": "",
  "appaterno": "",
  "apmaterno": "",
  "telefono": "",
  "correo": "@email.com",
  "direccionId": 1,
  "contrasena": ""
}

Permite registro de usuarios sin contraseña, se utiliza principalente para las donaciones de usuarios invitados sin registro previo

ROLES DE USUARIO(UsuarioRol)
POST http://localhost:8082/usuariorol?usuarioId=1&rolId=2
PUT http://localhost:8082/usuariorol/1?nuevoRolId=3 
LISTAR POR ROL http://localhost:8082/usuariorol/rol/{id del rol}

Tabla intermedia para asignación de roles, un usuario puede tener varios roles asignados. Por defecto el usuario recibe rol Invitado por medio del frontend al hacer una donación por medio de formulario sin acceder o crearse cuenta.

----------------------------------------------------------------------------------------------------------------

//////////////////////////////////////////////service-insumo//////////////////////////////////////////////

INSUMO(Insumo)
POST http://localhost:8084/insumos
{
  "descripcion": "Ropa"
}

!!! Se debe poblar la table Insumo antes de enviar una donación. !!!

DONACION(Insumo)
POST http://localhost:8084/donaciones
PUT http://localhost:8084/donaciones/{id de donacion}
LISTAR POR DONANTE http://localhost:8084/donaciones/donante/{id de donante}
LISTAR POR INSUMO http://localhost:8084/donaciones/insumo/{id de insumo}
{
  "cantidad": 1500,
  "descripcion": "Donación de 1500 mascarillas quirúrgicas de tres pliegues",
  "fechadonacion": "2026-05-16",
  "usuarioId": 1,
  "insumoId": 3
}

----------------------------------------------------------------------------------------------------------------

//////////////////////////////////////////////service-mascota//////////////////////////////////////////////

MASCOTA(Mascota)
POST http://localhost:8085/mascotas
{
  "nombre": "Snid",
  "especie": "Perro",
  "raza": "Pastor Alemán",
  "peso": 21.5,
  "edad": 3,
  "coordinadorId": 1
}

ADOPCION(Adopcion)
POST http://localhost:8085/adopciones
PUT http://localhost:8085/adopciones/{id de adopcion}
LISTAR POR ADOPTANTE http://localhost:8085/adopciones/adoptante/{id de adoptante}
LISTAR POR VOLUNTARIO http://localhost:8085/adopciones/adoptante/{id de voluntario}

{
  "fechaAdopcion": "2026-05-16",
  "mascotaId": 1,
  "adoptanteId": 3,
  "voluntarioId": 2
}

----------------------------------------------------------------------------------------------------------------

//////////////////////////////////////////////service-evento//////////////////////////////////////////////

EVENTOS(Campaña)
POST http://localhost:8086/campanias
PUT http://localhost:8086/campanias/{id de campaña}
LISTAR POR MES http://localhost:8086/campanias/mes/{numero de mes(01-12)}
LISTAR POR AÑO http://localhost:8086/campanias/anio/{numero de año}
{
  "descripcion": "Campaña de invierno 2026",
  "fechaIni": "2026-06-01",
  "fechaFin": "2026-06-30",
  "idAdministrador": 1,
  "idCoordinador1": 2
}
