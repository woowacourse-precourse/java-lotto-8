package lotto.view;

import java.util.List;
import java.util.stream.Collectors;

import lotto.domain.Lotto;

public class OutputView {

	public void printPurchasedLottos(List<Lotto> lottos) {
		printCount(lottos.size());
		printLottoNumbers(lottos);
		System.out.println();
	}

	private void printCount(int count) {
		System.out.println(count + "개를 구매했습니다.");
	}

	private void printLottoNumbers(List<Lotto> lottos) {
		for (Lotto lotto : lottos) {
			String sortedNumbers = lotto.getNumbers().stream()
				.sorted()
				.map(String::valueOf)
				.collect(Collectors.joning(", ", "[", "]"));
			System.out.println(sortedNumbers);
		}
	}
}
