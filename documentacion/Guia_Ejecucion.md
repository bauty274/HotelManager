# Guía de ejecución - HotelManager

## Requisitos previos
- Java JDK 26.
- Apache NetBeans 26.
- XAMPP con MariaDB.
- Maven.
- Dependencias JavaFX y MariaDB JDBC configuradas en el proyecto.

## Preparación de la base de datos
1. Iniciar MariaDB desde XAMPP.
2. Abrir phpMyAdmin.
3. Seleccionar la base de datos `hotelmanager`.
4. Verificar que las tablas estén creadas.

## Ejecución de la aplicación
1. Abrir el proyecto HotelManager en NetBeans.
2. Verificar que MariaDB esté funcionando en el puerto configurado.
3. Abrir la opción de ejecución Maven.
4. Ejecutar el objetivo:

`clean javafx:run`

5. Esperar a que aparezca la ventana principal de HotelManager.

## Resultado esperado
La aplicación muestra una interfaz gráfica desde la cual se pueden administrar clientes, empleados, habitaciones, reservas y pagos.
