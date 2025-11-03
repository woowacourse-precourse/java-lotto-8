package lotto.view.io;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import lotto.common.exception.LottoException;

/**
 * low 입력을 담당하는 클래스
 */
public class Reader {

    public Integer readNumber() {
        String s = Console.readLine();
        return parseInt(s);
    }

    private Integer parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw LottoException.WRONG_NUMBER_FORMAT.makeException();
        }
    }

    public List<Integer> readNumbers() {
        String[] s = Console.readLine().split(",");
        return Arrays.stream(s)
                .map(this::parseInt)
                .toList();
    }
}
