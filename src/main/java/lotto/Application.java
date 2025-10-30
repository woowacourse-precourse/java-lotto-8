package lotto;

import lotto.app.GameOrchestrator;
import lotto.adapter.console.ConsoleInputAdapter;
import lotto.adapter.console.ConsoleOutputAdapter;
import lotto.adapter.random.MissionUtilsNumberPicker;
import lotto.domain.service.LottoMatcher;
import lotto.domain.service.Statistics;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;
import lotto.port.random.NumberPickerPort;

public class Application {
    public static void main(String[] args) {
        // 1) 어댑터(구현체) 생성
        InputPort input = new ConsoleInputAdapter();
        OutputPort output = new ConsoleOutputAdapter();
        NumberPickerPort picker = new MissionUtilsNumberPicker();

        // 2) 도메인 서비스 생성
        LottoMatcher matcher = new LottoMatcher();
        Statistics statistics = new Statistics();

        // 3) 오케스트레이터 생성 & 실행
        GameOrchestrator orchestrator = new GameOrchestrator(input, output, picker, matcher, statistics);
        orchestrator.run();
    }
}
