package lotto;

import static lotto.LottoConstants.LOTTO_HIT_SECOND;
import static lotto.LottoConstants.LOTTO_PRIZE_SECOND;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatException;
import static org.assertj.core.api.Assertions.assertThatNoException;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

public class CheckerTest {
    private static final Round TEST_ROUND = Round.makeRound("1, 2, 3, 4, 5, 6", "7");

    @Test
    void 당첨금액_합계가_INT_범위를_벗어나도_성공한다() {
        assertThatNoException().isThrownBy(() ->
                new Checker(TEST_ROUND).checkAndPrintLottoResult(List.of(
                                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                                new Lotto(List.of(1, 2, 3, 4, 5, 6))
                        )
                ));
    }

    @Test
    void 수익률이_소수점_둘째자리에서_반올림된다() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out; // 기존 System.out 저장
        System.setOut(new PrintStream(outContent));

        new Checker(TEST_ROUND).checkAndPrintLottoResult(List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(8, 9, 10, 11, 12, 13)),
                new Lotto(List.of(8, 9, 10, 11, 12, 13))
        ));
        assertThat(outContent.toString()).contains("총 수익률은 166.7%입니다.");
        System.setOut(originalOut);
    }

    @Test
    void 보너스_번호로_2등을_구분한다() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out; // 기존 System.out 저장
        System.setOut(new PrintStream(outContent));

        new Checker(TEST_ROUND).checkAndPrintLottoResult(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(8, 9, 10, 11, 12, 13)),
                new Lotto(List.of(8, 9, 10, 11, 12, 13))
        ));
        assertThat(outContent.toString()).contains(String.format("%d개 일치, 보너스 볼 일치 (%s원) - 1개", LOTTO_HIT_SECOND,
                NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRIZE_SECOND)));
        System.setOut(originalOut);
    }

    @Test
    void 사용한_CHECKER를_재사용하면_예외가_발생한다() {
        assertThatException().isThrownBy(() -> {
            Checker checker = new Checker(TEST_ROUND);

            checker.checkAndPrintLottoResult(List.of(
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6))
            ));

            checker.checkAndPrintLottoResult(List.of(
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                    new Lotto(List.of(1, 2, 3, 4, 5, 6))
            ));
        }).isInstanceOf(IllegalStateException.class);
    }
}
