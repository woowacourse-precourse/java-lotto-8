package lotto.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import lotto.domain.Lotto;

public class LottoService {

	public List<Lotto> buyLottos(int amount) {
		validateAmount(amount);
		int count = amount / 1000;
		List<Lotto> lottos = new ArrayList<Lotto>();
		for (int i = 0; i < count; i++) {
			lottos.add(generateLotto());
		}
		return lottos;
	}

	private void validateAmount(int amount) {
		if (amount < 0) {
			throw new IllegalArgumentException("구입 금액은 0원 이상이어야합니다.");
		}
	}

	private Lotto generateLotto() {
		List<Integer> numbers = new Random()
			.ints(1,10)
			.distinct()
			.limit(6)
			.boxed()
			.collect(Collectors.toList());
		return new Lotto(numbers);
	}
}
