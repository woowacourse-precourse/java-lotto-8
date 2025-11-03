package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public int readLottoCount(){

        System.out.println("구입금액을 입력해 주세요.");
        int purchaseAmount = Integer.parseInt(Console.readLine());

        if (purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다");

        }


        return purchaseAmount/1000;
    }



}
