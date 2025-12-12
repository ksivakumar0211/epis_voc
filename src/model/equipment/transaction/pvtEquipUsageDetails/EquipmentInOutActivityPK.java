package model.equipment.transaction.pvtEquipUsageDetails;
import java.io.Serializable;


public class EquipmentInOutActivityPK implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String priv_equip_in_out_id;

    private String usage_srl_no;
    
    public EquipmentInOutActivityPK() {super();}
    
    public EquipmentInOutActivityPK(String priv_equip_in_out_id, String usage_srl_no) {
		super();
		this.priv_equip_in_out_id = priv_equip_in_out_id;		
		this.usage_srl_no = usage_srl_no;
	}
	
	public int hashCode() {
        return (int) priv_equip_in_out_id.hashCode() + usage_srl_no.hashCode();
    }

    public boolean equals(Object obj) {        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof EquipmentInOutActivityPK)) return false;
        EquipmentInOutActivityPK pk = (EquipmentInOutActivityPK) obj;
        return pk.priv_equip_in_out_id.equals(priv_equip_in_out_id) && pk.usage_srl_no.equals(usage_srl_no);
    }

	public String getPriv_equip_in_out_id() {
		return priv_equip_in_out_id;
	}

	public void setPriv_equip_in_out_id(String priv_equip_in_out_id) {
		this.priv_equip_in_out_id = priv_equip_in_out_id;
	}

	public String getUsage_srl_no() {
		return usage_srl_no;
	}

	public void setUsage_srl_no(String usage_srl_no) {
		this.usage_srl_no = usage_srl_no;
	}
    
    

}
