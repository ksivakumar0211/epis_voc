package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;


public class CargoLogSheetStoppageDetailPK implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String sft_stop_log_srlno; 
	private String log_sheet_no;
	
	
	public CargoLogSheetStoppageDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CargoLogSheetStoppageDetailPK(String sft_stop_log_srlno,
			String log_sheet_no) {
		super();
		this.sft_stop_log_srlno = sft_stop_log_srlno;
		this.log_sheet_no = log_sheet_no;
	}
	
	@Override
	public int hashCode() {
		 return (int) sft_stop_log_srlno.hashCode() + log_sheet_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetStoppageDetailPK)) return false;
        CargoLogSheetStoppageDetailPK pk = (CargoLogSheetStoppageDetailPK) obj;
        
        return pk.sft_stop_log_srlno.equals(sft_stop_log_srlno) && pk.log_sheet_no.equals(log_sheet_no);
	}
	
	public String getSft_stop_log_srlno() {
		return sft_stop_log_srlno;
	}
	public void setSft_stop_log_srlno(String sft_stop_log_srlno) {
		this.sft_stop_log_srlno = sft_stop_log_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
}
