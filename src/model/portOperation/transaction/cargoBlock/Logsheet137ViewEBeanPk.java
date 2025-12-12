package model.portOperation.transaction.cargoBlock;

import java.io.Serializable;

import javax.persistence.Id;



public class Logsheet137ViewEBeanPk implements Serializable{
	
	
	private static final long serialVersionUID = 1L;
	@Id
	private String log_sheet_no;
	@Id
	private String cargo_log_srlno;
	
	public Logsheet137ViewEBeanPk() {super();}
	
	public Logsheet137ViewEBeanPk(String log_sheet_no, String cargo_log_srlno) {
		super();
		this.log_sheet_no = log_sheet_no;
		this.cargo_log_srlno = cargo_log_srlno;
	}
	
	public int hashCode() {
        return (int) log_sheet_no.hashCode() + cargo_log_srlno.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof Logsheet137ViewEBeanPk)) return false;
	        Logsheet137ViewEBeanPk pk = (Logsheet137ViewEBeanPk) obj;
	        return pk.log_sheet_no.equals(log_sheet_no) && pk.cargo_log_srlno.equals(cargo_log_srlno);
	    }

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}

	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}

	
	 
}
