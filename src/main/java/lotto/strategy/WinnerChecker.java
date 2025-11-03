package lotto.strategy;

import lotto.domain.Lotto;
import lotto.dto.LottoResultResponseDto;

import java.util.List;

public class WinnerChecker {

    public LottoResultResponseDto getResultStatus(
            List<Lotto> lottos,
            Lotto winLotto,
            int bonus
    ) {
        int match3 = 0;
        int match4 = 0;
        int match5 = 0;
        int matchBonus = 0;
        int match6 = 0;

        for (Lotto lotto : lottos) {
            int matchCount = getMatchCount(lotto, winLotto);

            switch (matchCount) {
                case 3 -> match3++;
                case 4 -> match4++;
                case 5 -> {
                    if (lotto.getNumbers().contains(bonus)) matchBonus++;
                    else match5++;
                }
                case 6 -> match6++;
            }
        }

        double totalPrize =
                match3 * 5_000 +
                        match4 * 50_000 +
                        match5 * 1_500_000 +
                        matchBonus * 30_000_000 +
                        match6 * 2_000_000_000;

        double purchaseAmount = lottos.size() * 1_000.0;
        double profitRate = (totalPrize / purchaseAmount) * 100;

        return LottoResultResponseDto.of(
                match3,
                match4,
                match5,
                matchBonus,
                match6,
                profitRate
        );
    }

    private int getMatchCount(Lotto lotto, Lotto winLotto) {
        int count = 0;
        for (int lottoNum : lotto.getNumbers()) {
            if (winLotto.getNumbers().contains(lottoNum)) {
                count++;
            }
        }
        return count;
    }
}
