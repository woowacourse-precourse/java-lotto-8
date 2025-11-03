package lotto.Framework;

public class ApplicationContext {

    private final DIContainer diContainer;
    private Class<?>[] components;

    public ApplicationContext() {
        this.diContainer = new DIContainer();
    }

    public DIContainer getDiContainer() {
        return diContainer;
    }

    public void scan(Class<?>... classes) throws Exception {
        this.components = classes;
        diContainer.register(classes);
    }

    public <T> T getBean(Class<T> clazz) {
        return diContainer.getBean(clazz);
    }

    public void runApplicationRunners(String... args) {
        if (components == null) {
            return;
        }

        // 모든 컴포넌트 중에서 ApplicationRunner를 구현한 것 찾기
        for (Class<?> component : components) {
            if (ApplicationRunner.class.isAssignableFrom(component)) {
                ApplicationRunner runner = (ApplicationRunner) getBean(component);
                runner.run(args);
            }
        }
    }
}
