package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.validator.LottoValidator;

public class InputView {

    private static final int UNIT_PRICE = 1000;

    private String lottoPrice;

    public void inputLottoPrice(){
        while (true) {
            try {
                System.out.println("구입 금액을 입력해 주세요.");
                lottoPrice = Console.readLine();

                LottoValidator.validateLottoPrice(lottoPrice);
                System.out.println();
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String pickWinningNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public String pickBonusNumber(){
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public int getLottoCount(){
        return Integer.parseInt(lottoPrice) / UNIT_PRICE;
    }

    public int getLottoPrice(){
        return Integer.parseInt(this.lottoPrice);
    }

}
