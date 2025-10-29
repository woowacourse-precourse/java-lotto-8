package lotto.domain;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

/*
 * 로또 발행기.
 * 1장: 1~45에서 중복 없이 6개 추출 후 오름차순 정렬.
 * 여러 장: 지정 개수만큼 issueOne() 반복.
 */
public class LottoMachine {

    private static final int MIN = 1;
    private static final int MAX = 45;
    private static final int SIZE = 6;

    // 로또를 issueOne()를 통해 count장 발행한다.
    public List<Lotto> issueMany(int count) {
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++)
            list.add(issueOne());
        return list;
    }

    // stream()-> 스트림 파이프라인으로 변경. sorted()-> 스트림에 오름차순 정렬. toLitst() -> 리스트 변환
    public Lotto issueOne() {
        List<Integer> picked = Randoms.pickUniqueNumbersInRange(MIN, MAX, SIZE).stream().sorted().toList();
        return new Lotto(picked);
    }
}