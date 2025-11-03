package lotto.error;

public class LottoException extends IllegalArgumentException {
  public LottoException(ErrorCode errorCode) {
    super(String.format(
            "%s %s",
            ErrorStatus.ERROR.getStatus(),
            errorCode.getMessage())
    );
  }
}
