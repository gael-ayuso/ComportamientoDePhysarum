import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Visualizador extends JPanel {

    private Simulacion simulacion;
    private BufferedImage imagenCanvas;

    private int escala = 5;

    public Visualizador(Simulacion sim) {
        this.simulacion = sim;
        this.imagenCanvas = new BufferedImage(sim.width, sim.height, BufferedImage.TYPE_INT_RGB);
        this.setPreferredSize(new Dimension(sim.width * escala, sim.height * escala));


        Timer timer = new Timer(30, e -> {
            simulacion.estadoSensorial();
            simulacion.movimiento();
            actualizarImagen();
            repaint();
        });
        timer.start();
    }

    private void actualizarImagen() {
        for (int y = 0; y < simulacion.height; y++) {
            for (int x = 0; x < simulacion.width; x++) {
                Elemento celda = simulacion.ambiente[y][x];

                Color color;
                if (celda instanceof Particula) {
                    color = celda.color; // Agente
                } else if (celda instanceof Sustancia) {
                    if(((Sustancia) celda).getFactorDeEvaporacion() > 0.01f){
                        color = celda.color;  // Rastro químico
                    }else{
                        simulacion.ambiente[y][x] = null;
                        color = Color.BLACK;
                    }
                } else {
                    color = Color.BLACK; // Vacío (Negro)
                }

                imagenCanvas.setRGB(x, y, color.getRGB());
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(imagenCanvas, 0, 0, getWidth(), getHeight(), null);
    }

    public static void main(String[] args) {
        Simulacion sim = new Simulacion(10);

        // Configuramos la ventana de Windows
        JFrame ventana = new JFrame("Simulación Physarum");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.add(new Visualizador(sim));
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
