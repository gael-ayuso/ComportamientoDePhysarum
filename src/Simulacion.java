import java.util.*;

public class Simulacion {

    //Parametros de Entorno
    //Tamanio del ambiente donde se va a mover la particula
    //Esto servira para determinar el tamanio en píxeles
    protected int height = 500;
    protected int width = 500;
    protected int densidadPoblacion;

    //Parametros de la solucion
    protected int tamanioDifusion = 3;
    //protected float factorEvaporacion = 0.1f;


    protected float prePatronEstimulos = 0.01f;

    protected Elemento[][] ambiente = new Elemento[height][width];


    protected ArrayList<Particula> particulas = new ArrayList<>();

    public Simulacion(int densidadPoblacion) {

        this.densidadPoblacion = densidadPoblacion;

        for (int i = 0; i < densidadPoblacion; i++) {
            particulas.add(new Particula(width, height));
        }

//        for (int i = 0; i < height; i++) {
//            for (int j = 0; j < width; j++) {
//                ambiente[i][j] = new Elemento();
//            }
//        }
        for (Particula particula : particulas) {
            ambiente[particula.posicionActual.getY()][particula.posicionActual.getX()] = particula;
        }
    }


    public static void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    public void movimiento() {
//        for (Particula particula : particulas) {
//            Coordenadas posicionActual = particula.getPosicionActual();
//            int anguloActual = particula.getDireccionActual();
//            Coordenadas siguientePosicion = Coordenadas.posicionConAngulo(posicionActual.getX(), posicionActual.getY(), anguloActual, particula.getTamanioPaso());
//
//            boolean dentroDelMapa = siguientePosicion.getX() >= 0 && siguientePosicion.getX() < width &&
//                    siguientePosicion.getY() >= 0 && siguientePosicion.getY() < height;
//
//            if (dentroDelMapa && (!(ambiente[siguientePosicion.getY()][siguientePosicion.getX()] == '0')
//                    && (ambiente[siguientePosicion.getY()][siguientePosicion.getX()] == ' '
//                            || ambiente[siguientePosicion.getY()][siguientePosicion.getX()] == '*'))) {
//                ambiente[posicionActual.getY()][posicionActual.getX()] = '*';
//                particula.setPosicionActual(siguientePosicion);
//                ambiente[siguientePosicion.getY()][siguientePosicion.getX()] = '0';
//            } else {
//                particula.setDireccionActual(Coordenadas.obtenerAnguloRandom());
//            }
//        }
//    }

    public static void main(String[] args) {
        Simulacion simulacion = new Simulacion(10);
        Particula particula = new Particula(simulacion.width, simulacion.height);
        //ArrayList <Particula> particulas = new ArrayList<>();
//        for(int i = 0; i < 10; i++){
//            particulas.add(new Particula());
//        }
        do {
            clearConsole();
            simulacion.imprimirAmbiente();
            simulacion.estadoSensorial();
            simulacion.movimiento();
//            try{
//                Thread.sleep(20);
//            }catch (InterruptedException e){
//                e.printStackTrace();
//            }
        } while (true);
    }

    public void movimiento() {
        for (Particula particula : particulas) {
            Coordenadas posicionActual = particula.getPosicionActual();
            int anguloActual = particula.getDireccionActual();
            Coordenadas siguientePosicion = Coordenadas.posicionConAngulo(posicionActual.getX(), posicionActual.getY(), anguloActual, particula.getTamanioPaso());
            int siguienteX = coordenadaSegura(siguientePosicion.getX(), width);
            int siguienteY = coordenadaSegura(siguientePosicion.getY(), height);
            Coordenadas siguientePosicionSegura = new Coordenadas(siguienteX, siguienteY);

//            boolean dentroDelMapa = siguientePosicion.getX() >= 0 && siguientePosicion.getX() < width &&
//                    siguientePosicion.getY() >= 0 && siguientePosicion.getY() < height;

            if ((!(ambiente[siguientePosicionSegura.getY()][siguientePosicionSegura.getX()] instanceof Particula)
                    && (ambiente[siguientePosicionSegura.getY()][siguientePosicionSegura.getX()] == null
                            || ambiente[siguientePosicionSegura.getY()][siguientePosicionSegura.getY()] instanceof Sustancia)))
            {
                ambiente[posicionActual.getY()][posicionActual.getX()] = new Sustancia();
                particula.setPosicionActual(siguientePosicionSegura);
                ambiente[siguientePosicionSegura.getY()][siguientePosicionSegura.getX()] = particula;
            } else {
                particula.setDireccionActual(Coordenadas.obtenerAnguloRandom());
            }
        }

    }

    public void estadoSensorial() {
        for (Particula particula : particulas) {
//            int F = leerRastro(particula.distanciaSensores, 0, particula.getPosicionActual());
//            int FL = leerRastro(particula.distanciaSensores, particula.anguloSensoresLaterales, particula.getPosicionActual());
//            int FR = leerRastro(particula.distanciaSensores, particula.anguloSensoresLaterales + 270, particula.getPosicionActual());

            double F = leerRastro(particula.distanciaSensores, particula.getDireccionActual(), particula.getPosicionActual());
            double FL = leerRastro(particula.distanciaSensores, particula.anguloSensoresLaterales + particula.getDireccionActual(), particula.getPosicionActual());
            double FR = leerRastro(particula.distanciaSensores, particula.anguloSensoresLaterales + particula.getDireccionActual() - 90, particula.getPosicionActual());
            int anguloActual = particula.getDireccionActual();

            if ((F > FL) && (F > FR)) {
                //sigue su camino
                continue;
            } else if ((F < FL) && (F < FR)) {
                anguloActual += izquierdaODerecha(particula.getAnguloRotacion());
                particula.setDireccionActual(anguloActual);
            } else if (FL < FR) {
                //Rota a la derecha
                anguloActual -= particula.getAnguloRotacion();
                particula.setDireccionActual(anguloActual);

            } else if (FR < FL) {
                //Rota a la izquierda
                anguloActual += particula.getAnguloRotacion();
                particula.setDireccionActual(anguloActual);
            }else{
                continue;
            }
            particula.setDireccionActual((anguloActual % 360 + 360) % 360);
        }
    }

    private double leerRastro(int distancia, int angulo, Coordenadas posicionActual) {
        Coordenadas posicion = Coordenadas.posicionConAngulo(posicionActual.getX(), posicionActual.getY(), angulo, distancia);

        int checkX = (posicionActual.getX() + posicion.getX() % width + width) % width;
        int checkY = (posicionActual.getY() + posicion.getY() % height + height) % height;
        if (ambiente[checkY][checkX] instanceof Sustancia) {
            return ((Sustancia) ambiente[checkY][checkX]).getFactorDeEvaporacion();
        }
        return 0;
    }

    private int izquierdaODerecha(int anguloRotacion) {
        int n = new Random().nextInt(2);
        if (n == 0) {
            return anguloRotacion;
        } else {
            return anguloRotacion + 270;
        }
    }

    public void imprimirAmbiente() {
        //System.out.println("Angulo actual: " + anguloActual + " | Posicion: (" + posicionActual.getX() + "," + posicionActual.getY() + ")");

        System.out.println("Numero de agentes: " + particulas.size());
        for (int i = 0; i < height; i++) {
            System.out.print("|");
            for (int j = 0; j < width; j++) {
                System.out.print(ambiente[i][j]);
            }
            System.out.println("|");
        }
        System.out.println("----------------------------------------");
    }

    private int coordenadaSegura(int valor, int maximo) {
        return (valor % maximo + maximo) % maximo;
    }
}
