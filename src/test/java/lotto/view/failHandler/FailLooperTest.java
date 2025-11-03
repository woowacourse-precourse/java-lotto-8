package lotto.view.failHandler;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FailLooperTest {

    private FailHandler failLooper = new FailLooper();

    @DisplayName("")
    @Test
    void test(){
        // given
        AtomicInteger count = new AtomicInteger(0);

        // when
        AtomicInteger result = failLooper.handle(() -> {
            if (count.getAndIncrement() < 10) {
                throw new IllegalArgumentException();
            }
            return count;
        });

        // then
        assertThat(result.get()).isGreaterThan(10);
    }
}