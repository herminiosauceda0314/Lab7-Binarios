/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7_binarios;

/**
 *
 * @author hermi
 */
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javafx.embed.swing.JFXPanel;

public class ReproductorGUI extends JFrame {

    private GestorArchivo gestor = new GestorArchivo(System.getProperty("user.home") + "\\Documents\\playlist_musica.bin");
    private DefaultListModel<Cancion> modelo = new DefaultListModel<>();
    private JList<Cancion> listaUI = new JList<>(modelo);
    private JLabel lblImagen = new JLabel("Seleccione una canción", SwingConstants.CENTER);

    public ReproductorGUI() {
        new JFXPanel(); 
        
        setTitle("Music Player - " + System.getProperty("user.name"));
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));

        actualizarUI();
        listaUI.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaUI.setBackground(new Color(245, 245, 245));
        listaUI.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        JScrollPane scrollLista = new JScrollPane(listaUI);
        scrollLista.setPreferredSize(new Dimension(300, 0));
        scrollLista.setBorder(BorderFactory.createTitledBorder("Mi Playlist"));
        add(scrollLista, BorderLayout.WEST);

        lblImagen.setBorder(BorderFactory.createEtchedBorder());
        lblImagen.setOpaque(true);
        lblImagen.setBackground(Color.WHITE);
        lblImagen.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblImagen, BorderLayout.CENTER);

        JPanel pControles = new JPanel(new GridLayout(2, 3, 10, 10));
        
        JButton btnAdd = new JButton("Add");
        JButton btnSelect = new JButton("Select");
        JButton btnRemove = new JButton("Eliminar");
        JButton btnPlay = new JButton("Play");
        JButton btnPause = new JButton("Pause");
        JButton btnStop = new JButton("Stop");

        btnPlay.setBackground(new Color(210, 255, 210));
        btnStop.setBackground(new Color(255, 210, 210));

        pControles.add(btnAdd); pControles.add(btnSelect); pControles.add(btnRemove);
        pControles.add(btnPlay); pControles.add(btnPause); pControles.add(btnStop);
        
        JPanel pInferior = new JPanel(new BorderLayout());
        pInferior.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        pInferior.add(pControles, BorderLayout.CENTER);
        add(pInferior, BorderLayout.SOUTH);


        btnSelect.addActionListener(e -> {
            Cancion seleccionada = listaUI.getSelectedValue();
            if (seleccionada != null) {
                String pathImagen = (seleccionada.getRutaImagen() != null) ? seleccionada.getRutaImagen().trim() : "";

                File fileImg = new File(pathImagen);

                if (!pathImagen.isEmpty() && fileImg.exists()) {
                    ImageIcon iconOriginal = new ImageIcon(pathImagen);

                    int w = lblImagen.getWidth() > 50 ? lblImagen.getWidth() : 300;
                    int h = lblImagen.getHeight() > 50 ? lblImagen.getHeight() : 300;

                    Image imgEscalada = iconOriginal.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);

                    lblImagen.setIcon(new ImageIcon(imgEscalada));
                    lblImagen.setText(""); 
                } else {
                    lblImagen.setIcon(null);
                    lblImagen.setText("Reproduciendo: " + seleccionada.getNombre().trim());
                    System.err.println("Error: No se encuentra la imagen en " + pathImagen);
                }

                lblImagen.repaint();
                lblImagen.revalidate();
            }
        });

        btnAdd.addActionListener(e -> {
            try {
                String n = JOptionPane.showInputDialog(this, "Nombre de la canción:");
                if (n == null || n.trim().isEmpty()) return;

                String a = JOptionPane.showInputDialog(this, "Nombre del artista:");
                Genero g = (Genero) JOptionPane.showInputDialog(null, "Seleccione Género", "Género", 
                        JOptionPane.QUESTION_MESSAGE, null, Genero.values(), Genero.ROCK);

                JFileChooser fcAudio = new JFileChooser();
                fcAudio.setDialogTitle("Selecciona el archivo de Audio");
                fcAudio.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("MP3 & WAV", "mp3", "wav"));

                if (fcAudio.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                    String rutaAudio = fcAudio.getSelectedFile().getAbsolutePath();

                    int respuesta = JOptionPane.showConfirmDialog(this, "¿Deseas agregar una imagen de portada?", 
                            "Agregar Imagen", JOptionPane.YES_NO_OPTION);

                    String rutaImagen = null;
                    if (respuesta == JOptionPane.YES_OPTION) {
                        JFileChooser fcImagen = new JFileChooser();
                        fcImagen.setDialogTitle("Selecciona la Imagen de Portada");
                        fcImagen.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Imágenes (JPG, PNG)", "jpg", "png", "jpeg"));

                        if (fcImagen.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                            rutaImagen = fcImagen.getSelectedFile().getAbsolutePath();
                        }
                    }

                    gestor.agregar(new Cancion(n, a, g, rutaAudio)); 

                    actualizarUI();
                    JOptionPane.showMessageDialog(this, "Canción agregada con éxito.");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnRemove.addActionListener(e -> {
            Cancion sel = listaUI.getSelectedValue();
            if (sel == null) return;

            int confirm = JOptionPane.showConfirmDialog(this, "¿Deseas eliminar a " + sel.getNombre().trim() + "?");
            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                ArrayList<Cancion> todas = gestor.listarTodas();
                String rutaArchivo = System.getProperty("user.home") + "\\Documents\\playlist_musica.bin";
                File f = new File(rutaArchivo);

                if (f.exists()) {
                    boolean borrado = f.delete(); 
                }

                for (Cancion c : todas) {
                    boolean esLaMisma = c.getNombre().trim().equalsIgnoreCase(sel.getNombre().trim()) && 
                                       c.getArtista().trim().equalsIgnoreCase(sel.getArtista().trim());

                    if (!esLaMisma) {
                        gestor.agregar(c);
                    }
                }

                actualizarUI();
                lblImagen.setText("Canción eliminada correctamente.");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
                ex.printStackTrace();
            }
        });

        btnPlay.addActionListener(e -> { 
            if(listaUI.getSelectedValue() != null) 
                listaUI.getSelectedValue().play(); 
        });
        
        btnPause.addActionListener(e -> { 
            if(listaUI.getSelectedValue() != null) 
                listaUI.getSelectedValue().pause(); 
        });
        
        btnStop.addActionListener(e -> { 
            if(listaUI.getSelectedValue() != null) 
                listaUI.getSelectedValue().stop(); 
        });

        setLocationRelativeTo(null);
    }

    private void actualizarUI() {
        try {
            if (modelo == null) {
                modelo = new DefaultListModel<>();
                listaUI.setModel(modelo);
            }
            modelo.clear();

            ArrayList<Cancion> canciones = gestor.listarTodas();

            if (canciones != null) {
                for (Cancion c : canciones) {
                    modelo.addElement(c);
                }
            }

        } catch (Exception e) {
            System.err.println("Error");
            e.printStackTrace(); 
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        
        SwingUtilities.invokeLater(() -> {
            new ReproductorGUI().setVisible(true);
        });
    }
}