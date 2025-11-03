package lotto.domain;


public class Constants {

    public static final int minLottoNumber = 1;
    public static final int maxLottoNumber = 45;
    public static final int lottoNumberCount = 6;
    public static final int ticketPrice = 1000;

    public static final int Lotto1stPrize = 2000000000 ;
    public static final int Lotto2ndPrize = 30000000;
    public static final int Lotto3rdPrize = 1500000;
    public static final int Lotto4thPrize = 50000;
    public static final int Lotto5thPrize = 5000;

    public static final String inputMessage1 = "구입금액을 입력해 주세요.";
    public static final String inputMessage2 = "당첨 번호를 입력해 주세요.";
    public static final String inputMessage3 = "보너스 번호를 입력해 주세요.";

    public static final String outputMessage1 = "개를 구매했습니다.";
    public static final String outputMessage2 = "당첨 통계";
    public static final String outputMessage3 = "---";
    public static final String outputMessage4 = "총 수익률은 ";
    public static final String outputMessage5 = "%입니다.";

    public static final String errorMessage1 = "[ERROR] 구입 금액은 숫자여야 합니다.";
    public static final String errorMessage2 = "[ERROR] 구입 금액은 음수가 될 수 없습니다.";
    public static final String errorMessage3 = "[ERROR] 구입 금액은 로또 1장 가격 (" + Constants.ticketPrice + "원)으로 나누어 떨어져야 합니다.";
    public static final String errorMessage4 = "[ERROR] 보너스 번호는 숫자여야 합니다.";
    public static final String errorMessage5 = "[ERROR] 보너스 번호는 당첨 번호와 중복되지 않아야 합니다.";
    public static final String errorMessage6 = "[ERROR] 로또 번호는 6개여야 합니다.";
    public static final String errorMessage7 = "[ERROR] 로또 번호는 중복되지 않아야 합니다.";
    public static final String errorMessage8 = "[ERROR] 로또 번호는 음수가 될 수 없습니다.";



    private Constants(){
    }
}
