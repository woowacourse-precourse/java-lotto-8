package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class LottoIssuerTest {

    @Test
    void NumberGenerator가_생성한_번호로_Lotto를_발행한다() {
        NumberGenerator stubGenerator = () -> List.of(1, 2, 3, 4, 5, 6);
        LottoIssuer lottoIssuer = new LottoIssuer(stubGenerator);

        Lotto issuedLotto = lottoIssuer.issueOne();

        assertThat(issuedLotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @Test
    void NumberGenerator가_잘못된_번호를_생성하면_Lotto_생성자에서_예외가_발생한다() {
        NumberGenerator stubGenerator = () -> List.of(1, 1, 2, 3, 4, 5);
        LottoIssuer lottoIssuer = new LottoIssuer(stubGenerator);

        assertThatThrownBy(lottoIssuer::issueOne)
                .isInstanceOf(IllegalArgumentException.class);
    }
}