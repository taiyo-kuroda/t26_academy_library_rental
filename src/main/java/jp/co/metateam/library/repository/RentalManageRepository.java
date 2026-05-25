package jp.co.metateam.library.repository;

import java.util.List;
import java.util.Date;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jp.co.metateam.library.model.RentalManage;

@Repository
public interface RentalManageRepository extends JpaRepository<RentalManage, Long> {

    List<RentalManage> findAll();

    List<RentalManage> findByStockId(String stockId);

    List<RentalManage> findByAccountEmployeeId(String employeeId);

    Optional<RentalManage> findById(Long id);
    
    boolean existsByStockIdAndExpectedRentalOnLessThanEqualAndExpectedReturnOnGreaterThanEqual(
        String stockId,
        Date expectedReturnOn,
        Date expectedRentalOn
    );
 
}
