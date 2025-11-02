package lotto.domain.result;

public enum LottoRank {

    FIRST(2_000_000_000, "6개 일치 (2,000,000,000원) - %d개\n"),
    SECOND(30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n"),
    THIRD(1_500_000, "5개 일치 (1,500,000원) - %d개\n"),
    FOURTH(50_000, "4개 일치 (50,000원) - %d개\n"),
    FIFTH(5_000, "3개 일치 (5,000원) - %d개\n"),
    NONE(0, "");

    private final int prizeMoney;
    private final String printComment;

    LottoRank(int prizeMoney, String printComment) {
        this.prizeMoney = prizeMoney;
        this.printComment = printComment;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public String getPrintComment() {
        return printComment;
    }
}