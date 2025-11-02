package lotto.domain;

import java.util.List;

/**
 * 1~45에서 중복되지 않은 6개의 정수를 제공하는 공급자.
 * 테스트에서는 Fake 구현으로 대체하고,
 * 실제 실행에서는 MissionUtils 어댑터로 연결한다.
 */
public interface NumberGenerator {
    List<Integer> next6();
}
