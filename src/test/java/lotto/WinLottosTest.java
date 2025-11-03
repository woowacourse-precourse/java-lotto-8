package lotto;

import lotto.model.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class WinLottosTest {
    private final List<Integer> winNumber = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)); //당첨번호
    private final int bonusNumber = 45;
    private final WinLottoNumber winLottoNumber = new WinLottoNumber(new Lotto(winNumber),bonusNumber);

    @Test
    void 당첨_번호_6개_맞으면_1등() {
        //given
        List<Integer> issueNumber = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6)); //발행번호
        Lotto lotto = new Lotto(issueNumber);
        List<Lotto> testLotto = new ArrayList<>();
        testLotto.add(lotto);
        Map<LottoRank,Integer> testResult = new HashMap<>();

        //when
        WinLottos winLottos = new WinLottos(winLottoNumber,new Lottos(testLotto));
        testResult = winLottos.getWinResult();

        //then
        assertThat(testResult).containsKey(LottoRank.FIRST);
    }

    @Test
    void 당첨_번호_5개와_보너스_번호를_맞추면_2등() {
        //given
        List<Integer> issueNumber = new ArrayList<>(List.of(1, 2, 3, 4, 5, 45)); //발행번호
        Lotto lotto = new Lotto(issueNumber);
        List<Lotto> testLotto = new ArrayList<>();
        testLotto.add(lotto);
        Map<LottoRank,Integer> testResult = new HashMap<>();

        //when
        WinLottos winLottos = new WinLottos(winLottoNumber,new Lottos(testLotto));
        testResult = winLottos.getWinResult();

        //then
        assertThat(testResult).containsKey(LottoRank.SECOND);
    }

    @Test
    void 당첨_번호_5개_맞추고_보너스_번호_틀리면_3등() {
        //given
        List<Integer> issueNumber = new ArrayList<>(List.of(1, 2, 3, 4, 5, 10)); //발행번호
        Lotto lotto = new Lotto(issueNumber);
        List<Lotto> testLotto = new ArrayList<>();
        testLotto.add(lotto);
        Map<LottoRank,Integer> testResult = new HashMap<>();

        //when
        WinLottos winLottos = new WinLottos(winLottoNumber,new Lottos(testLotto));
        testResult = winLottos.getWinResult();

        //then
        assertThat(testResult).containsKey(LottoRank.THIRD);
    }

    @Test
    void 당첨_번호_4개_맞으면_4등() {
        //given
        List<Integer> issueNumber = new ArrayList<>(List.of(1, 2, 3, 4, 10, 11)); //발행번호
        Lotto lotto = new Lotto(issueNumber);
        List<Lotto> testLotto = new ArrayList<>();
        testLotto.add(lotto);
        Map<LottoRank,Integer> testResult = new HashMap<>();

        //when
        WinLottos winLottos = new WinLottos(winLottoNumber,new Lottos(testLotto));
        testResult = winLottos.getWinResult();

        //then
        assertThat(testResult).containsKey(LottoRank.FOURTH);
    }

    @Test
    void 당첨_번호_3개_맞으면_5등() {
        //given
        List<Integer> issueNumber = new ArrayList<>(List.of(1, 2, 3, 10, 11, 12)); //발행번호
        Lotto lotto = new Lotto(issueNumber);
        List<Lotto> testLotto = new ArrayList<>();
        testLotto.add(lotto);
        Map<LottoRank,Integer> testResult = new HashMap<>();

        //when
        WinLottos winLottos = new WinLottos(winLottoNumber,new Lottos(testLotto));
        testResult = winLottos.getWinResult();

        //then
        assertThat(testResult).containsKey(LottoRank.FIFTH);
    }
}
