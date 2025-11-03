package lotto.controller;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.Constants;
import lotto.domain.Input;
import lotto.view.InputView;
import lotto.Lotto;
import lotto.domain.Ticket;
import camp.nextstep.edu.missionutils.Console;

public class Controller {

    public Controller() {
    }

    public void run() {

        InputView inputView = new InputView();
        Input input = new Input();
        setSpend(input, inputView);

        input.setTicketCount(input.getSpend() / Constants.ticketPrice);

        TicketController ticketController = new TicketController();
        OutputController outputController = new OutputController();

        outputController.displayPurchase(input.getTicketCount());
        List<Ticket> tickets = ticketController.issueTickets(input.getTicketCount(), Constants.minLottoNumber,
                Constants.maxLottoNumber, Constants.lottoNumberCount);

        Lotto lotto = setLotto(inputView);
        setBonusNumber(input, inputView, lotto);

        InputController inputController = new InputController(input, inputView, lotto);

        ticketController.checkTickets(inputController.getLottoNumbers(), inputController.getInputBonusNumber(),
                tickets);
        ticketController.setRanks(tickets);
        ticketController.setAmounts(tickets);
        ticketController.setRankCounts(tickets);

        outputController.displayStatics();
        outputController.displayStatsDetails(ticketController.setRankCounts(tickets));
        outputController.displayProfitRate(ticketController.calcProfitRate(ticketController.calcTotalAmounts(tickets),
                inputController.getInputSpend()));
    }


    public void setSpend(Input input, InputView inputView) {
        try {
            input.setSpend(inputView.readSpendStr());
        } catch (IllegalArgumentException e){
            inputView.printInputError(e.getMessage());
            setSpend(input, inputView);
        }
    }

    public void setBonusNumber(Input input, InputView inputView, Lotto lotto) {
        try {
            input.setBonusNumber(inputView.readBonusNumberStr(),lotto);
        } catch (IllegalArgumentException e){
            inputView.printInputError(e.getMessage());
            setBonusNumber(input, inputView, lotto);
        }
    }

    public Lotto setLotto(InputView inputView) {

        try {
            String winningComboStr = inputView.readWinningCombo();
            List<String> str = new ArrayList<String>(Arrays.asList(winningComboStr.split(",")));
            List<Integer> winningCombo = str.stream().map(Integer::valueOf).collect(Collectors.toList());
            return new Lotto(winningCombo);
        } catch (IllegalArgumentException e) {
            inputView.printInputError(e.getMessage());
            return setLotto(inputView);
        }
    }

}
