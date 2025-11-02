package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.domain.LottoTickets;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoGenerateService {
    private static final String DELIMITER = ",";
    private static final int LOTTO_NUMBER_MAX = 45;
    private static final int LOTTO_NUMBER_MIN = 1;
    private static final int LOTTO_NUMBER_SIZE = 6;
    private static final int START_INDEX = 0;

    public LottoGenerateService() {
    }

    public LottoTickets generate(Supplier<LottoTickets> producer) {
        return producer.get();
    }

    public LottoTickets fromRandom() {
        List<Integer> numbers = pickRandomNumbers();
        return new LottoTickets(List.of(new Lotto(numbers)));
    }

    public LottoTickets fromRandom(int quantity) {
        List<Lotto> tickets = new ArrayList<>();
        for (int i = START_INDEX; i < quantity; i++) {
            tickets.add(new Lotto(pickRandomNumbers()));
        }
        return new LottoTickets(tickets);
    }

    public LottoTickets fromRawNumbers(String... rawNumbers) {
        List<Lotto> tickets = new ArrayList<>();
        for (String numbers : rawNumbers) {
            tickets.add(new Lotto(parseRawNumbers(numbers)));
        }
        return new LottoTickets(tickets);
    }

    public LottoTickets fromRawNumberLines(List<String> rawNumberLines) {
        List<Lotto> tickets = new ArrayList<>();
        for (String numbers : rawNumberLines) {
            tickets.add(new Lotto(parseRawNumbers(numbers)));
        }
        return new LottoTickets(tickets);
    }

    public LottoTickets fromNumbers(List<Integer> numbers) {
        return new LottoTickets(List.of(new Lotto(numbers)));
    }

    public LottoTickets fromNumberGroups(List<List<Integer>> numberGroups) {
        List<Lotto> tickets = new ArrayList<>();
        for (List<Integer> numbers : numberGroups) {
            tickets.add(new Lotto(numbers));
        }
        return new LottoTickets(tickets);
    }

    private List<Integer> pickRandomNumbers() {
        List<Integer> picked = Randoms.pickUniqueNumbersInRange(
                LOTTO_NUMBER_MIN,
                LOTTO_NUMBER_MAX,
                LOTTO_NUMBER_SIZE
        );
        return picked.stream()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());
    }

    private List<Integer> parseRawNumbers(String raw) {
        return Arrays.stream(raw.split(DELIMITER))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}
