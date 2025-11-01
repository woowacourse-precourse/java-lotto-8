package lotto.views;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    public int readMoney() {
        System.out.println("구매금액을 입력해 주세요.");
        int money;
        while (true) {
            try {
                money = Integer.parseInt(Console.readLine());
                if (money < 1000) {
                    throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다 ");
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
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
                String[] splitInput = input.split(",");

                List<Integer> numbers = Arrays.stream(splitInput)
                        .map(this::judgingValidNumber)
                        .collect(java.util.stream.Collectors.toSet()).stream().toList();
                answer = new Lotto(numbers);

                if (numbers.size() != 6) {
                    throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
                }

                break;
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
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
                bonus = Integer.parseInt(input);

                if(answer.getNumbers().contains(bonus)) {
                    throw new IllegalArgumentException("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
                }

                if(bonus >= 46 || bonus <= 0) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
                }

                break;
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return bonus;
    }

    private int judgingValidNumber(String number) {
        int parsedNum = Integer.parseInt(number.trim());
        if(parsedNum >= 46 || parsedNum <= 0) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        return parsedNum;
    }

}
