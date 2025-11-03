package lotto;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;
    private final LottoView view = new LottoView();
    private final MoneyParser moneyParser = new MoneyParser();

    public void run() {
        int ticketCount = calculateTicketCount();
    }

    private int calculateTicketCount() {
        while (true) {
            try {
                String input = view.promptPurchaseAmount();
                int money = moneyParser.parseMoney(input);
                return money / LOTTO_PRICE;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}