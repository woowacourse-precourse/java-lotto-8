package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.constants.LottoConstants;
import lotto.domain.Bonus;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTickets;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.validator.LottoValidator;

public class LottoService {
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
        int purchaseAmount = lottoTickets.getLottoTickets().size() * LottoConstants.LOTTO_PRICE;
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
        return amount / LottoConstants.LOTTO_PRICE;
    }

    private LottoTickets generateLottoTickets(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                    LottoConstants.MIN_LOTTO_NUMBER,
                    LottoConstants.MAX_LOTTO_NUMBER,
                    LottoConstants.LOTTO_NUMBER_COUNT
            );
            tickets.add(new Lotto(numbers));
        }
        return new LottoTickets(tickets);
    }
}
