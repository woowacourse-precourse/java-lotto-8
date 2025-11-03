package lotto.global.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomGenerator {

    // 중복하지 않는 랜덤 n개 조합 생성
    public static List<Integer> pickUniqueNumbersInRange(int min, int max, int count) {
        return Randoms.pickUniqueNumbersInRange(min, max, count);
    }

    // 기본 랜덤 생성
    private static int generate(int min, int max) {
        return Randoms.pickNumberInRange(min, max);
    }
}
