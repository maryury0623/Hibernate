package com.tuyweb.hibernate;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Clase principal que demuestra el uso de Hibernate para
 * guardar un objeto en la base de datos.
 * 
 * @author Maryury
 * @version 1.0
 * @since 2025-10-20
 */

public class Hibernate {
    
     public static void main(String[] args) {
         // Obtener la fábrica de sesiones (configurada en HibernateUtil)
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {
            // Iniciar una transacción
            transaction = session.beginTransaction();

            // Crear una instancia de la entidad Usuario
            Usuario usuario = new Usuario("Fernanda", "456");

            // Guardar la entidad en la base de datos
            session.save(usuario);

            // Commit de la transacción
            transaction.commit();

            System.out.println("Usuario guardado con éxito");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        } finally {
            // Cerrar el SessionFactory al final del programa
            HibernateUtil.shutdown();
        }
    }
}
