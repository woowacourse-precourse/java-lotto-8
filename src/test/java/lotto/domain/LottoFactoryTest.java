package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import java.util.List;
import lotto.helper.LottoNumberHelper;
import lotto.testdouble.ForwardLottoGenerator;
import org.junit.jupiter.api.Test;

class LottoFactoryTest {

    @Test
    void 로또_여러개_생성() {
        LottoFactory lottoFactory = new LottoFactory(new ForwardLottoGenerator(1, 2, 3, 4, 5, 6));

        Lottos lottos = lottoFactory.createAuto(3);

        assertThat(lottos.getLottos()).isEqualTo(List.of(
                new Lotto(LottoNumberHelper.toLottoNumbers(1, 2, 3, 4, 5, 6)),
                new Lotto(LottoNumberHelper.toLottoNumbers(1, 2, 3, 4, 5, 6)),
                new Lotto(LottoNumberHelper.toLottoNumbers(1, 2, 3, 4, 5, 6))
        ));
    }

    @Test
    void 로또정상생성() {
        LottoFactory lottoFactory = new LottoFactory(new ForwardLottoGenerator(1, 2, 3, 4, 5, 6));

        Lotto lotto = lottoFactory.createAuto();

        assertThat(lotto).isEqualTo(new Lotto(LottoNumberHelper.toLottoNumbers(1, 2, 3, 4, 5, 6)));
    }

    @Test
    void 로또생성기가_6개_이하생성시_실패() {
        LottoFactory lottoFactory = new LottoFactory(new ForwardLottoGenerator(1, 2, 3, 4));

        assertThatIllegalStateException().isThrownBy(lottoFactory::createAuto);
    }
}