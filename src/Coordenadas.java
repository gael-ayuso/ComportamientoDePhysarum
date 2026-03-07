import java.util.Random;

public class Coordenadas {
    private int x;
    private int y;

    public Coordenadas(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static Coordenadas posicionConAngulo(int x, int y, int angulo, int distancia) {
        int x1 = x + ((int) Math.round(Math.cos(Math.toRadians(angulo))) * distancia);
        int y1 = y + ((int) Math.round(Math.sin(Math.toRadians(angulo))) * distancia);
        return new Coordenadas(x1, y1);
    }

    public static Coordenadas obtenerPosicionRandom(int limiteAncho, int limiteAlto) {
        Random r = new Random();
        return new Coordenadas(r.nextInt(0, limiteAncho), r.nextInt(0, limiteAlto));
    }

    public static int obtenerAnguloRandom() {
        return (int) (Math.random() * 360);
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
