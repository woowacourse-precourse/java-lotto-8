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
        createApp().run();
    }

    static GameOrchestrator createApp() {
        OutputPort out = new ConsoleOutputAdapter();
        StringInputParser parser = new StringInputParser();
        InputPort in = new ConsoleInputAdapter(parser, out);
        NumberPickerPort picker = new MissionUtilsNumberPicker();
        return new GameOrchestrator(in, out, picker);
    }
}
