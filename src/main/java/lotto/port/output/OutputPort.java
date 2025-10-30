package lotto.port.output;

public interface OutputPort {
    void printLine(String message);
    void printError(String message); // 여기서 "[ERROR] " 접두사 붙이기
}
