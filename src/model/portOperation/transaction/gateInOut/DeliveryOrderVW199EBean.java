package model.portOperation.transaction.gateInOut;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.portOperation.transaction.calinf.CALINFHeaderEBean;

@Entity
@Table(name="DELIVERY_ORDER_VW199")
public class DeliveryOrderVW199EBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id private String do_doc_number; 
	private String cargo_release_id;
	private String ia_ea_no;
	private String item_no;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "do_doc_number")
	@Transient private GateInOutEBean getInOutEBean;
	
	public GateInOutEBean getGetInOutEBean() {
		return getInOutEBean;
	}
	public void setGetInOutEBean(GateInOutEBean getInOutEBean) {
		this.getInOutEBean = getInOutEBean;
	}
	public String getDo_doc_number() {
		return do_doc_number;
	}
	public void setDo_doc_number(String do_doc_number) {
		this.do_doc_number = do_doc_number;
	}
	public String getCargo_release_id() {
		return cargo_release_id;
	}
	public void setCargo_release_id(String cargo_release_id) {
		this.cargo_release_id = cargo_release_id;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	
	
}
