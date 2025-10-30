package lotto.View;

import lotto.Model.Lotto;
import lotto.Model.Lottos;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class OutputView {

    public void printInfoOfLotto(Lottos lottos){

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

    public void printResult(){
        System.out.println("당첨 통계");
        System.out.println("---");
    }

}
