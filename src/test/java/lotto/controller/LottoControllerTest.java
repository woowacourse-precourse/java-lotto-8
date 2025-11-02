package lotto.controller;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import lotto.domain.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoControllerTest {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoMachine lottoMachine = new LottoMachine();
    private final LottoController lottoController = new LottoController(inputView, outputView, lottoMachine);

    @ParameterizedTest
    @ValueSource(strings = {"1000a", "금액", " ", ""})
    void 입력된_금액이_숫자_형식이_아니면_예외_발생(String invalidInput) {
        assertThatThrownBy(() -> lottoController.parseAmount(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 입력된_보너스_번호가_숫자_형식이_아니면_예외가_발생() {
        String invalidInput = "a";

        assertThatThrownBy(() -> lottoController.parseBonusNumber(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
