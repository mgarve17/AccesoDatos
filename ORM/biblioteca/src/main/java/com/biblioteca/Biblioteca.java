/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.biblioteca;

import com.biblioteca.modelo.Libro;
import com.biblioteca.util.JPAUtil;
import jakarta.persistence.EntityManager;

/**
 *
 * @author usuario
 */
public class Biblioteca {

    public static void main(String[] args) {
        
        
        EntityManager em = JPAUtil.getEntityManager();
        
        //insertar libros
        Libro libro1 = new Libro("La Regenta","Leopoldo Alas",3);
        Libro libro2 = new Libro("Niebla","Miguel de Unamuno",2);
        
        em.getTransaction().begin();
        em.persist(libro1);
        em.persist(libro2);
        em.getTransaction().commit();
        
        em.close();
    }
}
