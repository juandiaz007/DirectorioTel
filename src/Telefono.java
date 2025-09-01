public class Telefono {
     private String numero;
     private Usuario usuario;

    public Telefono() {
    }
    public Telefono(String numero, Usuario usuario) {
        this.numero = numero;
        this.usuario = usuario;
        this.usuario.getTelefonos().add(this);
    }
    public String getNumero() {
        return numero;
    }
}
