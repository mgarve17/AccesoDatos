/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biblioteca.dao;

import com.biblioteca.modelo.Libro;
import java.util.List;

/**
 *
 * @author usuario
 */
public class LibroDAO {
    
    public void insertar(Libro libro){}
    public Libro buscarPorId(Long id){
        return null;
    }
    public List<Libro> listarTodos(){
        return null;
    }
    
    public List<Libro>buscarPorAutor(String autor){
        return null;
    }
    
    public boolean prestar(Long id){
        return false;
    }
    
    public boolean devolver(Long id){
        return false;
    }
    
    public boolean eliminar(Long id){
        return false;
    }
    
}
