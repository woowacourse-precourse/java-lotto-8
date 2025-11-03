package lotto.controller;

import lotto.dto.LottoDto;
import lotto.model.*;
import lotto.view.Input;
import lotto.view.Output;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LottoController {

    private final LottoMachine machine = new LottoMachine();
    private final LottoResultCalculator calculator = new LottoResultCalculator();

    public void run() {
        List<Lotto> tickets = handleLottoPurchaseInput();

        List<LottoDto> lottoDtos = tickets.stream()
                .map(lotto -> new LottoDto(lotto.getNumbers()))
                .collect(Collectors.toList());

        Output.printPurchasedLottos(lottoDtos);

        WinningNumbers winning = inputWinningNumbers();
        LottoResult stats = calculator.calculate(tickets, winning);

        Output.printStatistics(stats);
    }

    private List<Lotto> handleLottoPurchaseInput() {
        while (true) {
            try {
                String input = Input.readInputMoney();
                int money = parseNumber(input);
                return machine.buyLottos(money);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers inputWinningNumbers() {
        List<Integer> winningNumbers = inputWinningNumbersList();
        int bonus = inputBonusNumber(winningNumbers);
        return new WinningNumbers(winningNumbers, bonus);
    }

    private List<Integer> inputWinningNumbersList() {
        while (true) {
            try {
                String input = Input.readLottoNumbers();
                List<Integer> numbers = parseNumberList(input);
                new Lotto(numbers);
                return numbers;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int inputBonusNumber(List<Integer> winningNumbers) {
        while (true) {
            try {
                String input = Input.readBonusNumber();
                int bonus = parseNumber(input);
                new WinningNumbers(winningNumbers, bonus);
                return bonus;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int parseNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private List<Integer> parseNumberList(String input) {
        if (input.endsWith(",")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표로 끝날 수 없습니다.");
        }

        try {
            String[] split = input.split(",");
            List<Integer> numbers = new ArrayList<>();
            for (String s : split) {
                numbers.add(Integer.parseInt(s.trim()));
            }
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표로 구분된 숫자여야 합니다.");
        }
    }
}
