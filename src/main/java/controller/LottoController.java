package controller;

import camp.nextstep.edu.missionutils.Console;
import java.lang.reflect.WildcardType;
import java.util.InputMismatchException;
import java.util.List;
import lotto.LottoStaticNumber;
import lotto.LottoSummary;
import lotto.Lottos;
import lotto.WinningNumbers;
import model.CalculateYield;
import model.LottoParser;
import model.LottosGenerator;
import model.Validator;
import view.InputView;
import view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int bonusNumber;
        List<Integer> winninglottoNumbers;
        WinningNumbers winningNumbers;

        //당첨번호 입력
        int ticketCount = ticketCount();
        Lottos lottos = LottosGenerator.generate(ticketCount);

        //구매 내역
        outputView.showTicketCount(ticketCount);
        outputView.showLottos(lottos);

        //당첨번호
        winninglottoNumbers = getWinningNumbers();

        //보너스 번호
        bonusNumber = getBonusNumber(winninglottoNumbers);

        //당첨 로또
        winningNumbers = new WinningNumbers(winninglottoNumbers, bonusNumber);

        //당첨 통계
        result(lottos, winningNumbers);

        //수익률
        showYield(lottos, winningNumbers, ticketCount);
    }

    private int ticketCount() {
        while (true) {
            try {
                inputView.promptForPurchaseAmount();
                String input = Console.readLine();
                Validator.validateInvestMoney(input);
                return countTicket(Integer.parseInt(input));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int getBonusNumber(List<Integer> winninglottoNumbers) {
        while (true) {
            try {
                inputView.promptForBonusNumber();
                String input = Console.readLine();
                Validator.validateBonusNumber(input, winninglottoNumbers);
                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private List<Integer> getWinningNumbers() {
        while (true) {
            try {
                inputView.promptForWinningNumber();
                String input = Console.readLine();
                Validator.validateLottoNumbers(input);
                return LottoParser.parse(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void result(Lottos lottos, WinningNumbers winningNumbers) {
        LottoSummary lottoSummary = lottos.summarize(winningNumbers);
        outputView.showResult(lottoSummary);
    }

    private void showYield(Lottos lottos, WinningNumbers winningNumbers, int ticketCount) {
        outputView.showYield(CalculateYield.calculateYield(ticketCount, lottos.totalAmount(winningNumbers)));
    }

    private int countTicket(int purchaseAmount) {
        return purchaseAmount / LottoStaticNumber.PRICE_PER_TICKET.value();
    }
}
