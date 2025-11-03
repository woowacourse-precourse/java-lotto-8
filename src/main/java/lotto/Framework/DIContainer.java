package lotto.Framework;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public class DIContainer {

    private final Map<Class<?>, Object> beans = new HashMap<>();

    public void registerBean(Class<?> clazz, Object instance) {
        beans.put(clazz, instance);
    }

    public <T> T getBean(Class<T> clazz) {
        return (T) beans.get(clazz);
    }

    public void register(Class<?> clazz) throws Exception {
        if(!clazz.isAnnotationPresent(Component.class)) {
            return;
        }

        // 이미 등록되어 있으면 다시 등록하지 않음.
        if (beans.containsKey(clazz)) {
            return;
        }

        Constructor<?>[] constructors = clazz.getConstructors();

        // Autowired가 붙은 생성자를 찾아서 생성자 호출하여 객체 생성
        for(Constructor<?> constructor : constructors) {
            if(constructor.isAnnotationPresent(Autowired.class)) {
                // 파라미터 타입들
                Class<?>[] parameterTypes = constructor.getParameterTypes();

                // 의존성 먼저 등록하기
                for (Class<?> paramType : parameterTypes) {
                    register(paramType);  // 재귀적으로 먼저 등록하도록 한다.
                }

                // 파라미터에 필요한 객체들
                Object[] parameters = new Object[parameterTypes.length];
                for(int i = 0; i < parameterTypes.length; i++) {
                    parameters[i] = getBean(parameterTypes[i]);
                }
                Object instance = constructor.newInstance(parameters);
                registerBean(clazz, instance);

                return;
            }
        }

        // Autowired가 없으면 기본 생성자 사용하기
        Object instance = clazz.getDeclaredConstructor().newInstance(); // 생성자 호출
        registerBean(clazz, instance);
    }

    /**
     * 여러 클래스를 한 번에 등록하기
     * @param classes
     * @throws Exception
     */
    public void register(Class<?>... classes) throws Exception {
        for (Class<?> clazz : classes) {
            register(clazz);
        }
    }
}
