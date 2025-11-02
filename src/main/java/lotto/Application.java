package lotto;

import lotto.adapter.console.ConsoleInputAdapter;
import lotto.adapter.console.ConsoleOutputAdapter;
import lotto.adapter.parser.StringInputParser;
import lotto.adapter.random.MissionUtilsNumberPicker;
import lotto.app.GameOrchestrator;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;
import lotto.port.random.NumberPickerPort;

public class Application {
    public static void main(String[] args) {
        // Adapters
        OutputPort out = new ConsoleOutputAdapter();
        StringInputParser parser = new StringInputParser();
        InputPort in = new ConsoleInputAdapter(parser, out);
        NumberPickerPort picker = new MissionUtilsNumberPicker();

        // Orchestrator
        GameOrchestrator app = new GameOrchestrator(in, out, picker);

        // Run (재입력 정책은 Orchestrator 내부에서 처리)
        app.run();
    }
}
