package lotto;

import constants.LottoBatchErrorMessage;
import data.LottoBatch;
import data.strategy.LottoNumberGeneratingStrategy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoBatchTest {
    @Test
    @DisplayName("구입금액은 1000의 배수여야 한다.")
    public void checkPrice() {
        assertThatThrownBy(() -> new LottoBatch(1100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(LottoBatchErrorMessage.PRICE_IS_NOT_RIGHT);
    }

    @Test
    @DisplayName("주어진 구입금액만큼 Lotto 클래스를 생성 및 저장")
    public void checkLottoCountByPrice() {
        LottoBatch testBatch = new LottoBatch(2000);

        assertThat(testBatch.getBatch())
                .hasSize(2);
    }

    @Test
    @DisplayName("LottoBatch 내 저장되어 있는 Lotto를 List<List<Integer>> 형식으로 반환")
    public void getBatchAsMatrixTest() {
        List<List<Integer>> testLottoNumbers = new ArrayList<>();
        testLottoNumbers.add(List.of(1, 2, 3, 4, 5, 6));
        testLottoNumbers.add(List.of(4, 5, 6, 7, 8, 9));

        LottoBatch testBatch = new LottoBatch(2000, new LottoNumberGeneratorForTestImplement(testLottoNumbers));

        assertThat(testBatch.getBatchAsMatrix())
                .hasSize(2)
                .allMatch(row -> row.size() == 6)
                .containsExactly(testLottoNumbers.get(0), testLottoNumbers.get(1));
    }

}