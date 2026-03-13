/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7_binarios;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;

/**
 *
 * @author hermi
 */
public class GestorArchivo {
    private File archivo;

    public GestorArchivo(String ruta) {
        this.archivo = new File(ruta);
    }

    public void agregar(Cancion c) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "rw")) {
            raf.seek(archivo.length()); // Usar archivo.length() es más seguro

            StringBuilder sbNombre = new StringBuilder(c.getNombre() == null ? "" : c.getNombre());
            sbNombre.setLength(Cancion.TAM_CHAR);
            raf.writeChars(sbNombre.toString());

            StringBuilder sbArtista = new StringBuilder(c.getArtista() == null ? "" : c.getArtista());
            sbArtista.setLength(Cancion.TAM_CHAR);
            raf.writeChars(sbArtista.toString());

            StringBuilder sbRuta = new StringBuilder(c.getRuta() == null ? "" : c.getRuta());
            sbRuta.setLength(Cancion.TAM_RUTA);
            raf.writeChars(sbRuta.toString());

            StringBuilder sbRutaImg = new StringBuilder(c.getRutaImagen() == null ? "" : c.getRutaImagen());
            sbRutaImg.setLength(Cancion.TAM_RUTA);
            raf.writeChars(sbRutaImg.toString());

            raf.writeInt(c.getGenero().ordinal());
        }
    }

    public ArrayList<Cancion> listarTodas() throws IOException {
        ArrayList<Cancion> lista = new ArrayList<>();
        if (!archivo.exists() || archivo.length() < Cancion.TAM_REGISTRO) return lista;

        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            raf.seek(0);
            while (raf.getFilePointer() + Cancion.TAM_REGISTRO <= raf.length()) {

                char[] cNombre = new char[Cancion.TAM_CHAR];
                for (int i = 0; i < Cancion.TAM_CHAR; i++) cNombre[i] = raf.readChar();
                String nombre = new String(cNombre).trim();

                char[] cArtista = new char[Cancion.TAM_CHAR];
                for (int i = 0; i < Cancion.TAM_CHAR; i++) cArtista[i] = raf.readChar();
                String artista = new String(cArtista).trim();

                char[] cRuta = new char[Cancion.TAM_RUTA];
                for (int i = 0; i < Cancion.TAM_RUTA; i++) cRuta[i] = raf.readChar();
                String ruta = new String(cRuta).trim();

                char[] cRutaImg = new char[Cancion.TAM_RUTA];
                for (int i = 0; i < Cancion.TAM_RUTA; i++) cRutaImg[i] = raf.readChar();
                String rutaImagen = new String(cRutaImg).trim();

                int gIndice = raf.readInt();

                lista.add(new Cancion(nombre, artista, Genero.values()[gIndice], ruta, rutaImagen));
            }
        }
        return lista;
    }

    public Cancion buscarRecursivo(String nombreBuscar, long pos) throws IOException {
        try (RandomAccessFile raf = new RandomAccessFile(archivo, "r")) {
            if (pos >= raf.length()) return null;

            raf.seek(pos);

            char[] cNombre = new char[Cancion.TAM_CHAR];
            for (int i = 0; i < Cancion.TAM_CHAR; i++) cNombre[i] = raf.readChar();
            String nombreLeido = new String(cNombre).trim();

            if (nombreLeido.equalsIgnoreCase(nombreBuscar.trim())) {
                char[] cArtista = new char[Cancion.TAM_CHAR];
                for (int i = 0; i < Cancion.TAM_CHAR; i++) cArtista[i] = raf.readChar();
                String artista = new String(cArtista).trim();

                char[] cRuta = new char[Cancion.TAM_RUTA];
                for (int i = 0; i < Cancion.TAM_RUTA; i++) cRuta[i] = raf.readChar();
                String ruta = new String(cRuta).trim();

                char[] cRutaImg = new char[Cancion.TAM_RUTA];
                for (int i = 0; i < Cancion.TAM_RUTA; i++) cRutaImg[i] = raf.readChar();
                String rutaImagen = new String(cRutaImg).trim();

                int gIndice = raf.readInt();

                return new Cancion(nombreLeido, artista, Genero.values()[gIndice], ruta, rutaImagen);
            }

            return buscarRecursivo(nombreBuscar, pos + Cancion.TAM_REGISTRO);
        }
    }
}