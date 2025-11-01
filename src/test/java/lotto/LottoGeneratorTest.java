package lotto;

import lotto.model.Lotto;
import lotto.util.LottoGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGeneratorTest {

    @Test
    @DisplayName("요청한 개수만큼 로또를 생성한다")
    void 요청한_개수만큼_로또를_생성한다() {
        LottoGenerator generator = new LottoGenerator();
        
        List<Lotto> lottos = generator.generate(5);
        
        assertThat(lottos).hasSize(5);
    }
    
    @Test
    @DisplayName("생성된 모든 로또는 올바른 형식이다")
    void 생성된_모든_로또는_올바른_형식이다() {
        LottoGenerator generator = new LottoGenerator();
        
        List<Lotto> lottos = generator.generate(3);
        
        // 각 로또가 정상적으로 생성되었다면 Lotto 생성자에서 검증을 통과했다는 의미
        assertThat(lottos).allSatisfy(lotto -> {
            assertThat(lotto).isNotNull();
        });
    }
    
    @Test
    @DisplayName("0개 요청시 빈 리스트를 반환한다")
    void 영개_요청시_빈_리스트를_반환한다() {
        LottoGenerator generator = new LottoGenerator();
        
        List<Lotto> lottos = generator.generate(0);
        
        assertThat(lottos).isEmpty();
    }
}