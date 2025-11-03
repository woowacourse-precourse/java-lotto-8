package lotto;

import static lotto.LottoConstants.LOTTO_PRICE;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LottoShop {
    private static LottoShop instance = new LottoShop();

    private LottoShop() {
    }

    public static LottoShop getInstance() {
        return instance;
    }

    public List<Lotto> buyLotto(String purchaseAmountString) {
        int purchaseAmount;
        try {
            purchaseAmount = Integer.parseInt(purchaseAmountString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바르지 않은 구입금액 입력입니다.");
        }
        return buyLotto(purchaseAmount);
    }

    public List<Lotto> buyLotto(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int lottoCount = calculateLottoAmount(purchaseAmount);

        List<Lotto> lottos = generateLottos(lottoCount);

        printBoughtInformation(lottos);

        return lottos;
    }

    private int calculateLottoAmount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount < LOTTO_PRICE) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 로또 최소 구입 금액은 %s원입니다.",
                            NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRICE)));
        }
        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(
                    String.format("[ERROR] 로또 구입 금액은 %s원 단위여야 합니다.",
                            NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRICE)));
        }
    }

    private Lotto generateALotto() {
        return Lotto.generateALotto();
    }

    private List<Lotto> generateLottos(int lottoCount) {
        List<Lotto> lottos = new ArrayList<>(lottoCount);

        for (int i = 0; i < lottoCount; i++) {
            lottos.add(generateALotto());
        }
        return lottos;
    }

    private void printBoughtInformation(List<Lotto> lottos) {
        System.out.printf("%d개를 구매했습니다.%n", lottos.size());
        lottos.forEach(this::printALottoNumbers);
    }

    private void printALottoNumbers(Lotto lotto) {
        System.out.println("[" + lotto.lottoNumberString() + "]");
    }

}
