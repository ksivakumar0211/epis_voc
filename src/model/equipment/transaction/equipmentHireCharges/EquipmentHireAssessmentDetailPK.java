package model.equipment.transaction.equipmentHireCharges;

import java.io.Serializable;


public class EquipmentHireAssessmentDetailPK implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String eq_hire_assm_id;

    private String hire_assm_srl_no;
    
    public EquipmentHireAssessmentDetailPK() {super();}

   	public EquipmentHireAssessmentDetailPK(String eq_hire_assm_id, String hire_assm_srl_no) {
   		super();
   		this.eq_hire_assm_id = eq_hire_assm_id;
   		this.hire_assm_srl_no = hire_assm_srl_no;
   	}
   	
   	public int hashCode() {
           return (int) eq_hire_assm_id.hashCode() + hire_assm_srl_no.hashCode();
       }

   public boolean equals(Object obj) {
       
   	if (obj == null) return false;
       if (obj == this) return true;
       if (!(obj instanceof EquipmentHireAssessmentDetailPK)) return false;
       EquipmentHireAssessmentDetailPK pk = (EquipmentHireAssessmentDetailPK) obj;
       return pk.eq_hire_assm_id.equals(eq_hire_assm_id) && pk.hire_assm_srl_no.equals(hire_assm_srl_no);
   }

public String getEq_hire_assm_id() {
	return eq_hire_assm_id;
}

public void setEq_hire_assm_id(String eq_hire_assm_id) {
	this.eq_hire_assm_id = eq_hire_assm_id;
}

public String getHire_assm_srl_no() {
	return hire_assm_srl_no;
}

public void setHire_assm_srl_no(String hire_assm_srl_no) {
	this.hire_assm_srl_no = hire_assm_srl_no;
}
   
   

}
