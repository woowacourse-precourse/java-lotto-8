package lotto.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoGame {
    private Lotto winning_numbers;
    private BonusNumber bonus_number;

    public LottoGame(Lotto winning_numbers, BonusNumber bonus_number) {
        this.winning_numbers = winning_numbers;
        this.bonus_number = bonus_number;
    }

    public LottoResult calculateResult(List<Lotto> all_lottos) {
        List<Integer> match_count = new ArrayList<>(Collections.nCopies(7,0));
        Integer bonus_match = 0;
        for (Lotto lotto: all_lottos) {
            Integer match = winning_numbers.matchCount(lotto);
            match_count.set(match, match_count.get(match) + 1);
            if (match == 5 && lotto.contains(bonus_number.value())) {
                bonus_match += 1;
            }
        }
        return new LottoResult(match_count, bonus_match);
    }
}