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
        List<Lotto> lottoBundle = saveLottoBundle(purchaseAmount);
        List<Integer> winningNumber = saveWinningNumber();
        int bonusNumber = saveBonusNumber(winningNumber);

        LottoStatistic lottoStatistic = new LottoStatistic(lottoBundle);

        Map<Rank, Integer> rank = lottoStatistic.findRank(winningNumber, bonusNumber);

        output.printLottoStatistic(rank);
        double totalPrizeRate = lottoStatistic.totalPrizeRate(rank, purchaseAmount);
        output.printTotalPrizeRate(totalPrizeRate);
    }

    private List<Lotto> saveLottoBundle(int purchaseAmount) {
        int tickets = lottoSystem.buy(purchaseAmount);
        output.buyTicket(tickets);

        List<Lotto> lottoBundle = lottoSystem.createLotto(tickets);

        List<LottoDto> lottoBundleDto = lottoBundle.stream()
                .map(LottoDto::fromLotto)
                .toList();

        output.printLottoBundle(lottoBundleDto);

        return lottoBundle;
    }

    private int saveBonusNumber(List<Integer> winningNumber) {
        while (true) {
            try {
                output.requestBonusNumber();
                String inputBonusNumber = input.consoleInput();
                return validator.bonusNumber(winningNumber, inputBonusNumber);
            } catch (IllegalArgumentException e) {
                output.errorMessage(e.getMessage());
            }
        }
    }

    private List<Integer> saveWinningNumber() {
        while (true) {
            try {
                output.requestWinningNumber();
                String inputWinningNumber = input.consoleInput();
                return validator.winningNumber(inputWinningNumber);
            } catch (IllegalArgumentException e) {
                output.errorMessage(e.getMessage());
            }
        }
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
