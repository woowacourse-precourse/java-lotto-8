package lotto.controller;

import lotto.domain.LottoMachine;
import lotto.view.InputView;
import lotto.view.OutputView;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LottoControllerTest {
    @DisplayName("컨트롤러가 정상적으로 생성된다.")
    @Test
    void 컨트롤러가_정상적으로_생성된다() {
        // given
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoMachine lottoMachine = new LottoMachine();

        // when
        LottoController controller = new LottoController(inputView, outputView, lottoMachine);

        // then
        assertThat(controller).isNotNull();
    }
}