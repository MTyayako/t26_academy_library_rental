package jp.co.metateam.library.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.transaction.annotation.Transactional;
import jp.co.metateam.library.model.Account;
import jp.co.metateam.library.model.Rental;
import jp.co.metateam.library.model.RentalDto;
import jp.co.metateam.library.model.Stock;
import jp.co.metateam.library.repository.AccountRepository;
import jp.co.metateam.library.repository.RentalManageRepository;
import jp.co.metateam.library.repository.StockRepository;

import java.util.List;



@Service
public class RentalManageService{

    private final RentalManageRepository rentalManageRepository;
    private final StockRepository stockRepository;
    private final AccountRepository accountRepository;
 
    @Autowired
    public RentalManageService(
            RentalManageRepository rentalManageRepository,
            StockRepository stockRepository,
            AccountRepository accountRepository) {
 
        this.rentalManageRepository = rentalManageRepository;
        this.stockRepository = stockRepository;
        this.accountRepository = accountRepository;
    }

    //貸出一覧取得
    @Transactional
    public List<Rental> findAll() {
 
        List<Rental> rentalList
                = this.rentalManageRepository
                .findAll();
        
        return rentalList;
    }

        @Autowired
        private RentalManageRepository rentalRepository;
        
        public void save(RentalDto rentalDto) {

        Rental entity = new Rental();

        // DTO → Entity に値を詰め替え
        entity.setemployeeId(rentalDto.getEmployeeId());

        entity.setexpectedrentalon(
                rentalDto.getExpectedrentalon());

        entity.setexpectedreturnon(
                rentalDto.getExpectedreturnon());

        entity.setstockId(rentalDto.getStockid());

        entity.setstatus(rentalDto.getStatus());

        // DB保存
        rentalManageRepository.save(entity);
    }
}
