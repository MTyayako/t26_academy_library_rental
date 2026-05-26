package jp.co.metateam.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import jp.co.metateam.library.model.Rental;
import jp.co.metateam.library.service.RentalManageService;
import jp.co.metateam.library.values.RentalStatus;
import jp.co.metateam.library.values.StockStatus;
import jp.co.metateam.library.model.RentalDto;
import jp.co.metateam.library.model.Stock;
import lombok.extern.log4j.Log4j2;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import jp.co.metateam.library.model.Account;
import jp.co.metateam.library.service.AccountService;
import jp.co.metateam.library.service.BookMstService;
import jp.co.metateam.library.service.StockService;
import java.sql.Timestamp;

/**
 * 貸出管理関連クラスß
 */
@Log4j2
@Controller
public class RentalManageController {
    private final RentalManageService rentalManageService;
    private final AccountService accountService;
    private final StockService stockService;


    @Autowired
    public RentalManageController(RentalManageService rentalManageService, AccountService accountService, StockService stockService){
        this.rentalManageService=rentalManageService;
        this.accountService=accountService;
        this.stockService=stockService;

    }
    /**
     * 貸出一覧画面初期表示
     * @param model
     * @return
     */
    @GetMapping("rental/index")
    public String index(Model model) {
        // 貸出管理テーブルから全件取得
        List<Rental>rentalList = rentalManageService.findAll();
        // 貸出一覧画面に渡すデータをmodelに追加
        model.addAttribute("rentalList", rentalList);
        // 貸出一覧画面に遷移
        return "/rental/index";
    }  
    @GetMapping("rental/add")
    public String add(Model model) {

        // 社員一覧//
         List<Account> employeeList = this.accountService.findAll();
         // 在庫一覧
         List<Stock> stockList = this.stockService.findAll();
        // 貸出ステータス(enum)
        model.addAttribute("rentalStatus", RentalStatus.values());
       
        // プルダウン用
        model.addAttribute("accounts", employeeList);
        model.addAttribute("stockList", stockList);
 
        if(!model.containsAttribute("rentalDto")){
            model.addAttribute("rentalDto", new RentalDto());
        }
 
        model.addAttribute("rentalDto", new RentalDto());

        return "rental/add";
    }
    
    @PostMapping("/rental/add")//登録処理
    public String add(@Valid @ModelAttribute RentalDto rentalDto
    ,BindingResult result,Model model){
        if (result.hasErrors()) {
              System.out.println("❌ バリデーションエラーが発生しています！: " + result.getAllErrors());

            model.addAttribute("rentalStatus", RentalStatus.values());
            model.addAttribute("accounts", this.accountService.findAll());
            model.addAttribute("stockList", this.stockService.findAll());

            return "rental/add"; // 入力画面に戻す（ビュー名は適宜変更）
        }
  
        System.out.println("✅ バリデーションOK！保存処理を実行します: " + rentalDto);

        // 保存処理
        this.rentalManageService.save(rentalDto);
        return "redirect:/rental/index";
    }
}
