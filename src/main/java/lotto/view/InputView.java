package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static lotto.support.Messages.*;

public final class InputView {

    private InputView() { }

    public static int readPurchaseAmount() {
        while (true) {
            try {
                println(ASK_PURCHASE);
                String line = Console.readLine();
                return parsePositiveInt(line, ERR_NAN_PURCHASE);
            } catch (IllegalArgumentException e) {
                println(e.getMessage());
            }
        }
    }

    public static List<Integer> readWinningNumbers() {
        while (true) {
            try {
                println(ASK_WINNING);
                String line = Console.readLine();
                return parseSixInts(line);
            } catch (IllegalArgumentException e) {
                println(e.getMessage());
            }
        }
    }

    public static int readBonusNumber() {
        while (true) {
            try {
                println(ASK_BONUS);
                String line = Console.readLine();
                return parsePositiveInt(line, ERR_NAN_BONUS);
            } catch (IllegalArgumentException e) {
                println(e.getMessage());
            }
        }
    }

    private static int parsePositiveInt(String line, String errorIfNaN) {
        if (line == null || line.isBlank()) throw new IllegalArgumentException(ERR_EMPTY_INPUT);
        try { return Integer.parseInt(line.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(errorIfNaN); }
    }

    private static List<Integer> parseSixInts(String csv) {
        if (csv == null || csv.isBlank()) throw new IllegalArgumentException(ERR_WIN_INPUT_EMPTY);
        List<Integer> numbers = Arrays.stream(csv.split(","))
                .map(String::trim)
                .map(InputView::toInt)
                .collect(Collectors.toList());
        if (numbers.size() != 6) throw new IllegalArgumentException(ERR_WIN_SIZE);
        return numbers;
    }

    private static int toInt(String s) {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(ERR_ONLY_NUMBER); }
    }

    private static void println(String s) {
        System.out.println(s);
    }

    // Console.readLine() 프록시 — 컨트롤러 기본 생성자에서 Supplier로 사용
    public static String readLineProxy() {
        return camp.nextstep.edu.missionutils.Console.readLine();
    }

}
