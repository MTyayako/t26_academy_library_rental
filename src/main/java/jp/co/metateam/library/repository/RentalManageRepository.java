package jp.co.metateam.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import jp.co.metateam.library.model.Rental;
import java.util.List;

import java.util.Optional;

@Repository
public interface RentalManageRepository 
         extends JpaRepository<Rental, Long> {
            List<Rental> findAll();
 

}

