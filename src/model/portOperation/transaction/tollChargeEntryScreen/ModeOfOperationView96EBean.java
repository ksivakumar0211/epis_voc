package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;




@Entity
@Table(name = "MODE_OF_OPERATION_VW96")
public class ModeOfOperationView96EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String mode_of_operation_id;
	private String mode_of_operation;
	public String getMode_of_operation_id() {
		return mode_of_operation_id;
	}
	public void setMode_of_operation_id(String mode_of_operation_id) {
		this.mode_of_operation_id = mode_of_operation_id;
	}
	public String getMode_of_operation() {
		return mode_of_operation;
	}
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
	}
	
	

}
