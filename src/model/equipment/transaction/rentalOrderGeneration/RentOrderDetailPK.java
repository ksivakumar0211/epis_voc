package model.equipment.transaction.rentalOrderGeneration;

import java.io.Serializable;


public class RentOrderDetailPK implements Serializable{
	
	private static final long serialVersionUID = 1L;

	private String equip_rent_order_no;

    private String rent_order_srl_no;
    
    public RentOrderDetailPK() {super();}

	public RentOrderDetailPK(String equip_rent_order_no, String rent_order_srl_no) {
		super();
		this.equip_rent_order_no = equip_rent_order_no;
		this.rent_order_srl_no = rent_order_srl_no;
	}
	
	public int hashCode() {
        return (int) equip_rent_order_no.hashCode() + rent_order_srl_no.hashCode();
    }

    public boolean equals(Object obj) {
        
    	if (obj == null) return false;
        if (obj == this) return true;
        if (!(obj instanceof RentOrderDetailPK)) return false;
        RentOrderDetailPK pk = (RentOrderDetailPK) obj;
        return pk.equip_rent_order_no.equals(equip_rent_order_no) && pk.rent_order_srl_no.equals(rent_order_srl_no);
    }

	public String getEquip_rent_order_no() {
		return equip_rent_order_no;
	}

	public void setEquip_rent_order_no(String equip_rent_order_no) {
		this.equip_rent_order_no = equip_rent_order_no;
	}

	public String getRent_order_srl_no() {
		return rent_order_srl_no;
	}

	public void setRent_order_srl_no(String rent_order_srl_no) {
		this.rent_order_srl_no = rent_order_srl_no;
	}
    
    

}
