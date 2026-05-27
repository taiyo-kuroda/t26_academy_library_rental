package jp.co.metateam.library.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jp.co.metateam.library.values.RentalStatus;

/**
 * 貸出管理
 */
@Entity
@Table(name = "rental_manage")
public class RentalManage {

    /** 貸出管理番号 */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /** 社員番号 */
    @ManyToOne
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id", nullable = false)
    private Account account;

    /** 在庫管理番号 */
    @Deprecated
    @JoinColumn(name = "stock_id", referencedColumnName = "id", nullable = false)
    private String stockId;

    /** 貸出ステータス */
    @Column(name = "status")
    private Integer status;

    /** 貸出予定日 */
    @Column(name = "expected_rental_on", nullable = false)
    private Date expectedRentalOn;

    /** 返却予定日 */
    @Column(name = "expected_return_on", nullable = false)
    private Date expectedReturnOn;

    /** 貸出日時 */
    @Column(name = "rentaled_at")
    private Timestamp rentaledAt;

    /** 返却日時 */
    @Column(name = "returned_at")
    private Timestamp returnedAt;

    /** キャンセル日時 */
    @Column(name = "cancelled_at")
    private Timestamp cancelledAt;


    /** Getters */
    public Long getId() {
        return id;
    }

    public Account getAccount() {
        return account;
    }

    public String getStockId() {
        return stockId;
    }

    public Integer getStatus() {
        return status;
    }

    public Date getExpectedRentalOn() {
        return expectedRentalOn;
    }

    public Date getExpectedReturnOn() {
        return expectedReturnOn;
    }

    public Timestamp getRentaledAt() {
        return rentaledAt;
    }

    public Timestamp getReturnedAt() {
        return returnedAt;
    }

    public Timestamp getCancelledAt() {
        return cancelledAt;
    }

        /** Setters */ 

    public void setId(Long id) {
        this.id = id;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public void setStockId(String stockId) {
        this.stockId = stockId;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setExpectedRentalOn(Date expectedRentalOn) {
        this.expectedRentalOn = expectedRentalOn;
    }

    public void setExpectedReturnOn(Date expectedReturnOn) {
        this.expectedReturnOn = expectedReturnOn;
    }

    public void setRentaledAt(Timestamp rentaledAt) {
        this.rentaledAt = rentaledAt;
    }

    public void setReturnedAt(Timestamp returnedAt) {
        this.returnedAt = returnedAt;
    }

    public void setCancelledAt(Timestamp cancelledAt) {
        this.cancelledAt = cancelledAt;
    }
    
}
