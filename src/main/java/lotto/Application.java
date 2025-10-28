package lotto;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        int amount = getAmount();
    }

    static int getAmount() {
        return Integer.parseInt(Console.readLine());
    }
}
