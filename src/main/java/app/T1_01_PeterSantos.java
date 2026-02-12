package app;

import model.Alumno;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.logging.Level;
import java.util.logging.Logger;

public class T1_01_PeterSantos {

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
            em.getTransaction().begin();

            // ID debe existir previamente
            Alumno a = em.find(Alumno.class, 1);

            if (a != null) {

                // MODIFICAR MÍNIMO 2 CAMPOS
                // UNO con tu nombre o apellido
                a.setNombre("Peter");
                a.setCarrera("Ingeniería de Sistemas");

                em.merge(a);
                em.getTransaction().commit();

                System.out.println("=================================");
                System.out.println("ALUMNO ACTUALIZADO CORRECTAMENTE");
                System.out.println("=================================");
                System.out.println("ID       : " + a.getId());
                System.out.println("Nombre   : " + a.getNombre());
                System.out.println("Apellido : " + a.getApellido());
                System.out.println("Carrera  : " + a.getCarrera());
                System.out.println("=================================");

            } else {
                System.out.println("No se encontró el registro a actualizar.");
            }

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
