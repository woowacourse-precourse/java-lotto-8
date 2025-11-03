package lotto.view;

import lotto.model.lotto.Lotto;

import java.util.List;

import static lotto.model.lotto.LottoConstant.LOTTO_DELIMITER;

public class OutputView {
    private static final String LOTTO_START_SIGN = "[";
    private static final String LOTTO_END_SIGN = "]";

    public void outputLottoAmount(int lottoAmount) {
        System.out.println();
        System.out.println(lottoAmount + "개를 구매했습니다.");
    }

    public void outputPurchaseLottos(List<Lotto> lottoRepository) {
        for (int i = 0; i < lottoRepository.size(); i++) {
            Lotto lotto = lottoRepository.get(i);
            outputPurchaseLotto(lotto.getNumbers());
        }
    }

    private void outputPurchaseLotto(List<Integer> numbers) {
        System.out.print(LOTTO_START_SIGN);
        for (int i = 0; i < numbers.size(); i++) {
            System.out.print(numbers.get(i));
            printDelimiter(i, numbers.size());
        }
        System.out.println(LOTTO_END_SIGN);
    }

    private void printDelimiter(int i, int numberSize) {
        if (i < numberSize - 1) {
            System.out.print(LOTTO_DELIMITER + " ");
        }
    }

}
