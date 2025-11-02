package lotto.view.outputview.console;

import lotto.config.constant.WinningReward;
import lotto.lotto.model.Lotto;
import lotto.lotto.model.Result;
import lotto.view.message.InputMessage;
import lotto.view.outputview.OutputView;

import java.util.List;

public class ConsoleOutputView implements OutputView {
    @Override
    public void printLottosList(List<Lotto> lottos){
        System.out.println(lottos.size()+"개를 구매했습니다.");
        for(Lotto lotto:lottos){
            String result="[";
            for(int number:lotto.getNumbers()) {
                result += number + ", ";
            }
            result = result.substring(0,result.length()-2);
            result+="]";
            System.out.println(result);
        }
    }

    @Override
    public void printLastResult(Result result, int inputCost){
        System.out.println(InputMessage.START_MESSAGE);
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - "+result.getFifth()+"개");
        System.out.println("4개 일치 (50,000원) - "+result.getFourth()+"개");
        System.out.println("5개 일치 (1,500,000원) - "+result.getThird()+"개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - "+result.getSecond()+"개");
        System.out.println("6개 일치 (2,000,000,000원) - "+result.getFirst()+"개");
        double rate = calculateReturnRate(result, inputCost);
        System.out.printf("총 수익률은 %.1f%%입니다.%n", rate);
    }

    @Override
    public double calculateReturnRate(Result result, int inputCost){
        double resultValue =
                result.getFirst()* WinningReward.FIRST.getReward()+
                result.getSecond()* WinningReward.SECOND.getReward()+
                result.getThird()* WinningReward.THIRD.getReward()+
                result.getFourth()* WinningReward.FOURTH.getReward()+
                result.getFifth()*WinningReward.FIFTH.getReward();
        return (resultValue / inputCost) * 100;
    }
}
