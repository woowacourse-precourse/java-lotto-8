package lotto;


import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputReader reader = new InputReader();
        LottoPurchase purchase = new LottoPurchase();
        OutputWriter writer = new OutputWriter();

        // 1. 구입 금액 입력 및 검증/재시도
        int purchaseAmount = readPurchaseAmountWithRetry(reader, purchase);

        // 2. 로또 발행 및 출력
        List<Lotto> purchasedLottos = purchase.buyLottos(purchaseAmount);
        writer.printLottos(purchasedLottos);

        // 3. 당첨 번호 및 보너스 번호 입력 및 검증/재시도
        NumDataLotto numDataLotto = readWinningNumbersWithRetry(reader);

        // 4. 당첨 확인 및 통계 계산
        LottoResult lottoResult = new LottoResult(purchasedLottos, numDataLotto, purchaseAmount);

        // 5. 최종 결과 출력
        writer.printResult(lottoResult);
    }

    // 구입 금액 입력 처리
    private static int readPurchaseAmountWithRetry(InputReader reader, LottoPurchase purchase) {
        while (true) {
            try {
                int amount = reader.readPurchaseAmount();
                purchase.calculateLottoCount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // 당첨 번호 및 보너스 번호 입력 처리
    private static NumDataLotto readWinningNumbersWithRetry(InputReader reader) {
        while (true) {
            try {
                // 1. 당첨 번호 입력 및 Lotto 유효성 검사
                List<Integer> winningNumbers = reader.readWinningNumbers();
                Lotto winningLotto = new Lotto(winningNumbers);

                // 2. 보너스 번호 입력
                int bonusNumber = reader.readBonusNumber();

                // 3. NumDataLotto 유효성 검사
                return new NumDataLotto(winningLotto, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}