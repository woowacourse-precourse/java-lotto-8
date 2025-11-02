package lotto.view.input;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.view.input.util.InputValidator;

public class InputView {
    private final String AMOUNT_LOTTO_PURCHASE = "구입금액을 입력해 주세요.";
    private final String LOTTO_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private final String LOTTO_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";

    private InputValidator inputValidator = new InputValidator();

    public Integer readInputPurchase() {
        System.out.println(AMOUNT_LOTTO_PURCHASE);

        String purchase = Console.readLine();
        return inputValidator.validatePurchase(purchase);
    }

    public Lotto readInputLotto(){
        System.out.println(LOTTO_WINNING_NUMBERS);

        String lottoNumbers = Console.readLine();
        return new Lotto(inputValidator.validateLottoNumber(lottoNumbers));
    }

    public int readInputBonus(Lotto lotto){
        System.out.println(LOTTO_BONUS_NUMBER);
        String input = Console.readLine();

        try {
            int bonusNumber = Integer.parseInt(input);
            inputValidator.checkBonusNumDuplicate(lotto, bonusNumber);
            return bonusNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }
}
