package lotto.controller;

import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoController {

    private static final int LOTTO_PRICE = 1000;

    public void run() {
        try {
            int purchaseAmount = InputView.readPurchaseAmount();
            validatePurchaseAmount(purchaseAmount);

            int ticketCount = purchaseAmount / LOTTO_PRICE;
            List<Lotto> tickets = generateLottos(ticketCount);

            OutputView.printTicketCount(ticketCount);
            OutputView.printLottos(tickets);

            List<Integer> winningNumbers = InputView.readWinningNumbers();
            int bonusNumber = InputView.readBonusNumber(winningNumbers);
            WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

            Map<Rank, Integer> result = calculateResult(tickets, winningLotto);
            OutputView.printStatistics(result);

            double profitRate = calculateProfitRate(result, purchaseAmount);
            OutputView.printProfit(profitRate);

        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        }
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount < LOTTO_PRICE || purchaseAmount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private List<Lotto> generateLottos(int ticketCount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < ticketCount; i++) {
            lottos.add(new Lotto(LottoGenerator.generate()));
        }
        return lottos;
    }

    private Map<Rank, Integer> calculateResult(List<Lotto> tickets, WinningLotto winningLotto) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Lotto lotto : tickets) {
            Rank rank = winningLotto.match(lotto);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }

    private double calculateProfitRate(Map<Rank, Integer> result, int purchaseAmount) {
        long totalPrize = result.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();
        // 소수점 첫째 자리까지 반올림 (예: 62.5%)
        return Math.round(((double) totalPrize / purchaseAmount) * 1000) / 10.0;
    }
}
