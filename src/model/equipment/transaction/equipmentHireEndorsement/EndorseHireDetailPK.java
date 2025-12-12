package model.equipment.transaction.equipmentHireEndorsement;

import java.io.Serializable;

public class EndorseHireDetailPK implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String endorse_no;

    private String eq_hire_assm_id;
    
    public EndorseHireDetailPK() {super();}
    
    public EndorseHireDetailPK(String endorse_no, String eq_hire_assm_id) {
   		super();
   		this.endorse_no = endorse_no;
   		this.eq_hire_assm_id = eq_hire_assm_id;
   	}
   	
   	public int hashCode() {
           return (int) endorse_no.hashCode() + eq_hire_assm_id.hashCode();
       }

   public boolean equals(Object obj) {
       
   	if (obj == null) return false;
       if (obj == this) return true;
       if (!(obj instanceof EndorseHireDetailPK)) return false;
       EndorseHireDetailPK pk = (EndorseHireDetailPK) obj;
       return pk.endorse_no.equals(endorse_no) && pk.eq_hire_assm_id.equals(eq_hire_assm_id);
   }

public String getEndorse_no() {
	return endorse_no;
}

public void setEndorse_no(String endorse_no) {
	this.endorse_no = endorse_no;
}

public String getEq_hire_assm_id() {
	return eq_hire_assm_id;
}

public void setEq_hire_assm_id(String eq_hire_assm_id) {
	this.eq_hire_assm_id = eq_hire_assm_id;
}

   
}
