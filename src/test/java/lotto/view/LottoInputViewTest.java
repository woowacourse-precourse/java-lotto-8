package lotto.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.Application;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LottoInputViewTest extends NsTest {
    private LottoInputView lottoInputView;

    @BeforeEach
    void setUp() {
        lottoInputView = new LottoInputView();
    }

    @Test
    void 로또_구입_금액을_입력_받는다() {
        run("1000");
        String amount = lottoInputView.inputAmount();

        assertEquals("1000", amount);
    }

    @Test
    void 당첨_번호를_입력_받는다() {
        run("1,2,3,4,5,6");
        List<String> winningLotto = lottoInputView.inputWinningLotto();

        assertEquals(List.of("1","2","3","4","5","6"), winningLotto);
    }

    @Test
    void 보너스_번호를_입력_받는다() {
        run("7");
        String bonus = lottoInputView.inputBonusNumber();

        assertEquals("7", bonus);
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
