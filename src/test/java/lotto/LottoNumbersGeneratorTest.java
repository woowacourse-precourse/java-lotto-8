package lotto;

import lotto.io.constant.LottoUnit;
import lotto.lottogenerator.LottoNumbersGenerator;
import lotto.lottogenerator.randomnumbergenerator.MissionUtilsRandomNumberGenerator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static lotto.lottogenerator.LottoNumbersGenerator.END;
import static lotto.lottogenerator.LottoNumbersGenerator.START;

public class LottoNumbersGeneratorTest {

    private final LottoNumbersGenerator lottoNumbersGenerator =
            new LottoNumbersGenerator(new MissionUtilsRandomNumberGenerator());

    @RepeatedTest(100)
    @DisplayName("로또 번호는 중복이 없고 정렬된 6개의 수이며, 생성된 로또 번호가 1~45 사이의 값인지 검증")
    void validateLottoNumbers() {
        // given
        List<Integer> lottoNumbers = lottoNumbersGenerator.generateLottoNumbers();

        //then

        // 6개의 수인지 검사
        Assertions.assertThat(lottoNumbers.size()).isEqualTo(LottoUnit.LOTTO_LENGTH.getUnit());
        // 1 ~ 45 사이의 수인지 검사
        Assertions.assertThat(lottoNumbers)
                .allMatch(num -> num >= START && num <= END);
        // 정렬된 수인지 검사
        Assertions.assertThat(lottoNumbers.stream().sorted().toList()).isEqualTo(lottoNumbers);

        // 중복된 수가 없는지 검사
        Set<Integer> uniqueLottoNumbers = new HashSet<>(lottoNumbers);
        Assertions.assertThat(uniqueLottoNumbers).hasSameSizeAs(lottoNumbers);
    }

}
