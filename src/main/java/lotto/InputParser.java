package lotto;

import java.util.List;

/**
 * 사용자 입력 문자열을 파싱하는 클래스
 */
public class InputParser {

    /**
     * 로또 구입 금액을 파싱한다.
     *
     * @param input 사용자 입력 문자열
     * @return 파싱된 구입 금액
     * @throws IllegalArgumentException 입력이 숫자가 아니거나 1,000원 단위가 아닌 경우
     */
    public int parsePurchaseAmount(String input) {
        int amount = parseInteger(input);
        validateAmountDivisible(amount);
        return amount;
    }

    /**
     * 당첨 번호를 파싱한다.
     *
     * @param input 사용자 입력 문자열 (쉼표로 구분된 숫자)
     * @return 파싱된 번호 리스트
     * @throws IllegalArgumentException 입력이 숫자 형식이 아닌 경우
     */
    public List<Integer> parseNumbers(String input) {
        try {
            String[] tokens = input.split(",");
            return List.of(tokens).stream()
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    /**
     * 보너스 번호를 파싱한다.
     *
     * @param input 사용자 입력 문자열
     * @return 파싱된 보너스 번호
     * @throws IllegalArgumentException 입력이 숫자가 아닌 경우
     */
    public int parseBonusNumber(String input) {
        return parseInteger(input);
    }

    private int parseInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private void validateAmountDivisible(int amount) {
        if (amount % LottoConstants.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }
}
