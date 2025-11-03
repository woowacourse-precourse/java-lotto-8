package lotto;


enum Messages {
    PURCHASEABLE_INPUT_MESSAGE("구입금액을 입력해 주세요.");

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

}
