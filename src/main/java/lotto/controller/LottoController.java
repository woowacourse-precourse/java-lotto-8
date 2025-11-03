package lotto.controller;

import lotto.exception.Validator;
import lotto.view.Input;

public class LottoController {
    Input input = new Input();
    Validator validator = new Validator();

    public void run() {
        try {
            String lottoPrice; // 로또 구입 금액

            while (true) {
                lottoPrice = input.readLottoPrice();
                try {
                    validator.validatePurchasePrice(lottoPrice);
                    break; // 유효성 검증 통과 시 루프 종료
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage()); // 에러 메시지 출력 후 재입력 요청
                }
            }

            // 구입 개수 계산
            int purchaseCount = Integer.parseInt(lottoPrice) / 1000;
            System.out.println(purchaseCount + "개를 구매했습니다.");
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
