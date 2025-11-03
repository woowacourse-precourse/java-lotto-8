package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationTest extends NsTest {
    private static final String ERROR_MESSAGE_PREFIX = "[ERROR]";

    @Test
    @DisplayName("기능 테스트: 정상적인 구매 및 통계 출력")
    void 기능_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("8000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "8개를 구매했습니다.",
                            "[8, 21, 23, 41, 42, 43]",
                            "[3, 5, 11, 16, 32, 38]",
                            "[7, 11, 16, 35, 36, 44]",
                            "[1, 8, 11, 31, 41, 42]",
                            "[13, 14, 16, 38, 42, 45]",
                            "[7, 11, 30, 40, 42, 43]",
                            "[2, 13, 22, 32, 38, 45]",
                            "[1, 3, 5, 14, 22, 45]",
                            "3개 일치 (5,000원) - 1개",
                            "4개 일치 (50,000원) - 0개",
                            "5개 일치 (1,500,000원) - 0개",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                            "6개 일치 (2,000,000,000원) - 0개",
                            "총 수익률은 62.5%입니다."
                    );
                },
                List.of(8, 21, 23, 41, 42, 43),
                List.of(3, 5, 11, 16, 32, 38),
                List.of(7, 11, 16, 35, 36, 44),
                List.of(1, 8, 11, 31, 41, 42),
                List.of(13, 14, 16, 38, 42, 45),
                List.of(7, 11, 30, 40, 42, 43),
                List.of(2, 13, 22, 32, 38, 45),
                List.of(1, 3, 5, 14, 22, 45)
        );
    }

    @Test
    @DisplayName("예외 테스트: 구입 금액이 숫자가 아닐 경우 재입력")
    void 예외_구입금액_숫자아님() {
        assertSimpleTest(() -> {
            run("1000j", "1000", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 구입 금액은 숫자여야 합니다.",
                    "1개를 구매했습니다."
            );
        });
    }

    @Test
    @DisplayName("예외 테스트: 구입 금액이 1000원 단위가 아닐 경우 재입력")
    void 예외_구입금액_1000원단위() {
        assertSimpleTest(() -> {
            run("1500", "1000", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 구입 금액은 1,000원 단위여야 합니다.",
                    "1개를 구매했습니다."
            );
        });
    }

    @Test
    @DisplayName("예외 테스트: 구입 금액이 0 이하일 경우 재입력")
    void 예외_구입금액_0이하() {
        assertSimpleTest(() -> {
            run("0", "1000", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 구입 금액은 0보다 커야 합니다.",
                    "1개를 구매했습니다."
            );
        });
    }

    @Test
    @DisplayName("예외 테스트: 당첨 번호가 6개가 아닐 경우 재입력")
    void 예외_당첨번호_6개() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 로또 번호는 6개여야 합니다.",
                    "보너스 번호를 입력해 주세요."
            );
        });
    }

    @Test
    @DisplayName("예외 테스트: 당첨 번호에 중복이 있을 경우 재입력")
    void 예외_당첨번호_중복() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,5", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 로또 번호는 중복될 수 없습니다.",
                    "보너스 번호를 입력해 주세요."
            );
        });
    }

    @Test
    @DisplayName("예외 테스트: 보너스 번호가 당첨 번호와 중복될 경우 재입력")
    void 예외_보너스번호_중복() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "6", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 보너스 번호는 당첨 번호와 중복될 수 없습니다.",
                    "당첨 통계"
            );
        });
    }

    @Test
    @DisplayName("예외 테스트: 보너스 번호가 1~45 범위를 벗어날 경우 재입력")
    void 예외_보너스번호_범위() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "46", "7");
            assertThat(output()).contains(
                    ERROR_MESSAGE_PREFIX + " 보너스 번호는 1부터 45 사이의 숫자여야 합니다.",
                    "당첨 통계"
            );
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
