package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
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
    void 금액_잘못후_재입력_정상_진행() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    // 금액 1500(에러) → 8000(정상) → 당첨 → 보너스
                    run("1500", "8000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains("[ERROR]");
                    assertThat(output()).contains("8개를 구매했습니다.");
                    // 최소한 통계 헤더까지 나왔는지 확인
                    assertThat(output()).contains("당첨 통계", "---", "총 수익률은 ");
                },
                // 이후 로또 8장 생성용 난수 시퀀스 (기존 해피패스와 동일하게 둬도 됨)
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
    void 당첨번호_공백_포함_정상_파싱() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1, 2 , 3,4 ,5, 6", "7");
                    assertThat(output()).contains("1개를 구매했습니다.");
                    assertThat(output()).contains("당첨 통계", "---");
                },
                List.of(1, 10, 11, 12, 13, 14) // 1장만 필요
        );
    }

    @Test
    void 보너스번호가_당첨과_중복이면_ERROR() {
        assertSimpleTest(() -> {
            // 금액 정상 → 당첨 번호 정상 → 보너스 번호가 당첨과 중복(예: 6)
            runException("1000", "1,2,3,4,5,6", "6");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Test
    void 당첨번호_범위_벗어나면_ERROR() {
        assertSimpleTest(() -> {
            // 0 포함
            runException("1000", "0,2,3,4,5,6", "7");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Test
    void 보너스번호_범위_벗어나면_ERROR() {
        assertSimpleTest(() -> {
            runException("1000", "1,2,3,4,5,6", "46");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Test
    void 구입금액_1000배수_아니면_ERROR() {
        assertSimpleTest(() -> {
            runException("2500");
            assertThat(output()).contains("[ERROR]");
        });
    }

    @Test
    void 최소금액_한장_구매_출력형식_검증() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains("1개를 구매했습니다.");
                    // 한 줄의 티켓 출력이 존재하는지 확인
                    // 통계 출력 존재
                    assertThat(output()).contains("당첨 통계", "---", "총 수익률은 ");
                },
                List.of(2, 4, 6, 8, 10, 12)
        );
    }


    @Test
    void 수익률_반올림_소수점_한자리() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("2000", "1,2,3,4,5,6", "7");
                    // 내부 로직에 따라 값은 달라질 수 있으니, 포맷 검증 위주로
                    assertThat(output()).containsPattern("총 수익률은 \\d+(\\.\\d)?%입니다\\.");
                },
                List.of(1, 2, 3, 10, 20, 30), // 1장
                List.of(4, 5, 6, 11, 21, 31) // 1장 (총 2장)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
