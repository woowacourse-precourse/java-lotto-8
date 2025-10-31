package lotto;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputReader reader = new InputReader();

        // 구입 금액 입력 및 저장
        int purchaseAmount = reader.readPurchaseAmount();

        // 당첨 번호 입력 및 저장
        List<Integer> winningNumbers = reader.readWinningNumbers();

        // 보너스 번호 입력 및 저장
        int bonusNumber = reader.readBonusNumber();

        // 출력확인
        System.out.println("\n===== 출력확인 =====");
        System.out.println("구입 금액: " + purchaseAmount);
        System.out.println("당첨 번호: " + winningNumbers);
        System.out.println("보너스 번호: " + bonusNumber);
        System.out.println("==============================");
    }
}