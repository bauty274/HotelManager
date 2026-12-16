# Operaciones CRUD - HotelManager

HotelManager implementa operaciones CRUD para administrar la información almacenada en MariaDB.

## Operaciones disponibles

- **Create (Crear):** permite registrar nuevos clientes, empleados, habitaciones, reservas y pagos.
- **Read (Consultar):** permite visualizar los registros almacenados en la base de datos.
- **Update (Actualizar):** permite modificar la información de los registros existentes.
- **Delete (Eliminar):** permite eliminar registros, respetando las restricciones de integridad referencial.

## Acceso a los datos

Las operaciones se organizan mediante las interfaces DAO, sus implementaciones y las clases Repository.

Se utiliza JDBC y consultas SQL parametrizadas mediante PreparedStatement para interactuar con la base de datos.

## Validaciones

Las entidades implementan validaciones para comprobar que los datos ingresados sean correctos antes de realizar las operaciones correspondientes.
