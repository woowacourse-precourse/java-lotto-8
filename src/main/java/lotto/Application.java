package lotto;

import net.bytebuddy.pool.TypePool;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        try {
            LottoMachine machine = new LottoMachine();
            machine.run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
