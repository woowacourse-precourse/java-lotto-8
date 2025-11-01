package lotto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class LottoGameTest {

    private LottoGame lottoGame;

    @BeforeEach
    void setUp() {
        // 당첨 번호: 1, 2, 3, 4, 5, 6
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        // 보너스 번호: 7
        BonusNumber bonusNumber = BonusNumber.of(7, winningNumbers);
        lottoGame = new LottoGame(winningNumbers, bonusNumber);
    }

    @Test
    @DisplayName("당첨 결과를 올바르게 계산한다.")
    void calculateResult() {
        List<Lotto> allLottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)), // 6개 일치
                new Lotto(List.of(1, 2, 3, 4, 5, 7)), // 5개 + 보너스
                new Lotto(List.of(1, 2, 3, 4, 5, 8)), // 5개 일치
                new Lotto(List.of(1, 2, 3, 4, 9, 10)), // 4개 일치
                new Lotto(List.of(11, 12, 13, 14, 15, 16)) // 0개 일치
        );

        LottoResult result = lottoGame.calculateResult(allLottos);

        assertThat(result.calculateEarningsRate(new PayAmount(5000))).isEqualTo(2_031_550_000.0  / 5000 * 100);
    }
}