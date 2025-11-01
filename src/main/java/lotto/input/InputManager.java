package lotto.input;

public class InputManager {

    public static <T> T read(InputReader<T> reader) {

        while (true) {
            
            try {
                return reader.read();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
