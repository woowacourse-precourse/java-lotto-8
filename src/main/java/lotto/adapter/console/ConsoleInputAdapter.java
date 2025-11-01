package lotto.adapter.console;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.adapter.parser.StringInputParser;
import lotto.domain.model.Money;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;

public final class ConsoleInputAdapter implements InputPort {
    private final StringInputParser parser;
    private final OutputPort out;

    public ConsoleInputAdapter(StringInputParser parser, OutputPort out) {
        this.parser = parser;
        this.out = out;
    }

    @Override
    public Money readMoney() {
        out.printPrompt("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        return parser.parseMoney(line);
    }

    @Override
    public List<Integer> readWinningSix() {
        out.printPrompt("당첨 번호를 입력해 주세요.");
        String line = Console.readLine();
        return parser.parseWinningSix(line);
    }

    @Override
    public int readBonus(List<Integer> winningSix) {
        out.printPrompt("보너스 번호를 입력해 주세요.");
        String line = Console.readLine();
        return parser.parseBonus(line, winningSix);
    }
}
