package run;

import entities.Autor;
import services.dao.MyDao;
import services.interfaces.ICRUD;

public class Main {
    public static final ICRUD dao = new MyDao();

    public static void insertarAutor(){
        Autor a = new Autor();
        a.setNombre("Juan");
        a.setNacionalidad("Argentina");
        dao.insert (a);

        Autor r = new Autor();
        r.setNombre("Maria");
        r.setNacionalidad("Argentina");
        dao.insert (r);
    }
    public static void ListarAutor(){
        Autor a = new Autor();
        a.setNombre("Juan");
        a.setNacionalidad("Argentina");
        dao.update (a);
    }

    public  static void editarAutor(){
        Autor a = new Autor();
        a = dao.findById(1, Autor.class);
        a.setNacionalidad("Argentina");
        dao.update (a);

    }

    public static void eliminarAutor(){
        Autor a = new Autor();
        a = dao.findById(2, Autor.class);
        dao.delete (a);
    }
    public static void main(String[] args) {
        insertarAutor();
        ListarAutor();
        editarAutor();
        eliminarAutor();
    }
}
