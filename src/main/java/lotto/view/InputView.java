package lotto.view;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.util.Parser;
import lotto.util.Validator;

public class InputView {
    private final BufferedReader br;

    public InputView() {
        this(new BufferedReader(new InputStreamReader(System.in)));
    }

    public InputView(BufferedReader br) {
        this.br = br;
    }

    public int readLottoAmount() throws IOException {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = br.readLine();
                if (input == null) {
                    throw new IllegalStateException("[ERROR] 입력이 종료되었습니다.");
                }
                int amount = Parser.parseInt(input);
                Validator.validateAmount(amount);
                return amount / 1000;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public Set<Integer> readWinningNumbers() throws IOException {
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = br.readLine();
                if (input == null) {
                    throw new IllegalStateException("[ERROR] 입력이 종료되었습니다.");
                }
                List<Integer> numbers = Parser.parseNumbers(input);
                Validator.validateLottoNumbers(numbers);
                return new HashSet<>(numbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int readBonusNumber(Set<Integer> winningNumbers) throws IOException {
        while (true) {
            try {
                System.out.println();
                System.out.println("보너스 번호를 입력해 주세요.");
                String input = br.readLine();
                if (input == null) {
                    throw new IllegalStateException("[ERROR] 입력이 종료되었습니다.");
                }
                int bonusNum = Parser.parseInt(input);
                Validator.validateBonus(bonusNum, winningNumbers);
                return bonusNum;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
