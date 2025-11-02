package lotto.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

class ResultTest {

    @Test
    void Result_초기_Rank값_세팅_확인(){
        //given
        Rank testData = Rank.FOUR_MATCH;
        int testAmount = 1;
        Map<Rank, Integer> set = new EnumMap<>(Rank.class);
        set.put(testData, testAmount);
        //when
        Result result = new Result(set);
        //then
        for(Rank r : Rank.values()){
            System.out.println(r + " " + result.getCount(r));
            if(r.equals(testData)){
                Assertions.assertThat(result.getCount(r)).isEqualTo(testAmount);
                continue;
            }
            Assertions.assertThat(result.getCount(r)).isEqualTo(0);
        }
    }

    @Test
    void 수익률_계산_기능_테스트(){
        //given
        Map<Rank, Integer> set = new EnumMap<>(Rank.class);
        set.put(Rank.THREE_MATCH, 1);
        Result test = new Result(set);
        Money money = new Money(8000);
        //when
        float result = test.calculateProfitPercent(money);
        //then
        Assertions.assertThat(result).isEqualTo(62.5f);
    }

    @Test
    void 수익률이_없을때_테스트(){
        //given
        Map<Rank, Integer> set = new EnumMap<>(Rank.class);
        Result test = new Result(set);
        Money money = new Money(8000);
        //when
        float result = test.calculateProfitPercent(money);
        //then
        Assertions.assertThat(result).isEqualTo(0f);
    }
}