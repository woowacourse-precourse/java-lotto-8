package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public final class InputView {

    private static final String ASK_PURCHASE = "구입금액을 입력해 주세요.";
    private static final String ASK_WINNING = "당첨 번호를 입력해 주세요.";
    private static final String ASK_BONUS = "보너스 번호를 입력해 주세요.";

    private InputView() { }

    public static int readPurchaseAmount() {
        while (true) {
            try {
                println(ASK_PURCHASE);
                String line = Console.readLine();
                return parsePositiveInt(line, "[ERROR] 구입 금액은 숫자여야 한다.");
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
                return parsePositiveInt(line, "[ERROR] 보너스 번호는 숫자여야 한다.");
            } catch (IllegalArgumentException e) {
                println(e.getMessage());
            }
        }
    }

    // --- parsing helpers ---

    private static int parsePositiveInt(String line, String errorIfNaN) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 빈 입력은 허용되지 않는다.");
        }
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorIfNaN);
        }
    }

    private static List<Integer> parseSixInts(String csv) {
        if (csv == null || csv.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 입력이 비어 있다.");
        }
        List<Integer> numbers = Arrays.stream(csv.split(","))
                .map(String::trim)
                .map(InputView::toInt)
                .collect(Collectors.toList());
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 한다.");
        }
        return numbers;
    }

    private static int toInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력할 수 있다.");
        }
    }

    private static void println(String s) {
        System.out.println(s);
    }
}
