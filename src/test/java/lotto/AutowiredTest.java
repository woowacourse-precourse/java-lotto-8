package lotto;

import lotto.Framework.ApplicationContext;
import lotto.Framework.Autowired;
import lotto.Framework.Component;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Autowired 어노테이션 테스트")
public class AutowiredTest {

    @Component
    public static class TestRepository {
    }

    @Component
    public static class TestService {
        private final TestRepository repository;

        @Autowired
        public TestService(TestRepository repository) {
            this.repository = repository;
        }

        public TestRepository getRepository() {
            return repository;
        }
    }

    @Component
    public static class TestController {
        private final TestService service;

        @Autowired
        public TestController(TestService service) {
            this.service = service;
        }

        public TestService getService() {
            return service;
        }
    }

    @Test
    @DisplayName("ApplicationContext가 스캔한 Component들의 의존성이 올바르게 주입되어야 한다.")
    void 의존성이_올바르게_주입되어야_한다() throws Exception {
        // given
        ApplicationContext context = new ApplicationContext();

        // when
        context.scan(TestController.class, TestService.class, TestRepository.class);

        // then
        TestController controller = context.getBean(TestController.class);
        assertThat(controller).isNotNull();
        assertThat(controller.getService()).isNotNull();
        assertThat(controller.getService().getRepository()).isNotNull();
        assertThat(controller.getService().getRepository()).isInstanceOf(TestRepository.class);
    }
}