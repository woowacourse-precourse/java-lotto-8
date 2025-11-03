package lotto.util;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.exception.CustomException;

import java.util.*;
import java.util.stream.Stream;

public class Util {

    public static Integer StringToInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new CustomException("입력값이 숫자가 아닙니다.");
        }
    }

    public static List<Integer> StringToSlitNumber(String input) {
        try {
            return Stream.of(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .sorted()
                    .toList();
        } catch (NumberFormatException e) {
            throw new CustomException("숫자가 아닌 값 포함되었습니다.");
        }
    }

    public static Integer getTickets(Integer money) {
        return money / 1000;
    }

    public static List<Integer> randomLottoNumbers(int start, int end, int size) {
        return Randoms.pickUniqueNumbersInRange(start, end, size);
    }

    public static List<Integer> sortLottoNumbers(List<Integer> lottoNumbers) {
        List<Integer> sortLottoNumbers = new ArrayList<>(lottoNumbers);
        Collections.sort(sortLottoNumbers);
        return sortLottoNumbers;
    }

}
