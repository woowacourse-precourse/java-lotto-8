package lotto.dto;

public class RankResultDTO {
    private final String description; // n개 일치 (m원)
    private final long count; // k개

    public RankResultDTO(String description, long count) {
        this.description = description;
        this.count = count;
    }

    public String getDescription() {
        return description;
    }

    public long getCount() {
        return count;
    }
}
