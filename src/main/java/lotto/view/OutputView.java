package lotto.view;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Rank;
import lotto.dto.LottoDto;
import lotto.dto.LottoStatusDto;

public class OutputView {
    private static final String RESULT_PURCHASED_LOTTO_MESSAGE = "%d개를 구매했습니다.";
    private static final String RESULT_LOTTO_NUMBERS_DELIMITER = ", ";
    private static final String RESULT_LOTTO_NUMBERS_PREFIX = "[";
    private static final String RESULT_LOTTO_NUMBERS_POSTFIX = "]";

    private static final Map<Rank, String> RANK_DESCRIPTIONS = new EnumMap<>(Rank.class);
    private static final String STATISTICS_HEADER = "당첨 통계";
    private static final String STATISTICS_SEPARATOR = "---";
    private static final String STATISTICS_FORMAT = "%s (%,d원) - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    static {
        RANK_DESCRIPTIONS.put(Rank.FIFTH, "3개 일치");
        RANK_DESCRIPTIONS.put(Rank.FOURTH, "4개 일치");
        RANK_DESCRIPTIONS.put(Rank.THIRD, "5개 일치");
        RANK_DESCRIPTIONS.put(Rank.SECOND, "5개 일치, 보너스 볼 일치");
        RANK_DESCRIPTIONS.put(Rank.FIRST, "6개 일치");
    }

    // == 로또 발행 출력 메서드 == //
    public void printLottoIssued(List<LottoDto> issuedLottoDtos) {
        for (LottoDto lottoDto : issuedLottoDtos) {
            System.out.println(formatLottoNumbersMessage(lottoDto));
        }
        printBlankLine();
    }

    public void printPurchasedLottoCount(int count) {
        System.out.println(formatPurchasedLottoCount(count));
        printBlankLine();
    }

    // == 로또 통계 출력 메서드 == //
    public void printStatistics(LottoStatusDto statusDto) {
        printStatisticsHeader();
        printStatisticsDetails(statusDto.statistics());
        printProfitRate(statusDto.profitRate());
    }

    private void printStatisticsHeader() {
        printBlankLine();
        System.out.println(STATISTICS_HEADER);
        System.out.println(STATISTICS_SEPARATOR);
    }

    private void printStatisticsDetails(Map<Rank, Integer> statistics) {
        Arrays.stream(Rank.values())
                .filter(rank -> rank != Rank.MISS)
                .forEach(rank -> System.out.println(
                        formatStatisticsLine(rank, statistics.get(rank))
                ));
    }

    private void printProfitRate(double profitRate) {
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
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

    private String formatStatisticsLine(Rank rank, int count) {
        String description = RANK_DESCRIPTIONS.getOrDefault(rank, "");

        return String.format(STATISTICS_FORMAT,
                description,
                rank.getPrizeMoney(),
                count
        );
    }
}
