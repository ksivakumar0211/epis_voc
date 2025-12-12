package model.portOperation.transaction.shiftWiseGateOperation;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name="PO_SHIFTWISE_GATE_ID_VW") 
public class GateIDNameViewEBean implements Serializable {
	
private static final long serialVersionUID = 1L;
	
	private String field_code;
	private String descript;
	@Id private String short_name;
	
	
	/*
	 * 	One-to-one mapping start
	 */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "short_name")
	@Transient private ShiftWiseGateOperationEBean shiftWiseGateOpEBeanForGateId;
	
	public ShiftWiseGateOperationEBean getShiftWiseGateOpEBeanForGateId() {
		return shiftWiseGateOpEBeanForGateId;
	}
	public void setShiftWiseGateOpEBeanForGateId(
			ShiftWiseGateOperationEBean shiftWiseGateOpEBeanForGateId) {
		this.shiftWiseGateOpEBeanForGateId = shiftWiseGateOpEBeanForGateId;
	}
	
	/*
	 * 	One-to-one mapping end
	 */
	
	
	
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
	public String getShort_name() {
		return short_name;
	}
	public void setShort_name(String short_name) {
		this.short_name = short_name;
	}
	
	
}
