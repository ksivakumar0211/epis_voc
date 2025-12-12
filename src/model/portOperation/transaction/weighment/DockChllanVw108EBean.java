package model.portOperation.transaction.weighment;

import java.io.Serializable;


import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="DOCK_CHALLAN_VW108")
public class DockChllanVw108EBean implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id private String cargo_admision_doc_no; //PK.
	
	private String vechile_no;
	

	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}

	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}

	public String getVechile_no() {
		return vechile_no;
	}

	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	}
	
}
