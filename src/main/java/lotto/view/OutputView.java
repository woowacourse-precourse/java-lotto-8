package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.PrizeEnum;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printLottos(List<Lotto> lottos){
        ViewEnum.OUTPUT_COUNT_MSG.printf(lottos.size());
        for(Lotto l : lottos){
            System.out.println(l.getNumbers());
        }
    }

    public void printResult(LottoResult result){
        ViewEnum.OUTPUT_FINAL_MSG.print();
        Map<PrizeEnum, Integer> prizeResult = result.getResult();
        for(PrizeEnum rank : PrizeEnum.values()){
            int num = prizeResult.get(rank);
            if(rank == PrizeEnum.FOURTH_PRIZE)
                ViewEnum.OUTPUT_FORTH_MSG.printf(num);
            if(rank == PrizeEnum.THIRD_PRIZE)
                ViewEnum.OUTPUT_THIRD_MSG.printf(num);
            if(rank == PrizeEnum.SECOND_PRIZE)
                ViewEnum.OUTPUT_SECOND_MSG.printf(num);
            if(rank == PrizeEnum.SECOND_BONUS_PRIZE)
                ViewEnum.OUTPUT_SECOND_B_MSG.printf(num);
            if(rank == PrizeEnum.FIRST_PRIZE)
                ViewEnum.OUTPUT_FIRST_MSG.printf(num);
        }
        calStatic(result);
    }

    private void calStatic(LottoResult lottoResult){
        final Integer INPUT = 1000;
        Map<PrizeEnum, Integer> result = lottoResult.getResult();
        float input = 0.0f;
        float total = 0.0f;

        for(PrizeEnum rank : PrizeEnum.values()){
            total += result.get(rank) * rank.getPrize();
            input += result.get(rank) * INPUT;
        }

        ViewEnum.OUTPUT_STATICS_MSG.printf((total / input) * 100);
    }
}
