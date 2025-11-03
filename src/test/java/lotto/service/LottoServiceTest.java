package lotto.service;

import lotto.domain.Customer;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.exception.CustomException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;


class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void init() {
        lottoService = new LottoService();
    }

    @Test
    @DisplayName("로또 구매 금액 - 정상")
    void getCustomerMoney() {
        // given
        String money = "3000";

        // when
        Integer customerMoney = lottoService.getCustomerMoney(money);

        // then
        assertEquals(3000, customerMoney);
    }

    @Test
    @DisplayName("로또 구매 금액 - 1000원 단위가 아닐 때 예외")
    void getCustomerMoney_InvalidUnit() {
        // given
        String money = "1500";

        // when & then
        assertThrows(CustomException.class, () -> {
            lottoService.getCustomerMoney(money);
        });
    }

    @Test
    @DisplayName("로또 구매 금액 - 숫자가 아닐 때 예외")
    void getCustomerMoney_NotNumber() {
        // given
        String money = "abc";

        // when & then
        assertThrows(CustomException.class, () -> {
            lottoService.getCustomerMoney(money);
        });
    }

    @Test
    @DisplayName("로또 구매 - 요청한 티켓 수만큼 로또 생성")
    void buyLotto_Success() {
        // given
        Integer tickets = 5;

        // when
        List<Lotto> lottoList = lottoService.buyLotto(tickets);

        // then
        assertNotNull(lottoList);
        assertEquals(5, lottoList.size());
    }

    @Test
    @DisplayName("당첨 번호 생성 - 정상 (정렬 포함)")
    void winningLottoNumber_Success() {
        // given
        String lottoNumber = "6,5,4,3,2,1";

        // when
        List<Integer> winningNumbers = lottoService.winningLottoNumber(lottoNumber);

        // then
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6);
        assertEquals(expected, winningNumbers);
    }

    @Test
    @DisplayName("당첨 번호 생성 - 숫자가 아닌 값 포함 시 예외")
    void winningLottoNumber_NotNumber() {
        // given
        String lottoNumber = "1,2,3,a,5,6";

        // when & then
        assertThrows(CustomException.class, () -> {
            lottoService.winningLottoNumber(lottoNumber);
        });
    }

    @Test
    @DisplayName("보너스 번호 생성 - 정상")
    void bonusLottoNumber_Success() {
        // given
        String lottoBonus = "45";

        // when
        Integer bonusNumber = lottoService.bonusLottoNumber(lottoBonus);

        // then
        assertEquals(45, bonusNumber);
    }

    @Test
    @DisplayName("보너스 번호 생성 - 숫자가 아닐 때 예외")
    void bonusLottoNumber_NotNumber() {
        // given
        String lottoBonus = "abc";

        // when & then
        assertThrows(CustomException.class, () -> {
            lottoService.bonusLottoNumber(lottoBonus);
        });
    }

    @Test
    @DisplayName("당첨 통계 계산 - 1등(6개 일치) 1개")
    void countMatchLotto_FifthPlace() {
        // given 고객 로또: [1, 2, 3, 4, 5, 6]
        Lotto customerLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Customer customer = new Customer(1000, List.of(customerLotto));

        // 당첨 로또: [1, 2, 3, 4, 5, 6]
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7); // 보너스: 7

        // when
        Map<Rank, Integer> rankCounts = lottoService.countMatchLotto(customer, winningLotto);

        // then
        assertEquals(1, rankCounts.get(Rank.SIX));
        assertEquals(0, rankCounts.get(Rank.FOUR));
        assertEquals(0, rankCounts.get(Rank.MISS));
    }

    @Test
    @DisplayName("당첨 통계 계산 - 2등(5개 + 보너스 일치) 1개")
    void countMatchLotto_SecondPlace() {
        // given 고객 로또: [1, 2, 3, 4, 5, 7] (보너스 7 포함)
        Lotto customerLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Customer customer = new Customer(1000, List.of(customerLotto));

        // 당첨 로또: [1, 2, 3, 4, 5, 6]
        Lotto winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        WinningLotto winningLotto = new WinningLotto(winningNumbers, 7); // 보너스: 7

        // when
        Map<Rank, Integer> rankCounts = lottoService.countMatchLotto(customer, winningLotto);

        // then
        assertEquals(1, rankCounts.get(Rank.FIVE_BONUS));
        assertEquals(0, rankCounts.get(Rank.THREE));
    }

    @Test
    @DisplayName("총 수익 계산")
    void totalProfits() {
        // given
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.FIVE, 2); // 2등 2개 (2 * 1_500_000)
        rankCounts.put(Rank.FOUR, 1); // 3등 1개 (1 * 50_000)
        rankCounts.put(Rank.MISS, 5); // 꽝

        // when
        Long totalProfit = lottoService.totalProfits(rankCounts);

        // then
        // (2 * 1_500_000) + (1 * 50_000) = 10000 + 50000 = 3050000
        assertEquals(3050000L, totalProfit);
    }
    @Test
    @DisplayName("수익률 계산 - 62.5% (8000원 구매, 5000원 당첨)")
    void rateOfReturn_62_5_Percent() {
        // given
        int money = 8000;
        Long totalProfits = 5000L; // 5등 1개 당첨

        // when
        double rate = lottoService.rateOfReturn(money, totalProfits);

        // then
        // (5000 / 8000) * 100 = 62.5
        assertEquals(62.5, rate);
    }

    @Test
    @DisplayName("수익률 계산 - 0% (수익 없음)")
    void rateOfReturn_Zero() {
        // given
        int money = 1000;
        Long totalProfits = 0L;

        // when
        double rate = lottoService.rateOfReturn(money, totalProfits);

        // then
        assertEquals(0.0, rate);
    }

}