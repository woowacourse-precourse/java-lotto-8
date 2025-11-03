package lotto;

import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

	Lotto createLotto() {
		final List<Integer> numbers = generateRandomNumbers();
		// 오름차순 정렬
		numbers.sort(Integer::compareTo);
		return new Lotto(numbers);
	}

	private List<Integer> generateRandomNumbers() {
		return Randoms.pickUniqueNumbersInRange(1, 45, 6);
	}
}
