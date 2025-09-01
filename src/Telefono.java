import java.util.ArrayList;

public class Telefono {
     private String numero;
     private ArrayList<DirectorioTel> dic=new ArrayList<>();
    public Telefono() {
    }
    public Telefono(String numero) {
        this.numero = numero;
    }
    public String getNumero() {
        return numero;
    }

    public ArrayList<DirectorioTel> getDic() {
        return dic;
    }
}
