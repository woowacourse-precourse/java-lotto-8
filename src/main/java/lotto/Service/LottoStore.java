package lotto.Service;

import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.List;

import static lotto.Service.LottoValidator.validatePurchaseAmount;

public class LottoStore {

    private static final int TICKET = 1000;
    private final LottoMachine lottoMachine;

    public LottoStore(LottoMachine lottoMachine) {
        this.lottoMachine = lottoMachine;
    }

    public List<Lotto> buyLottos(int purchaseAmount){
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / TICKET;
        List<Lotto> tickets = new ArrayList<>();

        for(int i = 0; i < count; i++){
            tickets.add(lottoMachine.generateLotto());
        }

        return tickets;
    }
}
