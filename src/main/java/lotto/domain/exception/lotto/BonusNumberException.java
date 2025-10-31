package lotto.domain.exception.lotto;


public class BonusNumberException extends IllegalStateException{
    public BonusNumberException() {
        super("[ERROR] 보너스 번호가 초기화 되지 않았습니다.");
    }
}
