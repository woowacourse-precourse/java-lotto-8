package lotto.views;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;

import java.util.Arrays;
import java.util.List;

public class InputView {
    public int readMoney() {
        System.out.println("구매금액을 입력해 주세요.");
        int money;
        while (true) {
            try {
                String input = Console.readLine();
                money = parseInput(input);
                validateMoney(money);
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        return money;
    }

    public Lotto readWinningNumbers() {
        Lotto answer;
        while(true) {
            System.out.println();
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                String input = Console.readLine();
                String[] tokens = splitByComma(input);
                validateTokens(tokens);

                List<Integer> numbers = Arrays.stream(tokens)
                        .map(token -> {
                            int number = parseInput(token);
                            validateNumber(number);
                            return number;
                        })
                        .collect(java.util.stream.Collectors.toSet()).stream().toList();
                answer = new Lotto(numbers);

                validateDuplicate(numbers);

                break;
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다.");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return answer;
    }

    public int readBonusNumber(Lotto answer) {
        int bonus;
        while(true) {
            System.out.println();
            System.out.println("보너스 번호를 입력해 주세요.");
            try {
                String input = Console.readLine();
                bonus = parseInput(input);
                validateNumber(bonus);
                validateBonusNumberDuplicate(answer, bonus);
                break;
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return bonus;
    }

    public void validateNumber(int number) {
        if(number >= 46 || number <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    public void validateMoney(int money) {
        if (money < 1000) {
            throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다.");
        }
    }

    public int parseInput(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }

    public String[] splitByComma(String input) {
        if(!input.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 콤마(,)로 정확히 구분된 6개의 숫자여야 합니다.");
        }

        return input.split(",");
    }

    public void validateTokens(String[] tokens) {
        for (String token: tokens) {
            String trimmed = token.trim();

            for (char c: trimmed.toCharArray()) {
                if (c < '0' || c > '9') {
                    throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
                }
            }
        }
    }

    public void validateDuplicate(List<Integer> numbers){
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
        }
    }

    public void validateBonusNumberDuplicate(Lotto answer, int bonus) {
        if(answer.getNumbers().contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
        }
    }
}
