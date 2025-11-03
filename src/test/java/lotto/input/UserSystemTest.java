package lotto.input;

import camp.nextstep.edu.missionutils.test.NsTest;
import lotto.Application;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class UserSystemTest extends NsTest {
    private static final String ERROR_MESSAGE = "[ERROR]";

    @Test
    @DisplayName("구입 금액이 숫자가 아닐 경우 예외 메시지가 출력된다")
    void 구입금액_예외_테스트_숫자아님() {
        assertSimpleTest(() -> {
            runException("1000j");
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("구입 금액이 1000원 단위가 아닐 경우 예외 메시지가 출력된다")
    void 구입금액_예외_테스트_단위불일치() {
        assertSimpleTest(() -> {
            runException("1500");
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외 메시지가 출력된다")
    void 당첨번호_예외_테스트_범위초과() {
        assertSimpleTest(() -> {
            runException(
                    "8000",
                    "0,2,3,4,5,6"
            );
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("당첨 번호에 중복 숫자가 있으면 예외 메시지가 출력된다")
    void 당첨번호_예외_테스트_중복존재() {
        assertSimpleTest(() -> {
            runException(
                    "8000",
                    "1,2,3,3,4,5"
            );
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아닐 경우 예외 메시지가 출력된다")
    void 당첨번호_예외_테스트_개수부족() {
        assertSimpleTest(() -> {
            runException(
                    "8000",
                    "1,2,3,4,5"
            );
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외 메시지가 출력된다")
    void 보너스번호_예외_테스트_범위초과() {
        assertSimpleTest(() -> {
            runException(
                    "8000",
                    "1,2,3,4,5,6",
                    "50"
            );
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아닐 경우 예외 메시지가 출력된다")
    void 보너스번호_예외_테스트_숫자아님() {
        assertSimpleTest(() -> {
            runException(
                    "8000",
                    "1,2,3,4,5,6",
                    "a"
            );
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외 메시지가 출력된다")
    void 보너스번호_예외_테스트_중복() {
        assertSimpleTest(() -> {
            runException(
                    "8000",
                    "1,2,3,4,5,6",
                    "3"
            );
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
