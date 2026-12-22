package EJS_HIBERNATE;

import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EJ2_ActualizacionAlumnos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session sessionLectura = sf.openSession();
        Query<EJ2_Cambio> queryCambios = sessionLectura.createQuery("FROM EJ2_Cambio", EJ2_Cambio.class);
        List<EJ2_Cambio> cambios = queryCambios.getResultList();
        sessionLectura.close();

        for (EJ2_Cambio cambio : cambios) {
            procesarCambio(sf, sc, cambio);
        }

        mostrarAlumnos(sf);

        sf.close();
        sc.close();
    }

    private static void procesarCambio(SessionFactory sf, Scanner sc, EJ2_Cambio cambio) {
        Integer matricula = cambio.getMatricula();
        String tipo = cambio.getTipo();
        Session session = null;
        Transaction tx = null;

        try {
            session = sf.openSession();
            tx = session.beginTransaction();

            EJ2_Alumno alumno = session.get(EJ2_Alumno.class, matricula);

            if (alumno == null) {
                System.out.println("El alumno con matricula " + matricula + " no existe");
                System.out.print("Quieres darlo de alta? (s o n): ");
                String respuesta = sc.nextLine();

                if (respuesta.equalsIgnoreCase("S")) {
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Nota: ");
                    Integer nota = sc.nextInt();

                    EJ2_Alumno nuevoAlumno = new EJ2_Alumno(nombre, apellido, nota);
                    session.persist(nuevoAlumno);
                    tx.commit();
                    System.out.println("Alta realizada, matricula " + matricula);
                } else {
                    tx.commit();
                    System.out.println("No se ha dado de alta la matricula " + matricula);
                }
            } else if ("BJ".equalsIgnoreCase(tipo)) {
                session.remove(alumno);
                tx.commit();
                System.out.println("Baja realizada, matricula " + matricula);
            } else if ("MD".equalsIgnoreCase(tipo)) {
                Integer incremento = cambio.getIncremento();
                int nuevaNota = alumno.getNota() + incremento;
                alumno.setNota(nuevaNota);
                tx.commit();
                System.out.println("Nota modificada, matricula " + matricula);
            } else {
                tx.commit();
                System.out.println("Tipo de cambio no valido, matricula " + matricula);
            }
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    private static void mostrarAlumnos(SessionFactory sf) {
        Session session = sf.openSession();
        Query<EJ2_Alumno> query = session.createQuery("FROM EJ2_Alumno", EJ2_Alumno.class);
        List<EJ2_Alumno> alumnos = query.getResultList();

        System.out.println("TODOS LOS ALUMNOS: ");
        for (EJ2_Alumno alumno : alumnos) {
            System.out.println(alumno);
        }

        session.close();
    }
}
