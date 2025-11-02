package lotto.validate;

public enum LogTag {

    ERROR("[ERROR] ");

    private final String tag;

    LogTag(String tag) {
        this.tag = tag;
    }

    public String getTag() {
        return tag;
    }
}
