package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import jdk.jfr.Description;
import org.junit.jupiter.api.RepeatedTest;

public class MakeRandomNumTest {
    private static final int MINIMUM = 1;
    private static final int MAXIMUM = 45;

    @Description("1 ~ 45까지 번호 중 하나를 생성하는지 확인")
    @RepeatedTest(45)
    public void 무작위_번호_생성_테스트() {
        //given
        int min = MINIMUM;
        int max = MAXIMUM;

        //when
        int ranNum = NumberManager.makeRandomNum(MINIMUM,MAXIMUM);

        //then
        assertTrue(ranNum >= MINIMUM && ranNum <= MAXIMUM);
    }
}
