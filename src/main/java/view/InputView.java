package view;

import camp.nextstep.edu.missionutils.Console;
import domain.Lotto;
import domain.Lottos;

import java.util.Arrays;

import static view.ViewError.*;

public class InputView {

    private static final String READ_PURCHASE_AMOUNT = "구입 금액을 입력해 주세요.";
    private static final String READ_WINNING_NUMBERS = "당첨 번호를 입력해 주세요.";
    private static final String READ_BONUS_NUMBER = "보너스 번호를 입력해 주세요.";
    private static final String SHOW_PURCHASED_LOTTOS = "개를 구매했습니다.\n";

    private static final int UNIT = 1_000;
    private static final String DELIMITER = ",";
    private static final int LOTTO_NUMS = 6;
    private static final int MIN = 1;
    private static final int MAX = 45;

    public int readPurchaseAmount() {
        while (true) {
            try {
                System.out.println(READ_PURCHASE_AMOUNT);
                String input = Console.readLine();
                System.out.println();

                readPurchaseAmountValidate(input);

                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void readPurchaseAmountValidate(String input) {
        try {
            int amount = Integer.parseInt(input);

            if (amount < UNIT || amount % UNIT != 0) {
                throw new IllegalArgumentException(PURCHASE_AMOUNT_ERROR.getMessage());
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(PURCHASE_AMOUNT_ERROR.getMessage());
        }
    }

    public void showPurchasedLottos(Lottos lottos) {
        StringBuilder sb = new StringBuilder();

        sb.append(lottos.size()).append(SHOW_PURCHASED_LOTTOS);
        for (Lotto lotto : lottos) {
            sb.append(lotto).append("\n");
        }

        System.out.println(sb);
    }

    public Lotto readWinningLotto() {
        while (true) {
            try {
                System.out.println(READ_WINNING_NUMBERS);
                String input = Console.readLine();
                System.out.println();

                readWinningLottoValidate(input);

                return new Lotto(Arrays.stream(input.split(DELIMITER))
                        .map(Integer::parseInt)
                        .toList());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void readWinningLottoValidate(String input) {
        String[] split = input.split(DELIMITER);

        if (split.length != LOTTO_NUMS) {
            throw new IllegalArgumentException(LOTTO_NUMS_INAPPROPRIATE_ERROR.getMessage());
        }
    }

    public int readBonusNumber() {
        while (true) {
            try {
                System.out.println(READ_BONUS_NUMBER);
                String input = Console.readLine();
                System.out.println();

                readBonusNumberValidate(input);

                return Integer.parseInt(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void readBonusNumberValidate(String input) {
        try {
            int bonusNumber = Integer.parseInt(input);

            if (bonusNumber < MIN || bonusNumber > MAX) {
                throw new IllegalArgumentException(BONUS_NUM_INAPPROPRIATE_ERROR.getMessage());
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(BONUS_NUM_INAPPROPRIATE_ERROR.getMessage());
        }
    }
}
