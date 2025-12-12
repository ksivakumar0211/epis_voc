package model.equipment.transaction.logsheetEquipmentUsage;

import java.io.Serializable;

public class LogsheetEquipmentDetailPK implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String log_sheet_no;

    private String equip_log_srlno;
    
    public LogsheetEquipmentDetailPK() {super();}

	public LogsheetEquipmentDetailPK(String log_sheet_no, String equip_log_srlno) {
		super();
		this.log_sheet_no = log_sheet_no;
		this.equip_log_srlno = equip_log_srlno;
	}
	
	public int hashCode() {
        return (int) log_sheet_no.hashCode() + equip_log_srlno.hashCode();
    }

    public boolean equals(Object obj) {        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof LogsheetEquipmentDetailPK)) return false;
        LogsheetEquipmentDetailPK pk = (LogsheetEquipmentDetailPK) obj;
        return pk.log_sheet_no.equals(log_sheet_no) && pk.equip_log_srlno.equals(equip_log_srlno);
    }

}
