import java.awt.*;

public class Particula extends Elemento {
    //Parametros del Agente
    protected int anguloSensoresLaterales = 45;
    protected int anguloRotacion = 45;
    protected int distanciaSensores = 9;
    protected int grosorSensor = 1;
    protected int tamanioPaso = 1;
    protected int deposicionPorPaso = 5;
    protected int probabilidadCambioRandomDireccion = 0;
    protected int umbralSensibilidad = 0;
    protected Coordenadas posicionActual;
    protected int direccionActual;

    public Particula(int width, int height) {
        posicionActual = Coordenadas.obtenerPosicionRandom(width, height);
        direccionActual = Coordenadas.obtenerAnguloRandom();
        super.color = Color.WHITE;
        super.tipo = '0';
    }

    public Coordenadas getPosicionActual() {
        return posicionActual;
    }

    public void setPosicionActual(Coordenadas posicionActual) {
        this.posicionActual = posicionActual;
    }

    public int getDireccionActual() {
        return direccionActual;
    }

    public void setDireccionActual(int direccionActual) {
        this.direccionActual = direccionActual;
    }

    public int getAnguloRotacion() {
        return anguloRotacion;
    }

    public int getTamanioPaso() {
        return tamanioPaso;
    }
}
