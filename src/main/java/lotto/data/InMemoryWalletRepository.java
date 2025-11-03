package lotto.data;

import lotto.domain.Wallet;
import lotto.domain.repository.WalletRepository;

public class InMemoryWalletRepository implements WalletRepository {

    private static Wallet wallet;

    @Override
    public Wallet save(Wallet wallet) {
        InMemoryWalletRepository.wallet = wallet;

        return wallet;
    }

    @Override
    public Wallet find() {
        return wallet;
    }
}
