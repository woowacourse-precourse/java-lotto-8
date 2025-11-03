package lotto.view;

import java.util.List;
import java.util.Map;
import lotto.controller.LottoDto;
import lotto.model.Rank;

public class Output {

    public void requestPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void errorMessage(String message) {
        System.out.println(message);
    }

    public void buyTicket(int ticket) {
        System.out.println(ticket + "개를 구매했습니다.");
    }

    public void printLottoBundle(List<LottoDto> lottoBundleDto) {
        lottoBundleDto.forEach(lottoDto -> System.out.println(lottoDto.numbers()));
    }

    public void requestWinningNumber() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void requestBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printLottoStatistic(Map<Rank, Integer> statistic) {
        System.out.println("3개 일치 (5,000원) - " + statistic.get(Rank.MATCH_THREE) + "개");
        System.out.println("4개 일치 (50,000원) - " + statistic.get(Rank.MATCH_FOUR) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + statistic.get(Rank.MATCH_FIVE) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + statistic.get(Rank.MATCH_FIVE_AND_BONUS) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + statistic.get(Rank.MATCH_SIX) + "개");
    }

    public void printTotalPrizeRate(double totalPrizeRate) {
        System.out.println("총 수익률은 " + String.format("%,.1f", totalPrizeRate) + "%입니다.");
    }
}
