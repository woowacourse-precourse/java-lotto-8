package lotto.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public long purchaseAmount() {
        String line = Console.readLine();
        System.out.println();

        if (line == null) {
            throw new IllegalArgumentException("[ERROR] 입력이 비어 있습니다.");
        }
        String trimmed = line.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 입력이 비어 있습니다.");
        }
        try {
            return Long.parseLong(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 정수를 입력해 주세요.");
        }
        
    }

    public List<Integer> winningNums() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();

        if (!input.matches("^\\d+(,\\d+){5}$")) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호 형식이 잘못되었습니다. 예: 1,2,3,4,5,6");
        }

        String[] tokens = input.split(",");
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            int num = Integer.parseInt(token.trim());
            if (num < 1 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이여야 합니다.");
            }
            if (numbers.contains(num)) {
                throw new IllegalArgumentException("[ERROR] 중복된 당첨 번호가 있습니다.");
            }
            numbers.add(num);
        }

        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        Collections.sort(numbers);
        System.out.println();
        return numbers;
    }

    public int bonusNumber(List<Integer> winningNumbers) {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine().trim();

        if (!input.matches("^\\d+$")) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }

        int bonus = Integer.parseInt(input);
        if (bonus < 1 || bonus > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
        }
        if (winningNumbers.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
        System.out.println();
        return bonus;
    }
}