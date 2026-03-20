public class Usuario extends Persona { // aqui se establece que la clase usuario se va a extender de persona
    private String codigo; //este sera el dato extra que se extiende de la clase persona

    public Usuario(String nombre, String documento, String codigo) {
        super(nombre, documento);
        this.codigo = codigo;
    }

    public String getCodigo() { // metodo para obtener el codigo
        return codigo;
    }

    @Override
    public void mostrar() { // aqui se aplica el polimorfismo por que se modifica el metodo de mostrar
        super.mostrar();
        System.out.println("Codigo: " + codigo);
    }
}