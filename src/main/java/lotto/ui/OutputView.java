package lotto.ui;

import java.util.List;
import java.util.stream.Collectors;
import lotto.dto.LottoInfo;

public class OutputView {
    public static final String PURCHASE_CASH_PROMPT = "구입금액을 입력해 주세요.";
    public static final String PURCHASE_CASH_SHOW = "\n%d개를 구매했습니다.";
    public static final String WINNING_NUM_PROMPT = "당첨 번호를 입력해 주세요.";
    public static final String BONUS_NUM_PROMPT = "보너스 번호를 입력해 주세요.";
    public static final String LOTTO_RESULT_PROMPT = "당첨 통계\n---";
    private static final String LOTTO_PREFIX = "[";
    private static final String LOTTO_SUFFIX = "]";
    private static final String LOTTO_DELIMITER = ", ";

    public static void printGeneratedLotto(List<LottoInfo> generatedLottoInfos) {
        System.out.printf(PURCHASE_CASH_SHOW + "%n", generatedLottoInfos.size());

        generatedLottoInfos.stream()
                .map(info -> makeLottoView(info))
                .forEach(System.out::println);

        System.out.println();
    }

    private static String makeLottoView(LottoInfo lottoInfo) {
        return lottoInfo.lottoNumbers().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(LOTTO_DELIMITER, LOTTO_PREFIX, LOTTO_SUFFIX));
    }
}
