package lotto;

private static void validateDigits(String s) {
    if (s == null || s.isBlank()) {
        throw new IllegalArgumentException("입력이 비어 있습니다.");
    }
    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c < '0' || c > '9') {
            throw new IllegalArgumentException("숫자만 입력해야 합니다.");
        }
    }
}


private static int parseInt(String s) {
    try {
        return Integer.parseInt(s);
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException("정수 변환 실패: " + s);
    }
}


private static void validatePositive(int amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("금액은 양의 정수여야 합니다.");
    }
}


private static void validateUnit(int amount) {
    if (amount % PRICE != 0) {
        throw new IllegalArgumentException("구입 금액은 1,000원 단위여야 합니다.");
    }
}

