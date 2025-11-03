package lotto.controller;

import lotto.dto.LottoResponse;
import lotto.dto.LottosResponse;
import lotto.dto.WinningResult;
import lotto.dto.WinningResults;
import lotto.model.BonusNumber;
import lotto.model.PurchaseAmount;
import lotto.model.Rank;
import lotto.model.lottonumber.Lotto;
import lotto.model.lottonumber.WinningLotto;
import lotto.service.LottoService;
import lotto.util.Parser;
import lotto.util.RetryExecutor;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class LottoController {

    private final LottoService lottoService;
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(LottoService lottoService, InputView inputView, OutputView outputView) {
        this.lottoService = lottoService;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<Lotto> tickets = generateLottoTickets();
        printIssuedTickets(tickets);
        List<Rank> ranks = calculateWinningLottoRank(tickets);
        printLottoResult(ranks);
    }

    private List<Lotto> generateLottoTickets() {
        PurchaseAmount purchaseAmount = RetryExecutor.executeWithRetry(this::readPurchaseAmountWithRetry);
        return lottoService.issueTickets(purchaseAmount);
    }

    private PurchaseAmount readPurchaseAmountWithRetry() {
        String rawPurchasePrice = inputView.readLottoPurchasePrice();
        Integer purchasePrice = Parser.parseStringToInteger(rawPurchasePrice);
        return PurchaseAmount.of(purchasePrice);
    }

    private void printIssuedTickets(final List<Lotto> tickets) {
        List<LottoResponse> lottoResponses = tickets.stream()
                .map(LottoResponse::from)
                .toList();
        outputView.printIssuedTickets(LottosResponse.of(lottoResponses));
    }

    private List<Rank> calculateWinningLottoRank(List<Lotto> tickets) {
        WinningLotto winningLotto = readWinningLotto();
        return lottoService.calculateRanks(tickets, winningLotto);
    }

    private WinningLotto readWinningLotto() {
        Lotto winningNumber = RetryExecutor.executeWithRetry(this::getWinningLottoNumber);
        BonusNumber bonusNumber = RetryExecutor.executeWithRetry(this::getBonusNumber);
        return WinningLotto.of(winningNumber, bonusNumber);
    }

    private Lotto getWinningLottoNumber() {
        String rawLottoWinningNumber = inputView.readWinningLottoNumber();
        List<Integer> lottoWinningLottoNumber = Parser.parseWinningLottoNumber(rawLottoWinningNumber);
        return Lotto.of(lottoWinningLottoNumber);
    }

    private BonusNumber getBonusNumber() {
        String rawBonusNumber = inputView.readBonusNumber();
        return BonusNumber.of(Parser.parseStringToInteger(rawBonusNumber));
    }

    private WinningResults toWinningResult(final List<Rank> ranks) {
        List<WinningResult> ranked = ranks.stream()
                .map(WinningResult::of)
                .toList();
        return WinningResults.of(ranked);
    }

    private void printLottoResult(List<Rank> ranks) {
        WinningResults winningResults = toWinningResult(ranks);
        double rateOfReturn = lottoService.calculateRateOfReturn(ranks);
        outputView.printStatistics(winningResults, rateOfReturn);
    }
}
