package lotto;

import lotto.domain.Rank;
import lotto.presentation.Output;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.EnumMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class OutputTest {

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private PrintStream originOut;

    @BeforeEach
    void setUp() {
        originOut = System.out;
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originOut);
    }

    @Test
    @DisplayName("로또 결과를 출력한다")
    void outputLottoResults() {
        // given: 당첨 통계 (총 6장 구매 가정: 3+2+1+0+0=6)
        Map<Rank, Long> results = new EnumMap<>(Rank.class);
        results.put(Rank.FIFTH, 3L);   // 3개 일치
        results.put(Rank.FOURTH, 2L);  // 4개 일치
        results.put(Rank.THIRD, 1L);   // 5개 일치
        results.put(Rank.SECOND, 0L);  // 5개+보너스
        results.put(Rank.FIRST, 0L);   // 6개 일치

        // when
        Output.printResult(results);

        // then
        String printed = out.toString();

        // 헤더
        assertThat(printed).contains("당첨 통계");
        assertThat(printed).contains("---------");

        // 각 등수 라인
        assertThat(printed).contains("3개 일치 (5,000원) - 3개");
        assertThat(printed).contains("4개 일치 (50,000원) - 2개");
        assertThat(printed).contains("5개 일치 (1,500,000원) - 1개");
        assertThat(printed).contains("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개");
        assertThat(printed).contains("6개 일치 (2,000,000,000원) - 0개");

        // 수익률 문구
        assertThat(printed).contains("총 수익률은 ");
        assertThat(printed).contains("26916.7%입니다.");
    }
}