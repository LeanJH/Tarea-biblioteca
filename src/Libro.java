public class Libro {
    private String titulo;
    private String autor;       // aqui se guarda la informacion con todo lo realacionado al libro
    private boolean disponible;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true; // aqui inicio el libro como disponible
    }

    public String getTitulo() {
        return titulo;  // se devuelve el titulo
    }

    public boolean isDisponible() {
        return disponible; // se berifica si se encuentra disponible
    }

    public void prestar() { //metodo para poder prestar el libro
        if (disponible) {
            disponible = false;
            System.out.println("Libro prestado");
        } else {
            System.out.println("No disponible");
        }
    }

    public void devolver() { //metodo para devolver el libro
        disponible = true;
        System.out.println("Libro devuelto");
    }

    public void mostrar() { // aqui se muestra la informacion del libro
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Disponible: " + disponible);
    }
}