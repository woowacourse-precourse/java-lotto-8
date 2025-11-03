package lotto.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.domain.Rank;
import lotto.domain.WinningResult;
import lotto.domain.dto.LottoDto;
import lotto.domain.dto.LottosDto;

public class OutputView {

    public void printBuyingHistory(LottosDto lottos) {
        StringBuffer sb = new StringBuffer();
        sb.append(lottos.lottos().size()).append("개를 구매했습니다.").append("\n");

        for (LottoDto lotto : lottos.lottos()) {
            printLotto(sb, lotto);
        }
        System.out.println(sb);
    }

    public void printWinningResult(WinningResult winningResult) {
        StringBuffer sb = new StringBuffer();
        printResultHeader(sb);
        printResult(sb, winningResult);
        System.out.println(sb);
    }

    public void printRateOfReturn(double rate) {
        StringBuffer sb = new StringBuffer();
        sb.append(String.format("총 수익률은 %.1f%%입니다.\n", rate * 100));
        System.out.println(sb);
    }

    private void printResult(StringBuffer sb, WinningResult winningResult) {
        Rank[] printOrder = {Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST};

        for (Rank rank : printOrder) {
            sb.append(String.format("%d개 일치", rank.getMatchCount()));
            if (rank.isRequireBonus()) {
                sb.append(", 보너스 볼 일치");
            }
            sb.append(String.format(" (%,d원) - %d개", rank.getReward(), winningResult.getRankCount(rank)));
            sb.append("\n");
        }
    }

    private void printResultHeader(StringBuffer sb) {
        sb.append("당첨 통계\n");
        sb.append("---\n");
    }

    private void printLotto(StringBuffer sb, LottoDto lotto) {
        List<Integer> numbers = new ArrayList<>(lotto.numbers());
        Collections.sort(numbers);

        sb.append("[");
        for (int i = 0; i < numbers.size(); i++) {
            sb.append(numbers.get(i));
            if (i != numbers.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]\n");
    }
}
