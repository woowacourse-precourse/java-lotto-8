package lotto.view.Output;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.Application;
import lotto.model.Lotto;
import lotto.model.LottoResult;
import lotto.model.PrizeEnum;
import lotto.view.OutputView;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class OutputViewTest extends NsTest {

    private OutputView outputView;

    @BeforeEach
    void setUp(){
        outputView = new OutputView();
    }

    @Test
    void 발행한_로또_출력(){
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1,3,5,7,9,11)),
                new Lotto(List.of(2,4,6,8,10,12))
        );
        outputView.printLottos(lottos);

        assertThat(output()).contains("2개를 구매했습니다"); // ViewEnum.OUTPUT_COUNT_MSG.printf(lottos.size())
        assertThat(output()).contains("[1, 3, 5, 7, 9, 11]");
        assertThat(output()).contains("[2, 4, 6, 8, 10, 12]");
    }

    @Test
    void 총_결과_출력(){
        LottoResult result = new LottoResult(
                new Lotto(List.of(1,2,3,4,5,6)), 7);

        Map<PrizeEnum, Integer> map = result.getResult();
        for(PrizeEnum p : PrizeEnum.values()){
            if(p != PrizeEnum.MISS){
                map.put(p, 1);
            }
        }
        outputView.printResult(result);

        assertThat(output()).contains("당첨 통계\n---");
        assertThat(output()).contains("3개 일치");
        assertThat(output()).contains("4개 일치");
        assertThat(output()).contains("5개 일치, 보너스 볼 일치");
        assertThat(output()).contains("6개 일치");
        assertThat(output()).contains("총 수익률은 40631100.0%입니다.");
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
