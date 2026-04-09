/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

/**
 *
 * @author cesar
 */
public class roles {
    private int id;
    private String nombre;
    
    public roles(){} //se guarda el rol aqui en este punto esta vacio
    
    public roles(int id ,String nombre){ //aqui se arma con los atributos que le pase
    
        this.id = id;
        this.nombre = nombre;               
    }  
    
    public int getid(){return id;}
    public void setid(int id){this.id=id;} // void no puede retornar datos, recibe el dato lo guarda en id que esta en private id asi esta seguro de que no se pueda intercerptar
    public String getnombre(){return nombre;}
    public void setnombre(String nombre){this.nombre= nombre;}
    
    
}
