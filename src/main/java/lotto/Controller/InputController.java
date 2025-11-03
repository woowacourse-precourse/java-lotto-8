package lotto.Controller;

import lotto.Lotto;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static lotto.Controller.PrintController.printMoney;
import static lotto.LottoNumber.setBonusNumber;
import static lotto.LottoNumber.setLottoNumber;
import static lotto.Service.Totalvalidate.*;

public class InputController {
    public static void inputMoney() {
        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String lottoMoney = readLine();
            try {
                setLottoNumber(totalValidateMoney(lottoMoney));
                printMoney();
                break;
            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }
    public static Lotto inputNumber() {
        while (true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            String lottoNumber = readLine();
            try {
                totalValidateMun(lottoNumber);
                List<Integer> numberlist = getLottoNumber(lottoNumber);
                validateList(numberlist);
                return new Lotto(numberlist);
            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
    }
    public static Lotto inputBonusNumber(Lotto lotto) {
        while (true) {
            System.out.println("보너스 번호를 입력해 주세요.");
            String lottoBonusNumber = readLine();
            try {
                int bonusNumber = validateBonusNumber(lottoBonusNumber, lotto);
                setBonusNumber(bonusNumber);
                return lotto;
            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }

    }

    private static List<Integer> getLottoNumber(String lottoNumber) {
        try {
            String[] numbers = lottoNumber.split(",");
            List<Integer> list = Arrays.stream(numbers)
                    .map((String::trim))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
            return list;
        } catch (Exception e) {
            throw new RuntimeException("번호가 저장되지 않았습니다.");
        }
    }
}
