package lotto.factory;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class RandomLottoFactoryTest {

    @DisplayName("create 메서드는 유효한 로또 객체를 생성해야 한다.")
    @RepeatedTest(10) // 여러 번 반복하여 테스트 안정성 확보
    void createShouldGenerateValidLotto() {
        // given
        RandomLottoFactory factory = new RandomLottoFactory();

        // when & then
        // Lotto 생성자에서 예외가 발생하지 않으면, 유효한 번호가 생성된 것으로 간주할 수 있다.
        Lotto lotto = assertDoesNotThrow(factory::create);

        assertThat(lotto).isNotNull();
    }
}
