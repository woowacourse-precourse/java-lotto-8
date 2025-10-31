package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {
    //구입금액 입력받기
    public int inputAmount() {
        System.out.println("구입 금액을 입력해 주세요.");
        String inputAmount = Console.readLine().trim();
        validateAmount(inputAmount);
        return Integer.parseInt(inputAmount);
    }

    //구입금액 예외
    private void validateAmount(String inputAmount) {
        try {
            Integer.parseInt(inputAmount); //변환 실패시 NumberFormatException 예외
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("구입금액은 숫자만 입력 가능합니다");
        }
    }

    //당첨 번호 입력 받기
    public List<Integer> inputWinNumber() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String winNumber = Console.readLine().trim();
        return setWinNumber(winNumber.split(","));
    }

    //쉼표로 나눈 문자열을 List로 반환
    private List<Integer> setWinNumber(String[] str) {
        List<Integer> list = new ArrayList<>();
        for (String s : str) {
            try {
                list.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 숫자만 입력해 주세요");
            }
        }
        return list;
    }


    public int inputBonusNumber() {

        try {
            System.out.println();
            System.out.println("보너스 번호를 입력해 주세요.");
            int bonusNumber = Integer.parseInt(Console.readLine());
            return bonusNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("보너스 번호는 숫자만 입력 가능합니다");
        }
    }
}
