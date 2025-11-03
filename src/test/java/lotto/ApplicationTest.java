package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationTest extends NsTest {
    private static final String ERROR_MESSAGE = "[ERROR]";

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

    @Test
    void 예외_테스트() {
        assertSimpleTest(() -> {
            runException("1000j");
            assertThat(output()).contains(ERROR_MESSAGE);
        });
    }

    @Test
    @DisplayName("1등 당첨 테스트")
    void _1등_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "[1, 2, 3, 4, 5, 6]",
                            "6개 일치 (2,000,000,000원) - 1개",
                            "총 수익률은 200000000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 5, 6)
        );
    }

    @Test
    @DisplayName("2등 당첨 테스트")
    void _2등_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,7", "6");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "[1, 2, 3, 4, 5, 6]",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 1개",
                            "총 수익률은 3000000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 5, 6)
        );
    }

    @Test
    @DisplayName("3등 당첨 테스트")
    void _3등_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,7", "8");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "[1, 2, 3, 4, 5, 6]",
                            "5개 일치 (1,500,000원) - 1개",
                            "총 수익률은 150000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 5, 6)
        );
    }

    @Test
    @DisplayName("당첨되지 않는 경우 (꽝) 테스트")
    void _꽝_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "[10, 11, 12, 13, 14, 15]",
                            "3개 일치 (5,000원) - 0개",
                            "4개 일치 (50,000원) - 0개",
                            "5개 일치 (1,500,000원) - 0개",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
                            "6개 일치 (2,000,000,000원) - 0개",
                            "총 수익률은 0.0%입니다."
                    );
                },
                List.of(10, 11, 12, 13, 14, 15)
        );
    }


    @Nested
    @DisplayName("구입 금액 예외 테스트")
    class PurchaseAmountExceptionTest {

        @Test
        @DisplayName("구입 금액이 숫자가 아닌 경우")
        void 구입금액이_숫자가_아닌_경우() {
            assertSimpleTest(() -> {
                runException("1000j");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("구입 금액이 1000원 단위가 아닌 경우")
        void 구입금액이_1000원_단위가_아닌_경우() {
            assertSimpleTest(() -> {
                runException("1500");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("구입 금액이 1000원 미만인 경우")
        void 구입금액이_1000원_미만인_경우() {
            assertSimpleTest(() -> {
                runException("500");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("구입 금액이 0원인 경우")
        void 구입금액이_0원인_경우() {
            assertSimpleTest(() -> {
                runException("0");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("당첨 번호 예외 테스트")
    class WinningNumbersExceptionTest {

        @Test
        @DisplayName("당첨 번호에 숫자가 아닌 값이 포함된 경우")
        void 당첨번호에_숫자가_아닌_값이_포함된_경우() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,a");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("당첨 번호의 개수가 6개가 아닌 경우")
        void 당첨번호의_개수가_6개가_아닌_경우() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("당첨 번호에 중복된 숫자가 있는 경우")
        void 당첨번호에_중복된_숫자가_있는_경우() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,5");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("당첨 번호가 1~45 범위를 벗어난 경우 (46)")
        void 당첨번호가_범위를_벗어난_경우_46() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,46");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("당첨 번호가 1~45 범위를 벗어난 경우 (0)")
        void 당첨번호가_범위를_벗어난_경우_0() {
            assertSimpleTest(() -> {
                runException("1000", "0,1,2,3,4,5");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("보너스 번호 예외 테스트")
    class BonusNumberExceptionTest {

        @Test
        @DisplayName("보너스 번호가 숫자가 아닌 경우")
        void 보너스번호가_숫자가_아닌_경우() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "a");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("보너스 번호가 1~45 범위를 벗어난 경우 (46)")
        void 보너스번호가_범위를_벗어난_경우_46() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "46");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("보너스 번호가 1~45 범위를 벗어난 경우 (0)")
        void 보너스번호가_범위를_벗어난_경우_0() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "0");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("보너스 번호가 당첨 번호와 중복되는 경우")
        void 보너스번호가_당첨번호와_중복되는_경우() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "6");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
