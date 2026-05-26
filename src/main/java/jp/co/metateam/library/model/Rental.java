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
    @Column(name = "expectedrentalon")
    private Date expectedrentalon;

    //返却予定日
    @Column(name = "expectedreturnon")
    private Date expectedreturnon;

    //在庫管理番号
    @Column(name = "stockid")
    private  Integer stockid;

    //貸出ステータス
    @Column(name = "status")
    private  Integer status;

    //貸出開始日時
    @Column(name = "rentaledat")
    private Timestamp rentaledat;

    //返却日時
    @Column(name = "returnedat")
    private Timestamp returnedat;

    //キャンセル日時
    @Column(name = "canceledat")
    private Timestamp canceledat;
    
    //登録日時
    @Column(name = "createdat")
    private  Timestamp createdat;

    //更新日時
    @Column(name = "updatedat")
    private Timestamp updatedat;
    
    // ======================
    // Getter
    // ======================

    public Integer getId() {
        return this.id;
    }

    public Long getemployeeId() {
        return this.employeeId;
    }

    public Date getexpectedrentalon() {
        return this.expectedrentalon;
    }

    public Date getexpectedreturnon() {
        return this.expectedreturnon;
    }

    public Integer getstockId() {
        return stockid;
    }

    public Integer getstatus() {
        return status;
    }

    public Timestamp getrentaledat() {
        return rentaledat;
    }

    public Timestamp getreturnedat() {
        return returnedat;
    }

    public Timestamp getcanceledat() {
        return canceledat;
    }

    public Timestamp getcreatedat() {
        return createdat;
    }

    public Timestamp getupdatedat() {
        return updatedat;
    }

    // ======================
    // Setter
    // ======================

    public void setId(Integer id) {
        this.id = id;
    }

    public void setemployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setexpectedrentalon(Date expectedrentalon) {
        this.expectedrentalon = expectedrentalon;
    }

    public void setexpectedreturnon(Date expectedreturnon) {
        this.expectedreturnon = expectedreturnon;
    }

    public void setstockId(Integer stockid) {
        this.stockid = stockid;
    }

    public void setstatus(Integer status) {
        this.status = status;
    }

    public void setrentaledat(Timestamp rentaledAt) {
        this.rentaledat = rentaledAt;
    }

    public void setreturnedat(Timestamp returnedAt) {
        this.returnedat = returnedAt;
    }

    public void setcanceledat(Timestamp canceledAt) {
        this.canceledat = canceledAt;
    }

    public void setcreatedat(Timestamp createdAt) {
        this.createdat = createdAt;
    }

    public void setupdatedat(Timestamp updatedAt) {
        this.updatedat = updatedAt;
    }
}

