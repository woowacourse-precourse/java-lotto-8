package model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import jdk.jfr.Description;
import lotto.Lotto;
import org.junit.jupiter.api.Test;

public class DuplicateCheckTest {
    @Description("로또 번호에 중복되는 번호가 있는 경우 true 반환")
    @Test
    public void 중복_되는_로또번호(){
        //given
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,1,3,4,5,6)));

        //when
        boolean dupcheck = lotto.dupCheck();

        //then
        assertTrue(dupcheck);
    }

    @Description("로또 번호에 중복되는 번호가 없는 경우 false 반환")
    @Test
    public void 중복이_없는_로또번호(){
        //given
        Lotto lotto = new Lotto(new ArrayList<Integer>(List.of(1,2,3,4,5,6)));

        //when
        boolean dupcheck = lotto.dupCheck();

        //then
        assertFalse(dupcheck);
    }
}
