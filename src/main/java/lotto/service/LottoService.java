package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.PurchaseAmount;
import lotto.dto.LottoDto;
import lotto.util.Configs;

public class LottoService {

    public int calculateLottoQuantity(PurchaseAmount purchaseAmount) {
        return purchaseAmount.getValue() / Configs.PURCHASE_AMOUNT_UNIT.get();
    }

    public List<LottoDto> issueLotto(int quantity) {
        LottoMachine lottoMachine = new LottoMachine();
        List<LottoDto> issuedLottoDto = new ArrayList<>();

        for (int i = 0; i < quantity; i++) {
            Lotto lotto = lottoMachine.issueOneSetOfLotto();
            issuedLottoDto.add(lotto.toDto());
        }
        return issuedLottoDto;
    }

}
