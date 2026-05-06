/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pokemon;

/**
 * Clase que representa a un pokemon
 *
 * @author lopez
 * @version 1.0
 */
public class Pokemon {
    /**
     * Nombre del pokemon
     */
    private String nombre;
    
    /**
     * Vida del pokemon
     */
    private int vida;
    
    /**
     * Tipo del pokemon
     */
    private String tipo;
    
    /**
     * Nivel del pokemon
     */
    private int nivel;
    
    /**
     * Constructor del pokemon
     * 
     * @param nombre Nombre del pokemon
     * @param vida Vida del pokemon
     * @param tipo Tipo del pokemon
     * @param nivel Nivel del pokemon
     */
    public Pokemon(String nombre, int vida, String tipo, int nivel) {
        this.nombre = nombre;
        this.vida = vida;
        this.tipo = tipo;
        this.nivel = nivel;     
    }
    /**
     * Devuelve el nivel
     * 
     * @return Nivel del pokemon
     */
    public int getNivel() {
        return nivel;
    }
    
    /**
     * Cambia el nivel
     * @param nivel Nivel del pokemon
     */
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
    
 /**
     * Devuelve el nombre
     * 
     * @return Nombre del pokemon
     */    
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Método que cambia el nombre
     * 
     * @param nombre Nombre del pokemon
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
     /**
     * Devuelve la vida
     * 
     * @return Vida del pokemon
     */
    public int getVida() {
        return vida;
    }
    
    /**
     * Cambia la vida
     * @param vida Vida del pokemon
     */
    public void setVida(int vida) {
        this.vida = vida;
    }
    
     /**
     * Devuelve el tipo
     * 
     * @return Tipo del pokemon
     */
    public String getTipo() {
        return tipo;
    }
    
    /**
     * Método que cambia el tipo
     * @param tipo Tipo del pokemon
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    /**
     * Método que sirve para atacar
     */
    public void atacar() {
        System.out.println(nombre + " usa placaje");
    }
    
}
