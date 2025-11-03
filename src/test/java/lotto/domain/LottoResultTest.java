package lotto.domain;

import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.Lottos;
import lotto.domain.winning.BonusNumber;
import lotto.domain.winning.WinningLotto;
import lotto.domain.winning.WinningNumbers;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LottoResultTest {
    @Test
    void 로또_결과_정상_테스트() {
        // given
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6");
        BonusNumber bonusNumber = new BonusNumber("7");
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, bonusNumber);

        List<Lotto> lottoList = List.of(new Lotto(List.of(1, 2, 3, 11, 12, 13)));

        Lottos lottos = new Lottos(lottoList);

        // when
        LottoResult result = new LottoResult(lottos, winningNumbers);

        // then
        String output = """
                당첨 통계
                ---
                3개 일치 (5,000원) - 1개
                4개 일치 (50,000원) - 0개
                5개 일치 (1,500,000원) - 0개
                5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
                6개 일치 (2,000,000,000원) - 0개
                """;

        assertThat(result.toString().contains(output));
    }

    @Test
    void 로또_결과_정상_테스트2() {
        // given
        WinningLotto winningLotto = new WinningLotto("1,2,3,4,5,6");
        BonusNumber bonusNumber = new BonusNumber("7");
        WinningNumbers winningNumbers = new WinningNumbers(winningLotto, bonusNumber);

        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 11, 12, 13)),  // 5등 (3개 일치)
                new Lotto(List.of(1, 2, 3, 4, 9, 10)),    // 4등 (4개 일치)
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),     // 3등 (5개 일치)
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),     // 2등 (5개 + 보너스)
                new Lotto(List.of(1, 2, 3, 4, 5, 6))      // 1등 (6개 일치)
        );

        Lottos lottos = new Lottos(lottoList);

        // when
        LottoResult result = new LottoResult(lottos, winningNumbers);

        // then
        String output = """
            당첨 통계
            ---
            3개 일치 (5,000원) - 1개
            4개 일치 (50,000원) - 1개
            5개 일치 (1,500,000원) - 1개
            5개 일치, 보너스 볼 일치 (30,000,000원) - 1개
            6개 일치 (2,000,000,000원) - 1개
            """;

        assertThat(result.toString().contains(output));
    }
}
