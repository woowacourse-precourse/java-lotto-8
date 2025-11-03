package lotto;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;

class ApplicationFunctionalTest extends NsTest {

    @Test
    void 일등_당첨_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "6개 일치 (2,000,000,000원) - 1개",
                            "총 수익률은 200000000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 5, 6)
        );
    }

    @Test
    void 이등_당첨_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "5개 일치, 보너스 볼 일치 (30,000,000원) - 1개",
                            "총 수익률은 3000000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 5, 7)
        );
    }

    @Test
    void 삼등_당첨_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "5개 일치 (1,500,000원) - 1개",
                            "총 수익률은 150000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 5, 8)
        );
    }

    @Test
    void 사등_당첨_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "4개 일치 (50,000원) - 1개",
                            "총 수익률은 5000.0%입니다."
                    );
                },
                List.of(1, 2, 3, 4, 10, 11)
        );
    }

    @Test
    void 오등_당첨_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
                            "3개 일치 (5,000원) - 1개",
                            "총 수익률은 500.0%입니다."
                    );
                },
                List.of(1, 2, 3, 10, 11, 12)
        );
    }

    @Test
    void 꽝_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("1000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "1개를 구매했습니다.",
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

    @Test
    void 복수_당첨_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    run("3000", "1,2,3,4,5,6", "7");
                    assertThat(output()).contains(
                            "3개를 구매했습니다.",
                            "3개 일치 (5,000원) - 1개",
                            "4개 일치 (50,000원) - 1개",
                            "5개 일치 (1,500,000원) - 1개",
                            "총 수익률은 51833.3%입니다."
                    );
                },
                List.of(1, 2, 3, 10, 11, 12),
                List.of(1, 2, 3, 4, 10, 11),
                List.of(1, 2, 3, 4, 5, 8)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}