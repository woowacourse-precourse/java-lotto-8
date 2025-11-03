package lotto;

import static lotto.Controller.InputController.*;
import static lotto.Controller.LottoPrize.lottoDraw;
import static lotto.Controller.LottoRandomNumberDraw.pickUpNumber;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
//        1. 로또 구입 금액 입력 받기(1장당 1000원)
//        2. 로또 구입 장 수 계산 및 출력
        inputMoney();

//        3. 로또 번호 자동 발행 및 출력(오름차순)
        pickUpNumber();

//        4. 당첨 번호 입력 받기
        Lotto lottoList = inputNumber();

//        5. 보너스 번호 입력 받기
        inputBonusNumber(lottoList);
//        6. 당첨 내역 판별 로직 실행
        lottoDraw(lottoList);

//        7. 당첨 내역 출력
//        8. 수익률 판별 로직
//        9. 수익률 출력
    }
}
