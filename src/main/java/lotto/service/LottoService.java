package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.domain.Bonus;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoService {
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_PRICE = 1000;

    public LottoTickets purchaseLotto(String amount) {
        int purchaseAmount = parseAmountToInt(amount);
        validateAmount(purchaseAmount);
        int lottoCount = calculateLottoCount(purchaseAmount);
        return generateLottoTickets(lottoCount);
    }

    public WinningLotto createWinningLotto(String winningNumbersInput, String bonusNumberInput) {
        Lotto winningLotto = createLotto(winningNumbersInput);
        Bonus bonusNumber = createBonus(bonusNumberInput);
        return new WinningLotto(winningLotto, bonusNumber);
    }

    public LottoResult calculateLottoResult(LottoTickets lottoTickets, WinningLotto winningLotto) {
        double interestRate = 0.0;
        List<Rank> ranks = new ArrayList<>();
        for (Lotto lotto : lottoTickets.getLottoTickets()) {
            int matchCount = lotto.countMatchingNumbers(winningLotto.getWinningLotto());
            boolean hasBonus = lotto.containsNumber(winningLotto.getBonusNumber().getNumber());
            Rank rank = Rank.getRankByMatchCount(matchCount, hasBonus);
            ranks.add(rank);
            interestRate += rank.getPrize() / (double) LOTTO_PRICE;
        }
        return new LottoResult(interestRate, ranks);
    }

    private Lotto createLotto(String input) {
        List<Integer> winningNumbers = Arrays.stream(input.split(",")).map(Integer::parseInt).toList();
        validateWinningNumbers(winningNumbers);
        return new Lotto(winningNumbers);
    }

    private Bonus createBonus(String input) {
        validateBonusNumber(input);
        int bonusNumber = Integer.parseInt(input);
        return new Bonus(bonusNumber);
    }

    private int parseAmountToInt(String amount) {
        try {
            return Integer.parseInt(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private void validateAmount(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위로 입력해야 합니다.");
        }
    }

    private void validateWinningNumbers(List<Integer> winningNumbers) {
        if (winningNumbers.size() != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        for (int number : winningNumbers) {
            if (number < MIN_LOTTO_NUMBER || number > MAX_LOTTO_NUMBER) {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
        long distinctCount = winningNumbers.stream().distinct().count();
        if (distinctCount != LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
        }
    }

    private void validateBonusNumber(String bonusNumberInput) {
        int bonusNumber;
        try {
            bonusNumber = Integer.parseInt(bonusNumberInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
        if (bonusNumber < MIN_LOTTO_NUMBER || bonusNumber > MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    private int calculateLottoCount(int amount) {
        return amount / LOTTO_PRICE;
    }

    private LottoTickets generateLottoTickets(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                    MIN_LOTTO_NUMBER,
                    MAX_LOTTO_NUMBER,
                    LOTTO_NUMBER_COUNT
            );
            tickets.add(new Lotto(numbers));
        }
        return new LottoTickets(tickets);
    }
}
