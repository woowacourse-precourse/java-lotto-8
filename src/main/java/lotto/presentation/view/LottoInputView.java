package lotto.presentation.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.application.message.GuideMessage;
import lotto.presentation.dto.LottoNumbersDTO;
import lotto.presentation.dto.PurchaseAmountDTO;
import lotto.presentation.util.LottoParser;

import static lotto.presentation.util.LottoParser.stringToInt;

public class LottoInputView {

    public static PurchaseAmountDTO inputPurchaseAmount() {

        // 얼마를 구입할 지 입력하라는 문구
        System.out.print(GuideMessage.INPUT_PURCHASE_AMOUNT.getMessage());

        String rawPurchaseAmount = Console.readLine();
        int purchaseAmount = LottoParser.stringToInt(rawPurchaseAmount);

        return new PurchaseAmountDTO(purchaseAmount);

    }


}
