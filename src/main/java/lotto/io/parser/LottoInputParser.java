package lotto.io.parser;

import java.util.Arrays;
import java.util.Set;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;

import static lotto.lottogenerator.LottoNumbersGenerator.END;
import static lotto.lottogenerator.LottoNumbersGenerator.START;

public class LottoInputParser {

    public int parsePayment(String paymentInput) {
        int paymentAmount = parsePositiveInteger(paymentInput);
        if (paymentAmount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 단위는 1000원입니다. 1000의 배수값을 입력해주세요.");
        }
        return paymentAmount;
    }

    public int parsePurchaseCount(String purchaseCountInput) {
        return parsePositiveInteger(purchaseCountInput);
    }

    public Set<Integer> parseLottoNumbers(String lottoNumbersInput) {
        try {
            String[] lottoNumbers = lottoNumbersInput.split(",");
            Set<Integer> unorderedLottoNumbers = Arrays.stream(lottoNumbers)
                    .map(this::parsePositiveInteger)
                    .peek(LottoInputParser::checkLottoNumberRange)
                    .collect(Collectors.toSet());
            if (unorderedLottoNumbers.size() != 6)
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되지 않는 6개여야 합니다.");
            return unorderedLottoNumbers;
        } catch (Exception e) {
            throw new IllegalArgumentException("[ERROR] 쉼표 구분자를 통해 6개의 숫자를 구분해주세요.");
        }
    }

    public int parseBonusNumber(String bonusNumberInput) {
        int bonusNumber = parsePositiveInteger(bonusNumberInput);
        checkLottoNumberRange(bonusNumber);
        return bonusNumber;
    }

    private static void checkLottoNumberRange(Integer num) {
        if ((num < START || num > END))
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    private int parsePositiveInteger(String input) {
        try {
            int num = Integer.parseUnsignedInt(input);
            if(num == 0)
                throw new IllegalArgumentException("[ERROR] 양의 정수를 입력해주세요.");
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 양의 정수를 입력해주세요.");
        }
    }

}
