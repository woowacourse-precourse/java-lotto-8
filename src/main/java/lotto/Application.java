package lotto;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
            LottoOutputView outputView = new LottoOutputView();

            List<Lotto> lottos = purchaseLottos();
            outputView.printLottos(lottos);

            WinningLotto winningLotto = readWinningLotto();
            LottoResult result = calculateResult(lottos, winningLotto);
            outputView.printResult(result);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static List<Lotto> purchaseLottos() {
        AmountInputHandler amountHandler = new AmountInputHandler();
        int amount = readAmountWithRetry(amountHandler);
        int lottoCount = amountHandler.calculateLottoCount(amount);
        return generateLottos(lottoCount);
    }

    private static int readAmountWithRetry(AmountInputHandler handler) {
        while (true) {
            try {
                return handler.readAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static List<Lotto> generateLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(LottoGenerator.generate());
        }
        return lottos;
    }

    private static WinningLotto readWinningLotto() {
        WinningNumbersInputHandler winningHandler = new WinningNumbersInputHandler();
        BonusNumberInputHandler bonusHandler = new BonusNumberInputHandler();

        Lotto winningLotto = readWinningNumbersWithRetry(winningHandler);
        int bonusNumber = readBonusNumberWithRetry(bonusHandler, winningLotto);

        return new WinningLotto(winningLotto, bonusNumber);
    }

    private static Lotto readWinningNumbersWithRetry(WinningNumbersInputHandler handler) {
        while (true) {
            try {
                return handler.readWinningNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int readBonusNumberWithRetry(BonusNumberInputHandler handler, Lotto winningLotto) {
        while (true) {
            try {
                int bonusNumber = handler.readBonusNumber();
                validateBonusNumber(winningLotto, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void validateBonusNumber(Lotto winningLotto, int bonusNumber) {
        if (winningLotto.containsBonusNumber(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private static LottoResult calculateResult(List<Lotto> lottos, WinningLotto winningLotto) {
        int totalPurchaseAmount = lottos.size() * 1000;
        return new LottoResult(lottos, winningLotto, totalPurchaseAmount);
    }
}
