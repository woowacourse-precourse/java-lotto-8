package lotto.model;

public class MathUtils {
    public static double round(double number, int fix){
        double pow = Math.pow(10, fix);
        return Math.round(number * pow) / pow;
    }
}
