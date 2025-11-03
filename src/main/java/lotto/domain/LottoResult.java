package lotto.domain;

import lotto.domain.lotto.Lottos;
import lotto.domain.winning.WinningNumbers;

import java.text.DecimalFormat;
import java.util.*;

public class LottoResult {
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final String RESULT_TITLE = "당첨 통계\n";
    private static final String RESULT_DIVIDER = "---------\n";
    private static final String WINNING_COUNT_SUFFIX = "개\n";
    private static final String NUMBER_FORMAT_PATTERN = "###,###";

    private final Map<LottoRank, Integer> result = new HashMap<>();

    public LottoResult(Lottos lottos, WinningNumbers winningNumbers) {
        for(LottoRank rank : LottoRank.values()){
            result.put(rank, ZERO);
        }

        lottos.getAll()
                .forEach(lotto -> {
                    LottoRank rank = winningNumbers.calculate(lotto);
                    result.put(rank, result.get(rank)+ONE);
                });
    }

    @Override
    public String toString() {
        DecimalFormat rateFormatter = new DecimalFormat(NUMBER_FORMAT_PATTERN);
        StringBuilder sb = new StringBuilder();

        sb.append(RESULT_DIVIDER)
                .append(RESULT_DIVIDER);

        List<LottoRank> ranks = new ArrayList<>(Arrays.asList(LottoRank.values()));
        Collections.reverse(ranks);

        for (LottoRank rank : ranks) {
            if (rank == LottoRank.NONE) continue;

            int count = result.getOrDefault(rank, ZERO);
            sb.append(rank)
                    .append(" - ")
                    .append(count)
                    .append(WINNING_COUNT_SUFFIX);
        }

        return sb.toString();
    }
}
