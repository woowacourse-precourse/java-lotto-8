package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        int amount = getAmount();
        int lottoCount = getLottoCount(amount);
        List<Integer> winningNumbers = getWinningNumbers();

        List<Lotto> lottoList = issueLotto(lottoCount);
    }

    static int getAmount() {
        String input = Console.readLine();
        LottoValidator.validateAmount(input);
        return Integer.parseInt(input);
    }

    private static int getLottoCount(int amount) {
        return amount/LottoConfig.DEFAULT.getPrice();
    }

    static List<Integer> getWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String[] input = Console.readLine().split(",");
        LottoValidator.validateNumbers(input);
        return getWinningNumbers(input);
    }

    private static List<Integer> getWinningNumbers(String[] input) {
        List<Integer> winningNumbers = new ArrayList<>();
        for (String token : input) {
            LottoValidator.validateToken(token);
            int number = Integer.parseInt(token);
            LottoValidator.validateContain(winningNumbers, number);
            winningNumbers.add(number);
        }
        return winningNumbers;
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
