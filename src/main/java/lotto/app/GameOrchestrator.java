package lotto.app;

import lotto.domain.service.LottoMatcher;
import lotto.domain.service.Statistics;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;
import lotto.port.random.NumberPickerPort;

public class GameOrchestrator {
    private final InputPort in;
    private final OutputPort out;
    private final NumberPickerPort picker;
    private final LottoMatcher matcher;
    private final Statistics statistics;

    public GameOrchestrator(InputPort in, OutputPort out, NumberPickerPort picker,
                            LottoMatcher matcher, Statistics statistics) {
        this.in = in;
        this.out = out;
        this.picker = picker;
        this.matcher = matcher;
        this.statistics = statistics;
    }

    public void run() {
        // TDD로 점진 구현
        out.printLine("구입금액을 입력해 주세요."); // 첫 Red를 위한 임시 출력 (나중에 포맷터로 이동 가능)
        // TODO: 이후 단계: 입력→검증→발행→출력→당첨→보너스→매칭→통계
    }
}
