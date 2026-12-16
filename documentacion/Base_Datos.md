# Base de datos HotelManager

La aplicación utiliza MariaDB para almacenar y administrar la información del hotel.

## Tablas principales

- **CLIENTE:** almacena los datos personales y de contacto de los clientes.
- **EMPLEADO:** registra los datos de los trabajadores del hotel.
- **TIPO_HABITACION:** almacena los tipos de habitaciones, su capacidad y precio base.
- **HABITACION:** contiene el número, piso, estado y tipo de cada habitación.
- **RESERVA:** registra las reservas, fechas de entrada y salida, estado y relaciones con clientes, empleados y habitaciones.
- **PAGO:** almacena los pagos asociados a cada reserva.

## Relaciones

- Un cliente puede tener varias reservas.
- Un empleado puede gestionar varias reservas.
- Un tipo de habitación puede estar asociado a varias habitaciones.
- Una habitación puede aparecer en diferentes reservas históricas.
- Una reserva puede tener varios pagos.

## Conexión

La conexión se realiza mediante JDBC utilizando el controlador de MariaDB.

La clase responsable de esta operación es `Conexion.java`, ubicada en el paquete `cl.hotelmanager.database`.