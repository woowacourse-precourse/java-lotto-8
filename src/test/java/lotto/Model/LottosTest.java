package lotto.Model;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottosTest {
    private static final String DELIMITER = ",";
    WinningLotto winningLotto;
    Lottos lottos;

    @BeforeEach
    void setUp() {
        winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
    }

    @Test
    @DisplayName("로또 당첨 테스트")
    void Lottos_SomeTest() {
        int LOTTO_COUNT = 1000;

        lottos = new Lottos(LOTTO_COUNT);

        List<Rank> ranks = lottos.getRanks(
            winningLotto.winningNumbers(), winningLotto.bonusNumber());

        for (Rank rank : ranks) {
            assert(rank != null);
        }
        assert(ranks.size() == LOTTO_COUNT);
    }

    @Test
    @DisplayName("로또 반환 테스트")
    void Lottos_getLottosTest() {
        int LOTTO_COUNT = 500;

        lottos = new Lottos(LOTTO_COUNT);

        List<Lotto> lottoList = lottos.getLottos();

        assert(lottoList.size() == LOTTO_COUNT);
    }
}
