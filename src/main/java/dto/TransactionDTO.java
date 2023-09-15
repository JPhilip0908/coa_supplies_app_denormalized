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
	private int supply;
	private LocalDate transactionDate;
	private int entity;
	private int quantity;
	private int transactionType;
}
