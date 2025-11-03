package lotto.view;

import lotto.domain.LottoTickets;

import java.util.List;

public class OutputView {
    private static final String LOTTO_COUNT_MESSAGE = "%d개를 구매했습니다.";

    private OutputView() {
    }

    public static void printLottoTickets(LottoTickets tickets) {
        System.out.println(String.format(LOTTO_COUNT_MESSAGE, tickets.getCount()));
        for (lotto.Lotto lotto : tickets.getLottos()) {
            printLottoNumbers(lotto);
        }
        System.out.println();
    }

    private static void printLottoNumbers(lotto.Lotto lotto) {
        List<Integer> numbers = lotto.getNumbers();
        String numbersString = formatNumbers(numbers);
        System.out.println(numbersString);
    }

    private static String formatNumbers(List<Integer> numbers) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < numbers.size(); i++) {
            sb.append(numbers.get(i));
            if (i < numbers.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

