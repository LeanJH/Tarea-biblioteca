public class Prestamo {
    private Usuario usuario; // aqui se relaciona al usuario con un libro
    private Libro libro;

    public Prestamo(Usuario usuario, Libro libro) { // se instancia
        this.usuario = usuario;
        this.libro = libro;
    }

    public void prestarLibro() { // aqui se realiza el prestamo
        libro.prestar();
        System.out.println("Prestado a: " + usuario.getNombre());
    }

    public void devolverLibro() { // y aqui la devolucion
        libro.devolver();
        System.out.println("Devuelto por: " + usuario.getNombre());
    }
}