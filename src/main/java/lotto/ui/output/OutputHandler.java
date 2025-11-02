package lotto.ui.output;

import java.util.List;
import lotto.domain.Lotto;
import lotto.dto.LottoResult;

public class OutputHandler {

    private final ResultFormatter formatter;

    public OutputHandler(ResultFormatter formatter) {
        this.formatter = formatter;
    }

    public void printLottos(List<Lotto> issuedLottos) {
        int number = issuedLottos.size();

        System.out.println(number + "개를 구매했습니다.");
        issuedLottos.forEach(System.out::println);
    }

    public void printLottoResult(LottoResult lottoResult) {
        String resultOutputFormat = formatter.toResultOutputFormat(lottoResult);
        System.out.println(resultOutputFormat);
    }
}
