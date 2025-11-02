package lotto.view.input;

public class RetryInput implements Input {

    private final Input target;

    public RetryInput(Input target) {
        this.target = target;
    }

    // 잘못된 입력의 경우 재시도를 진행합니다.
    @Override
    public Object readInput() {

        while (true) {
            try {
                return target.readInput();
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR]" + e.getMessage());
            }
        }

    }

}
