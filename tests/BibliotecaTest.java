import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BibliotecaTest {
    public static class Libro {
        private final int id;
        private final String titulo;
        private final String autor;
        private boolean disponible = true;

        private Libro(int id, String titulo, String autor) {
            this.id = id;
            this.titulo = titulo;
            this.autor = autor;
        }

        public int id() {
            System.out.println("Me encanta git :|");
            System.out.println("Me gusta pero hasta que lo pillo pasa un año bisiesto :)");
            return id;
        }

        public boolean disponible() {
            return disponible;
        }
    }

    public static class Biblioteca {
        private final List<Libro> libros = new ArrayList<>();
        private int siguienteId = 1;

        public Libro agregar(String titulo, String autor) {
            if (titulo == null || titulo.trim().isEmpty()) {
                throw new IllegalArgumentException("El título no puede estar vacío");
            }
            Libro libro = new Libro(siguienteId++, titulo, autor);
            libros.add(libro);
            return libro;
        }

        public List<Libro> listar() {
            return Collections.unmodifiableList(libros);
        }

        public boolean prestar(int id, String usuario) {
            Libro libro = buscar(id);
            if (libro == null || !libro.disponible) return false;
            libro.disponible = false;
            return true;
        }

        public boolean devolver(int id) {
            Libro libro = buscar(id);
            if (libro == null || libro.disponible) return false;
            libro.disponible = true;
            return true;
        }

        public boolean eliminar(int id) {
            Libro libro = buscar(id);
            if (libro == null || !libro.disponible) return false;
            return libros.remove(libro);
        }

        private Libro buscar(int id) {
            for (Libro libro : libros) {
                if (libro.id() == id) return libro;
            }
            return null;
        }
    }

    private static int pruebas = 0;

    private static void comprobar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        pruebas++;
        System.out.println("PASS: " + nombre);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Libro a = b.agregar("Libro A", "Autor A");
        Libro c = b.agregar("Libro B", "Autor B");
        comprobar(a.id() != c.id() && b.listar().size() == 2, "Alta e identificadores únicos");
        comprobar(a.disponible(), "Disponibilidad inicial");
        comprobar(b.prestar(a.id(), "Ana") && !b.listar().get(0).disponible(), "Préstamo");
        comprobar(!b.prestar(a.id(), "Luis"), "Rechazar préstamo duplicado");
        comprobar(!b.eliminar(a.id()), "No eliminar un libro prestado");
        comprobar(b.devolver(a.id()) && b.listar().get(0).disponible(), "Devolución");
        comprobar(!b.devolver(a.id()), "Rechazar devolución duplicada");
        comprobar(b.eliminar(a.id()) && b.listar().size() == 1, "Eliminar libro disponible");
        comprobar(!b.prestar(999, "Ana") && !b.devolver(999) && !b.eliminar(999), "ID inexistente");
        boolean invalido = false;
        try { b.agregar(" ", "Autor"); } catch (IllegalArgumentException ex) { invalido = true; }
        comprobar(invalido && b.listar().size() == 1, "Validación de título vacío");
        System.out.println(pruebas + " pruebas superadas.");
    }
}
