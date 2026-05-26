package jp.co.metateam.library.model;

import lombok.Getter;
import lombok.Setter;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;
import java.sql.Date;

@Getter
@Setter
public class RentalDto {

    @NotNull(message="社員番号を選択してください。")
    private Long employeeId;

    @NotNull(message="「貸出予定日」を入力してください。")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expectedRentalOn;

    @NotNull(message="「返却予定日」を入力してください。")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expectedReturnOn;

    @NotNull(message="在庫管理番号を選択してください。")
    private String stockId;

    @NotNull(message="在庫ステータスを選択してください。")
    private Integer status;

}
