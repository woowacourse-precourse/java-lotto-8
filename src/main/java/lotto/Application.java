package lotto;


public class Application {
    public static void main(String[] args) {
        InputReader reader = new InputReader();
        LottoPurchase purchase = new LottoPurchase();
        int purchaseAmount = readPurchaseAmountWithRetry(reader, purchase);

        System.out.println(purchaseAmount / 1000 + "개를 구매했습니다. (다음 단계 진행 예정)");
    }

    private static int readPurchaseAmountWithRetry(InputReader reader, LottoPurchase purchase) {
        while (true) {
            try {
                int amount = reader.readPurchaseAmount();
                // LottoPurchase에 전달하여 도메인 유효성 검사 (1000원 단위, 양수) 수행
                purchase.calculateLottoCount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                // [ERROR] 메시지 출력 후, while 루프에 의해 재입력 요청
                System.out.println(e.getMessage());
            }
        }
    }
}