package controller;

import camp.nextstep.edu.missionutils.Console;
import java.lang.reflect.WildcardType;
import java.util.List;
import lotto.LottoSummary;
import lotto.Lottos;
import lotto.WinningNumbers;
import model.CalculateYield;
import model.LottoParser;
import model.LottosGenerator;
import view.InputView;
import view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private static final int PRICE_PER_TICKET = 1_000;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run(){
        //당첨번호 입력
        int ticketCount = ticketCount();
        Lottos lottos = LottosGenerator.generate(ticketCount);

        //구매 내역
        outputView.showTicketCount(ticketCount);
        outputView.showLottos(lottos);

        //당첨번호
        WinningNumbers winningNumbers = generateWinningNumbers();

        //당첨 통계
        result(lottos,winningNumbers);

        //수익률
        showYield(lottos,winningNumbers,ticketCount);
    }

    private int ticketCount(){
        inputView.promptForPurchaseAmount();
        return countTicket(Integer.parseInt(Console.readLine()));
    }

    private WinningNumbers generateWinningNumbers(){
        int bonusNumber;
        List<Integer> winninglottoNumbers;

        inputView.promptForWinningNumber();
        winninglottoNumbers = LottoParser.lottoParser(Console.readLine());
        inputView.promptForBonusNumber();
        bonusNumber = Integer.parseInt(Console.readLine());
        return new WinningNumbers(winninglottoNumbers, bonusNumber);
    }

    private void result(Lottos lottos,WinningNumbers winningNumbers){
        LottoSummary lottoSummary = lottos.summarize(winningNumbers);
        outputView.showResult(lottoSummary);
    }

    private void showYield(Lottos lottos,WinningNumbers winningNumbers,int ticketCount){
        outputView.showYield(CalculateYield.calculateYield(lottos.totalAmount(winningNumbers),ticketCount));
    }

    private int countTicket(int purchaseAmount) {
        return purchaseAmount / PRICE_PER_TICKET;
    }
}
