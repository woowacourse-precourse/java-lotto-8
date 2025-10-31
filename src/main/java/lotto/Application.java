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
        NumDataLotto numDataLotto = readWinningNumbersWithRetry(reader); // <<< 변수 타입 및 메서드 호출

        // 4. 테스트 출력 (NumDataLotto 객체가 잘 생성되었는지 확인)
        System.out.println("\n===== NumDataLotto 저장값 확인 ====="); // <<< 출력 메시지 수정
        System.out.println("당첨 번호: " + numDataLotto.getWinningLotto().getNumbers());
        System.out.println("보너스 번호: " + numDataLotto.getBonusNumber());
        System.out.println("=====================================");

        // TODO: 5. 당첨 확인 및 통계 출력 로직 추가
    }

    // --- 헬퍼 메서드: 구입 금액 입력 처리 (기존 로직 유지) ---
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

    // --- 헬퍼 메서드: 당첨 번호 및 보너스 번호 입력 처리 ---
    private static NumDataLotto readWinningNumbersWithRetry(InputReader reader) { // <<< 반환 타입 수정
        while (true) {
            try {
                // 1. 당첨 번호 입력 및 Lotto 유효성 검사 (6개, 범위, 중복)
                List<Integer> winningNumbers = reader.readWinningNumbers();
                Lotto winningLotto = new Lotto(winningNumbers);

                // 2. 보너스 번호 입력
                int bonusNumber = reader.readBonusNumber();

                // 3. NumDataLotto 유효성 검사 (보너스 범위, 당첨 번호와의 중복)
                return new NumDataLotto(winningLotto, bonusNumber); // <<< 객체 생성 수정
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}