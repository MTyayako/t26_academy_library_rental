package jp.co.metateam.library.model;

import lombok.Getter;
import lombok.Setter;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import java.sql.Date;

@Getter
@Setter
public class RentalDto {

    @NotNull(message="社員番号を選択してください。")
    private Long employeeId;

    @NotNull(message="「貸出予定日」を入力してください。")
    private Date expectedrentalon;
    @DateTimeFormat(pattern = "yyyy/MM/dd")

    @NotNull(message="「返却予定日」を入力してください。")
    private Date expectedreturnon;
    @DateTimeFormat(pattern = "yyyy/MM/dd")

    @NotNull(message="在庫管理番号を選択してください。")
    private Integer stockid;

    @NotNull(message="在庫ステータスを選択してください。")
    private Integer status;

}
