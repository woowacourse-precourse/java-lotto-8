package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static lotto.support.Messages.*;

public final class InputView {

    private InputView() { }


    // 컨트롤러에서 Supplier<String>로 쓰기 위한 얇은 프록시만 유지
    public static String readLineProxy() {
        return camp.nextstep.edu.missionutils.Console.readLine();
    }

}
