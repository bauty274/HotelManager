# Conexión a la base de datos - HotelManager

La aplicación utiliza JDBC para conectarse a una base de datos MariaDB.

## Clase Conexion

La conexión se encuentra implementada en la clase `Conexion.java`, dentro del paquete `cl.hotelmanager.database`.

## Configuración utilizada

- Motor de base de datos: MariaDB.
- Servidor: localhost.
- Puerto: 3307.
- Base de datos: hotelmanager.
- Usuario: root.

## Funcionamiento

La clase utiliza `DriverManager` para establecer la conexión con MariaDB.

También incorpora métodos para obtener y cerrar conexiones, además de gestionar posibles excepciones SQL.

## Integración

Las clases DAO utilizan esta conexión para ejecutar consultas y realizar operaciones sobre las tablas de la base de datos.