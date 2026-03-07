
import java.awt.*;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class Sustancia extends Elemento{
    protected double factorDeEvaporacion;

    public Sustancia() {
        this.factorDeEvaporacion = obtenerFactorDeEvaporacionRandom();
        super.color = obtenerColorRandom();
        this.tipo = '*';
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                factorDeEvaporacion -= 0.01;
            }
        };
        timer.schedule(task, 0, 500);
    }
    public double getFactorDeEvaporacion() {
        return factorDeEvaporacion;
    }



    public static Color obtenerColorRandom(){
        Random r = new Random();
        return new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255));
    }

    public static double obtenerFactorDeEvaporacionRandom(){
        Random r = new Random();
        return r.nextDouble(10);
    }
}
