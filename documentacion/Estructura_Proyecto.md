# Estructura del proyecto HotelManager

El proyecto HotelManager utiliza una organización basada en el patrón Modelo-Vista-Controlador (MVC), separando las responsabilidades de sus componentes.

## Paquetes principales

- **model:** contiene las clases que representan las entidades del sistema, como Cliente, Empleado, Habitacion, Reserva y Pago.
- **view:** contiene los archivos FXML utilizados para construir la interfaz gráfica.
- **controller:** gestiona las acciones del usuario y conecta la interfaz con la lógica del sistema.
- **dao:** contiene las operaciones de acceso a la base de datos.
- **repository:** facilita la comunicación entre los controladores y las clases DAO.
- **database:** contiene la clase Conexion, responsable de establecer la conexión con MariaDB.
- **hotelmanager:** contiene la clase principal que inicia la aplicación.

## Organización
Esta estructura permite mantener el código ordenado, facilitar su mantenimiento y separar la interfaz gráfica del acceso a los datos.