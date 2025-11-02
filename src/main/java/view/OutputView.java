package view;

import domain.LottoRank;
import domain.LottoResult;

import static domain.LottoRank.*;

public final class OutputView {

    private static final String WINNING_STATISTICS_INTRO = "당첨 통계\n---\n";

    public void render(LottoResult result, int amount) {
        StringBuilder sb = new StringBuilder(WINNING_STATISTICS_INTRO);

        result.forEach((rank, count) -> {
            if (rank != MISS) {
                sb.append(getTemplate(rank, count));
            }
        });
        sb.append(getTotalYieldTemplate(result, amount));

        System.out.println(sb);
    }

    private String getTemplate(LottoRank rank, int count) {
        if (rank.isMatchBonus()) {
            return rank.getMatchCount() + "개 일치, 보너스 볼 일치 (" + String.format("%,d", rank.getWinnings()) + "원) - " + count + "개\n";
        }

        return rank.getMatchCount() + "개 일치 (" + String.format("%,d", rank.getWinnings()) + "원) - " + count + "개\n";
    }

    private String getTotalYieldTemplate(LottoResult result, int amount) {
        return "총 수익률은 " + String.format("%.1f", result.yield(amount)) + "%입니다.";
    }
}
