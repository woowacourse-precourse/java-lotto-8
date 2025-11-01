package lotto.views;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.LottoConfig;

import java.util.Arrays;
import java.util.List;

public class InputView {
    public int readMoney() {
        System.out.println("구매금액을 입력해 주세요.");
        int money;
        while (true) {
            try {
                String input = Console.readLine();
                money = parseInput(input);
                validateMoney(money);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return money;
    }

    public Lotto readWinningNumbers() {
        while(true) {
            System.out.println();
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                String input = Console.readLine();
                return createLottoFromInput(input);
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Lotto createLottoFromInput(String input) {
        String[] tokens = splitByComma(input);
        validateTokens(tokens);

        List<Integer> numbers = Arrays.stream(tokens)
                .map(this::parseInput)
                .toList();

        return new Lotto(numbers);
    }

    public int readBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return parseInput(Console.readLine());
    }

    

    public void validateMoney(int money) {
        if (money < LottoConfig.LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다.");
        }
    }

    public int parseInput(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }

    public String[] splitByComma(String input) {
        if(!input.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 콤마(,)로 정확히 구분된 6개의 숫자여야 합니다.");
        }

        return input.split(",");
    }

    public void validateTokens(String[] tokens) {
        for (String token: tokens) {
            String trimmed = token.trim();

            subValidateToken(trimmed.toCharArray());
        }
    }

    private void subValidateToken(char[] trimmedArray) {
        for (char c: trimmedArray) {
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
            }
        }
    }
}