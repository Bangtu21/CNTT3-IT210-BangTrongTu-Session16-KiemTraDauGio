package spring_boot.session16kiemtradaugio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session16kiemtradaugio.model.entity.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}
