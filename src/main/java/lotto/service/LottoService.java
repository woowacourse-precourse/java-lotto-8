package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.constants.LottoConstants;
import lotto.exception.ErrorStatus;
import java.util.List;
import java.util.stream.IntStream;

public class LottoService {

    public long validateAndGetPurchaseAmount(String input) {
        try {
            long amount = Long.parseLong(input);
            validateDivisibleByThousand(amount);
            return amount;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorStatus.NOT_A_NUMBER.getMessage());
        }
    }

    private void validateDivisibleByThousand(long amount) {
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorStatus.INVALID_PURCHASE_AMOUNT.getMessage());
        }
    }

    public List<Lotto> purchaseLottos(long purchaseAmount) {
        int lottoCount = (int) (purchaseAmount / LottoConstants.LOTTO_PRICE);

        return IntStream.range(0, lottoCount)
                .mapToObj(i -> generateOneLotto())
                .toList();
    }

    private Lotto generateOneLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                LottoConstants.MIN_LOTTO_NUMBER,
                LottoConstants.MAX_LOTTO_NUMBER,
                LottoConstants.LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }

    public Lotto createWinningLottoFromInput(String input) {
        List<Integer> numbers = parseNumbers(input);
        return new Lotto(numbers);
    }

    private List<Integer> parseNumbers(String input) {
        try {
            return Stream.of(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorStatus.INVALID_WINNING_FORMAT.getMessage());
        }
    }

    public int validateAndGetBonusNumber(String input, Lotto winningLotto) {
        try {
            int bonusNumber = Integer.parseInt(input.trim());

            validateBonusNumberRange(bonusNumber);
            validateBonusNumberDuplication(bonusNumber, winningLotto);

            return bonusNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorStatus.NOT_A_NUMBER.getMessage());
        }
    }

    private void validateBonusNumberRange(int bonusNumber) {
        if (bonusNumber < LottoConstants.MIN_LOTTO_NUMBER || bonusNumber > LottoConstants.MAX_LOTTO_NUMBER) {
            throw new IllegalArgumentException(ErrorStatus.INVALID_BONUS_RANGE.getMessage());
        }
    }

    private void validateBonusNumberDuplication(int bonusNumber, Lotto winningLotto) {
        if (winningLotto.contains(bonusNumber)) {
            throw new IllegalArgumentException(ErrorStatus.DUPLICATE_BONUS_NUMBER.getMessage());
        }
    }

    public LottoResult calculateResult(long purchaseAmount, List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        return new LottoResult(purchaseAmount, purchasedLottos, winningLotto);
    }
}
