/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7_binarios;

/**
 *
 * @author hermi
 */
public class Cancion extends ItemAudio {
    private String ruta;
    private String rutaImagen;
    
    public static final int TAM_CHAR = 50;
    public static final int TAM_RUTA = 150; 
    public static final int TAM_REGISTRO = (50 * 2) + (50 * 2) + (150 * 2) + (150 * 2) + 4; 
    
    private static MotorAudio motor = new MotorAudio();
    
    public Cancion(String nombre, String artista, Genero genero, String ruta, String rutaImagen) {
        super(nombre, artista, genero);
        this.ruta = ruta;
        this.rutaImagen = rutaImagen;
    }
    
    @Override
    public void play(){
        if (ruta != null && !ruta.isEmpty()) {
            motor.reproducir(this.ruta.trim());
        }
    }
    
    @Override
    public void pause(){
        motor.pausar();
    }
    
    @Override
    public void stop(){
        motor.detener();
    }
    
    @Override
    public String getTipo(){
        return "Musical";
    }

    public String getRuta() {
        return ruta;
    }

    public String getNombre() {
        return nombre;
    }

    public String getArtista() {
        return artista;
    }

    public Genero getGenero() {
        return genero;
    }
    
    public String getRutaImagen() {
        return rutaImagen;
    }

    
    @Override
    public String toString() {
        String n = (nombre != null) ? nombre.trim() : "Sin Nombre";
        String a = (artista != null) ? artista.trim() : "Desconocido";
        
        return n + " - " + a;
    }
}