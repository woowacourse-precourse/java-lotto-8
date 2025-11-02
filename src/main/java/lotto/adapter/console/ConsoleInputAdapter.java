package lotto.adapter.console;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import java.util.Objects;
import lotto.adapter.parser.StringInputParser;
import lotto.domain.model.Money;
import lotto.port.input.InputPort;
import lotto.port.output.OutputPort;

public final class ConsoleInputAdapter implements InputPort {
    private static final String PROMPT_MONEY = "구입금액을 입력해 주세요.";
    private static final String PROMPT_WINNING = "당첨 번호를 입력해 주세요.";
    private static final String PROMPT_BONUS = "보너스 번호를 입력해 주세요.";

    private final StringInputParser parser;
    private final OutputPort out;

    public ConsoleInputAdapter(StringInputParser parser, OutputPort out) {
        this.parser = Objects.requireNonNull(parser, "parser must not be null");
        this.out = Objects.requireNonNull(out, "out must not be null");
    }

    @Override
    public Money readMoney() {
        final String line = readLineAfterPrompt(PROMPT_MONEY);
        return parser.parseMoney(line);
    }

    @Override
    public List<Integer> readWinningSix() {
        final String line = readLineAfterPrompt(PROMPT_WINNING);
        return parser.parseWinningSix(line);
    }

    @Override
    public int readBonus(List<Integer> winningSix) {
        final String line = readLineAfterPrompt(PROMPT_BONUS);
        return parser.parseBonus(line, winningSix);
    }

    private String readLineAfterPrompt(String prompt) {
        out.printPrompt(prompt);
        return Console.readLine();
    }
}
