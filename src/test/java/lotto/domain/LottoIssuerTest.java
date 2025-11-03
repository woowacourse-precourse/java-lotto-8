package lotto.domain;

import static lotto.helper.LottoNumberHelper.toLottoNumbers;
import static lotto.helper.TestLottoFactory.create;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class LottoIssuerTest {

    @Test
    void 로또발급() {
        List<List<LottoNumber>> lottoNumbers = List.of(toLottoNumbers(1, 2, 3, 4, 5, 6),
                toLottoNumbers(2, 3, 4, 5, 6, 7), toLottoNumbers(3, 4, 5, 6, 7, 8));
        LottoNumberGenerator lottoNumberGenerator = new CircleLottoNumberGenerator(lottoNumbers);
        LottoIssuer lottoIssuer = new LottoIssuer(new LottoPurchasePolicy(1000),
                new LottoFactory(lottoNumberGenerator));

        Lottos issuedLottos = lottoIssuer.issue(2000);

        List<Lotto> lottos = List.of(create(1, 2, 3, 4, 5, 6), create(2, 3, 4, 5, 6, 7), create(3, 4, 5, 6, 7, 8));
        assertThat(issuedLottos.getLottos()).isEqualTo(lottos.subList(0, 2));
    }

    private static class CircleLottoNumberGenerator implements LottoNumberGenerator {

        private final List<List<LottoNumber>> numbers;
        private int index = 0;

        public CircleLottoNumberGenerator(List<List<LottoNumber>> numbers) {
            this.numbers = numbers;
        }

        @Override
        public List<LottoNumber> generate() {
            return List.copyOf(numbers.get(index++));
        }
    }
}
