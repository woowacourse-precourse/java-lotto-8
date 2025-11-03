package lotto;

import lotto.validator.Validator;
import lotto.view.InputView;

import java.util.List;

public class LottoMachine {

    // private static final로 상수 처리
    private static final int LOTTO_SIZE = 6;

    public void run() {
        // 입력한 금액 입력받기
        int purchaseBill = InputView.readPurchaseBill();

        // 로또 티켓 발행을 위한 로직 + 금액 단위 validate
        List<Lotto> tickets = issueTickets(purchaseBill);
    }

    protected List<Lotto> issueTickets(int amount) {
        Validator.validateTicketBill(amount);

        // TODO: 로또 티켓 구매
        return null;
    }
}
