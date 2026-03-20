public class Main {
    public static void main(String[] args) {

        Usuario u = new Usuario("Leandro", "1007524545", "U1"); // se crea un usuario
        Libro l = new Libro("Cien años de soledad", "Autor Gabriel Garcia Marquez"); // se crea un libro

        Prestamo p = new Prestamo(u, l); // aqwui se crea el prestamo

        u.mostrar();
        System.out.println(); // mostrar informacion del usuario

        l.mostrar();
        System.out.println();// mostrar la informacion del libro

        p.prestarLibro();
        System.out.println(); //se realiza el prestamo

        l.mostrar();
        System.out.println();// se verifica el estado del libro

        p.devolverLibro(); // se devuelve eel libro por ultimas y quien lo devuelve
    }
}