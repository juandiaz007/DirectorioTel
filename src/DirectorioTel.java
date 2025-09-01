public class DirectorioTel {
        Usuario w;
        Telefono t;
        long id;

    public DirectorioTel(Usuario w, Telefono t, long id) {
        this.w = w;
        this.t = t;
        this.id = id;
        this.w.getDic().add(this);
        this.t.getDic().add(this);

    }
}
