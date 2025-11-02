package lotto;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoGenerator generator;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.generator = new LottoGenerator();
    }

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        LottoTickets tickets = purchaseTickets(purchaseAmount);
        WinningLotto winningLotto = readWinningLotto();
        printResult(tickets, winningLotto, purchaseAmount);
    }

    private LottoTickets purchaseTickets(int purchaseAmount) {
        LottoTickets tickets = generator.generate(purchaseAmount);
        outputView.printPurchaseCount(tickets.getSize());
        outputView.printTickets(tickets);
        return tickets;
    }

    private WinningLotto readWinningLotto() {
        Lotto winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = readValidBonusNumber(winningNumbers);
        return new WinningLotto(winningNumbers, bonusNumber);
    }

    private int readValidBonusNumber(Lotto winningNumbers) {
        while (true) {
            try {
                int bonusNumber = inputView.readBonusNumber();
                new WinningLotto(winningNumbers, bonusNumber);
                return bonusNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void printResult(LottoTickets tickets, WinningLotto winningLotto, int purchaseAmount) {
        LottoResult result = tickets.match(winningLotto);
        outputView.printStatistics(result, purchaseAmount);
    }
}