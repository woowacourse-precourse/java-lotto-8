package lotto.View;

import lotto.Model.Lotto;
import lotto.Model.LottoResult;
import lotto.Model.Lottos;
import lotto.Model.Rank;

import java.text.NumberFormat;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class OutputView {

    private static final Locale LOCALE_KR = Locale.KOREA;
    private static final NumberFormat NF = NumberFormat.getInstance(LOCALE_KR);

    public void printLottoCount(Lottos lottos){

        int lottoCount = lottos.getLottos().size();

        System.out.println(lottoCount + "개를 구매했습니다.");
        printLottoNumbers(lottos);
        System.out.println();

    }

    public void printLottoNumbers(Lottos lottos){
        for (Lotto lotto : lottos.getLottos()){
            List<Integer> sortedNumbers = lotto.getNumbers().stream()
                                                            .sorted()
                                                            .toList();
            String numbers = sortedNumbers.stream()
                                            .map(String::valueOf)
                                            .collect(Collectors.joining(", "));
            System.out.println("[" + numbers + "]");
        }
    }

    public void printResult(LottoResult lottoResult, int purchasePrice){

        System.out.println("당첨 통계");
        System.out.println("---");

        List<Rank> printOrder = List.of(
                Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST
        );

        for (Rank r : printOrder){
            String line = switch (r){
                case FIRST -> "6개 일치 (" + printMoney(r.getPrize()) + "원) - " + count(lottoResult, r) + "개";
                case SECOND -> "5개 일치, 보너스 볼 일치 (" + printMoney(r.getPrize()) + "원) - " + count(lottoResult, r) + "개";
                case THIRD -> "5개 일치 (" + printMoney(r.getPrize()) + "원) - " + count(lottoResult, r) + "개";
                case FOURTH -> "4개 일치 (" + printMoney(r.getPrize()) + "원) - " + count(lottoResult, r) + "개";
                case FIFTH -> "3개 일치 (" + printMoney(r.getPrize()) + "원) - " + count(lottoResult, r) + "개";
                default -> null;
            };
            if (line != null){
                System.out.println(line);
            }
        }

        double profitRate = lottoResult.getProfitRate(purchasePrice);
        System.out.println("총 수익률은 " + String.format("%.1f", profitRate) + "%입니다.");

    }

    private String printMoney(long money){
        return NF.format(money);
    }

    private String count(LottoResult lottoResult, Rank rank){
        return NF.format(lottoResult.getCount(rank));
    }

}
