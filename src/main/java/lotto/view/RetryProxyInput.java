package lotto.view;

public class RetryProxyInput implements Input{

    private final Input target;

    public RetryProxyInput(Input target) {
        this.target = target;
    }

    @Override
    public void readInput() {

        while (true) {
            try {
                target.readInput();
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR]" + e.getMessage());
            }
        }

    }

}
