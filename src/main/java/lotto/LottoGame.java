package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoGame {

    private List<Lotto> lottos;

    private Lotto winningLotto;
    private int bonusNumber;
    private int amount;

    public List<Lotto> getLottos() {
        return lottos;
    }

    public LottoGame(String amountInput) {
        int amount = validateAmount(amountInput);
        this.amount = amount;
        this.lottos = new ArrayList<>();
    }

    private int validateAmount(String amountInput) {
        int amount;
        try {
            amount = Integer.parseInt(amountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자가 되어야 합니다.");
        }
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 1000단위의 양수만 가능합니다.");
        }

        return amount;
    }

    public void createLottosForAmount() {
        for (int i = 0; i < amount / 1000; i++) {
            Lotto lotto = new Lotto(
                    Randoms.pickUniqueNumbersInRange(1, 45, 6)
            );
            lottos.add(lotto);
        }
    }

    public void printLottos() {
        System.out.printf("%d개를 구매했습니다.%n", amount / 1000);
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

}
