package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;

public class CargoLogSheetGangDetailPK implements Serializable 
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String gang_log_srlno; 
	private String log_sheet_no;
	
	
	public CargoLogSheetGangDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public CargoLogSheetGangDetailPK(String gang_log_srlno, String log_sheet_no) {
		super();
		this.gang_log_srlno = gang_log_srlno;
		this.log_sheet_no = log_sheet_no;
	}


	@Override
	public int hashCode() {
		 return (int) gang_log_srlno.hashCode() + log_sheet_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetGangDetailPK)) return false;
        CargoLogSheetGangDetailPK pk = (CargoLogSheetGangDetailPK) obj;
        
        return pk.gang_log_srlno.equals(gang_log_srlno) && pk.log_sheet_no.equals(log_sheet_no);
	}
	
	public String getGang_log_srlno() {
		return gang_log_srlno;
	}
	public void setGang_log_srlno(String gang_log_srlno) {
		this.gang_log_srlno = gang_log_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	} 
}
