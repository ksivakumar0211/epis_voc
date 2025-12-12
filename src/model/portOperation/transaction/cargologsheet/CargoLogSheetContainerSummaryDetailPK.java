package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;

public class CargoLogSheetContainerSummaryDetailPK implements Serializable{
	private static final long serialVersionUID = 1L;
	private String cont_log_srlno; 
	private String log_sheet_no;
	
	public CargoLogSheetContainerSummaryDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CargoLogSheetContainerSummaryDetailPK(String cont_log_srlno,
			String log_sheet_no) {
		super();
		this.cont_log_srlno = cont_log_srlno;
		this.log_sheet_no = log_sheet_no;
	}
	
	@Override
	public int hashCode() {
		 return (int) cont_log_srlno.hashCode() + log_sheet_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetContainerSummaryDetailPK)) return false;
        CargoLogSheetContainerSummaryDetailPK pk = (CargoLogSheetContainerSummaryDetailPK) obj;
        
        return pk.cont_log_srlno.equals(cont_log_srlno) && pk.log_sheet_no.equals(log_sheet_no);
	}
	
	public String getCont_log_srlno() {
		return cont_log_srlno;
	}
	public void setCont_log_srlno(String cont_log_srlno) {
		this.cont_log_srlno = cont_log_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	} 
}
