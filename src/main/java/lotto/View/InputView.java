package lotto.View;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final int UNIT_PRICE = 1000;

    private String lottoPrice;
    private String winningNumbers;
    private String bonusNumber;

    public void inputLottoPrice(){
        System.out.println("구입 금액을 입력해 주세요.");
        lottoPrice = Console.readLine();
        System.out.println();
    }

    public String pickWinningNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public String pickBonusNumbers(){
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
