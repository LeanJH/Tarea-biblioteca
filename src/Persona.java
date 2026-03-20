public class Persona {
    private String nombre; //aqui declaro se guardas los datos basico
    private String documento;

    public Persona(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
    }

    public String getNombre() { //con este metodo se me permite obtener el nombre
        return nombre;
    }

    public String getDocumento() { //con este metodo se me permite obtener el documento
        return documento;
    }

    public void mostrar() { //y este ultimo metodo para mostrar toda la informacion
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
    }
}
