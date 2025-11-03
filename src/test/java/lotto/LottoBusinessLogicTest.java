package lotto;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class LottoBusinessLogicTest {

    @Test
    void 번호_일치_결과_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();
        Lotto lotto = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
        List<Integer> winning = Arrays.asList(1, 2, 3, 10, 11, 12);
        int bonus = 45; // 보너스는 불일치

        LottoResult result = sut.match(lotto, bonus, winning);

        assertEquals(3, result.matchCount);
        assertFalse(result.bonus);
    }

    @Test
    void 당첨번호_일치_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();
        LottoResult result = new LottoResult();
        List<Integer> winning = Arrays.asList(7, 8, 9, 10, 11, 12);

        sut.matchWinningNumber(winning, 8, result);   // 일치
        sut.matchWinningNumber(winning, 99, result);  // 불일치

        assertEquals(1, result.matchCount);
    }

    @Test
    void 보너스번호_일치_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();
        LottoResult result = new LottoResult();

        sut.matchBonusNumber(13, 13, result); // 보너스 일치

        assertTrue(result.bonus);
    }

    @Test
    void 로또_발행_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();

        List<Lotto> lottoes = sut.issueLottoes(5);

        assertEquals(5, lottoes.size());
    }

    @Test
    void 구매_개수_계산_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();

        int count = sut.caculatePurchaseNum(8000);

        assertEquals(8, count);
    }

    @Test
    void 여러_로또_결과_매칭_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();
        Lotto l1 = new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6));
        Lotto l2 = new Lotto(Arrays.asList(10, 11, 12, 13, 14, 15));
        List<Lotto> lottoes = Arrays.asList(l1, l2);
        List<Integer> winning = Arrays.asList(1, 2, 3, 20, 21, 22); // l1은 3개 일치, l2는 0개 일치
        int bonus = 45;

        List<LottoResult> results = sut.match(lottoes, sut, bonus, winning);

        assertEquals(2, results.size());
        assertEquals(3, results.get(0).matchCount);
        assertEquals(0, results.get(1).matchCount);
    }

    @Test
    void 수익률_계산_테스트() {
        LottoBusinessLogic sut = new LottoBusinessLogic();
        LottoResult r1 = new LottoResult();
        r1.addMatchCount();
        r1.addMatchCount();
        r1.addMatchCount(); // 3개 일치

        List<LottoResult> results = Arrays.asList(r1);
        int purchaseAmount = 8000; // 8장 구매 가정

        double rate = sut.calculateInvestRate(results, purchaseAmount);

        assertEquals(62.5, rate);
    }
}