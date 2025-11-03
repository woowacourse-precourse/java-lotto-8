package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;
import lotto.Lotto;

public class LottoBuyer {

    private final int amount;
    private final int lottoPrice;
    private final List<Lotto> lottos = new ArrayList<>();

    public LottoBuyer(String purchaseAmount, int lottoPrice) {
        this.amount = validateAndParseAmount(purchaseAmount);
        this.lottoPrice = lottoPrice;
        validatePositiveAmount(amount);
        validateAmountUnit(amount, lottoPrice);
    }

    public void buyLottos(LottoFactory factory) {
        IntStream.range(0, getLottoCount())
                .forEach(i -> lottos.add(factory.create()));
    }

    public List<Lotto> getLottos() {
        return Collections.unmodifiableList(lottos);
    }

    public int getLottoCount() {
        return amount / lottoPrice;
    }

    public int getPurchaseAmount() {
        return amount;
    }

    private int validateAndParseAmount(String purchaseAmount) {
        try {
            return Integer.parseInt(purchaseAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private void validatePositiveAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
    }

    private void validateAmountUnit(int amount, int lottoPrice) {
        if (amount % lottoPrice != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}