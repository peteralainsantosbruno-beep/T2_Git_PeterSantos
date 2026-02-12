package app;

import model.Alumno;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class T1_02_PeterSantos {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {

            // JPQL: se consulta la ENTIDAD
            String jpql = "SELECT a FROM Alumno a ORDER BY a.id";

            List<Alumno> lista = em.createQuery(jpql, Alumno.class)
                                   .getResultList();

            System.out.println("=================================");
            System.out.println("LISTADO DE ALUMNOS");
            System.out.println("=================================");

            for (Alumno a : lista) {
                System.out.println("ID       : " + a.getId());
                System.out.println("Nombre   : " + a.getNombre());
                System.out.println("Apellido : " + a.getApellido());
                System.out.println("Carrera  : " + a.getCarrera());
                System.out.println("---------------------------------");
            }

            System.out.println("Total registros: " + lista.size());

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }
}
