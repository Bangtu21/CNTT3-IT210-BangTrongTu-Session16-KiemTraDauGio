package spring_boot.session16kiemtradaugio.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import spring_boot.session16kiemtradaugio.model.entity.Wallet;
import spring_boot.session16kiemtradaugio.repository.TransactionHistoryRepository;
import spring_boot.session16kiemtradaugio.repository.WalletRepository;

import java.math.BigDecimal;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    private final TransactionHistoryRepository transactionRepository;

    public WalletService(WalletRepository walletRepository,
                         TransactionHistoryRepository transactionRepository) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        try {
            Wallet fromA = walletRepository.findById(fromWalletId).orElseThrow();
            Wallet toB = walletRepository.findById(toWalletId).orElseThrow();

            fromA.setBalance(fromA.getBalance().subtract(amount));

            walletRepository.save(fromA);

            if (amount.compareTo(BigDecimal.ZERO) > 0) {
                throw new RuntimeException("Lỗi");
            }

            toB.setBalance(toB.getBalance().add(amount));

            walletRepository.save(toB);

        } catch (Exception e) {
            throw e;
        }
    }
}
