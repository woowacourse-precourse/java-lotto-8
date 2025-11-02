package lotto.model;

public class Calculator {
    public static String toPercentFormat(int number1, int number2, int fix){
        double percent = ((double) number1 / number2) * 100;
        return String.format("%.1f%%", MathUtils.round(percent, fix));
    }
}
