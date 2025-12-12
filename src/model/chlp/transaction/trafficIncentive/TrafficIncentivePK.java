package model.chlp.transaction.trafficIncentive;
import java.io.Serializable;

public class TrafficIncentivePK implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String transaction_id;
	private String emp_no;
	private String shift;
	private String cargo_cd;
	private String operation_type;
	
	public TrafficIncentivePK() {super();}
	
	
	
	public TrafficIncentivePK(String transaction_id, String emp_no,
			String shift, String cargo_cd, String operation_type) {
		super();
		this.transaction_id = transaction_id;
		this.emp_no = emp_no;
		this.shift = shift;
		this.cargo_cd = cargo_cd;
		this.operation_type = operation_type;
	}



	public int hashCode() {
        return (int) transaction_id.hashCode() + emp_no.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof TrafficIncentivePK)) return false;
	        TrafficIncentivePK pk = (TrafficIncentivePK) obj;
	        return pk.transaction_id.equals(transaction_id) && pk.emp_no.equals(emp_no) 
	        					&& pk.shift.equals(shift) && pk.cargo_cd.equals(cargo_cd) && pk.operation_type.equals(operation_type);
	    }

	public String getTransaction_id() {
		return transaction_id;
	}

	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
	}

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public String getCargo_cd() {
		return cargo_cd;
	}

	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}

	public String getOperation_type() {
		return operation_type;
	}

	public void setOperation_type(String operation_type) {
		this.operation_type = operation_type;
	}
	 
	 
}
