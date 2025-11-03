package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import lotto.Framework.Component;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Component 어노테이션 테스트")
public class AnnotationTest {

    @Component
    static class TestClass{}

    static class NormalClass{}

    @Test
    void Component_어노테이션이_붙어있으면_true를_반환한다() {
        // given
        Class<TestClass> clazz = TestClass.class;

        // when
        boolean hasComponent = clazz.isAnnotationPresent(Component.class);

        // then
        assertThat(hasComponent).isTrue();
    }

    @Test
    void Component_어노테이션이_없으면_false를_반환한다() {
        // given
        Class<NormalClass> clazz = NormalClass.class;

        // when
        boolean hasComponent = clazz.isAnnotationPresent(Component.class);

        // then
        assertThat(hasComponent).isFalse();
    }

    @Test
    void Component_어노테이션_정보를_가져올_수_있다() {
        // given
        Class<TestClass> clazz = TestClass.class;

        // when
        Component annotation = clazz.getAnnotation(Component.class);

        // then
        assertThat(annotation).isNotNull();
    }

}
