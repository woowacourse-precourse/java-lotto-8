package lotto.presentation;

import java.util.function.Supplier;
import lotto.presentation.view.ErrorView;

public class RepeatProcesser {

    private RepeatProcesser() {
    }

    public static <T> T retryOnInvalidInputAndPrintError(Supplier<ProcessResult<T>> supplier) {
        while (true) {
            ProcessResult<T> processResult = supplier.get();
            if (processResult.isSuccess()) {
                return processResult.getResult();
            }
            ErrorView.renderError(processResult.getMessage(), processResult.getArgs());
        }
    }
}
