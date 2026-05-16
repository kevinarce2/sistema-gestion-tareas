package ui;

import model.Tarea;
import model.Usuario;
import model.enums.EstadoTarea;
import model.enums.Prioridad;
import model.enums.Rol;
import java.time.LocalDate;
import java.util.*;

public class MenuPrincipal {

    private final Map<String, Usuario> usuarios = new LinkedHashMap<>();
    private final Map<String, Tarea>   tareas   = new LinkedHashMap<>();
    private Usuario sesionActual;
    private final Scanner scanner = new Scanner(System.in);

    public MenuPrincipal() {
        cargarDemostracion();
    }

    private void cargarDemostracion() {
        registrarUsuario("Kevin Arce",     "kevin@demo.com",    "admin123");
        registrarUsuario("Ronal Sangay",   "ronal@demo.com",    "pass123");
        registrarUsuario("Cristhian Diaz", "cristhian@demo.com","pass123");

        Tarea t1 = crearTarea("Disenar diagrama de clases",  "UML del sistema",           LocalDate.now().plusDays(3),  Prioridad.ALTA);
        Tarea t2 = crearTarea("Implementar modulo usuarios", "CRUD con roles",            LocalDate.now().plusDays(7),  Prioridad.ALTA);
        Tarea t3 = crearTarea("Modulo de tareas CRUD",       "Crear, editar, eliminar",   LocalDate.now().plusDays(10), Prioridad.MEDIA);
        Tarea t4 = crearTarea("Generar tablero Kanban",      "Vista por estados",         LocalDate.now().plusDays(14), Prioridad.MEDIA);
        Tarea t5 = crearTarea("Documentar el proyecto",      "README y comentarios",      LocalDate.now().plusDays(20), Prioridad.BAJA);

        t1.setEstado(EstadoTarea.COMPLETADA);
        t2.setEstado(EstadoTarea.EN_PROGRESO);
        t3.setEstado(EstadoTarea.EN_PROGRESO);

        System.out.println("Datos de demo cargados.");
        System.out.println("  kevin@demo.com     /  admin123");
        System.out.println("  ronal@demo.com     /  pass123");
        System.out.println("  cristhian@demo.com /  pass123");
        System.out.println();
    }

    // ── Arranque ──────────────────────────────────────────────────────────

    public void iniciar() {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║    SISTEMA DE GESTIÓN DE TAREAS - v1.0   ║");
        System.out.println("║        Técnicas de POO - Grupo 14        ║");
        System.out.println("╚═══════════════════════════════════════════╝");

        boolean ejecutando = true;
        while (ejecutando) {
            if (sesionActual == null) {
                ejecutando = menuAcceso();
            } else {
                ejecutando = menuPrincipal();
            }
        }
        System.out.println("\n¡Hasta luego!");
        scanner.close();
    }

    // ── Acceso ────────────────────────────────────────────────────────────

    private boolean menuAcceso() {
        System.out.println("\n=== ACCESO ===");
        System.out.println("1. Iniciar sesion");
        System.out.println("2. Registrarse");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
        switch (scanner.nextLine().trim()) {
            case "1" -> accionLogin();
            case "2" -> accionRegistro();
            case "0" -> { return false; }
            default  -> System.out.println("  Opcion invalida.");
        }
        return true;
    }

    private void accionLogin() {
        System.out.print("  Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("  Contrasena: ");
        String pass = scanner.nextLine().trim();

        Optional<Usuario> encontrado = usuarios.values().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.verificarPassword(pass))
                .findFirst();

        if (encontrado.isPresent()) {
            sesionActual = encontrado.get();
            System.out.println("  Bienvenido, " + sesionActual.getNombre() + "!");
        } else {
            System.out.println("  Email o contrasena incorrectos.");
        }
    }

    private void accionRegistro() {
        System.out.print("  Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("  Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("  Contrasena (min. 6 caracteres): ");
        String pass = scanner.nextLine().trim();

        boolean emailOcupado = usuarios.values().stream()
                .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));

        if (emailOcupado) {
            System.out.println("  Ya existe una cuenta con ese email.");
        } else if (pass.length() < 6) {
            System.out.println("  La contrasena debe tener al menos 6 caracteres.");
        } else {
            registrarUsuario(nombre, email, pass);
            System.out.println("  Cuenta creada. Ya puedes iniciar sesion.");
        }
    }

    // ── Menú principal ────────────────────────────────────────────────────

    private boolean menuPrincipal() {
        System.out.println("\n=== MENU PRINCIPAL [" + sesionActual.getNombre() + "] ===");
        System.out.println("1. Gestion de tareas");
        System.out.println("2. Visualizacion");
        System.out.println("0. Cerrar sesion");
        System.out.print("Opcion: ");
        switch (scanner.nextLine().trim()) {
            case "1" -> menuTareas();
            case "2" -> menuVisualizacion();
            case "0" -> { sesionActual = null; System.out.println("  Sesion cerrada."); }
            default  -> System.out.println("  Opcion invalida.");
        }
        return true;
    }

    // ── Gestión de tareas ─────────────────────────────────────────────────

    private void menuTareas() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- GESTION DE TAREAS ---");
            System.out.println("1. Listar tareas");
            System.out.println("2. Crear tarea");
            System.out.println("3. Editar tarea");
            System.out.println("4. Cambiar estado");
            System.out.println("5. Asignarme una tarea");
            System.out.println("6. Eliminar tarea");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            switch (scanner.nextLine().trim()) {
                case "1" -> listarTareas();
                case "2" -> nuevaTarea();
                case "3" -> editarTarea();
                case "4" -> cambiarEstado();
                case "5" -> asignarme();
                case "6" -> eliminarTarea();
                case "0" -> continuar = false;
                default  -> System.out.println("  Opcion invalida.");
            }
        }
    }

    private void listarTareas() {
        if (tareas.isEmpty()) { System.out.println("  No hay tareas."); return; }
        System.out.println("\n  ID       | Titulo                    | Estado       | Prior. | Asignado");
        System.out.println("  " + "-".repeat(75));
        tareas.values().forEach(t -> System.out.println("  " + t));
    }

    private void nuevaTarea() {
        System.out.print("  Titulo: ");
        String titulo = scanner.nextLine().trim();
        if (titulo.isBlank()) { System.out.println("  El titulo no puede estar vacio."); return; }

        System.out.print("  Descripcion: ");
        String desc = scanner.nextLine().trim();

        System.out.print("  Fecha fin (YYYY-MM-DD) [Enter = sin fecha]: ");
        String ff = scanner.nextLine().trim();

        Prioridad prioridad = pedirPrioridad();

        try {
            LocalDate fechaFin = ff.isBlank() ? null : LocalDate.parse(ff);
            Tarea t = crearTarea(titulo, desc, fechaFin, prioridad);
            System.out.println("  Tarea creada con ID: " + t.getId().substring(0, 8));
        } catch (Exception e) {
            System.out.println("  Fecha invalida. Usa el formato YYYY-MM-DD.");
        }
    }

    private void editarTarea() {
        Tarea t = pedirTarea();
        if (t == null) return;

        System.out.print("  Nuevo titulo [Enter para mantener]: ");
        String titulo = scanner.nextLine().trim();

        System.out.print("  Nueva descripcion [Enter para mantener]: ");
        String desc = scanner.nextLine().trim();

        System.out.print("  Nueva fecha fin (YYYY-MM-DD) [Enter para mantener]: ");
        String ff = scanner.nextLine().trim();

        System.out.println("  Prioridad: 1=Alta  2=Media  3=Baja  [Enter para mantener]");
        System.out.print("  Opcion: ");
        String pOp = scanner.nextLine().trim();

        if (!titulo.isBlank()) t.setTitulo(titulo);
        if (!desc.isBlank())   t.setDescripcion(desc);
        if (!ff.isBlank()) {
            try { t.setFechaFin(LocalDate.parse(ff)); }
            catch (Exception e) { System.out.println("  Fecha invalida, no se actualizo."); }
        }
        switch (pOp) {
            case "1" -> t.setPrioridad(Prioridad.ALTA);
            case "2" -> t.setPrioridad(Prioridad.MEDIA);
            case "3" -> t.setPrioridad(Prioridad.BAJA);
        }
        System.out.println("  Tarea actualizada.");
    }

    private void cambiarEstado() {
        Tarea t = pedirTarea();
        if (t == null) return;
        System.out.println("  1=Pendiente  2=En Progreso  3=Completada  4=Cancelada");
        System.out.print("  Opcion: ");
        switch (scanner.nextLine().trim()) {
            case "1" -> t.setEstado(EstadoTarea.PENDIENTE);
            case "2" -> t.setEstado(EstadoTarea.EN_PROGRESO);
            case "3" -> t.setEstado(EstadoTarea.COMPLETADA);
            case "4" -> t.setEstado(EstadoTarea.CANCELADA);
            default  -> { System.out.println("  Opcion invalida."); return; }
        }
        System.out.println("  Estado actualizado.");
    }

    private void asignarme() {
        Tarea t = pedirTarea();
        if (t == null) return;
        t.setUsuarioAsignado(sesionActual);
        System.out.println("  Tarea asignada a " + sesionActual.getNombre() + ".");
    }

    private void eliminarTarea() {
        Tarea t = pedirTarea();
        if (t == null) return;
        System.out.print("  Confirmar eliminacion (s/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("s")) {
            tareas.remove(t.getId());
            System.out.println("  Tarea eliminada.");
        }
    }

    // ── Visualización ─────────────────────────────────────────────────────

    private void menuVisualizacion() {
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- VISUALIZACION ---");
            System.out.println("1. Tablero Kanban");
            System.out.println("2. Lista por fecha de vencimiento");
            System.out.println("0. Volver");
            System.out.print("Opcion: ");
            switch (scanner.nextLine().trim()) {
                case "1" -> mostrarKanban();
                case "2" -> mostrarPorFecha();
                case "0" -> continuar = false;
                default  -> System.out.println("  Opcion invalida.");
            }
        }
    }

    private void mostrarKanban() {
        List<Tarea> pendientes  = porEstado(EstadoTarea.PENDIENTE);
        List<Tarea> enProgreso  = porEstado(EstadoTarea.EN_PROGRESO);
        List<Tarea> completadas = porEstado(EstadoTarea.COMPLETADA);

        int filas = Math.max(Math.max(pendientes.size(), enProgreso.size()), completadas.size());

        System.out.println();
        System.out.printf("  %-22s | %-22s | %-22s%n", "PENDIENTE", "EN PROGRESO", "COMPLETADA");
        System.out.println("  " + "-".repeat(71));
        for (int i = 0; i < Math.max(filas, 1); i++) {
            String p = i < pendientes.size()  ? truncar(pendientes.get(i).getTitulo(), 22)  : "";
            String e = i < enProgreso.size()  ? truncar(enProgreso.get(i).getTitulo(), 22)  : "";
            String c = i < completadas.size() ? truncar(completadas.get(i).getTitulo(), 22) : "";
            System.out.printf("  %-22s | %-22s | %-22s%n", p, e, c);
        }
        System.out.printf("%n  Total: %d tarea(s)%n", tareas.size());
    }

    private void mostrarPorFecha() {
        if (tareas.isEmpty()) { System.out.println("  No hay tareas."); return; }
        System.out.println("\n  Fecha fin   | Titulo                    | Estado       | Prioridad");
        System.out.println("  " + "-".repeat(65));
        tareas.values().stream()
              .sorted((a, b) -> {
                  if (a.getFechaFin() == null) return 1;
                  if (b.getFechaFin() == null) return -1;
                  return a.getFechaFin().compareTo(b.getFechaFin());
              })
              .forEach(t -> System.out.printf("  %-12s | %-25s | %-12s | %s%n",
                      t.getFechaFin() != null ? t.getFechaFin() : "Sin fecha",
                      truncar(t.getTitulo(), 25), t.getEstado(), t.getPrioridad()));
    }

    // ── Helpers ───────────────────────────────────────────────────────────

    private Usuario registrarUsuario(String nombre, String email, String password) {
        Usuario u = new Usuario(nombre, email, password, Rol.USUARIO);
        usuarios.put(u.getId(), u);
        return u;
    }

    private Tarea crearTarea(String titulo, String descripcion, LocalDate fechaFin, Prioridad prioridad) {
        Tarea t = new Tarea(titulo, descripcion, LocalDate.now(), fechaFin, prioridad);
        tareas.put(t.getId(), t);
        return t;
    }

    private List<Tarea> porEstado(EstadoTarea estado) {
        return tareas.values().stream()
                .filter(t -> t.getEstado() == estado)
                .toList();
    }

    private Tarea pedirTarea() {
        listarTareas();
        if (tareas.isEmpty()) return null;
        System.out.print("  ID de la tarea (8 chars): ");
        String prefijo = scanner.nextLine().trim();
        Tarea encontrada = tareas.values().stream()
                .filter(t -> t.getId().startsWith(prefijo))
                .findFirst().orElse(null);
        if (encontrada == null) System.out.println("  Tarea no encontrada.");
        return encontrada;
    }

    private Prioridad pedirPrioridad() {
        System.out.println("  Prioridad: 1=Alta  2=Media  3=Baja");
        System.out.print("  Opcion [2]: ");
        return switch (scanner.nextLine().trim()) {
            case "1" -> Prioridad.ALTA;
            case "3" -> Prioridad.BAJA;
            default  -> Prioridad.MEDIA;
        };
    }

    private String truncar(String texto, int max) {
        if (texto == null || texto.isBlank()) return "";
        return texto.length() > max ? texto.substring(0, max - 1) + "…" : texto;
    }
}
