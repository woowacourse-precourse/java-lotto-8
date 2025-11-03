package lotto;

import lotto.domain.LottoResult;
import lotto.domain.Rank;
import lotto.validator.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {

    // private static final로 상수 처리
    private static final int PRICE = 1000;
    private static final int LOTTO_SIZE = 6;

    public void run() {
        int purchaseBill = InputView.readPurchaseBill(); // 입력한 금액 입력받기

        List<Lotto> tickets = issueTickets(purchaseBill); // 로또 티켓 발행을 위한 로직 + 금액 단위 validate

        List<Integer> winningNumbers = InputView.readWinningNumbers(); // 당첨 번호 입력받기
        int bonusNumber = InputView.readBonusNumber();

        Validator.validateWinningNumbers(winningNumbers, bonusNumber); // 당첨번호 및 보너스 번호 검증

        LottoResult result = calculateResult(tickets, winningNumbers, bonusNumber); // 로또 결과 분석 및 출력
        double yield = calculateYield(result, purchaseBill);
        OutputView.showFinalResult(result, yield);
    }

    protected List<Lotto> issueTickets(int amount) {
        // 구매를 위한 금액 1000원 단위인 지 검증
        Validator.validateTicketBill(amount);

        // Lotto 구매
        int count = amount / PRICE;

        // 해당 개수에 해당하는 로또 구매하고 반환
        return generateTickets(count);
    }

    // 파라미터의 개수만큼 티켓 생성하고 반환
    protected List<Lotto> generateTickets(int count) {
        /** LottoTest에서는 new Lotto()로 생성하는 즉시 테스트한다. */
        List<Lotto> tickets = new ArrayList<>();
        for(int i = 0; i < count; i++) {
            tickets.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, LOTTO_SIZE)));
        }
        OutputView.showLottoResult(count, tickets);
        return tickets;
    }

    protected Rank calculateRank(Lotto lotto, List<Integer> win, int bonus) {
        int count = (int) lotto.getNumbers().stream().filter(win::contains).count();
        boolean bonusMatch = lotto.getNumbers().contains(bonus);
        return Rank.valueOf(count, bonusMatch);
    }

    protected LottoResult calculateResult(List<Lotto> tickets, List<Integer> win, int bonus) {
        LottoResult result = new LottoResult();
        for (Lotto lotto : tickets) {
            result.addResult(calculateRank(lotto, win, bonus));
        }
        return result;
    }

    protected double calculateYield(LottoResult result, int purchaseBill) {
        double yield = result.getYield(purchaseBill); // 총 상금 / 구매금액 × 100
        return Math.round(yield * 100.0) / 100.0;     // 소수점 둘째 자리까지 반올림
    }
}
