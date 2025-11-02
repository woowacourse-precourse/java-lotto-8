package lotto;

import lotto.service.LottoMatchService;
import lotto.service.LottoMatchServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoMatchServiceTest {
    
    @DisplayName("여러 로또의 당첨 통계를 계산한다.")
    @Test
    void 여러_로또의_당첨_통계를_계산한다() {
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),    // 1등
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),    // 2등
                new Lotto(List.of(1, 2, 3, 4, 5, 8)),    // 3등
                new Lotto(List.of(1, 2, 3, 4, 8, 9)),    // 4등
                new Lotto(List.of(1, 2, 3, 8, 9, 10))    // 5등
        );
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Map<Rank, Integer> result = service.matchAll(lottos, winningTicket);

        assertThat(result.get(Rank.FIRST)).isEqualTo(1);
        assertThat(result.get(Rank.SECOND)).isEqualTo(1);
        assertThat(result.get(Rank.THIRD)).isEqualTo(1);
        assertThat(result.get(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
    }

    @DisplayName("6개 일치하면 1등이다.")
    @Test
    void 여섯개_일치하면_1등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Rank rank = service.match(lotto, winningTicket);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("5개 일치하고 보너스 번호가 일치하면 2등이다.")
    @Test
    void 다섯개_일치하고_보너스_번호가_일치하면_2등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Rank rank = service.match(lotto, winningTicket);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("5개 일치하면 3등이다.")
    @Test
    void 다섯개_일치하면_3등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Rank rank = service.match(lotto, winningTicket);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("4개 일치하면 4등이다.")
    @Test
    void 네개_일치하면_4등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 7, 9));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Rank rank = service.match(lotto, winningTicket);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("3개 일치하면 5등이다.")
    @Test
    void 세개_일치하면_5등이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Rank rank = service.match(lotto, winningTicket);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("2개 이하 일치하면 낙첨이다.")
    @Test
    void 두개_이하_일치하면_낙첨이다() {
        Lotto lotto = new Lotto(List.of(1, 2, 8, 9, 10, 11));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningTicket winningTicket = new WinningTicket(winningNumbers, bonusNumber);
        LottoMatchService service = new LottoMatchServiceImpl();

        Rank rank = service.match(lotto, winningTicket);

        assertThat(rank).isEqualTo(Rank.NONE);
    }
}