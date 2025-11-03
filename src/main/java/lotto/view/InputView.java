package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Constants;


public class InputView {
        public String readSpendStr() {
            System.out.println(Constants.inputMessage1);
            return Console.readLine();
        }

        public String readWinningCombo() {
            System.out.println("\n" + Constants.inputMessage2);
            return Console.readLine();
        }

        public String readBonusNumberStr() {
            System.out.println("\n" + Constants.inputMessage3);
            return Console.readLine();
        }

        public void printInputError(String errorMessage) {
            System.out.println(errorMessage);
        }


}
