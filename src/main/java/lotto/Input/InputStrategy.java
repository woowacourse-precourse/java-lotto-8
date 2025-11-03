package lotto.Input;

public interface InputStrategy<T>{
    T parseInput(String input);
    void validate(T parsedInput);
}
