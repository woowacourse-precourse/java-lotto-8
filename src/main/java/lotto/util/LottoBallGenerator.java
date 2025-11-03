package lotto.util;

import java.util.List;
import lotto.domain.LottoBall;

public interface LottoBallGenerator {
    List<LottoBall> generateBalls();
}
