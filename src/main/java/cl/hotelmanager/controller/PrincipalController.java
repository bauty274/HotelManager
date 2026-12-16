/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cl.hotelmanager.controller;

import cl.hotelmanager.model.*;
import cl.hotelmanager.repository.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.beans.property.ReadOnlyStringWrapper;

import java.time.LocalDate;
import java.util.List;

public class PrincipalController {

    @FXML private Label lblTitulo;
    @FXML private Label lblSubtitulo;
    @FXML private Label lblFormulario;

    @FXML private TableView<ObservableList<String>> tablaDatos;
    @FXML private VBox panelFormulario;

    @FXML private HBox filaRut;
    @FXML private HBox filaCorreo;
    @FXML private HBox filaHabitacion;
    @FXML private HBox filaFechaReserva;
    @FXML private HBox filaReserva;
    @FXML private HBox filaPago;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCargo;

    @FXML private TextField txtNumero;
    @FXML private TextField txtPiso;
    @FXML private TextField txtPrecioNoche;
    @FXML private TextField txtMonto;

    @FXML private ComboBox<String> cmbEstadoHabitacion;
    @FXML private ComboBox<TipoHabitacion> cmbTipoHabitacion;

    @FXML private DatePicker dpFechaReserva;
    @FXML private DatePicker dpFechaEntrada;
    @FXML private DatePicker dpFechaSalida;

    @FXML private ComboBox<String> cmbEstadoReserva;
    @FXML private ComboBox<Integer> cmbCliente;
    @FXML private ComboBox<Integer> cmbHabitacion;
    @FXML private ComboBox<Integer> cmbEmpleado;

    @FXML private DatePicker dpFechaPago;
    @FXML private ComboBox<String> cmbMetodoPago;
    @FXML private ComboBox<String> cmbEstadoPago;
    @FXML private ComboBox<Integer> cmbReserva;

    private final ClienteRepository clienteRepository = new ClienteRepository();
    private final EmpleadoRepository empleadoRepository = new EmpleadoRepository();
    private final HabitacionRepository habitacionRepository = new HabitacionRepository();
    private final TipoHabitacionRepository tipoRepository = new TipoHabitacionRepository();
    private final ReservaRepository reservaRepository = new ReservaRepository();
    private final PagoRepository pagoRepository = new PagoRepository();

    private String moduloActual = "INICIO";
    private int registroSeleccionadoId = 0;

    @FXML
    public void initialize() {

        cmbEstadoHabitacion.setItems(FXCollections.observableArrayList(
                "Disponible", "Mantenimiento", "Fuera de servicio"
        ));

        cmbEstadoReserva.setItems(FXCollections.observableArrayList(
                "Pendiente", "Confirmada", "Cancelada", "Finalizada"
        ));

        cmbMetodoPago.setItems(FXCollections.observableArrayList(
                "Efectivo", "Transferencia", "Tarjeta"
        ));

        cmbEstadoPago.setItems(FXCollections.observableArrayList(
                "Pendiente", "Pagado", "Rechazado"
        ));

        tablaDatos.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        cargarSeleccionado(seleccionado);
                    }
                });

        mostrarInicio();
    }

    // =====================================================
    // CONFIGURACIÓN GENERAL
    // =====================================================

    private void mostrarFila(HBox fila, boolean mostrar) {
        fila.setVisible(mostrar);
        fila.setManaged(mostrar);
    }

    private void configurarFormulario(
            String modulo, String titulo, String subtitulo) {

        moduloActual = modulo;
        registroSeleccionadoId = 0;

        panelFormulario.setVisible(true);
        panelFormulario.setManaged(true);

        lblFormulario.setText("Datos de " + titulo.toLowerCase());
        lblTitulo.setText("Administración de " + titulo);
        lblSubtitulo.setText(subtitulo);

        mostrarFila(filaRut, false);
        mostrarFila(filaCorreo, false);
        mostrarFila(filaHabitacion, false);
        mostrarFila(filaFechaReserva, false);
        mostrarFila(filaReserva, false);
        mostrarFila(filaPago, false);

        limpiarCampos();
    }

    private void configurarTabla(String... nombresColumnas) {

        tablaDatos.getColumns().clear();
        tablaDatos.setItems(FXCollections.observableArrayList());

        for (int i = 0; i < nombresColumnas.length; i++) {

            final int indice = i;

            TableColumn<ObservableList<String>, String> columna =
                    new TableColumn<>(nombresColumnas[i]);

            columna.setCellValueFactory(datos -> {
                ObservableList<String> fila = datos.getValue();
                String valor = indice < fila.size() ? fila.get(indice) : "";
                return new ReadOnlyStringWrapper(valor);
            });

            columna.setPrefWidth(130);
            tablaDatos.getColumns().add(columna);
        }
    }

    private void agregarFila(String... valores) {
        tablaDatos.getItems().add(
                FXCollections.observableArrayList(valores)
        );
    }

    private void mostrarError(Exception e) {
        e.printStackTrace();
        mostrarMensaje(
                Alert.AlertType.ERROR,
                "Error en HotelManager",
                e.getMessage() == null ? "Ha ocurrido un error." : e.getMessage()
        );
    }

    private void mostrarMensaje(
            Alert.AlertType tipo, String titulo, String mensaje) {

        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private boolean confirmarEliminacion(String nombre) {

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar eliminación");
        alerta.setHeaderText("¿Eliminar " + nombre + "?");
        alerta.setContentText("Esta acción no se puede deshacer.");

        return alerta.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK;
    }

    private void actualizarVista() {
        switch (moduloActual) {
            case "CLIENTES" -> cargarClientes();
            case "EMPLEADOS" -> cargarEmpleados();
            case "HABITACIONES" -> cargarHabitaciones();
            case "RESERVAS" -> cargarReservas();
            case "PAGOS" -> cargarPagos();
        }
    }

    // =====================================================
    // MENÚ
    // =====================================================

    @FXML
    private void mostrarInicio() {

        moduloActual = "INICIO";

        panelFormulario.setVisible(false);
        panelFormulario.setManaged(false);

        lblTitulo.setText("Bienvenido a HotelManager");
        lblSubtitulo.setText(
                "Sistema de administración y gestión hotelera."
        );

        configurarTabla();
    }

    @FXML
    private void mostrarClientes() {

        configurarFormulario(
                "CLIENTES", "Clientes",
                "Listado y administración de clientes."
        );

        mostrarFila(filaRut, true);
        mostrarFila(filaCorreo, true);

        txtTelefono.setVisible(true);
        txtTelefono.setManaged(true);
        txtCargo.setVisible(false);
        txtCargo.setManaged(false);

        cargarClientes();
    }

    @FXML
    private void mostrarEmpleados() {

        configurarFormulario(
                "EMPLEADOS", "Empleados",
                "Listado y administración de empleados."
        );

        mostrarFila(filaRut, true);
        mostrarFila(filaCorreo, true);

        txtTelefono.setVisible(false);
        txtTelefono.setManaged(false);
        txtCargo.setVisible(true);
        txtCargo.setManaged(true);

        cargarEmpleados();
    }

    @FXML
    private void mostrarHabitaciones() {

        configurarFormulario(
                "HABITACIONES", "Habitaciones",
                "Listado y administración de habitaciones."
        );

        mostrarFila(filaHabitacion, true);

        try {
            cmbTipoHabitacion.setItems(
                    FXCollections.observableArrayList(
                            tipoRepository.obtenerTodos()
                    )
            );
        } catch (Exception e) {
            mostrarError(e);
        }

        cargarHabitaciones();
    }

    @FXML
    private void mostrarReservas() {

        configurarFormulario(
                "RESERVAS", "Reservas",
                "Listado y administración de reservas."
        );

        mostrarFila(filaFechaReserva, true);
        mostrarFila(filaReserva, true);

        try {
            cmbCliente.setItems(FXCollections.observableArrayList());
            for (Cliente c : clienteRepository.obtenerTodos()) {
                cmbCliente.getItems().add(c.getId());
            }

            cmbHabitacion.setItems(FXCollections.observableArrayList());
            for (Habitacion h : habitacionRepository.obtenerTodos()) {
                cmbHabitacion.getItems().add(h.getIdHabitacion());
            }

            cmbEmpleado.setItems(FXCollections.observableArrayList());
            for (Empleado e : empleadoRepository.obtenerTodos()) {
                cmbEmpleado.getItems().add(e.getId());
            }

        } catch (Exception e) {
            mostrarError(e);
        }

        cargarReservas();
    }

    @FXML
    private void mostrarPagos() {

        configurarFormulario(
                "PAGOS", "Pagos",
                "Listado y administración de pagos."
        );

        mostrarFila(filaPago, true);

        try {
            cmbReserva.setItems(FXCollections.observableArrayList());

            for (Reserva r : reservaRepository.obtenerTodos()) {
                cmbReserva.getItems().add(r.getIdReserva());
            }

        } catch (Exception e) {
            mostrarError(e);
        }

        cargarPagos();
    }

    // =====================================================
    // CLIENTES
    // =====================================================

    private void cargarClientes() {

        configurarTabla(
                "ID", "RUT", "Nombre", "Apellido", "Correo", "Teléfono"
        );

        try {
            for (Cliente c : clienteRepository.obtenerTodos()) {
                agregarFila(
                        String.valueOf(c.getId()),
                        c.getRut(),
                        c.getNombre(),
                        c.getApellido(),
                        c.getCorreo(),
                        c.getTelefono()
                );
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // EMPLEADOS
    // =====================================================

    private void cargarEmpleados() {

        configurarTabla(
                "ID", "RUT", "Nombre", "Apellido", "Correo", "Cargo"
        );

        try {
            for (Empleado e : empleadoRepository.obtenerTodos()) {
                agregarFila(
                        String.valueOf(e.getId()),
                        e.getRut(),
                        e.getNombre(),
                        e.getApellido(),
                        e.getCorreo(),
                        e.getCargo()
                );
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // HABITACIONES
    // =====================================================

    private void cargarHabitaciones() {

        configurarTabla(
                "ID", "Número", "Piso", "Estado", "ID Tipo"
        );

        try {
            for (Habitacion h : habitacionRepository.obtenerTodos()) {
                agregarFila(
                        String.valueOf(h.getIdHabitacion()),
                        h.getNumero(),
                        String.valueOf(h.getPiso()),
                        h.getEstado(),
                        String.valueOf(h.getIdTipo())
                );
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // RESERVAS
    // =====================================================

    private void cargarReservas() {

        configurarTabla(
                "ID", "Fecha reserva", "Entrada", "Salida",
                "Estado", "Precio noche", "ID Cliente",
                "ID Habitación", "ID Empleado"
        );

        try {
            for (Reserva r : reservaRepository.obtenerTodos()) {
                agregarFila(
                        String.valueOf(r.getIdReserva()),
                        String.valueOf(r.getFechaReserva()),
                        String.valueOf(r.getFechaEntrada()),
                        String.valueOf(r.getFechaSalida()),
                        r.getEstado(),
                        String.valueOf(r.getPrecioNoche()),
                        String.valueOf(r.getIdCliente()),
                        String.valueOf(r.getIdHabitacion()),
                        String.valueOf(r.getIdEmpleado())
                );
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // PAGOS
    // =====================================================

    private void cargarPagos() {

        configurarTabla(
                "ID", "Fecha", "Monto", "Método",
                "Estado", "ID Reserva"
        );

        try {
            for (Pago p : pagoRepository.obtenerTodos()) {
                agregarFila(
                        String.valueOf(p.getIdPago()),
                        String.valueOf(p.getFechaPago()),
                        String.valueOf(p.getMonto()),
                        p.getMetodoPago(),
                        p.getEstado(),
                        String.valueOf(p.getIdReserva())
                );
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // CARGAR REGISTRO SELECCIONADO
    // =====================================================

    private void cargarSeleccionado(ObservableList<String> fila) {

        try {
            registroSeleccionadoId = Integer.parseInt(fila.get(0));

            switch (moduloActual) {

                case "CLIENTES":
                case "EMPLEADOS":
                    txtRut.setText(fila.get(1));
                    txtNombre.setText(fila.get(2));
                    txtApellido.setText(fila.get(3));
                    txtCorreo.setText(fila.get(4));

                    if (moduloActual.equals("CLIENTES")) {
                        txtTelefono.setText(fila.get(5));
                    } else {
                        txtCargo.setText(fila.get(5));
                    }
                    break;

                case "HABITACIONES":
                    txtNumero.setText(fila.get(1));
                    txtPiso.setText(fila.get(2));
                    cmbEstadoHabitacion.setValue(fila.get(3));

                    int idTipo = Integer.parseInt(fila.get(4));
                    for (TipoHabitacion tipo : cmbTipoHabitacion.getItems()) {
                        if (tipo.getIdTipo() == idTipo) {
                            cmbTipoHabitacion.setValue(tipo);
                            break;
                        }
                    }
                    break;

                case "RESERVAS":
                    dpFechaReserva.setValue(LocalDate.parse(fila.get(1)));
                    dpFechaEntrada.setValue(LocalDate.parse(fila.get(2)));
                    dpFechaSalida.setValue(LocalDate.parse(fila.get(3)));
                    cmbEstadoReserva.setValue(fila.get(4));
                    txtPrecioNoche.setText(fila.get(5));
                    cmbCliente.setValue(Integer.parseInt(fila.get(6)));
                    cmbHabitacion.setValue(Integer.parseInt(fila.get(7)));
                    cmbEmpleado.setValue(Integer.parseInt(fila.get(8)));
                    break;

                case "PAGOS":
                    dpFechaPago.setValue(LocalDate.parse(fila.get(1)));
                    txtMonto.setText(fila.get(2));
                    cmbMetodoPago.setValue(fila.get(3));
                    cmbEstadoPago.setValue(fila.get(4));
                    cmbReserva.setValue(Integer.parseInt(fila.get(5)));
                    break;
            }

        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // AGREGAR
    // =====================================================

    @FXML
    private void agregarRegistro() {

        try {
            boolean resultado = false;

            switch (moduloActual) {

                case "CLIENTES":
                    resultado = clienteRepository.registrar(
                            new Cliente(0,
                                    txtRut.getText().trim(),
                                    txtNombre.getText().trim(),
                                    txtApellido.getText().trim(),
                                    txtCorreo.getText().trim(),
                                    txtTelefono.getText().trim())
                    );
                    break;

                case "EMPLEADOS":
                    resultado = empleadoRepository.registrar(
                            new Empleado(0,
                                    txtRut.getText().trim(),
                                    txtNombre.getText().trim(),
                                    txtApellido.getText().trim(),
                                    txtCorreo.getText().trim(),
                                    txtCargo.getText().trim())
                    );
                    break;

                case "HABITACIONES":
                    resultado = habitacionRepository.registrar(
                            new Habitacion(0,
                                    txtNumero.getText().trim(),
                                    Integer.parseInt(txtPiso.getText().trim()),
                                    cmbEstadoHabitacion.getValue(),
                                    cmbTipoHabitacion.getValue().getIdTipo())
                    );
                    break;

                case "RESERVAS":
                    resultado = reservaRepository.registrar(
                            new Reserva(0,
                                    dpFechaReserva.getValue(),
                                    dpFechaEntrada.getValue(),
                                    dpFechaSalida.getValue(),
                                    cmbEstadoReserva.getValue(),
                                    Double.parseDouble(txtPrecioNoche.getText().trim()),
                                    cmbCliente.getValue(),
                                    cmbHabitacion.getValue(),
                                    cmbEmpleado.getValue())
                    );
                    break;

                case "PAGOS":
                    resultado = pagoRepository.registrar(
                            new Pago(0,
                                    dpFechaPago.getValue(),
                                    Double.parseDouble(txtMonto.getText().trim()),
                                    cmbMetodoPago.getValue(),
                                    cmbEstadoPago.getValue(),
                                    cmbReserva.getValue())
                    );
                    break;

                default:
                    return;
            }

            if (resultado) {
                mostrarMensaje(Alert.AlertType.INFORMATION,
                        "Registro agregado",
                        "El registro fue agregado correctamente.");
                actualizarVista();
                limpiarFormulario();
            } else {
                mostrarMensaje(Alert.AlertType.WARNING,
                        "Sin cambios",
                        "No se pudo agregar el registro.");
            }

        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // EDITAR
    // =====================================================

    @FXML
    private void editarRegistro() {

        if (registroSeleccionadoId <= 0) {
            mostrarMensaje(Alert.AlertType.WARNING,
                    "Selecciona un registro",
                    "Debes seleccionar un registro de la tabla.");
            return;
        }

        try {
            boolean resultado = false;

            switch (moduloActual) {

                case "CLIENTES":
                    resultado = clienteRepository.modificar(
                            new Cliente(registroSeleccionadoId,
                                    txtRut.getText().trim(),
                                    txtNombre.getText().trim(),
                                    txtApellido.getText().trim(),
                                    txtCorreo.getText().trim(),
                                    txtTelefono.getText().trim())
                    );
                    break;

                case "EMPLEADOS":
                    resultado = empleadoRepository.modificar(
                            new Empleado(registroSeleccionadoId,
                                    txtRut.getText().trim(),
                                    txtNombre.getText().trim(),
                                    txtApellido.getText().trim(),
                                    txtCorreo.getText().trim(),
                                    txtCargo.getText().trim())
                    );
                    break;

                case "HABITACIONES":
                    resultado = habitacionRepository.modificar(
                            new Habitacion(registroSeleccionadoId,
                                    txtNumero.getText().trim(),
                                    Integer.parseInt(txtPiso.getText().trim()),
                                    cmbEstadoHabitacion.getValue(),
                                    cmbTipoHabitacion.getValue().getIdTipo())
                    );
                    break;

                case "RESERVAS":
                    resultado = reservaRepository.modificar(
                            new Reserva(registroSeleccionadoId,
                                    dpFechaReserva.getValue(),
                                    dpFechaEntrada.getValue(),
                                    dpFechaSalida.getValue(),
                                    cmbEstadoReserva.getValue(),
                                    Double.parseDouble(txtPrecioNoche.getText().trim()),
                                    cmbCliente.getValue(),
                                    cmbHabitacion.getValue(),
                                    cmbEmpleado.getValue())
                    );
                    break;

                case "PAGOS":
                    resultado = pagoRepository.modificar(
                            new Pago(registroSeleccionadoId,
                                    dpFechaPago.getValue(),
                                    Double.parseDouble(txtMonto.getText().trim()),
                                    cmbMetodoPago.getValue(),
                                    cmbEstadoPago.getValue(),
                                    cmbReserva.getValue())
                    );
                    break;

                default:
                    return;
            }

            if (resultado) {
                mostrarMensaje(Alert.AlertType.INFORMATION,
                        "Registro actualizado",
                        "Los datos fueron modificados correctamente.");
                actualizarVista();
                limpiarFormulario();
            } else {
                mostrarMensaje(Alert.AlertType.WARNING,
                        "Sin cambios",
                        "No se pudo actualizar el registro.");
            }

        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // ELIMINAR
    // =====================================================

    @FXML
    private void eliminarRegistro() {

        if (registroSeleccionadoId <= 0) {
            mostrarMensaje(Alert.AlertType.WARNING,
                    "Selecciona un registro",
                    "Debes seleccionar un registro de la tabla.");
            return;
        }

        if (!confirmarEliminacion("el registro seleccionado")) {
            return;
        }

        try {
            boolean resultado = false;

            switch (moduloActual) {

                case "CLIENTES":
                    resultado = clienteRepository.eliminar(registroSeleccionadoId);
                    break;

                case "EMPLEADOS":
                    resultado = empleadoRepository.eliminar(registroSeleccionadoId);
                    break;

                case "HABITACIONES":
                    resultado = habitacionRepository.eliminar(registroSeleccionadoId);
                    break;

                case "RESERVAS":
                    resultado = reservaRepository.eliminar(registroSeleccionadoId);
                    break;

                case "PAGOS":
                    resultado = pagoRepository.eliminar(registroSeleccionadoId);
                    break;

                default:
                    return;
            }

            if (resultado) {
                mostrarMensaje(Alert.AlertType.INFORMATION,
                        "Registro eliminado",
                        "El registro fue eliminado correctamente.");
                actualizarVista();
                limpiarFormulario();
            } else {
                mostrarMensaje(Alert.AlertType.WARNING,
                        "Sin cambios",
                        "No se pudo eliminar el registro.");
            }

        } catch (Exception e) {
            mostrarError(e);
        }
    }

    // =====================================================
    // LIMPIAR FORMULARIO
    // =====================================================

    @FXML
    private void limpiarFormulario() {
        limpiarCampos();
        tablaDatos.getSelectionModel().clearSelection();
        registroSeleccionadoId = 0;
    }

    private void limpiarCampos() {

        if (txtRut != null) txtRut.clear();
        if (txtNombre != null) txtNombre.clear();
        if (txtApellido != null) txtApellido.clear();
        if (txtCorreo != null) txtCorreo.clear();
        if (txtTelefono != null) txtTelefono.clear();
        if (txtCargo != null) txtCargo.clear();

        if (txtNumero != null) txtNumero.clear();
        if (txtPiso != null) txtPiso.clear();
        if (txtPrecioNoche != null) txtPrecioNoche.clear();
        if (txtMonto != null) txtMonto.clear();

        if (cmbEstadoHabitacion != null) cmbEstadoHabitacion.setValue(null);
        if (cmbTipoHabitacion != null) cmbTipoHabitacion.setValue(null);

        if (dpFechaReserva != null) dpFechaReserva.setValue(null);
        if (dpFechaEntrada != null) dpFechaEntrada.setValue(null);
        if (dpFechaSalida != null) dpFechaSalida.setValue(null);

        if (cmbEstadoReserva != null) cmbEstadoReserva.setValue(null);
        if (cmbCliente != null) cmbCliente.setValue(null);
        if (cmbHabitacion != null) cmbHabitacion.setValue(null);
        if (cmbEmpleado != null) cmbEmpleado.setValue(null);

        if (dpFechaPago != null) dpFechaPago.setValue(null);
        if (cmbMetodoPago != null) cmbMetodoPago.setValue(null);
        if (cmbEstadoPago != null) cmbEstadoPago.setValue(null);
        if (cmbReserva != null) cmbReserva.setValue(null);
    }
}




