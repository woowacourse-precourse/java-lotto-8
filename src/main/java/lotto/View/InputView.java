package lotto.View;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final int UNIT_PRICE = 1000;

    private String lottoPrice;

    public void getInput(){
        System.out.println("구입 금액을 입력해 주세요.");
        lottoPrice = Console.readLine();
    }

    public int getLottoCount(){
        return Integer.parseInt(lottoPrice) / UNIT_PRICE;
    }

}
