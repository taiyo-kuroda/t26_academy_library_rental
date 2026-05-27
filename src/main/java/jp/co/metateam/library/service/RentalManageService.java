package jp.co.metateam.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.metateam.library.model.Account;
import jp.co.metateam.library.model.RentalManage;
import jp.co.metateam.library.model.RentalManageDTO;
import jp.co.metateam.library.model.Stock;
import jp.co.metateam.library.repository.AccountRepository;
import jp.co.metateam.library.repository.RentalManageRepository;
import jp.co.metateam.library.repository.StockRepository;

@Service
public class RentalManageService {

    private final RentalManageRepository rentalManageRepository;
    private final AccountRepository accountRepository;
    private final StockRepository stockRepository;

    @Autowired
    public RentalManageService(RentalManageRepository rentalManageRepository, AccountRepository accountRepository, StockRepository stockRepository) {
        this.rentalManageRepository = rentalManageRepository;
        this.accountRepository = accountRepository;
        this.stockRepository = stockRepository;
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

}
