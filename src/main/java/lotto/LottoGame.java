package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoGame {

    private List<Lotto> lottos;

    private Lotto winningLotto;
    private int bonusNumber;
    private int amount;

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoGame(String amountInput) {
        int amount = validateAmount(amountInput);
        this.amount = amount;
        this.lottos = new ArrayList<>();
    }

    public Lotto getWinningLotto() {
        return  winningLotto;
    }

    private int validateAmount(String amountInput) {
        int amount;
        try {
            amount = Integer.parseInt(amountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자가 되어야 합니다.");
        }
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1000단위의 양수만 가능합니다.");
        }

        return amount;
    }

    public void createLottosForAmount() {
        for (int i = 0; i < amount / 1000; i++) {
            Lotto lotto = new Lotto(
                    Randoms.pickUniqueNumbersInRange(1, 45, 6)
            );
            lottos.add(lotto);
        }
    }

    public void printLottos() {
        System.out.printf("%d개를 구매했습니다.%n", amount / 1000);
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void setWinningLotto(String winningNumbersInput) {
        List<Integer> winningNumbers = parseWinningNumbers(winningNumbersInput);
        this.winningLotto = new Lotto(winningNumbers);
    }

    private List<Integer> parseWinningNumbers(String winningNumbersInput) {
        List<Integer> winningNumbers = Arrays.stream(winningNumbersInput.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .map(this::validateRange)
                .collect(Collectors.toList());

        return winningNumbers;
    }

    private int validateRange(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1~45 사이여야 한다.");
        }
        return number;
    }

    public void setBonusNumber(int bonusNumber) {
        this.bonusNumber = bonusNumber;
    }

    public void countMatchedLotto() {
        for (Lotto lotto : lottos) {
            Rank result = lotto.matchOther(this.winningLotto, bonusNumber);
            result.addCount();
        }
    }

    public void printStatistics() {
        for (Rank rank : Rank.values()) {
            if (rank == Rank.OTHERS) continue;
            System.out.printf("%s (%,d원) - %d개%n",
                    rank.getDescription(),
                    rank.getPrize(),
                    rank.getCount());
        }
    }

    public double calRateOfReturn() {
        int totalPrize = Arrays.stream(Rank.values())
                .mapToInt(Rank::getTotalPrize)
                .sum();

        double rateOfReturn = ((double) totalPrize / amount) * 100;

        return rateOfReturn;
    }
}
