package lotto.View;

import lotto.Service.Validator;

import static camp.nextstep.edu.missionutils.Console.readLine;
import java.util.ArrayList;
import java.util.List;

public class LottoInput {
    public String readPurchasePrice() {
        System.out.println("구입급액을 입력해주세요.");

        return readLine();
    }

    public List<Integer> readLottoNums(int cnt) {
        System.out.println((cnt + 1)+"번째 로또 번호를 입력해주세요.");
        List<Integer> input;

        input = Validator.validateLottoNums(readLine());

        return input;
    }

    public String readWinningNums() {
        System.out.println("정답 번호를 입력해주세요.");

        return readLine();
    }

    public String readBonusNum() {
        System.out.println("보너스 번호를 입력해주세요.");

        return readLine();
    }
}
