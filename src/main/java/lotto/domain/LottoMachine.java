package lotto.domain;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int SIZE = 6;

    public Lotto issueOne() {
        List<Integer> picked = Randoms.pickUniqueNumbersInRange(MIN, MAX, SIZE).stream().sorted().toList();
        // stream()-> 스트림 파이프라인으로 변경. sorted()-> 스트림에 오름차순 정렬. toLitst() -> 리스트 변환
        return new Lotto(picked);
    }

    public List<Lotto> issueMany(int count) {
        if (count <= 0)
            throw new IllegalArgumentException("[ERROR] 구매 매수는 1장 이상이어야 합니다.");
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++)
            list.add(issueOne());
        return list;
    }

}