package jp.co.metateam.library.model;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Objects;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jp.co.metateam.library.values.RentalStatus;
import lombok.Getter;
import lombok.Setter;

/**
 * 貸出管理DTO
 */
@Getter
@Setter
public class RentalManageDto {

    private Long id;

    @NotEmpty(message = "在庫管理番号は必須です")
    private String stockId;

    @NotEmpty(message = "社員番号は必須です")
    private String employeeId;

    @NotNull(message = "貸出ステータスは必須です")
    private Integer status;

    @NotNull(message = "予定貸出日は必須です")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expectedRentalOn;

    @NotNull(message = "予定返却日は必須です")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expectedReturnOn;

    @AssertTrue(message = "返却予定日は貸出予定日以降を設定してください")
    public boolean isValidDateRange() {
    // null時は@NotNull側でエラーにする
        if (expectedRentalOn == null || expectedReturnOn == null) {
        return true;
        }
        return !expectedReturnOn.before(expectedRentalOn);
    }

    @AssertTrue(message = "貸出中または貸出待ちを選択してください")
    public boolean isValidStatus() {
    //ステータス制約
        if (status == null) {
        return true;
        }
        return Objects.equals(status, RentalStatus.RENTAlING.getValue())
            || Objects.equals(status, RentalStatus.RENT_WAIT.getValue());
    }

    @AssertTrue(message = "貸出予定日が未来日の場合は「貸出待ち」を選択してください")
    public boolean isValidFutureRentalStatus() {

        if (expectedRentalOn == null || status == null) {
            return true;
        }
        Date today = new Date();
        // 未来日じゃないならこのチェック対象外
        if (!expectedRentalOn.after(today)) {
            return true;
        }
        return Objects.equals(status,RentalStatus.RENT_WAIT.getValue());
    }

    @AssertTrue(message = "貸出予定日が本日以前の場合は「貸出中」を選択してください")
    public boolean isValidCurrentRentalStatus() {

        if (expectedRentalOn == null || status == null) {
            return true;
        }
        Date today = new Date();
        // 貸出予定日が本日以前じゃないならこのチェック対象外
        if (!expectedRentalOn.before(today)) {
            return true;
        }
        return Objects.equals(status, RentalStatus.RENTAlING.getValue());
    }

    private Timestamp rentaledAt;

    private Timestamp returnedAt;

    private Timestamp canceledAt;

    private Stock stock;

    private Account account;
    
}
