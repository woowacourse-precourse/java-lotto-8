package lotto.util;

import java.util.List;
import lotto.domain.LottoBall;

public class RandomLottoBallGenerator implements LottoBallGenerator {

    private final NumbersGenerator numbers;

    public RandomLottoBallGenerator(NumbersGenerator numbers) {
        this.numbers = numbers;
    }

    @Override
    public List<LottoBall> generateBalls() {
        return numbers.generateRandomNumbers()
                .stream()
                .map(LottoBall::new)
                .toList();
    }

}
