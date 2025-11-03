package lotto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


enum Messages {
    PURCHASEABLE_INPUT_MESSAGE("구입금액을 입력해 주세요."),
    ANSWER_INPUT_MESSAGE("당첨 번호를 입력해 주세요."),
    BONUS_INPUT_MESSAGE("보너스 번호를 입력해 주세요.");

    private final String description;

    Messages(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

public class Application {
    private static final int TICKET_PRICE = 1000;

    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 예산 입력받기 기능
        int totalLottoCnt = getPurchaseableLottoNum(getBudgetInput());

        // 입력받은 금액 출력 기능
        printTotalLottoNum(totalLottoCnt);

        // 로또 추출기능
        List<List<Integer>> extractedLottoNums = extractLottoNumbers(totalLottoCnt);

        // 당첨번호 입력받기
        Lotto lotto = new Lotto(getJackpotInput());

        // 보너스 번호 입력받기
        int bonusNum = lotto.addBonusNumbers(getBonusNumber());

    }

    // 예산 입력받기 기능구현
    public static Integer getPurchaseableLottoNum(int budget) {
        if (budget < TICKET_PRICE) {
            throw new IllegalArgumentException("구입 금액은 1000원 이상이어야 합니다.");
        }
        return budget / TICKET_PRICE;
    }

    // 입력받은 금액 출력 기능
    public static void printTotalLottoNum(int totalLottoCNt){
        System.out.println(totalLottoCNt + "개를 구매했습니다.");
    }

    // 구입금액 메시지 출력기능
    public static void printPurchaseableInputMessage(){
        System.out.println(Messages.PURCHASEABLE_INPUT_MESSAGE.getDescription());
    }

    public static Integer getBudgetInput() {
        printPurchaseableInputMessage();
        String input = camp.nextstep.edu.missionutils.Console.readLine();
        validateNumericInput(input);
        return Integer.parseInt(input);
    }

    // 입력값 검증기능
    private static void validateNumericInput(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        }
    }

    // 로또 추출기능
    public static List<List<Integer>> extractLottoNumbers(int totalLottoCnt) {
        List<List<Integer>> lottos = new ArrayList<>();
        for (int i = 0; i < totalLottoCnt; i++) {
            List<Integer> numbers = camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange(1, 45, 6);
            printExtractedLottoNumbers(numbers);
            lottos.add(numbers);
        }
        return lottos;
    }

    // 추출된 로또번호 출력기능
    public static void printExtractedLottoNumbers(List<Integer> numbers){
        System.out.println(numbers);
    }

    // 로또 당첨번호 입력 기능
    public static List<Integer> getJackpotInput() {
        pringJackpotInputMessage();
        String input = camp.nextstep.edu.missionutils.Console.readLine();
        return parseAndValidateNumbers(input);
    }

    // 로또 당첨번호 입력메시지 출력 기능
    public static void pringJackpotInputMessage(){
        System.out.println(Messages.ANSWER_INPUT_MESSAGE.getDescription());
    }

    private static List<Integer> parseAndValidateNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
            validateLottoNumbers(numbers);
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("올바른 숫자 형식이 아닙니다.");
        }
    }

    // 로또 번호 형태 검증기능
    private static void validateLottoNumbers(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("로또 번호는 6개여야 합니다.");
        }
        if (numbers.stream().distinct().count() != 6) {
            throw new IllegalArgumentException("로또 번호는 중복될 수 없습니다.");
        }
        if (numbers.stream().anyMatch(n -> n < 1 || n > 45)) {
            throw new IllegalArgumentException("로또 번호는 1부터 45 사이여야 합니다.");
        }
    }

    // 보너스 번호 입력받기
    public static Integer getBonusNumber() {
        printBonumInputMessage();
        String input = camp.nextstep.edu.missionutils.Console.readLine().trim();
        validateNumericInput(input);
        int number = Integer.parseInt(input);
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("보너스 번호는 1부터 45 사이여야 합니다.");
        }
        return number;
    }

    // 보너스 번호입력 메시지 출력기능
    public static void printBonumInputMessage(){
        System.out.println(Messages.BONUS_INPUT_MESSAGE.getDescription());
    }


}
