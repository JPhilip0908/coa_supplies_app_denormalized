package dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDTO {
	private int transactionId;
	private String name;
	private LocalDate transactionDate;
	private String entity;
	private int quantity;
	private String transactionType;
}
