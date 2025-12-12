package model.portOperation.transaction.trafficIncentiveGeneration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;


public class TrafficIncentiveGenerationPK  implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String emp_no;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date process_date;
	private String shift;
	private String location;
	private String designation;
	private String cargo_cd;
	private String operation_type;
	
	public TrafficIncentiveGenerationPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	public TrafficIncentiveGenerationPK(String emp_no, Date process_date,
			String shift, String location, String designation, String cargo_cd,
			String operation_type) {
		super();
		this.emp_no = emp_no;
		this.process_date = process_date;
		this.shift = shift;
		this.location = location;
		this.designation = designation;
		this.cargo_cd = cargo_cd;
		this.operation_type = operation_type;
	}






	@Override
	public int hashCode() {
		 return (int)  emp_no.hashCode() + process_date.hashCode() + shift.hashCode() + 
				 			location.hashCode() +designation.hashCode() + cargo_cd.hashCode() + operation_type.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof TrafficIncentiveGenerationPK)) return false;
        TrafficIncentiveGenerationPK pk = (TrafficIncentiveGenerationPK) obj;
        
        return pk.emp_no.equals(emp_no) && pk.process_date.equals(process_date) 
        		&& pk.shift.equals(shift) && pk.location.equals(location) && pk.designation.equals(designation)
        		 && pk.cargo_cd.equals(cargo_cd) && pk.operation_type.equals(operation_type);
	}

	

	public String getEmp_no() {
		return emp_no;
	}

	public void setEmp_no(String emp_no) {
		this.emp_no = emp_no;
	}



	public Date getProcess_date() {
		return process_date;
	}



	public void setProcess_date(Date process_date) {
		this.process_date = process_date;
	}



	public String getShift() {
		return shift;
	}



	public void setShift(String shift) {
		this.shift = shift;
	}



	public String getLocation() {
		return location;
	}



	public void setLocation(String location) {
		this.location = location;
	}



	public String getDesignation() {
		return designation;
	}



	public void setDesignation(String designation) {
		this.designation = designation;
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
