package lotto;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public static void printPurchaseLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        StringBuilder output = new StringBuilder();
        for (Lotto lotto : lottos) {
            output.append('[');
            String result = lotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            output.append(result);
            output.append(']');
            output.append('\n');
        }
        System.out.println(output);
    }
}
