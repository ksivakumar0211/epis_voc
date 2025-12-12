package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;

public class CargoLogSheetEmployeePK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String emp_srlno; 
	private String log_sheet_no;
	public CargoLogSheetEmployeePK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoLogSheetEmployeePK(String emp_srlno, String log_sheet_no) {
		super();
		this.emp_srlno = emp_srlno;
		this.log_sheet_no = log_sheet_no;
	}
	
	@Override
	public int hashCode() {
		 return (int) emp_srlno.hashCode() + log_sheet_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetEmployeePK)) return false;
        CargoLogSheetEmployeePK pk = (CargoLogSheetEmployeePK) obj;
        
        return pk.emp_srlno.equals(emp_srlno) && pk.log_sheet_no.equals(log_sheet_no);
	}
	
	public String getEmp_srlno() {
		return emp_srlno;
	}
	public void setEmp_srlno(String emp_srlno) {
		this.emp_srlno = emp_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

}
