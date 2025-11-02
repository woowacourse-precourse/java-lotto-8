package data;

import camp.nextstep.edu.missionutils.Randoms;
import constants.LottoSettingConstants;
import constants.LottoSettingConstants.*;
import data.strategy.LottoNumberGeneratingStrategy;

import java.util.List;

public class LottoNumberGeneratingStrategyImplement implements LottoNumberGeneratingStrategy {
    @Override
    public List<Integer> generate() {
        return List.copyOf(Randoms.pickUniqueNumbersInRange(LottoSettingConstants.LOTTO_NUMBER_MIN,
                LottoSettingConstants.LOTTO_NUMBER_MAX,
                LottoSettingConstants.LOTTO_NUMBER_COUNT));
    }
}
