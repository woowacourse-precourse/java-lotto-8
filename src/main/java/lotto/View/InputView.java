package lotto.View;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final int UNIT_PRICE = 1000;

    private String lottoPrice;
    private String winningNumbers;
    private String bonusNumber;

    public void getLottoPrice(){
        System.out.println("구입 금액을 입력해 주세요.");
        lottoPrice = Console.readLine();
        System.out.println();
    }

    public void pickWinningNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
        winningNumbers = Console.readLine();
        System.out.println();

        System.out.println("보너스 번호를 입력해 주세요.");
        bonusNumber = Console.readLine();
        System.out.println();
    }

    public int getLottoCount(){
        return Integer.parseInt(lottoPrice) / UNIT_PRICE;
    }

}
