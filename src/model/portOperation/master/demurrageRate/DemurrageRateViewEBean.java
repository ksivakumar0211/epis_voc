package model.portOperation.master.demurrageRate;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="PO_M_DEMURRAGE_SOR_VW")
public class DemurrageRateViewEBean  implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String field_code;		//PK 
	
	private String descript;
	
	
	//One-to-one mapping start -prosenjit
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="field_code")
	@Transient	private DemurrageRateEBean demurrageRateEBean;
	//One-to-one mapping End -prosenjit

	public String getField_code() {
		return field_code;
	}


	public void setField_code(String field_code) {
		this.field_code = field_code;
	}


	public String getDescript() {
		return descript;
	}


	public void setDescript(String descript) {
		this.descript = descript;
	}


	public DemurrageRateEBean getDemurrageRateEBean() {
		return demurrageRateEBean;
	}


	public void setDemurrageRateEBean(DemurrageRateEBean demurrageRateEBean) {
		this.demurrageRateEBean = demurrageRateEBean;
	}
	
	
	
	
	
	
}
