package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationTest extends NsTest {
    private static final String ERROR = "[ERROR]";

    @DisplayName("정상 시나리오")
    @Test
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

    /* ===== 현금 입력/구입 금액 ===== */
    @DisplayName("구매 금액이 숫자가 아니면 예외")
    @Test
    void 구매금액_숫자아님_예외() {
        assertSimpleTest(() -> {
            runException("1000j");
            assertThat(output()).contains(ERROR, "숫자만 입력할 수 있습니다.");
        });
    }

    @DisplayName("구매 금액이 실수(소수점)면 예외")
    @Test
    void 구매금액_실수_예외() {
        assertSimpleTest(() -> {
            runException("3000.5");
            assertThat(output()).contains(ERROR, "정수만 입력할 수 있습니다.");
        });
    }

    @DisplayName("구매 금액이 0 또는 음수면 예외")
    @Test
    void 구매금액_0또는음수_예외() {
        assertSimpleTest(() -> {
            runException("0");
            assertThat(output()).contains(ERROR, "구입 금액은 양수여야 합니다.");
        });
        assertSimpleTest(() -> {
            runException("-1000");
            assertThat(output()).contains(ERROR, "구입 금액은 양수여야 합니다.");
        });
    }

    @DisplayName("구매 금액이 1,000원 단위가 아니면 예외")
    @Test
    void 구매금액_천원단위아님_예외() {
        assertSimpleTest(() -> {
            runException("1500");
            assertThat(output()).contains(ERROR, "구입 금액은 1,000원 단위여야 합니다.");
        });
    }

    /* ===== 당첨 번호 ===== */
    @DisplayName("당첨 번호 개수가 6개가 아니면 예외 후 재입력")
    @Test
    void 당첨번호_개수아님_예외() {
        assertSimpleTest(() -> {
            run(
                    "1000",
                    "1,2,3,4,5",          // 잘못(5개)
                    "1,2,3,4,5,6",        // 정상(재입력)
                    "7"                   // 보너스
            );
            assertThat(output()).contains(ERROR, "당첨 번호는 6개여야 합니다.");
        });
    }

    @DisplayName("당첨 번호가 범위를 벗어나면 예외 후 재입력")
    @Test
    void 당첨번호_범위_예외() {
        // 하한 미만
        assertSimpleTest(() -> {
            run("1000", "0,2,3,4,5,6", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(ERROR, "당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
        });
        // 상한 초과
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,46", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(ERROR, "당첨 번호는 1부터 45 사이의 숫자여야 합니다.");
        });
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외 후 재입력")
    @Test
    void 당첨번호_중복_예외() {
        assertSimpleTest(() -> {
            run("1000", "1,1,3,4,5,6", "1,2,3,4,5,6", "7");
            assertThat(output()).contains(ERROR, "당첨 번호는 중복되지 않아야 합니다.");
        });
    }

    /* ===== 보너스 번호 ===== */
    @DisplayName("보너스 번호가 숫자가 아니면 예외 후 재입력")
    @Test
    void 보너스번호_숫자아님_예외() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "7a", "7");
            assertThat(output()).contains(ERROR, "숫자만 입력할 수 있습니다.");
        });
    }

    @DisplayName("보너스 번호가 실수면 예외 후 재입력")
    @Test
    void 보너스번호_실수_예외() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "7.5", "7");
            assertThat(output()).contains(ERROR, "정수만 입력할 수 있습니다.");
        });
    }

    @DisplayName("보너스 번호가 공백이면 예외 후 재입력")
    @Test
    void 보너스번호_공백_예외() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "   ", "7");
            assertThat(output()).contains(ERROR, "숫자만 입력할 수 있습니다.");
        });
    }

    @DisplayName("보너스 번호가 0/음수면 예외 후 재입력")
    @Test
    void 보너스번호_0또는음수_예외() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "0", "7");
            assertThat(output()).contains(ERROR, "보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        });
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "-1", "7");
            assertThat(output()).contains(ERROR, "보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        });
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복이면 예외 후 재입력")
    @Test
    void 보너스번호_당첨번호와중복_예외() {
        assertSimpleTest(() -> {
            run("1000", "1,2,3,4,5,6", "6", "7");
            assertThat(output()).contains(ERROR, "보너스 번호는 당첨 번호와 중복되지 않아야 합니다.");
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
