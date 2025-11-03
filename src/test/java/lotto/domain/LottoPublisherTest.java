package lotto.domain;

import lotto.generator.TestLottoNumberGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoPublisherTest {

    private final List<Integer> lottoNumbers = List.of(1, 2, 3, 4, 5, 6);
    private LottoPublisher lottoPublisher;

    @BeforeEach
    void setUp() {
        lottoPublisher = new LottoPublisher(new TestLottoNumberGenerator(
                lottoNumbers
        ));
    }

    @Test
    void 로또구매금액만큼_로또_발행_테스트() {
        int budget = 10000;
        List<Lotto> actual = lottoPublisher.publishLotto(budget);
        assertThat(actual.size()).isEqualTo(10);
    }
}