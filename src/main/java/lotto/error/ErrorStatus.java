package lotto.error;

public enum ErrorStatus {
    ERROR("[ERROR]");

    private final String status;

    ErrorStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

}
