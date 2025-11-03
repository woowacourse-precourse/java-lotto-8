package lotto;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;
    private static int lottoNumber;
    private static int[][] pickUpNumbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현


    public static int getLottoNumber() {
        return lottoNumber;
    }

    public static void setLottoNumber(int lottoNumber) {
        Lotto.lottoNumber = lottoNumber / 1000;
    }

    public static int[][] getPickUpNumbers() {
        return pickUpNumbers;
    }

    public static void setPickUpNumbers(int[][] pickUpNumbers) {
        Lotto.pickUpNumbers = pickUpNumbers;
    }

}
