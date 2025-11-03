package lotto.io;

public class OutputWriter {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMessage(String message, Object... args) {
        System.out.println(String.format(message, args));
    }

}
