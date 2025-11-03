package lotto;


import lotto.config.AppConfig;
import lotto.controller.Controller;

public class Application {
    public static void main(String[] args) {
        AppConfig appConfig = AppConfig.getInstance();
        Controller controller = appConfig.controller();
        controller.run();
    }
}
