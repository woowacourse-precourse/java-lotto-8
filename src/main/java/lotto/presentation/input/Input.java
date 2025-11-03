package lotto.presentation.input;

import java.util.Objects;
import lotto.constant.ErrorMessage;

public interface Input {
    String readMessage();
    default void validInput(String message) {
        if(Objects.isNull(message) || message.isBlank()){
            throw new IllegalArgumentException(ErrorMessage.INPUT_CANNOT_BE_BLANK);
        }
    }
}
