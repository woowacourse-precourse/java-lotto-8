package lotto.controller;

import java.util.List;
import java.util.Map;
import lotto.model.Lotto;
import lotto.model.LottoStatistic;
import lotto.model.LottoSystem;
import lotto.model.RandomNumber;
import lotto.model.Rank;
import lotto.model.Validator;
import lotto.view.Input;
import lotto.view.Output;

public class Game {
    private final Input input;
    private final Output output;
    private final Validator validator;
    private final LottoSystem lottoSystem;

    public Game() {
        input = new Input();
        output = new Output();
        validator = new Validator();
        lottoSystem = new LottoSystem(new RandomNumber());
    }

    public void play() {
        int purchaseAmount = savePurchaseAmount();

        int tickets = lottoSystem.buy(purchaseAmount);
        output.buyTicket(tickets);
        List<Lotto> lottoBundle = lottoSystem.createLotto(tickets);

        List<LottoDto> lottoBundleDto = lottoBundle.stream()
                .map(LottoDto::fromLotto)
                .toList();



        output.printLottoBundle(lottoBundleDto);

        output.requestWinningNumber();
        String inputWinningNumber = input.consoleInput();
        List<Integer> winningNumber = validator.winningNumber(inputWinningNumber);

        output.requestBonusNumber();
        String inputBonusNumber = input.consoleInput();
        int bonusNumber = validator.bonusNumber(winningNumber, inputBonusNumber);

        LottoStatistic lottoStatistic = new LottoStatistic(lottoBundle);

        Map<Rank, Integer> rank = lottoStatistic.findRank(winningNumber, bonusNumber);

        output.printLottoStatistic(rank);
        double totalPrizeRate = lottoStatistic.totalPrizeRate(rank, purchaseAmount);
        output.printTotalPrizeRate(totalPrizeRate);
    }

    private int savePurchaseAmount() {
        while (true) {
            try {
                output.requestPurchaseAmount();
                String purchaseAmount = input.consoleInput();
                return validator.purchaseAmount(purchaseAmount);
            } catch (IllegalArgumentException e) {
                output.errorMessage(e.getMessage());
            }
        }

    }
}
