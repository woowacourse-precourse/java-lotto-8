package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    static final int LOTTO_PRICE = 1000;
    static final int LOTTO_FIRST = 1;
    static final int LOTTO_LAST = 45;

    public static void main(String[] args) {
        int amount = getAmount();
        int lottoCount = getLottoCount(amount);
        List<Integer> winningNumbers = getWinningNumbers();

        List<Lotto> lottoList = issueLotto(lottoCount);
    }

    static int getAmount() {
        String input = Console.readLine();
        validateAmount(input);
        return Integer.parseInt(input);
    }

    private static void validateAmount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 금액을 입력해주세요.");
        }
        int amount = 0;
        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 1,000원 이상의 숫자로 입력해주세요.");
        }
        if (amount < LOTTO_PRICE || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또는 1장 이상 구매해주세요. 1장의 금액은 1,000원입니다.");
        }
    }

    private static int getLottoCount(int amount) {
        return amount/LOTTO_PRICE;
    }

    static List<Integer> getWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String[] input = Console.readLine().split(",");
        validateNumbers(input);
        return getWinningNumbers(input);
    }

    private static List<Integer> getWinningNumbers(String[] input) {
        List<Integer> winningNumbers = new ArrayList<>();
        for (String token : input) {
            validateToken(token);
            int number = Integer.parseInt(token);
            validateContain(winningNumbers, number);
            winningNumbers.add(number);
        }
        return winningNumbers;
    }

    private static void validateNumbers(String[] input) {
        if (input.length != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
    }

    private static void validateToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호를 입력해주세요.");
        }
        int number = 0;
        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요.");
        }
        if (number < LOTTO_FIRST || number > LOTTO_LAST) {
            throw new IllegalArgumentException("[ERROR] 숫자의 범위는 1~45 입니다.");
        }
    }

    private static void validateContain(List<Integer> winningNumbers, int number) {
        if (winningNumbers.contains(number)) {
            throw new IllegalArgumentException("[ERROR] 중복된 숫자가 있습니다.");
        }
    }

    static List<Lotto> issueLotto(int count) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Lotto lotto = new Lotto(getNumbers());
            lottoList.add(lotto);
        }
        return lottoList;
    }

    private static List<Integer> getNumbers() {
        return Randoms.pickUniqueNumbersInRange(1, 45, 6);
    }
}
