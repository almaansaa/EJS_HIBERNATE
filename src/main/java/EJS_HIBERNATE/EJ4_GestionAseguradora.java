package EJS_HIBERNATE;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EJ4_GestionAseguradora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- GESTION ASEGURADORA ---");
            System.out.println("1. Alta de asistencia medica");
            System.out.println("2. Listado de asistencias de un seguro");
            System.out.println("3. Actualizacion del coste de una asistencia (+5%)");
            System.out.println("4. Baja de una asistencia medica");
            System.out.println("5. Consultas");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = Integer.parseInt(scanner.nextLine());

            if (opcion == 1) {
                altaAsistencia(sf, scanner);
            } else if (opcion == 2) {
                listadoAsistenciasSeguro(sf, scanner);
            } else if (opcion == 3) {
                actualizarCoste(sf, scanner);
            } else if (opcion == 4) {
                bajaAsistencia(sf, scanner);
            } else if (opcion == 5) {
                menuConsultas(sf, scanner);
            }
        }

        sf.close();
        scanner.close();
    }

    private static void altaAsistencia(SessionFactory sf, Scanner scanner) {
        System.out.print("ID del seguro: ");
        Integer idSeguro = Integer.parseInt(scanner.nextLine());

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        EJ4_Seguro seguro = session.get(EJ4_Seguro.class, idSeguro);
        if (seguro == null) {
            System.out.println("Seguro no encontrado.");
            tx.commit();
            session.close();
            return;
        }

        System.out.print("Fecha (YYYY-MM-DD): ");
        Date fecha = Date.valueOf(scanner.nextLine());
        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();
        System.out.print("Coste: ");
        Double coste = Double.parseDouble(scanner.nextLine());

        EJ4_AsistenciaMedica asistencia = new EJ4_AsistenciaMedica(fecha, descripcion, coste, seguro);
        session.persist(asistencia);

        tx.commit();
        session.close();
        System.out.println("Asistencia registrada correctamente.");
    }

    private static void listadoAsistenciasSeguro(SessionFactory sf, Scanner scanner) {
        System.out.print("ID del seguro: ");
        Integer idSeguro = Integer.parseInt(scanner.nextLine());

        Session session = sf.openSession();
        Query<EJ4_AsistenciaMedica> query = session.createQuery(
                "FROM AsistenciaMedica a WHERE a.seguro.idSeguro = :id",
                EJ4_AsistenciaMedica.class
        );
        query.setParameter("id", idSeguro);
        List<EJ4_AsistenciaMedica> lista = query.getResultList();

        for (EJ4_AsistenciaMedica a : lista) {
            System.out.println(a);
        }
        session.close();
    }

    private static void actualizarCoste(SessionFactory sf, Scanner scanner) {
        System.out.print("ID de la asistencia: ");
        Integer id = Integer.parseInt(scanner.nextLine());

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        EJ4_AsistenciaMedica a = session.get(EJ4_AsistenciaMedica.class, id);
        if (a != null) {
            a.setCoste(a.getCoste() * 1.05);
            System.out.println("Coste actualizado.");
        } else {
            System.out.println("Asistencia no encontrada.");
        }

        tx.commit();
        session.close();
    }

    private static void bajaAsistencia(SessionFactory sf, Scanner scanner) {
        System.out.print("ID de la asistencia: ");
        Integer id = Integer.parseInt(scanner.nextLine());

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        EJ4_AsistenciaMedica a = session.get(EJ4_AsistenciaMedica.class, id);
        if (a != null) {
            session.remove(a);
            System.out.println("Asistencia eliminada.");
        } else {
            System.out.println("Asistencia no encontrada.");
        }

        tx.commit();
        session.close();
    }

    private static void menuConsultas(SessionFactory sf, Scanner scanner) {
        System.out.println("1-12 (elige consulta): ");
        int c = Integer.parseInt(scanner.nextLine());
        Session session = sf.openSession();

        if (c == 1) {
            List<EJ4_Seguro> seguros = session.createQuery("FROM EJ4_Seguro", EJ4_Seguro.class).getResultList();
            for (EJ4_Seguro s : seguros) {
                System.out.println(s);
            }
        } else if (c == 2) {
            List<Object[]> filas = session.createQuery(
                    "SELECT s.nif, s.nombre FROM Seguro s", Object[].class
            ).getResultList();
            for (Object[] fila : filas) {
                System.out.println(fila[0] + " - " + fila[1]);
            }
        } else if (c == 3) {
            List<String> nifs = session.createQuery(
                    "SELECT s.nif FROM Seguro s", String.class
            ).getResultList();
            for (String nif : nifs) {
                System.out.println(nif);
            }
        } else if (c == 4) {
            Query<String> q = session.createQuery(
                    "SELECT s.nif FROM Seguro s WHERE s.nombre = :nombre AND s.apellido1 = :ap1 AND s.apellido2 = :ap2",
                    String.class
            );
            q.setParameter("nombre", "Marcos");
            q.setParameter("ap1", "Tortosa");
            q.setParameter("ap2", "Oltra");
            System.out.println("NIF: " + q.uniqueResult());
        } else if (c == 5) {
            System.out.println("NamedQuery 'grandesGastos' definida en EJ4_AsistenciaMedica.");
        } else if (c == 6) {
            List<EJ4_AsistenciaMedica> grandes = session.createNamedQuery("grandesGastos", EJ4_AsistenciaMedica.class)
                    .getResultList();
            for (EJ4_AsistenciaMedica a : grandes) {
                System.out.println("ID: " + a.getIdAsistencia());
            }
        } else if (c == 7) {
            // Extra fuera del PDF: parámetros posicionales (?1, ?2)
            Query<Integer> q = session.createQuery(
                    "SELECT a.idAsistencia FROM AsistenciaMedica a WHERE a.coste BETWEEN ?1 AND ?2",
                    Integer.class
            );
            q.setParameter(1, 2000.0);
            q.setParameter(2, 5000.0);
            for (Integer id : q.getResultList()) {
                System.out.println("ID: " + id);
            }
        } else if (c == 8) {
            Double suma = session.createQuery("SELECT SUM(a.coste) FROM AsistenciaMedica a", Double.class)
                    .uniqueResult();
            System.out.println("Suma: " + suma);
        } else if (c == 9) {
            Double media = session.createQuery("SELECT AVG(a.coste) FROM AsistenciaMedica a", Double.class)
                    .uniqueResult();
            System.out.println("Media: " + media);
        } else if (c == 10) {
            Long total = session.createQuery("SELECT COUNT(s) FROM Seguro s", Long.class)
                    .uniqueResult();
            System.out.println("Total seguros: " + total);
        } else if (c == 11) {
            List<Object[]> filas = session.createQuery(
                    "SELECT s.idSeguro, COUNT(a) FROM Seguro s LEFT JOIN s.asistencias a GROUP BY s.idSeguro",
                    Object[].class
            ).getResultList();
            for (Object[] fila : filas) {
                System.out.println("Seguro " + fila[0] + ": " + fila[1] + " asistencias");
            }
        } else if (c == 12) {
            // Extra fuera del PDF: consulta SQL nativa
            List<Object[]> filas = session.createNativeQuery("SELECT * FROM seguro", Object[].class)
                    .getResultList();
            for (Object[] fila : filas) {
                System.out.println(fila[0] + " - " + fila[1] + " - " + fila[2]);
            }
        }

        session.close();
    }
}
