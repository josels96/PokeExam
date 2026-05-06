/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pokemon;

/**
 *
 * @author lopez
 */
public class Pokemon {

    private String nombre;
    private int vida;
    private String tipo;
    private int nivel;

    public Pokemon(String nombre, int vida, String tipo) {
        this.nombre = nombre;
        this.vida = vida;
        this.tipo = tipo;
        this.nivel = nivel;     
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }
        
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void atacar() {
        System.out.println(nombre + " usa placaje");
    }
    
}
