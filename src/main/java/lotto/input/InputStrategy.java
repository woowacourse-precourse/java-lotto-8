package lotto.input;

public interface InputStrategy<T>{
    T parseInput(String input);
    void validate(T parsedInput);
}
