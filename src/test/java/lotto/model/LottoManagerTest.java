package lotto.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedTransferQueue;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoManagerTest {
    @Test
    @DisplayName("1등 1장, 2등 1장이 구매되었을 때, 결과를 정확히 집계해야 한다")
    void calculateResults() {
        List<Lotto> purchasedLottos = new ArrayList<>();
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 7)));

        LottoManager lottoManager = new LottoManager(purchasedLottos, winningNumbers, bonusNumber);
        Map<LottoRank, Integer> resultMap = lottoManager.calculateResults();

        Assertions.assertThat(resultMap.size()).isEqualTo(6);
        Assertions.assertThat(resultMap).containsEntry(LottoRank.FIRST, 1);
        Assertions.assertThat(resultMap).containsEntry(LottoRank.SECOND, 1);
        Assertions.assertThat(resultMap).containsEntry(LottoRank.THIRD, 0);
        Assertions.assertThat(resultMap).containsEntry(LottoRank.FOURTH, 0);
        Assertions.assertThat(resultMap).containsEntry(LottoRank.FIFTH, 0);
        Assertions.assertThat(resultMap).containsEntry(LottoRank.MISS, 0);
    }

    @Test
    @DisplayName("당첨 번호와 로또 번호의 갯수 6개가 일치하면 6을 반환해야한다.")
    void calculateMatchCount() {
        List<Lotto> purchasedLottos = new ArrayList<>();
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        purchasedLottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));

        LottoManager lottoManager = new LottoManager(purchasedLottos, winningNumbers, bonusNumber);
        int matchCount = lottoManager.calculateMatchCount(purchasedLottos.getFirst());

        Assertions.assertThat(matchCount).isEqualTo(6);
    }

    @Test
    @DisplayName("당첨 번호와 로또 번호의 갯수 0개가 일치하면 0을 반환해야한다.")
    void calculateMatchCountZero() {
        List<Lotto> purchasedLottos = new ArrayList<>();
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        purchasedLottos.add(new Lotto(List.of(7, 8, 9, 10, 11, 12)));

        LottoManager lottoManager = new LottoManager(purchasedLottos, winningNumbers, bonusNumber);
        int matchCount = lottoManager.calculateMatchCount(purchasedLottos.getFirst());

        Assertions.assertThat(matchCount).isEqualTo(0);
    }
}