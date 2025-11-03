package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.*;
import java.util.stream.Collectors;

public class LottoGenerator {

    // 로또 한 장 발행 (오름차순 정렬 + 도메인 검증)
    public static Lotto generateOne() {
        List<Integer> nums = Randoms.pickUniqueNumbersInRange(1, 45, 6)
                .stream()
                .sorted()
                .collect(Collectors.toList());
        return new Lotto(nums); // Lotto 생성자에서 6개/범위/중복 재검증
    }

    // N장 발행
    public static List<Lotto> generateMany(int count) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tickets.add(generateOne());
        }
        return tickets;
    }
}
