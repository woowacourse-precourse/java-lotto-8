package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        int amount = getAmount();
        int lottoCount = getLottoCount(amount);
        List<Integer> winningNumbers = getWinningNumbers();
        int bonusNumber = getBonusNumber();

        List<Lotto> lottoList = issueLotto(lottoCount);
        int[] rankCount = checkRank(lottoList, winningNumbers, bonusNumber);
    }

    static int getAmount() {
        int amount = Parser.parseAmount(Console.readLine());
        LottoValidator.validateAmount(amount);
        return amount;
    }

    private static int getLottoCount(int amount) {
        return amount/LottoConfig.DEFAULT.getPrice();
    }

    static List<Integer> getWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        List<Integer> numbers = Parser.parseNumbers(Console.readLine());
        LottoValidator.validateNumbers(numbers);
        return numbers;
    }

    static int getBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        int number = Parser.parseNumber(Console.readLine());
        LottoValidator.validateNumber(number);
        return number;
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

    static int[] checkRank(List<Lotto> lottoList, List<Integer> winningNumbers, int bonusNumber) {
        int[] rankCount = new int[6];
        for (Lotto lotto : lottoList) {
            int matchCount = lotto.compare(winningNumbers);
            boolean bonus = lotto.containBonusNumber(bonusNumber);
            rankCount[LottoConfig.DEFAULT.rank(matchCount, bonus)]++;
        }
        return rankCount;
    }
}
