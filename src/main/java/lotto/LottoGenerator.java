package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.Collectors;

public class LottoGenerator {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    // 로또 번호 6개를 생성하고, 정렬된 List<Integer> 형태로 반환
    public List<Integer> generateLottoNumbers() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);

        // 요구사항: 로또 번호는 오름차순으로 정렬하여 보여준다.
        // Lotto 객체 생성 시 정렬된 상태로 저장
        return numbers.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    // 구매 수량만큼 로또를 생성하여 List<Lotto>로 반환
    public List<Lotto> generateLottos(int count) {
        // stream을 사용하여 count만큼 Lotto 객체를 생성하고 리스트로 수집
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> new Lotto(generateLottoNumbers()))
                .collect(Collectors.toList());
    }
}