package lotto.controller;

import lotto.Lotto;
import lotto.application.LottoMachine;
import lotto.application.NumberGenerator;
import lotto.application.RandomNumberGenerator;
import lotto.application.ResultCalculator;
import lotto.domain.WinningNumbers;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static lotto.support.Messages.*;

public class LottoController {

    // 기본 경로: 콘솔/랜덤
    public LottoController() {
        this(System.out::println, InputView::readLineProxy, new RandomNumberGenerator());
    }

    // 테스트/확장: 출력/입력/번호생성 주입 가능
    public LottoController(Consumer<String> out, Supplier<String> in, NumberGenerator generator) {
        this.out = out;
        this.in = in;
        this.generator = generator;
    }

    private final Consumer<String> out;
    private final Supplier<String> in;
    private final NumberGenerator generator;

    public void run() {
        int purchaseAmount = readPurchaseAmountWithRevalidation();
        List<Lotto> lottos = LottoMachine.generate(purchaseAmount, generator);
        OutputView.printPurchaseResult(lottos);

        WinningNumbers winningNumbers = readWinningNumbersAndBonus();
        Map<lotto.domain.Rank, Integer> tally = ResultCalculator.tallyRanks(lottos, winningNumbers);
        long totalPrize = ResultCalculator.totalPrize(tally);
        String profitRate = ResultCalculator.profitRate(totalPrize, purchaseAmount);
        OutputView.printStatistics(tally, profitRate);
    }

    private int readPurchaseAmountWithRevalidation() {
        while (true) {
            try {
                out.accept(ASK_PURCHASE);
                int amount = parseInt(in.get(), ERR_NAN_PURCHASE);
                LottoMachine.validatePurchaseAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                out.accept(e.getMessage());
            }
        }
    }

    private WinningNumbers readWinningNumbersAndBonus() {
        List<Integer> winning = readWinningNumbersOnly();
        int bonus = readBonusOnly(winning);
        return new WinningNumbers(winning, bonus);
    }

    private List<Integer> readWinningNumbersOnly() {
        while (true) {
            try {
                out.accept(ASK_WINNING);
                return parseCsvSix(in.get());
            } catch (IllegalArgumentException e) {
                out.accept(e.getMessage());
            }
        }
    }

    private int readBonusOnly(List<Integer> winning) {
        while (true) {
            try {
                out.accept(ASK_BONUS);
                int bonus = parseInt(in.get(), ERR_NAN_BONUS);
                // 보너스 검증(범위/중복)을 여기서 수행: 실패 시 '보너스만' 재입력
                new lotto.domain.WinningNumbers(winning, bonus);
                return bonus;
            } catch (IllegalArgumentException e) {
                out.accept(e.getMessage());
            }
        }
    }

    // --- 파싱 헬퍼 (UI 전용) ---

    private int parseInt(String s, String errorIfNaN) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(ERR_EMPTY_INPUT);
        try { return Integer.parseInt(s.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(errorIfNaN); }
    }

    private List<Integer> parseCsvSix(String csv) {
        if (csv == null || csv.isBlank()) throw new IllegalArgumentException(ERR_WIN_INPUT_EMPTY);
        String[] parts = csv.split(",");
        if (parts.length != 6) throw new IllegalArgumentException(ERR_WIN_SIZE);
        return java.util.Arrays.stream(parts)
                .map(String::trim)
                .map(this::toInt)
                .toList();
    }

    private int toInt(String s) {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(ERR_ONLY_NUMBER); }
    }
}
