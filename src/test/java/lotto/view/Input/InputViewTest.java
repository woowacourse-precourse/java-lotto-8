package lotto.view.Input;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.view.InputValidator;
import lotto.view.InputView;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class InputViewTest extends NsTest {
    int res = 0;
    @Test
    void 입력금액_정상처리(){
        assertSimpleTest(() -> {
            run("1000");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(res).isEqualTo(1000);
        });
    }

    @Test
    void 입력금액_공백문자_예외처리(){
        assertSimpleTest(() -> {
            run("   1000   ");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(res).isEqualTo(1000);
        });
    }

    @Test
    void 입력금액_음수_예외(){
        assertSimpleTest(() -> {
            run("-1000", "1000");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(output()).contains("[ERROR] 구입 금액은 0보다 커야 합니다.");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(res).isEqualTo(1000);
        });
    }

    @Test
    void 입력금액_단위_예외(){
        assertSimpleTest(() -> {
            run("1234", "5000");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(output()).contains("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(res).isEqualTo(5000);
        });
    }

    @Test
    void 입력금액_정수X_예외(){
        assertSimpleTest(() -> {
            run("money", "5000");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(output()).contains("[ERROR] 유효하지 않은 숫자 형식입니다.");
            assertThat(output()).contains("구입금액을 입력해 주세요.");
            assertThat(res).isEqualTo(5000);
        });
    }

    @Override
    public void runMain(){
        InputView inputView = new InputView(new InputValidator());
        res = inputView.insertMoney();
    }
}
