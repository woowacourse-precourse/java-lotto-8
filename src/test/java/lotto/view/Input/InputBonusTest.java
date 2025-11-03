package lotto.view.Input;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.view.InputValidator;
import lotto.view.InputView;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class InputBonusTest extends NsTest {
    int res;

    @Test
    void 보너스번호_정상입력() {
        assertSimpleTest(() -> {
            run("7");
            assertThat(output()).contains("보너스 번호를 입력해 주세요.");
            assertThat(res).isEqualTo(7);
        });
    }

    @Test
    void 보너스번호_공백_처리() {
        assertSimpleTest(() -> {
            run("  6    ");
            assertThat(output()).contains("보너스 번호를 입력해 주세요.");
            assertThat(res).isEqualTo(6);
        });
    }

    @Test
    void 보너스번호_빈입력_예외() {
        assertSimpleTest(() -> {
            run("", "10");
            assertThat(output()).contains("[ERROR] 입력값이 비어 있습니다.");
            assertThat(res).isEqualTo(10);
        });
    }

    @Test
    void 보너스번호_문자입력_예외() {
        assertSimpleTest(() -> {
            run("a", "30");
            assertThat(output()).contains("[ERROR] 숫자만 입력 가능합니다.");
            assertThat(res).isEqualTo(30);
        });
    }

    @Test
    void 보너스번호_범위_예외() {
        assertSimpleTest(() -> {
            run("0", "46", "15");
            assertThat(output()).contains("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
            assertThat(res).isEqualTo(15);
        });
    }

    @Override
    public void runMain(){
        InputView inputView = new InputView(new InputValidator());
        res = inputView.collectBonus();
    }
}
