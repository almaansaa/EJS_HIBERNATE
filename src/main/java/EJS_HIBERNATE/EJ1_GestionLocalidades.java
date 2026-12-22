package EJS_HIBERNATE;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EJ1_GestionLocalidades {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SessionFactory sf = HibernateUtil.getSessionFactory();
        int opcion = -1;

        while (opcion != 6) {
            System.out.println("GESTION DE LOCALIDADES");
            System.out.println("1. Anadir una localidad");
            System.out.println("2. Consultar una localidad");
            System.out.println("3. Actualizar el censo");
            System.out.println("4. Eliminar una localidad");
            System.out.println("5. Mostrar todas las localidades");
            System.out.println("6. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                anadirLocalidad(sf, sc);
            } else if (opcion == 2) {
                consultarLocalidad(sf, sc);
            } else if (opcion == 3) {
                actualizarCenso(sf, sc);
            } else if (opcion == 4) {
                eliminarLocalidad(sf, sc);
            } else if (opcion == 5) {
                mostrarTodas(sf);
            } else if (opcion == 6) {
                System.out.println("Has salido");
            } else {
                System.out.println("Elige una opcion que aparezca en el menu");
            }
        }

        sf.close();
        sc.close();
    }

    private static void anadirLocalidad(SessionFactory sf, Scanner sc) {
        System.out.print("Codigo de localidad: ");
        String codLoc = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Censo: ");
        Integer censo = sc.nextInt();
        System.out.print("Habitantes: ");
        Integer habitantes = sc.nextInt();
        System.out.print("Nombre de provincia: ");
        String nomProv = sc.nextLine();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        EJ1_Localidad localidad = new EJ1_Localidad(codLoc, nombre, censo, habitantes, nomProv);
        session.persist(localidad);

        tx.commit();
        session.close();
        System.out.println("Localidad añadida");
    }

    private static void consultarLocalidad(SessionFactory sf, Scanner sc) {
        System.out.print("Codigo de localidad: ");
        String codLoc = sc.nextLine();

        Session session = sf.openSession();
        EJ1_Localidad localidad = session.get(EJ1_Localidad.class, codLoc);

        if (localidad != null) {
            System.out.println(localidad);
        } else {
            System.out.println("No existe ninguna localidad con ese codigo");
        }

        session.close();
    }

    private static void actualizarCenso(SessionFactory sf, Scanner sc) {
        System.out.print("Codigo de localidad: ");
        String codLoc = sc.nextLine();
        System.out.print("Nuevo censo: ");
        Integer nuevoCenso = sc.nextInt();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        EJ1_Localidad localidad = session.get(EJ1_Localidad.class, codLoc);
        if (localidad != null) {
            localidad.setCenso(nuevoCenso);
            System.out.println("Censo actualizado");
        } else {
            System.out.println("No existe ninguna localidad con ese codigo");
        }

        tx.commit();
        session.close();
    }

    private static void eliminarLocalidad(SessionFactory sf, Scanner sc) {
        System.out.print("Codigo de localidad: ");
        String codLoc = sc.nextLine();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        EJ1_Localidad localidad = session.get(EJ1_Localidad.class, codLoc);
        if (localidad != null) {
            session.remove(localidad);
            System.out.println("Localidad eliminada");
        } else {
            System.out.println("No existe ninguna localidad con ese codigo.");
        }

        tx.commit();
        session.close();
    }

    private static void mostrarTodas(SessionFactory sf) {
        Session session = sf.openSession();
        Query<EJ1_Localidad> query = session.createQuery("FROM EJ1_Localidad", EJ1_Localidad.class);
        List<EJ1_Localidad> localidades = query.getResultList();

        for (EJ1_Localidad localidad : localidades) {
            System.out.println(localidad);
        }

        session.close();
    }
}
