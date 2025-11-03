package lotto.input;

public interface InputStrategy<T>{
    String prompt();
    T parseInput(String input);
    void validate(T parsedInput);
}
