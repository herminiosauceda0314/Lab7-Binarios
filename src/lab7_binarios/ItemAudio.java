/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7_binarios;

/**
 *
 * @author hermi
 */
public abstract class ItemAudio implements Reproducible{
    protected String nombre;
    protected String artista;
    protected Genero genero;

    public ItemAudio(String nombre, String artista, Genero genero) {
        this.nombre = nombre;
        this.artista = artista;
        this.genero = genero;
    }
    
    public abstract String getTipo();
}
