package jp.co.metateam.library.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.aspectj.lang.annotation.Pointcut;

import jakarta.validation.Valid;
import jp.co.metateam.library.model.Account;
import jp.co.metateam.library.model.Stock;
import jp.co.metateam.library.model.RentalManage;
import jp.co.metateam.library.model.RentalManageDto;
import jp.co.metateam.library.service.AccountService;
import jp.co.metateam.library.service.StockService;
import jp.co.metateam.library.service.RentalManageService;
import jp.co.metateam.library.values.RentalStatus;
import lombok.extern.log4j.Log4j2;

/**
 * 貸出管理関連クラスß
 */
@Log4j2
@Controller
public class RentalManageController {

    private final RentalManageService rentalManageService;
    private final StockService stockService;
    private final AccountService accountService;

    @Autowired
    public RentalManageController(RentalManageService rentalManageService, StockService stockService, AccountService accountService) {
        this.rentalManageService = rentalManageService;
        this.stockService = stockService;
        this.accountService = accountService;
    }

    /**
     * 貸出一覧画面初期表示
     * @param model
     * @return
     */
    @GetMapping("/rental/index")
    public String index(Model model) {
        // 貸出管理テーブルから全件取得
        List<RentalManage> rentalManageList = this.rentalManageService.findAll();
        // 貸出一覧画面に渡すデータをmodelに追加
        model.addAttribute("rentalManageList", rentalManageList);
        // 貸出一覧画面に遷移
        return "rental/index";
    }

    @GetMapping("/rental/add")
    public String add(Model model) {
        List<Account> accountList = this.accountService.findAll();
        List<Stock> stockList = this.stockService.findAll();
        
        model.addAttribute("stockList", stockList);
        model.addAttribute("accounts", accountList);
        model.addAttribute("rentalStatus", RentalStatus.values());

        if (!model.containsAttribute("rentalManageDto")) {
            model.addAttribute("rentalManageDto", new RentalManageDto());
        }
        // 貸出登録画面に遷移
        return "rental/add";
    }

    @PostMapping("/rental/add")
    public String save(@Valid @ModelAttribute RentalManageDto rentalManageDto, BindingResult result, RedirectAttributes ra) {
        try {
            if (!result.hasFieldErrors("stockId")
                && !rentalManageService.canRental(String.valueOf(rentalManageDto.getStockId()))) {
                result.rejectValue(
                    "stockId",
                    "invalid.stock",
                    "貸出できない在庫です"
                );
            }

            if (!result.hasFieldErrors("stockId")
                && !result.hasFieldErrors("expectedRentalOn")
                && !result.hasFieldErrors("expectedReturnOn")
                && !rentalManageService.canReserve(
                String.valueOf(rentalManageDto.getStockId()),
                rentalManageDto.getExpectedRentalOn(),
                rentalManageDto.getExpectedReturnOn())) {

                result.rejectValue(
                    "expectedRentalOn",
                    "invalid.reserve",
                    "指定された期間はすでに貸出予約があります"
                );
            }

            if (result.hasErrors()) {
                throw new Exception("Validation error.");
            }
            // 登録処理
            this.rentalManageService.save(rentalManageDto);

            return "redirect:/rental/index";

        } catch (Exception e) {
            log.error(e.getMessage());

            ra.addFlashAttribute("rentalManageDto", rentalManageDto);
            ra.addFlashAttribute("org.springframework.validation.BindingResult.rentalManageDto", result);

            return "redirect:/rental/add";
        }
    } 

}
