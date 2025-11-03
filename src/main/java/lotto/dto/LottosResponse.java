package lotto.dto;

import java.util.List;

public record LottosResponse(List<LottoResponse> tickets) {
    public static LottosResponse of(final List<LottoResponse> tickets) {
        return new LottosResponse(tickets);
    }

    public int getTicketCount() {
        return tickets.size();
    }
}
