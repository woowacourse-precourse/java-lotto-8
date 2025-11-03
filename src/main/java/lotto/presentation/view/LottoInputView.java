package lotto.presentation.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.application.message.GuideMessage;
import lotto.presentation.dto.LottoNumbersDTO;
import lotto.presentation.dto.PurchaseAmountDTO;
import lotto.presentation.util.LottoParser;

import java.util.List;

import static lotto.presentation.util.LottoParser.stringToInt;

public class LottoInputView {

    public static PurchaseAmountDTO inputPurchaseAmount() {

        // 얼마를 구입할 지 입력하라는 문구
        System.out.println(GuideMessage.INPUT_PURCHASE_AMOUNT.getMessage());

        String rawPurchaseAmount = Console.readLine();
        int purchaseAmount = LottoParser.stringToInt(rawPurchaseAmount);

        System.out.println();

        return new PurchaseAmountDTO(purchaseAmount);

    }

    public static LottoNumbersDTO inputLottoNumbers() {

        // 당첨 번호를 입력하라는 문구
        System.out.println(GuideMessage.INPUT_WINNING_NUMBERS.getMessage());
        String rawWinnerNumbers = Console.readLine();
        List<Integer> winnerNumbers = LottoParser.stringToIntegerList(rawWinnerNumbers);

        // 공백 추가
        System.out.println();

        // 보너스 번호를 입력하라는 문구
        System.out.println(GuideMessage.INPUT_BONUS_NUMBERS.getMessage());
        String rawBonusNumber = Console.readLine();
        int bonusNumber = stringToInt(rawBonusNumber);

        // 공백 추가
        System.out.println();

        return new LottoNumbersDTO(winnerNumbers, bonusNumber);

    }


}
