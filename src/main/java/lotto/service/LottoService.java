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
import lotto.validator.LottoValidator;

public class LottoService {
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_PRICE = 1000;

    public LottoTickets purchaseLotto(String amount) {
        int purchaseAmount = LottoValidator.parseAmount(amount);
        LottoValidator.validatePurchaseAmount(purchaseAmount);
        int lottoCount = calculateLottoCount(purchaseAmount);
        return generateLottoTickets(lottoCount);
    }

    public WinningLotto createWinningLotto(String winningNumbersInput, String bonusNumberInput) {
        Lotto winningLotto = createLotto(winningNumbersInput);
        Bonus bonusNumber = createBonus(bonusNumberInput);
        return new WinningLotto(winningLotto, bonusNumber);
    }

    public LottoResult calculateLottoResult(LottoTickets lottoTickets, WinningLotto winningLotto) {
        List<Rank> ranks = new ArrayList<>();
        for (Lotto lotto : lottoTickets.getLottoTickets()) {
            int matchCount = lotto.countMatchingNumbers(winningLotto.getWinningLotto());
            boolean hasBonus = lotto.containsNumber(winningLotto.getBonusNumber().getNumber());
            Rank rank = Rank.getRankByMatchCount(matchCount, hasBonus);
            ranks.add(rank);
        }
        int purchaseAmount = lottoTickets.getLottoTickets().size() * LOTTO_PRICE;
        return new LottoResult(ranks, purchaseAmount);
    }

    private Lotto createLotto(String input) {
        List<Integer> winningNumbers = Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .toList();
        LottoValidator.validateWinningNumbers(winningNumbers);
        return new Lotto(winningNumbers);
    }

    private Bonus createBonus(String input) {
        int bonusNumber = LottoValidator.parseBonusNumber(input);
        LottoValidator.validateBonusNumberRange(bonusNumber);
        return new Bonus(bonusNumber);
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
