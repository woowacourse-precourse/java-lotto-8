package lotto.service;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.message.ErrorMessage;

public class CalculatePurchase {

	// 로또 구매 장 수 계산
	public int buyLotto(int purchase) {
		if (purchase <= 0) {
			throw new IllegalArgumentException(ErrorMessage.IF_PURCHASE_IS_ZERO.getMessage());
		}
		return purchase / 1000;
	}

	// count 만큼 로또 번호 생성
	public List<List<Integer>> generateLottos(int purchase) {
		int count = buyLotto(purchase);
		List<List<Integer>> allLottos = new ArrayList<>();
		for (int i = 0; i < count; i++) {
			allLottos.add(generateSingleLotto());
		}
		return allLottos;
	}

	// 한 장 로또 번호 생성
	public List<Integer> generateSingleLotto() {
		return Randoms.pickUniqueNumbersInRange(1, 45, 6);
	}

	// 출력
	public void printLottos(List<List<Integer>> lottos) {
		for (List<Integer> lotto : lottos) {
			System.out.println(lotto.stream().sorted().toList());
		}
	}
}
