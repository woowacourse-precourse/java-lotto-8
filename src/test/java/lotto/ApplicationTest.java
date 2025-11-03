package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("통합 테스트")
class ApplicationTest extends NsTest {
    private static final String ERROR_MESSAGE = "[ERROR]";

    @Nested
    @DisplayName("기능 테스트")
    class 기능_테스트 {

        @Test
        @DisplayName("[성공] 8장 구매, 통계 및 수익률 출력")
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
    }

    @Nested
    @DisplayName("구입 금액 입력 검증")
    class 구입금액_입력_검증 {

        @Test
        @DisplayName("[예외] 숫자가 아니면 에러")
        void 구입금액_숫자가_아니면_에러() {
            assertSimpleTest(() -> {
                runException("일천");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 음수면 에러")
        void 구입금액_음수면_에러() {
            assertSimpleTest(() -> {
                runException("-1000");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 0이면 에러")
        void 구입금액_0이면_에러() {
            assertSimpleTest(() -> {
                runException("0");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 천원 단위가 아니면 에러")
        void 구입금액_천원단위가_아니면_에러() {
            assertSimpleTest(() -> {
                runException("2500");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 빈 문자열이면 에러")
        void 구입금액_빈문자열이면_에러() {
            assertSimpleTest(() -> {
                runException("   ");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[성공] 잘못 입력 후 재입력 시 정상 진행")
        void 구입금액_재입력_후_정상_진행() {
            assertRandomUniqueNumbersInRangeTest(
                    () -> {
                        run("2500", "8000", "1,2,3,4,5,6", "7");
                        assertThat(output()).contains(ERROR_MESSAGE);
                        assertThat(output()).contains("8개를 구매했습니다.");
                    },
                    List.of(1, 2, 3, 10, 44, 45),
                    List.of(2, 4, 6, 8, 10, 12),
                    List.of(3, 9, 15, 21, 27, 33),
                    List.of(5, 7, 11, 13, 17, 19),
                    List.of(14, 16, 18, 20, 22, 24),
                    List.of(26, 28, 30, 32, 34, 36),
                    List.of(38, 40, 42, 44, 45, 1),
                    List.of(6, 12, 18, 24, 30, 36)
            );
        }
    }

    @Nested
    @DisplayName("구매 티켓 출력/정렬")
    class 구매_티켓_출력_정렬 {

        @Test
        @DisplayName("[성공] 구매한 로또는 오름차순으로 출력된다")
        void 구매한_로또는_오름차순으로_출력된다() {
            assertRandomUniqueNumbersInRangeTest(
                    () -> {
                        run("1000", "1,2,3,4,5,6", "7");
                        assertThat(output()).contains("[1, 2, 3, 10, 44, 45]");
                    },
                    List.of(45, 1, 3, 2, 44, 10)
            );
        }
    }

    @Nested
    @DisplayName("당첨 번호 입력 검증")
    class 당첨번호_입력_검증 {

        @Test
        @DisplayName("[예외] 6개가 아니면 에러")
        void 당첨번호_6개가_아니면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5", "7");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 중복이 있으면 에러")
        void 당첨번호_중복이면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "1,1,2,3,4,5", "7");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 범위를 벗어나면 에러")
        void 당첨번호_범위밖이면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "0,2,3,4,5,6", "7");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 숫자가 아니면 에러")
        void 당첨번호_숫자아니면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "a,2,3,4,5,6", "7");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("보너스 번호 입력 검증")
    class 보너스번호_입력_검증 {

        @Test
        @DisplayName("[예외] 범위를 벗어나면 에러")
        void 보너스번호_범위밖이면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "46");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 숫자가 아니면 에러")
        void 보너스번호_숫자아니면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "x");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[예외] 당첨 번호와 중복이면 에러")
        void 보너스번호가_당첨번호와_중복이면_에러() {
            assertSimpleTest(() -> {
                runException("1000", "1,2,3,4,5,6", "6");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }

        @Test
        @DisplayName("[성공] 잘못 입력 후 재입력 시 정상 진행")
        void 보너스번호_재입력_후_정상_진행() {
            assertRandomUniqueNumbersInRangeTest(
                    () -> {
                        run("1000", "1,2,3,4,5,6", "6", "7");
                        assertThat(output()).contains(ERROR_MESSAGE);
                        assertThat(output()).contains("당첨 통계");
                    },
                    List.of(1, 2, 3, 10, 44, 45)
            );
        }
    }

    @Nested
    @DisplayName("예외 샘플")
    class 예외_샘플 {

        @Test
        @DisplayName("[예외] 잘못된 구입 금액 형식")
        void 예외_테스트() {
            assertSimpleTest(() -> {
                runException("1000j");
                assertThat(output()).contains(ERROR_MESSAGE);
            });
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
