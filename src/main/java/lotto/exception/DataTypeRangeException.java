package lotto.exception;

public class DataTypeRangeException extends IllegalArgumentException {
    public DataTypeRangeException() {
        super(ErrorMassage.DATA_TYPE_RANGE_EXCEPTION_MESSAGE.getMessage());
    }
}
