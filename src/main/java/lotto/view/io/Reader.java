package lotto.view.io;

import camp.nextstep.edu.missionutils.Console;

/**
 * low 입력을 담당하는 클래스
 */
public class Reader {

    public Integer inputNumber() {
        String s = Console.readLine();
        return parseInt(s);
    }

    private Integer parseInt(String s) {
        return Integer.parseInt(s);
    }
}
