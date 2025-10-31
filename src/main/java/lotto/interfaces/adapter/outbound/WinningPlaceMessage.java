package lotto.interfaces.adapter.outbound;

import lotto.domain.lotto.WinningPlace;

import java.util.Arrays;

public enum WinningPlaceMessage {
    FIRST(6, "6개 일치 (2,000,000,000원)"),
    SECOND(5, "5개 일치, 보너스 볼 일치 (30,000,000원)"),
    THIRD(4, "5개 일치 (1,500,000원)"),
    FORTH(3, "4개 일치 (50,000원)"),
    FIFTH(2, "3개 일치 (5,000원)"),
    LAST(0, "");
    private final int code;
    private final String message;

    WinningPlaceMessage(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public static String findByCode(int code) {
        return Arrays.stream(values())
                .filter(x -> x.code == code)
                .findFirst()
                .map(WinningPlaceMessage::getMessage)
                .orElseThrow(() -> new IllegalArgumentException("찾는 금액이 없습니다"));
    }

}
