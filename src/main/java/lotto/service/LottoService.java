package lotto.service;

import lotto.domain.Customer;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

import java.util.*;

import static lotto.util.Util.*;
import static lotto.validation.Validation.*;

public class LottoService {

    private final static Integer LOTTO_START_NUMBER = 1;
    private final static Integer LOTTO_END_NUMBER = 45;
    private final static Integer LOTTO_MAX_LENGTH = 6;

    // 로또 구매 금액 입력
    public Integer getCustomerMoney(String money) {
        isNumber(money);
        Integer integerMoney = StringToInteger(money);
        isAmountMoneyType(integerMoney);
        return integerMoney;
    }

    // 로또 구매
    public List<Lotto> buyLotto(Integer tickets) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int ticket = 1; ticket <= tickets; ticket++) {
            Lotto lottoNumber = createLottoNumber();
            lottoList.add(lottoNumber);
        }
        return lottoList;
    }

    // 당첨 번호 생성
    public List<Integer> winningLottoNumber(String lottoNumber) {
        isNumber(lottoNumber);
        return StringToSlitNumber(lottoNumber);
    }

    // 보너스 번호
    public Integer bonusLottoNumber(String lottoBonus) {
        isNumber(lottoBonus);
        return StringToInteger(lottoBonus);
    }

    // 로또 당첨 통계 계산
    public Map<Rank, Integer> countMatchLotto(Customer customer, WinningLotto winningLotto) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            rankCounts.put(rank, 0);
        }

        for (Lotto lotto : customer.lottoList()) {
            int matchCount = lotto.lottoNumberMatch(winningLotto.lotto());
            boolean hasBonus = lotto.lottoBonusContains(winningLotto.bonus());

            Rank rank = Rank.valueOf(matchCount, hasBonus);

            rankCounts.put(rank, rankCounts.get(rank) + 1);
        }

        return rankCounts;
    }

    // 로또 번호 생성
    private Lotto createLottoNumber() {
        List<Integer> lottoNumbers = randomLottoNumbers(LOTTO_START_NUMBER, LOTTO_END_NUMBER, LOTTO_MAX_LENGTH);
        List<Integer> sortLottoNumbers = sortLottoNumbers(lottoNumbers);
        return new Lotto(sortLottoNumbers);
    }


    public Long totalProfits(Map<Rank, Integer> rankCounts) {
        long totalProfit = 0L;

        for (Rank rank : rankCounts.keySet()) {
            if (rank != Rank.MISS && rankCounts.get(rank) != 0) {
                long prizeMoney = rank.getPrizeMoney() * rankCounts.get(rank);
                totalProfit += prizeMoney;
            }
        }
        return totalProfit;
    }

    public double rateOfReturn(int money, Long totalProfits) {
        return (double) totalProfits / (double) money * 100.0;
    }
}
