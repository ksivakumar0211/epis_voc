package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;


public class CargoLogSheetTankerDetailPK implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String tanker_op_srlno; 
	private String log_sheet_no;
	public CargoLogSheetTankerDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoLogSheetTankerDetailPK(String tanker_op_srlno,
			String log_sheet_no) {
		super();
		this.tanker_op_srlno = tanker_op_srlno;
		this.log_sheet_no = log_sheet_no;
	}
	
	@Override
	public int hashCode() {
		 return (int) tanker_op_srlno.hashCode() + log_sheet_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetTankerDetailPK)) return false;
        CargoLogSheetTankerDetailPK pk = (CargoLogSheetTankerDetailPK) obj;
        
        return pk.tanker_op_srlno.equals(tanker_op_srlno) && pk.log_sheet_no.equals(log_sheet_no);
	}
	
	
	public String getTanker_op_srlno() {
		return tanker_op_srlno;
	}
	public void setTanker_op_srlno(String tanker_op_srlno) {
		this.tanker_op_srlno = tanker_op_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	
	

}
