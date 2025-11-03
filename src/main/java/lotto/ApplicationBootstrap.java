package lotto;

import lotto.Framework.ApplicationContext;
import lotto.Framework.Component;
import lotto.Input.InputView;
import lotto.LottoService.LottoService;
import lotto.Output.OutputView;

@Component
public class ApplicationBootstrap {
    public static ApplicationContext run(Class<?> primarySource, String... args) {
        try {
            // ApplicationContext 생성
            ApplicationContext context = new ApplicationContext();

            context.scan(
                    InputView.class,
                    OutputView.class,
                    LottoService.class,
                    LottoGame.class
            );
            context.runApplicationRunners(args);
            return context;
        } catch (Exception e) {
            throw new RuntimeException("애플리케이션 시작 실패", e);
        }
    }
}
