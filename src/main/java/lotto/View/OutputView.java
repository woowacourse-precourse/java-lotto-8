package lotto.View;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class OutputView {

    public void printInfoOfLotto(int lottoCount){
        System.out.println(lottoCount + "개를 구매했습니다.");
        printLottoNumbers(lottoCount);
        System.out.println();
    }

    public void printLottoNumbers(int lottoCount){
        for (int i=0; i<lottoCount; i++){
            List<Integer> lottoNumbers = pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(lottoNumbers);
            String numbers = lottoNumbers.stream()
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
