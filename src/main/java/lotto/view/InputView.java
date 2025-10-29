package lotto.view;

//사용자 입력 전담. 잘못된 입력 시 예외 발생 후 재시도

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public long purchaseAmount() {
        String line = Console.readLine();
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
}