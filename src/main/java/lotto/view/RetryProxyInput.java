package lotto.view;

public class RetryConsoleInput implements Input{

    private final Input target;

    public RetryConsoleInput(Input target) {
        this.target = target;
    }

    @Override
    public void readInput() {


        try {
            target.readInput();
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR]" + e.getMessage());
        }

    }
}
