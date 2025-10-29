package lotto.lottogenerator.randomnumbergenerator;

import camp.nextstep.edu.missionutils.Randoms;

public class MissionUtilsRandomNumberGenerator implements RandomNumberGenerator {
    @Override
    public int generateRandomNumberInRange(int start, int end) {
        return Randoms.pickNumberInRange(start, end);
    }
}