package app;

import model.Usuario;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.logging.Level;
import java.util.logging.Logger;

public class RegistrarUsuario {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);

        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);
    }

    private static void imprimirUsuario(Usuario u) {
        System.out.println("=================================");
        System.out.println("USUARIO REGISTRADO CORRECTAMENTE");
        System.out.println("=================================");
        System.out.println("ID       : " + u.getId());
        System.out.println("Nombre   : " + u.getNombre());
        System.out.println("Apellido : " + u.getApellido());
        System.out.println("Usuario  : " + u.getUsuario());
        System.out.println("=================================");
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // OBLIGATORIO: tu primer nombre y apellido
            Usuario u = new Usuario(
                    "Peter",
                    "Santos",
                    "psantos",
                    "123456"
            );

            em.persist(u);
            em.getTransaction().commit();

            imprimirUsuario(u);

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            System.out.println("ERROR: " + e.getMessage());

        } finally {

            em.close();
            emf.close();
        }
    }
}

