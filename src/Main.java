public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("10", "john P", "Si");
        System.out.println(usuario);
        Telefono jp=new  Telefono("3239239239", usuario);
        Telefono jp1=new  Telefono("32392332339", usuario);
        Telefono jp2=new  Telefono("45392332339", usuario);
        for(Telefono telefono:usuario.getTelefonos()){
            System.out.println(telefono.getNumero());
        }
    }
}
