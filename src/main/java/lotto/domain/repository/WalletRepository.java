package lotto.domain.repository;

import lotto.domain.Wallet;

public interface WalletRepository {
    Wallet save(Wallet wallet);

    Wallet find();
}
