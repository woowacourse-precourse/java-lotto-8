package lotto.service;

import lotto.domain.PurchaseAmount;
import lotto.util.Configs;

public class LottoService {

    public int calculateLottoQuantity(PurchaseAmount purchaseAmount){
        return purchaseAmount.getValue()/ Configs.PURCHASE_AMOUNT_UNIT.get();
    }

}
