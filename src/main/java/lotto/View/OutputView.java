package lotto.View;

import lotto.Model.Lotto;
import lotto.Model.LottoResult;
import lotto.Model.Lottos;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class OutputView {

    public void printLottoCount(Lottos lottos){

        int lottoCount = lottos.getLottos().size();

        System.out.println(lottoCount + "개를 구매했습니다.");
        printLottoNumbers(lottos);
        System.out.println();

    }

    public void printLottoNumbers(Lottos lottos){
        for (Lotto lotto : lottos.getLottos()){
            String numbers = lotto.getNumbers().stream()
                                            .map(String::valueOf)
                                            .collect(Collectors.joining(", "));
            System.out.println("[" + numbers + "]");
        }
    }

    public void printResult(LottoResult lottoResult, int lottoPrice){

        String roundedProfitRate = lottoResult.calculateProfitRate(lottoPrice);

        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.println("3개 일치 (5,000원) - " + lottoResult.getFifthPrize() + "개");
        System.out.println("4개 일치 (50,000원) - " + lottoResult.getFourthPrize() + "개");
        System.out.println("5개 일치 (1,500,000원) - " + lottoResult.getThirdPrize() + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + lottoResult.getSecondPrize() + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + lottoResult.getFirstPrize() + "개");

        System.out.println("총 수익률은 " + roundedProfitRate + "%입니다.");

    }

}
