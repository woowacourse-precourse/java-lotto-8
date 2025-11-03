package lotto;

import java.util.ArrayList;
import java.util.List;

class Person {
	private final List<Lotto> lottos = new ArrayList<>();
	private final Integer spentMoney;

	Person(int money) {
		this.spentMoney = money;
	}

	void buy(Lotto lotto) {
		lottos.add(lotto);
	}

	List<Lotto> getLottos() {
		return lottos;
	}

	Integer getSpentMoney() {
		return spentMoney;
	}
}
