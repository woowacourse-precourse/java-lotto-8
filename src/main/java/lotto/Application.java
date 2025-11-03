package lotto;

import lotto.bootstrap.AppConfig;

public class Application {
    public static void main(String[] args) {
        new AppConfig().controller().run();
    }
}
