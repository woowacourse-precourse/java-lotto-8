package lotto.view;

import java.util.List;
import java.util.stream.Collectors;
import lotto.dto.LottoDto;

public class OutputView {
    private static final String RESULT_PURCHASED_LOTTO_MESSAGE = "%d개를 구매했습니다.";
    private static final String RESULT_LOTTO_NUMBERS_DELIMITER = ",";
    private static final String RESULT_LOTTO_NUMBERS_PREFIX = "[";
    private static final String RESULT_LOTTO_NUMBERS_POSTFIX = "]";

    // == 출력 메서드 == //
    public void printLottoIssued(List<LottoDto> issuedLottoDtos) {
        for (LottoDto lottoDto : issuedLottoDtos) {
            System.out.println(formatLottoNumbersMessage(lottoDto));
        }
        printBlankLine();
    }

    public void printPurchasedLottoCount(int count) {
        System.out.println(formatPurchasedLottoCount(count));
    }

    private void printBlankLine() {
        System.out.println();
    }

    // == 포멧팅 메서드 == //
    private String formatPurchasedLottoCount(int count) {
        return String.format(RESULT_PURCHASED_LOTTO_MESSAGE, count);
    }

    private String formatLottoNumbersMessage(LottoDto lottoDto) {
        return RESULT_LOTTO_NUMBERS_PREFIX +
                formatLottoDto(lottoDto) +
                RESULT_LOTTO_NUMBERS_POSTFIX;
    }

    private String formatLottoDto(LottoDto lottoDto) {
        return lottoDto.numbers().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(RESULT_LOTTO_NUMBERS_DELIMITER));
    }
}
