package lotto.service;

import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;
import lotto.domain.WinningLotto;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Arrays;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoNumberService {
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_SIZE = 6;
    private static final int START_INDEX = 0;
    private static final String DELIMITER = ",";

    public LottoNumberService() {

    }

    public LottoTickets generateRandomTickets(int quantity) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = START_INDEX; i < quantity; i++) {
            tickets.add(new Lotto(pickRandomNumbers()));
        }
        return new LottoTickets(tickets);
    }

    public Lotto createLottoFromRaw(String rawNumbers) {
        List<Integer> numbers = parseNumbers(rawNumbers);
        return new Lotto(numbers);
    }

    public WinningLotto createWinningLotto(String winningNumbers, String bonusNumber) {
        return createWinningLotto(
                createLottoFromRaw(winningNumbers),
                new BonusNumber(Integer.parseInt(bonusNumber))
        );
    }

    public WinningLotto createWinningLotto(Lotto lotto, BonusNumber bonus) {
        return new WinningLotto(lotto, bonus);
    }

    private List<Integer> pickRandomNumbers() {
        List<Integer> picked = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN, LOTTO_NUMBER_MAX, LOTTO_NUMBER_SIZE
        );
        List<Integer> numbers = new ArrayList<>(picked);
        numbers.sort(Comparator.naturalOrder());
        return numbers;
    }

    private List<Integer> parseNumbers(String rawNumbers) {
        return Arrays.stream(rawNumbers.split(DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
}
