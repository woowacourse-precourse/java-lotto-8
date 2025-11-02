package lotto.view.outputview.console;

import lotto.lotto.model.Lotto;
import lotto.view.outputview.OutputView;

import java.util.List;

public class ConsoleOutputView implements OutputView {
    public void LottosOutputView(List<Lotto> lottos){
        System.out.println(lottos.size()+"개를 구매했습니다.");
        for(Lotto lotto:lottos){
            String result="[";
            for(int number:lotto.getNumbers()) {
                result += number + " ,";
            }
            result = result.substring(0,result.length()-2);
            result+="]";
            System.out.println(result);
        }
    }
}
