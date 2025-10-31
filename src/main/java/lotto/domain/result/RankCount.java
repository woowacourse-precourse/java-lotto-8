package lotto.domain.result;

public class RankCount {

    int count;

    public void add() {
        count += 1;
    }

    public int getCount() {
        return count;
    }
}
