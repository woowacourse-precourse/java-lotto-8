package lotto.view;

import java.util.List;

public interface LottoPrinter {
    void printPurchaseCount(int count);
    void print(List<Integer> sortedNumbers);
    void printEmptyLine();
}
