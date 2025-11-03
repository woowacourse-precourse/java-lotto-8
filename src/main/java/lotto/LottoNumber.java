package lotto;

public class LottoNumber {
    private static int lottoNumber;
    private static int[][] pickUpNumbers;
    private static int bonusNumber;

    public static int getLottoNumber() {
        return lottoNumber;
    }

    public static void setLottoNumber(int lottoNumber) {
        LottoNumber.lottoNumber = lottoNumber / 1000;
    }

    public static int[][] getPickUpNumbers() {
        return pickUpNumbers;
    }

    public static void setPickUpNumbers(int[][] pickUpNumbers) {
        LottoNumber.pickUpNumbers = pickUpNumbers;
    }

    public static int getBonusNumber() {
        return bonusNumber;
    }

    public static void setBonusNumber(int bonusNumber) {
        LottoNumber.bonusNumber = bonusNumber;
    }
}
