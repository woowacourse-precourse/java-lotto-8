package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public static int readAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String s = Console.readLine().trim();
        int v = parseInt(s, "[ERROR] 구입 금액은 숫자여야 합니다.");
        if (v < 1000 || v % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양의 정수입니다.");
        }
        return v;
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String line = Console.readLine().trim();
        String[] tokens = line.split(",");
        List<Integer> nums = parseInts(tokens, "[ERROR] 당첨 번호는 숫자여야 합니다.");
        return nums;
    }

    public static int readBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String s = Console.readLine().trim();
        return parseInt(s, "[ERROR] 보너스 번호는 숫자여야 합니다.");
    }

    private static int parseInt(String s, String err) {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(err); }
    }

    private static List<Integer> parseInts(String[] tokens, String err) {
        List<Integer> out = new ArrayList<>();
        for (String t : tokens) out.add(parseInt(t.trim(), err));
        return out;
    }
}
