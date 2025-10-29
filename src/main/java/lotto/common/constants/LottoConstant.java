package lotto.common.constants;

public class LottoConstant {

    public static final String DELEMITER = ",";

    public static final int LOTTO_SIZE = 6;
    public static final int LOTTO_MIN_NUMBER = 1;
    public static final int LOTTO_MAX_NUMBER = 45;

    public static final String ERROR_PREFIX = "[ERROR] ";
    public static final String ERROR_SIZE = "로또 번호는 6개여야 합니다.";
    public static final String ERROR_RANGE = "유효하지 않은 로또 번호입니다.";
    public static final String ERROR_DUPLICATED = "로또 번호는 중복될 수 없습니다.";

    private LottoConstant() {}
}
