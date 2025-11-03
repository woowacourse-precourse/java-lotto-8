package lotto.presentation.view;

import static lotto.presentation.input.InputMessage.REQUEST_BONUS_NUMBER;
import static lotto.presentation.input.InputMessage.REQUEST_PURCHASE_MONEY;
import static lotto.presentation.input.InputMessage.REQUEST_WINNING_NUMBERS;

import lotto.dto.response.LottoResultDto;
import lotto.dto.response.PurchaseResultResponseDto;
import lotto.presentation.input.Input;
import lotto.presentation.output.Output;

public class ConsoleView implements View {
    private final Input input;
    private final Output output;

    public ConsoleView(Input input, Output output) {
        this.input = input;
        this.output = output;
    }

    @Override
    public String requestPurchaseMoney() {
        output.displayRequestMessage(REQUEST_PURCHASE_MONEY);
        return input.readMessage();
    }

    @Override
    public String requestWinningNumbers() {
        output.displayRequestMessage(REQUEST_WINNING_NUMBERS);
        return input.readMessage();
    }

    @Override
    public String requestBonusNumbers() {
        output.displayRequestMessage(REQUEST_BONUS_NUMBER);
        return input.readMessage();
    }

    @Override
    public void displayPurchaseLotto(PurchaseResultResponseDto purchaseResultResponseDto) {
        output.showNumberOfLottoCount(purchaseResultResponseDto.numberOfLottoCount());
        output.showPurchaseLottoNumbers(purchaseResultResponseDto.lottos());
    }

    @Override
    public void displayResult(LottoResultDto lottoResultDto) {
        output.showLottoStatistic(lottoResultDto.lottoStatisticDto());
        output.showRateOfReturn(lottoResultDto.rateOfReturnDto());
    }

    @Override
    public void displayError(String message) {
        System.out.println(message);
    }
}
