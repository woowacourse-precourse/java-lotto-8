package lotto.application.exception;

public class ProviderException extends IllegalStateException{
    private static final String DEFAULT_MESSAGE = "[ERROR] 저장소에 해당 객체가 없습니다";
    public ProviderException() {
        super(DEFAULT_MESSAGE);
    }
}
