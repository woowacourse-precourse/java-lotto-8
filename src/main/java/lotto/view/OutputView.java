package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import lotto.domain.LottoResult;
import lotto.domain.Rank;

public class OutputView {

    public void printLottos(List<Lotto> lottos) {
        System.out.println();

        String description = String.format("%d개를 구매했습니다.", lottos.size());
        System.out.println(description);

        lottos.forEach(this::printLotto);
    }

    private void printLotto(Lotto lotto) {
        List<LottoNumber> numbers = lotto.getNumbers();
        List<Integer> values = numbers.stream()
                .map(LottoNumber::getNumber)
                .toList();
        System.out.println(values);
    }

    public void printResult(LottoResult result, double returnRate) {
        System.out.println("\n당첨 통계\n---");
        printRankStatistics(result);
        printReturnRate(returnRate);
    }

    private void printRankStatistics(LottoResult result) {
        printRank(Rank.FIFTH, result);
        printRank(Rank.FOURTH, result);
        printRank(Rank.THIRD, result);
        printRank(Rank.SECOND, result);
        printRank(Rank.FIRST, result);
    }

    private void printRank(Rank rank, LottoResult result) {
        String description = RankDescription.format(rank, result.getCountByRank(rank));
        System.out.println(description);
    }

    private void printReturnRate(double returnRate) {
        String description = String.format("총 수익률은 %.1f%%입니다.", returnRate);
        System.out.println(description);
    }

    public void printError(String message) {
        System.out.println(message);
    }
}
