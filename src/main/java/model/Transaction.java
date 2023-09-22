package model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
	
	private int transactionId;
	private int supply;
	private LocalDate transactionDate;
	private int entity;
	private int quantity;
	private int transactionType;
	
	
}
