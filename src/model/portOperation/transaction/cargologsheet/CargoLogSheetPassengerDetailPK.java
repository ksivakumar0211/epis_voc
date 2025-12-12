package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;

public class CargoLogSheetPassengerDetailPK  implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String pssenger_srlno; 
	private String log_sheet_no;
	public CargoLogSheetPassengerDetailPK() {
		super();
		// TODO Auto-generated constructor stub
	}
	public CargoLogSheetPassengerDetailPK(String pssenger_srlno,
			String log_sheet_no) {
		super();
		this.pssenger_srlno = pssenger_srlno;
		this.log_sheet_no = log_sheet_no;
	}
	@Override
	public int hashCode() {
		 return (int) pssenger_srlno.hashCode() + log_sheet_no.hashCode() ;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof CargoLogSheetPassengerDetailPK)) return false;
        CargoLogSheetPassengerDetailPK pk = (CargoLogSheetPassengerDetailPK) obj;
        
        return pk.pssenger_srlno.equals(pssenger_srlno) && pk.log_sheet_no.equals(log_sheet_no);
	}
	
	public String getPssenger_srlno() {
		return pssenger_srlno;
	}
	public void setPssenger_srlno(String pssenger_srlno) {
		this.pssenger_srlno = pssenger_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	
}
