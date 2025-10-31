package lotto;

import lotto.lottogenerator.LottoNumbersGenerator;
import lotto.lottogenerator.randomnumbergenerator.MissionUtilsRandomNumberGenerator;
import lotto.service.LottoReward;
import lotto.service.LottoService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

public class LottoRewardTest {


    private final LottoNumbersGenerator lottoNumbersGenerator = new LottoNumbersGenerator(
            new MissionUtilsRandomNumberGenerator()
    );
    private final LottoService lottoService = new LottoService(lottoNumbersGenerator);
    private List<Lotto> lottos = new ArrayList<>();

    @BeforeEach
    void initLottos() {
        lottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
    }

    @Test
    @DisplayName("내가 입력한 로또 번호가 로또 생성기에서 생성된 로또 번호와 2회 이하로 일치할 때 보상 x")
    void noReward() {
        //given
        Set<Integer> myLottoNumbers = new HashSet<>(Set.of(5, 6, 9, 10, 11, 12));
        int bonusNumber = 13;

        //when
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        //then
        Assertions.assertThat(lottoRewardCount.values()).allMatch(count -> count == 0);
    }

    @Test
    @DisplayName("내가 입력한 로또 번호가 로또 생성기에서 생성된 로또 번호와 3개 일치할 때 -> LottoReward.THREE")
    void correctCountThreeReward() {
        //given
        Set<Integer> myLottoNumbers = new HashSet<>(Set.of(1, 2, 3, 10, 11, 12));
        int bonusNumber = 13;

        //when
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        //then
        Assertions.assertThat(lottoRewardCount.get(LottoReward.THREE)).isEqualTo(1);
    }

    @Test
    @DisplayName("내가 입력한 로또 번호가 로또 생성기에서 생성된 로또 번호와 4개 일치할 때 -> LottoReward.FOUR")
    void correctCountFourReward() {
        //given
        Set<Integer> myLottoNumbers = new HashSet<>(Set.of(1, 2, 3, 4, 11, 12));
        int bonusNumber = 13;

        //when
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        //then
        Assertions.assertThat(lottoRewardCount.get(LottoReward.FOUR)).isEqualTo(1);
    }

    @Test
    @DisplayName("내가 입력한 로또 번호가 로또 생성기에서 생성된 로또 번호와 5개 일치 & 보너스 번호 불일치 -> LottoReward.FIVE")
    void correctCountFiveReward() {
        //given
        Set<Integer> myLottoNumbers = new HashSet<>(Set.of(1, 2, 3, 4, 5, 12));
        int bonusNumber = 13;

        //when
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        //then
        Assertions.assertThat(lottoRewardCount.get(LottoReward.FIVE)).isEqualTo(1);
    }

    @Test
    @DisplayName("내가 입력한 로또 번호가 로또 생성기에서 생성된 로또 번호와 5개 일치 & 보너스 번호 일치 -> LottoReward.FIVE_WITH_BONUS")
    void correctCountFiveWithBonusReward() {
        //given
        Set<Integer> myLottoNumbers = new HashSet<>(Set.of(1, 2, 3, 4, 5, 7));
        int bonusNumber = 6;

        //when
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        //then
        Assertions.assertThat(lottoRewardCount.get(LottoReward.FIVE_WITH_BONUS)).isEqualTo(1);
    }

    @Test
    @DisplayName("내가 입력한 로또 번호가 로또 생성기에서 생성된 로또 번호와 5개 일치 & 보너스 번호 일치 -> LottoReward.SIX")
    void correctCountSixReward() {
        //given
        Set<Integer> myLottoNumbers = new HashSet<>(Set.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        //when
        Map<LottoReward, Integer> lottoRewardCount = lottoService.getLottoRewardCount(lottos, myLottoNumbers, bonusNumber);

        //then
        Assertions.assertThat(lottoRewardCount.get(LottoReward.SIX)).isEqualTo(1);
    }

}
