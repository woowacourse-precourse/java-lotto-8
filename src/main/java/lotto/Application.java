package lotto;

import static lotto.Controller.InputController.*;
import static lotto.Controller.LottoPrize.lottoDraw;
import static lotto.Controller.LottoRandomNumberDraw.pickUpNumber;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        inputMoney();
        pickUpNumber();
        Lotto lottoList = inputNumber();
        inputBonusNumber(lottoList);
        lottoDraw(lottoList);
    }
}
