package jp.co.metateam.library.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Date;
import java.sql.Timestamp;


@Entity
@Table(name = "rental_manage")

public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //貸出管理番号
    @Column(name = "id")
    private Integer id;

    //社員番号
    @Column(name = "employeeId")
    private Long employeeId;

    //貸出予定日
    @Column(name = "expectedRentalOn")
    private Date expectedRentalOn;

    //返却予定日
    @Column(name = "expectedReturnOn")
    private Date expectedReturnOn;

    //在庫管理番号
    @Column(name = "stockId")
    private  String stockId;

    //貸出ステータス
    @Column(name = "status")
    private  Integer status;

    //貸出開始日時
    @Column(name = "rentaledAt")
    private Timestamp rentaledAt;

    //返却日時
    @Column(name = "returnedAt")
    private Timestamp returnedAt;

    //キャンセル日時
    @Column(name = "canceledAt")
    private Timestamp canceledAt;
    
    //登録日時
    @Column(name = "createdAt")
    private  Timestamp createdAt;

    //更新日時
    @Column(name = "updatedAt")
    private Timestamp updatedAt;
    
    // ======================
    // Getter
    // ======================

    public Integer getId() {
        return this.id;
    }

    public Long getEmployeeId() {
        return this.employeeId;
    }

    public Date getExpectedRentalOn() {
        return this.expectedRentalOn;
    }

    public Date getExpectedReturnOn() {
        return this.expectedReturnOn;
    }

    public String getStockId() {
        return stockId;
    }

    public Integer getStatus() {
        return status;
    }

    public Timestamp getRentaledAt() {
        return rentaledAt;
    }

    public Timestamp getReturnedAt() {
        return returnedAt;
    }

    public Timestamp getCanceledAt() {
        return canceledAt;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    // ======================
    // Setter
    // ======================

    public void setId(Integer id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setExpectedRentalOn(Date expectedRentalOn) {
        this.expectedRentalOn = expectedRentalOn;
    }

    public void setExpectedReturnOn(Date expectedReturnOn) {
        this.expectedReturnOn = expectedReturnOn;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setRentaledAt(Timestamp rentaledAt) {
        this.rentaledAt = rentaledAt;
    }

    public void setReturnedAt(Timestamp returnedAt) {
        this.returnedAt = returnedAt;
    }

    public void setCanceledAt(Timestamp canceledAt) {
        this.canceledAt = canceledAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
}

