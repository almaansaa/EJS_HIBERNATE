package EJS_HIBERNATE;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EJ3_CalculoRetenciones {

    public static void main(String[] args) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        insertarRetenciones(sf);
        actualizarSalariosNetos(sf);
        mostrarRetenciones(sf);

        sf.close();
    }

    private static void insertarRetenciones(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Query<EJ3_Empleado> query = session.createQuery(
                "FROM EJ3_Empleado e JOIN e.departamento",
                EJ3_Empleado.class
        );
        List<EJ3_Empleado> empleados = query.getResultList();

        for (EJ3_Empleado emp : empleados) {
            double bruto = emp.getSalario();
            double porcentaje;

            if (bruto < 1500) {
                porcentaje = 0.10;
            } else if (bruto < 2500) {
                porcentaje = 0.15;
            } else {
                porcentaje = 0.20;
            }

            double retencion = bruto * porcentaje;
            double neto = bruto - retencion;

            EJ3_Retencion r = new EJ3_Retencion(
                    emp.getNombre(),
                    emp.getDepartamento().getNombre(),
                    bruto,
                    retencion,
                    neto
            );
            session.persist(r);
        }

        tx.commit();
        session.close();
    }

    private static void actualizarSalariosNetos(SessionFactory sf) {
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Query<?> q1 = session.createQuery(
                "UPDATE EJ3_Retencion SET salarioNeto = :nuevoNeto WHERE salarioNeto < :limite"
        );
        q1.setParameter("nuevoNeto", 1000.0);
        q1.setParameter("limite", 750.0);
        q1.executeUpdate();

        Query<?> q2 = session.createQuery(
                "UPDATE EJ3_Retencion SET salarioNeto = :nuevoNeto WHERE salarioNeto >= :minimo AND salarioNeto < :maximo"
        );
        q2.setParameter("nuevoNeto", 2300.0);
        q2.setParameter("minimo", 750.0);
        q2.setParameter("maximo", 2200.0);
        q2.executeUpdate();

        Query<?> q3 = session.createQuery(
                "UPDATE EJ3_Retencion SET salarioNeto = :nuevoNeto WHERE salarioNeto >= :minimo AND salarioNeto < :maximo"
        );
        q3.setParameter("nuevoNeto", 3300.0);
        q3.setParameter("minimo", 2200.0);
        q3.setParameter("maximo", 3200.0);
        q3.executeUpdate();

        tx.commit();
        session.close();
    }

    private static void mostrarRetenciones(SessionFactory sf) {
        Session session = sf.openSession();
        Query<EJ3_Retencion> query = session.createQuery("FROM EJ3_Retencion", EJ3_Retencion.class);
        List<EJ3_Retencion> lista = query.getResultList();

        System.out.println("RETENCIONES ACTUALIZADAS:");
        for (EJ3_Retencion r : lista) {
            System.out.println(r);
        }

        session.close();
    }
}
