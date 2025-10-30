package lotto.lottogenerator.randomnumbergenerator;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class MissionUtilsRandomNumberGenerator implements RandomNumberGenerator {
    @Override
    public List<Integer> generateUniqueNumbersInRangeWithCount(int start, int end, int count) {
        return Randoms.pickUniqueNumbersInRange(start, end, count);
    }
}