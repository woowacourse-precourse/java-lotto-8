package lotto.console;

import lotto.domain.Lotto;
import lotto.dto.LottoResultResponseDto;

import java.util.List;

public class LottoConsole {
    private final OutputView output;
    private final InputView input;

    public LottoConsole() {
        this.output = new OutputView();
        this.input = new InputView();
    }

    public int moneyInputFlow() {
        output.moneyInputView();
        return input.inputMoney();
    }

    public void showBoughtLotto(List<Lotto> lotto) {
        output.indent();

        output.boughtLottoAmountView(lotto.size());
        output.boughtLottoDetailView(lotto);
    }

    public List<Integer> lottoInputFlow() {
        output.indent();

        output.lottoInputView();
        return input.inputLotto();
    }

    public int bonusInputFlow() {
        output.indent();

        output.bonusInputView();
        return input.inputBonus();
    }

    public void getResultStatus(LottoResultResponseDto dto) {
        output.indent();

        output.statusView(dto);
    }
}
