package lotto.io;

import java.util.List;

public class OutputWriter {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMessage(String message, Object... args) {
        System.out.println(String.format(message, args));
    }

    public void printLottoNumbers(List<Integer> numbers) {
        System.out.println(numbers);
    }

}
