package model.portOperation.transaction.unclaimedCargo;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="po_t_unclaimed_show_VW167")
public class UnclaimedShowVw167EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String unclaimed_id; 
	private String ia_ea_no; 
	private String item_no; 
	private String logsheet_id; 
	private String cargo_log_srlno; 
	private String cargo_admision_doc_no; 
	private String dc_doc_number; 
	private String unclaimed_from; 
	private String unclaimed_upto; 
	private String unclaimed_activity;
	
	public String getUnclaimed_id() {
		return unclaimed_id;
	}
	public void setUnclaimed_id(String unclaimed_id) {
		this.unclaimed_id = unclaimed_id;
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
	public String getLogsheet_id() {
		return logsheet_id;
	}
	public void setLogsheet_id(String logsheet_id) {
		this.logsheet_id = logsheet_id;
	}
	public String getCargo_log_srlno() {
		return cargo_log_srlno;
	}
	public void setCargo_log_srlno(String cargo_log_srlno) {
		this.cargo_log_srlno = cargo_log_srlno;
	}
	public String getCargo_admision_doc_no() {
		return cargo_admision_doc_no;
	}
	public void setCargo_admision_doc_no(String cargo_admision_doc_no) {
		this.cargo_admision_doc_no = cargo_admision_doc_no;
	}
	public String getDc_doc_number() {
		return dc_doc_number;
	}
	public void setDc_doc_number(String dc_doc_number) {
		this.dc_doc_number = dc_doc_number;
	}
	public String getUnclaimed_from() {
		return unclaimed_from;
	}
	public void setUnclaimed_from(String unclaimed_from) {
		this.unclaimed_from = unclaimed_from;
	}
	public String getUnclaimed_upto() {
		return unclaimed_upto;
	}
	public void setUnclaimed_upto(String unclaimed_upto) {
		this.unclaimed_upto = unclaimed_upto;
	}
	public String getUnclaimed_activity() {
		return unclaimed_activity;
	}
	public void setUnclaimed_activity(String unclaimed_activity) {
		this.unclaimed_activity = unclaimed_activity;
	}
}
