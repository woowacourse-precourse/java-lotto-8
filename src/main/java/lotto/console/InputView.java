package lotto.console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public int inputMoney() {
        return Integer.parseInt(readLine());
    }

    public List<Integer> inputLotto() {
        return Arrays.stream(readLine().split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public int inputBonus() {
        return Integer.parseInt(readLine());
    }
}
