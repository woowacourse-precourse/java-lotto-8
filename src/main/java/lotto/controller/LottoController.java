package lotto.controller;

import java.util.List;
import java.util.function.Supplier;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        List<Lotto> lottoList = purchaseLottoList();
        outputView.printLottoList(lottoList);
    }

    private <T> T retryOnException(Supplier<T> operation) {
        while (true) {
            try {
                return operation.get();
            } catch (IllegalArgumentException e) {
                outputView.printMessage(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottoList() {
        return retryOnException(() -> {
            String inputAmount = inputView.readPurchaseAmount();
            int parsedAmount = parseAmount(inputAmount);
            return lottoMachine.issueLottoList(parsedAmount);
        });
    }

    public int parseAmount(String inputAmount) {
        try {
            return Integer.parseInt(inputAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 유효한 숫자 형식이 아닙니다.");
        }
    }
}
