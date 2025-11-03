package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import lotto.domain.entity.Lotto;
import lotto.domain.entity.WinningNumbers;
import lotto.domain.vo.PurchasePrice;
import lotto.exception.ErrorMessage;

public class InputHandler {

    private static final String INPUT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요.";
    private static final String INPUT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";
    private static final Pattern NUMBER_PATTERN = Pattern.compile("\\d+");
    private static final Pattern LOTTO_PATTERN = Pattern.compile("^(\\d+)(,\\d+){5}$");

    public PurchasePrice readPurchaseAmount() {
        return retry(() -> {
            System.out.println(INPUT_PURCHASE_AMOUNT);

            String line = Console.readLine();
            if (!NUMBER_PATTERN.matcher(line).matches()) {
                throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_NUMBER.toString());
            }
            int purchasePrice = Integer.parseInt(line);
            return new PurchasePrice(purchasePrice);
        });
    }

    public WinningNumbers readWinningNumbers() {
        return retry(() -> {
            Lotto main = readMainNumbers();
            int bonus = readBonusNumber(main);
            return new WinningNumbers(main, bonus);
        });
    }

    private Lotto readMainNumbers() {
        System.out.println();
        System.out.println(INPUT_WINNING_NUMBERS);

        String line = Console.readLine();
        if (!LOTTO_PATTERN.matcher(line).matches()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_LOTTO_PATTERN.toString());
        }
        return new Lotto(parseNumbers(line));
    }

    private int readBonusNumber(Lotto main) {
        System.out.println();
        System.out.println(INPUT_BONUS_NUMBER);

        String line = Console.readLine();
        if (!NUMBER_PATTERN.matcher(line).matches()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_NUMBER.toString());
        }

        return Integer.parseInt(line);
    }

    private List<Integer> parseNumbers(String line) {
        return Arrays.stream(line.split(","))
                .map(String::trim)
                .peek(number -> {
                    if (!NUMBER_PATTERN.matcher(number).matches()) {
                        throw new IllegalArgumentException(ErrorMessage.INPUT_NOT_NUMBER.toString());
                    }
                })
                .map(Integer::parseInt)
                .toList();
    }

    private static <T> T retry(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
