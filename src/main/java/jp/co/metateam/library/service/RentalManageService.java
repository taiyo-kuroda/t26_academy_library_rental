package jp.co.metateam.library.service;

import java.util.Objects;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.metateam.library.constants.Constants;
import jp.co.metateam.library.model.Account;
import jp.co.metateam.library.model.Stock;
import jp.co.metateam.library.model.RentalManage;
import jp.co.metateam.library.model.RentalManageDto;
import jp.co.metateam.library.service.RentalManageService;
import jp.co.metateam.library.repository.AccountRepository;
import jp.co.metateam.library.repository.RentalManageRepository;
import jp.co.metateam.library.repository.StockRepository;
import jp.co.metateam.library.values.StockStatus;

@Service
public class RentalManageService {
    private final AccountRepository accountRepository;
    private final StockRepository stockRepository;
    private final RentalManageRepository rentalManageRepository;

    @Autowired
    public RentalManageService(AccountRepository accountRepository, StockRepository stockRepository, RentalManageRepository rentalManageRepository) {
        this.accountRepository = accountRepository;
        this.stockRepository = stockRepository;
        this.rentalManageRepository = rentalManageRepository;
    }

    @Transactional
    public List<RentalManage> findAll() {
        List<RentalManage> rentalManages = this.rentalManageRepository.findAll();

        return rentalManages;
    }

    @Transactional
    public RentalManage findById(Long id) {
        return this.rentalManageRepository.findById(id).orElse(null);
    }

    @Transactional
    public void save(RentalManageDto rentalManageDto) throws Exception {
        try {
            RentalManage rentalManage = new RentalManage();
            Stock stock = this.stockRepository.findById(rentalManageDto.getStockId()).orElse(null);
            if (stock == null) {
                throw new Exception("Stock record not found.");
            }

            Account account = this.accountRepository.findByEmployeeId(rentalManageDto.getEmployeeId()).orElse(null);
            if (account == null) {
                throw new Exception("Account record not found.");
            }

            rentalManage.setStock(stock);
            rentalManage.setAccount(account);
            rentalManage.setStatus(rentalManageDto.getStatus());
            rentalManage.setExpectedRentalOn(rentalManageDto.getExpectedRentalOn());
            rentalManage.setExpectedReturnOn(rentalManageDto.getExpectedReturnOn());

            //データベースへの保存
            this.rentalManageRepository.save(rentalManage);
        } catch (Exception e) {
            throw new Exception("Failed to save RentalManage: " + e.getMessage(), e);
        }
    }
    // 貸出可能かどうかの判定
    @Transactional
    public boolean canRental(String stockId) {
        Stock stock = stockRepository.findById(stockId).orElse(null);
        if (stock == null) {
            return false;
        }
        return Objects.equals(stock.getStatus(), StockStatus.RENT_AVAILABLE.getValue());
    }
    // 予約可能かどうかの判定
    @Transactional
    public boolean canReserve(String stockId,Date expectedRentalOn,Date expectedReturnOn) {
        return !rentalManageRepository.existsByStockIdAndExpectedRentalOnLessThanEqualAndExpectedReturnOnGreaterThanEqual(
            stockId,
            expectedReturnOn,
            expectedRentalOn
        );
    }

}
