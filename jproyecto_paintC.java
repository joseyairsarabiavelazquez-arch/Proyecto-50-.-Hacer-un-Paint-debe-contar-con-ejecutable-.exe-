import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class jproyecto_paintC extends JFrame {

    private AreaDibujo areaDibujo;
    private int tamanoPincel = 8;
    private Color colorPincel = Color.WHITE;

    public jproyecto_paintC() {

        setTitle("jproyecto_paintC - Mi Paint");

        // Icono de la ventana
        setIconImage(crearIcono());

        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        areaDibujo = new AreaDibujo();
        add(areaDibujo, BorderLayout.CENTER);

        JPanel panelHerramientas = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 10));

        panelHerramientas.setBackground(new Color(45, 45, 45));

        JLabel etiquetaColor = new JLabel("Colores:");
        etiquetaColor.setForeground(Color.WHITE);
        panelHerramientas.add(etiquetaColor);

        // 10 colores diferentes
        agregarBotonColor(panelHerramientas, "Rojo", Color.RED);
        agregarBotonColor(panelHerramientas, "Azul", Color.BLUE);
        agregarBotonColor(panelHerramientas, "Verde", Color.GREEN);
        agregarBotonColor(panelHerramientas, "Amarillo", Color.YELLOW);
        agregarBotonColor(panelHerramientas, "Naranja", Color.ORANGE);
        agregarBotonColor(panelHerramientas, "Morado",
                new Color(160, 32, 240));
        agregarBotonColor(panelHerramientas, "Blanco", Color.WHITE);
        agregarBotonColor(panelHerramientas, "Rosa", Color.PINK);
        agregarBotonColor(panelHerramientas, "Cian", Color.CYAN);
        agregarBotonColor(panelHerramientas, "Gris", Color.GRAY);

        // Tamaño del pincel
        JLabel etiquetaTamano = new JLabel("Pincel:");
        etiquetaTamano.setForeground(Color.WHITE);
        panelHerramientas.add(etiquetaTamano);

        String[] tamanos = {"4", "8", "12", "20", "30"};

        JComboBox<String> comboTamano =
                new JComboBox<>(tamanos);

        comboTamano.setSelectedItem("8");

        comboTamano.addActionListener(e -> {
            tamanoPincel = Integer.parseInt(
                    (String) comboTamano.getSelectedItem());
        });

        panelHerramientas.add(comboTamano);

        // Botón borrador
        JButton botonBorrador = new JButton("Borrador");

        botonBorrador.addActionListener(e -> {
            colorPincel = Color.BLACK;
        });

        panelHerramientas.add(botonBorrador);

        // Botón limpiar
        JButton botonLimpiar = new JButton("Limpiar");

        botonLimpiar.addActionListener(e -> {
            areaDibujo.limpiar();
        });

        panelHerramientas.add(botonLimpiar);

        // Botón guardar imagen
        JButton botonGuardar = new JButton("Guardar PNG");

        botonGuardar.addActionListener(e -> {
            guardarImagen();
        });

        panelHerramientas.add(botonGuardar);

        // Botón de créditos
        JButton botonCreditos = new JButton("Créditos");

        botonCreditos.addActionListener(e -> {
            mostrarCreditos();
        });

        panelHerramientas.add(botonCreditos);

        add(panelHerramientas, BorderLayout.NORTH);

        JLabel etiquetaEstado = new JLabel(
                " Fondo negro | Selecciona un color y dibuja con el mouse ");

        etiquetaEstado.setForeground(Color.WHITE);
        etiquetaEstado.setBackground(new Color(45, 45, 45));
        etiquetaEstado.setOpaque(true);

        add(etiquetaEstado, BorderLayout.SOUTH);
    }

    // Crear icono personalizado
    private Image crearIcono() {

        int tamaño = 64;

        BufferedImage imagen = new BufferedImage(
                tamaño,
                tamaño,
                BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D g = imagen.createGraphics();

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Fondo del icono
        g.setColor(new Color(35, 35, 35));
        g.fillRoundRect(0, 0, 64, 64, 15, 15);

        // Paleta de pintura
        g.setColor(Color.WHITE);
        g.fillOval(8, 10, 48, 44);

        // Colores de la paleta
        g.setColor(Color.RED);
        g.fillOval(16, 17, 10, 10);

        g.setColor(Color.BLUE);
        g.fillOval(30, 15, 10, 10);

        g.setColor(Color.GREEN);
        g.fillOval(40, 25, 10, 10);

        g.setColor(Color.YELLOW);
        g.fillOval(35, 39, 10, 10);

        g.setColor(Color.ORANGE);
        g.fillOval(19, 38, 10, 10);

        // Agujero de la paleta
        g.setColor(new Color(35, 35, 35));
        g.fillOval(27, 27, 12, 12);

        g.dispose();

        return imagen;
    }

    // Mostrar créditos
    private void mostrarCreditos() {

        String mensaje =
                "jproyecto_paintC\n\n"
                        + "Proyecto: Paint en Java\n"
                        + "Lenguaje: Java\n"
                        + "Interfaz: Java Swing\n\n"
                        + "Desarrollado por:\n"
                        + "José Yair Sarabia Velázquez\n\n"
                        +"Millan Magaña Axel\n\n"
                        +"Miramar Dominguez Dante Isaias\n\n"
                        + "Proyecto escolar";

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Créditos del proyecto",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Crear botones de colores
    private void agregarBotonColor(
            JPanel panel, String nombre, Color color) {

        JButton boton = new JButton(nombre);

        boton.setBackground(color);
        boton.setForeground(esColorClaro(color)
                ? Color.BLACK : Color.WHITE);

        boton.setFocusPainted(false);

        boton.addActionListener(e -> {
            colorPincel = color;
        });

        panel.add(boton);
    }

    // Identificar colores claros
    private boolean esColorClaro(Color color) {
        return color.getRed()
                + color.getGreen()
                + color.getBlue() > 380;
    }

    // Guardar dibujo como PNG
    private void guardarImagen() {

        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Guardar dibujo");
        selector.setSelectedFile(
                new File("mi_dibujo.png"));

        int resultado = selector.showSaveDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {

            File archivo = selector.getSelectedFile();

            if (!archivo.getName().toLowerCase().endsWith(".png")) {
                archivo = new File(
                        archivo.getAbsolutePath() + ".png");
            }

            try {

                BufferedImage imagen =
                        areaDibujo.obtenerImagen();

                ImageIO.write(imagen, "png", archivo);

                JOptionPane.showMessageDialog(this,
                        "Imagen guardada correctamente:\n"
                                + archivo.getAbsolutePath());

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "No se pudo guardar la imagen:\n"
                                + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Área de dibujo
    private class AreaDibujo extends JPanel {

        private BufferedImage imagen;
        private Graphics2D grafico;

        private int xAnterior;
        private int yAnterior;

        public AreaDibujo() {

            setBackground(Color.BLACK);

            addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    asegurarImagen();
                    repaint();
                }
            });

            addMouseListener(new MouseAdapter() {

                @Override
                public void mousePressed(MouseEvent e) {

                    asegurarImagen();

                    xAnterior = e.getX();
                    yAnterior = e.getY();

                    dibujarLinea(xAnterior, yAnterior,
                            xAnterior, yAnterior);
                }
            });

            addMouseMotionListener(new MouseMotionAdapter() {

                @Override
                public void mouseDragged(MouseEvent e) {

                    dibujarLinea(xAnterior, yAnterior,
                            e.getX(), e.getY());

                    xAnterior = e.getX();
                    yAnterior = e.getY();
                }
            });
        }

        // Crear y conservar la imagen
        private void asegurarImagen() {

            int ancho = Math.max(1, getWidth());
            int alto = Math.max(1, getHeight());

            if (imagen == null) {

                imagen = new BufferedImage(
                        ancho, alto,
                        BufferedImage.TYPE_INT_RGB);

                grafico = imagen.createGraphics();

                grafico.setColor(Color.BLACK);
                grafico.fillRect(0, 0, ancho, alto);

                return;
            }

            if (imagen.getWidth() != ancho
                    || imagen.getHeight() != alto) {

                BufferedImage imagenAnterior = imagen;

                imagen = new BufferedImage(
                        ancho, alto,
                        BufferedImage.TYPE_INT_RGB);

                grafico = imagen.createGraphics();

                grafico.setColor(Color.BLACK);
                grafico.fillRect(0, 0, ancho, alto);

                grafico.drawImage(imagenAnterior, 0, 0, null);
            }
        }

        // Dibujar con el pincel
        private void dibujarLinea(
                int x1, int y1, int x2, int y2) {

            asegurarImagen();

            grafico.setColor(colorPincel);

            grafico.setStroke(new BasicStroke(
                    tamanoPincel,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));

            grafico.drawLine(x1, y1, x2, y2);

            repaint();
        }

        // Mostrar el dibujo
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            asegurarImagen();

            g.drawImage(imagen, 0, 0, null);
        }

        // Limpiar el área
        public void limpiar() {

            asegurarImagen();

            grafico.setColor(Color.BLACK);

            grafico.fillRect(
                    0, 0,
                    imagen.getWidth(),
                    imagen.getHeight());

            repaint();
        }

        // Obtener imagen para guardar
        public BufferedImage obtenerImagen() {

            asegurarImagen();

            return imagen;
        }
    }

    // Método principal
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            jproyecto_paintC ventana =
                    new jproyecto_paintC();

            ventana.setVisible(true);
        });
    }
}
