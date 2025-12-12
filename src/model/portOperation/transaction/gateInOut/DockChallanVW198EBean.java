package model.portOperation.transaction.gateInOut;

import java.io.Serializable;


import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="DOCK_CHALLAN_VW198")
public class DockChallanVW198EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String dc_doc_number; 
	private String cargo_admision_doc_no;
	private String ea_no;
	private String item_no;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dc_doc_number")
	@Transient private GateInOutEBean getInOutEBean;
	
	public GateInOutEBean getGetInOutEBean() {
		return getInOutEBean;
	}
	public void setGetInOutEBean(GateInOutEBean getInOutEBean) {
		this.getInOutEBean = getInOutEBean;
	}
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getEa_no() {
		return ea_no;
	}
	public void setEa_no(String ea_no) {
		this.ea_no = ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	
	
}
