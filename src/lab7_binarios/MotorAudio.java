/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7_binarios;

import java.io.File;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

/**
 *
 * @author hermi
 */
public class MotorAudio {
    private MediaPlayer mediaPlayer;
    private String rutaActual = "";

    public void reproducir(String ruta) {
        try {
            File file = new File(ruta);
            
            if (!file.exists()) {
                System.err.println("Error: No se encontró el archivo en " + ruta);
                return;
            }

            if (!ruta.equals(rutaActual)) {
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                    mediaPlayer.dispose();
                }
                
                rutaActual = ruta;
                Media hit = new Media(file.toURI().toString());
                mediaPlayer = new MediaPlayer(hit);
            }

            mediaPlayer.play();
            
        } catch (Exception e) {
            System.err.println("Error crítico en MotorAudio: " + e.getMessage());
        }
    }


    public void pausar() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void detener() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }
}
