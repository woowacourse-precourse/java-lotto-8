package lotto.view.input;

public class RetryProxyInput implements Input{

    private final Input target;

    public RetryProxyInput(Input target) {
        this.target = target;
    }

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
