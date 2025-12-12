package model.railwayOperation.transaction.refund;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@Table(name="RO_TH_RAIL_REFUND")
public class RailRefundHdrEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String refund_bill_no; 
	
	private String endr_bill_no;
	private String agent_cd; 
	private String tot_refund_amt; 
	private String tot_refund_ser_tax; 
	private String remarks; 
	private String zone_id; 
	private String assessed_amt;
	private String assessed_tot_amt;
	private String assessed_tot_ser_tax;
	private String actual_amt;
	private String actual_tot_amt;
	private String actual_tot_ser_tax;
	private String net_refund_amt;
	private String authorized_by;
	private String income_code;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date refund_date; 
	@Transient private String refund_date_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date endorse_date; 
	@Transient private String endorse_date_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	@Transient private String agentNm;
	
	//Mapping with Detail :starts
	
		@OneToMany(mappedBy="refundHdr",cascade=CascadeType.ALL)
	    private List<RailRefundDtlEBean> refundDtl;
		
	//Mapping with Detail :ends
	
	public String getRefund_bill_no() {
		return refund_bill_no;
	}
	public void setRefund_bill_no(String refund_bill_no) {
		this.refund_bill_no = refund_bill_no;
	}
	
	public String getEndr_bill_no() {
		return endr_bill_no;
	}
	public void setEndr_bill_no(String endr_bill_no) {
		this.endr_bill_no = endr_bill_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getTot_refund_amt() {
		return tot_refund_amt;
	}
	public void setTot_refund_amt(String tot_refund_amt) {
		this.tot_refund_amt = tot_refund_amt;
	}
	public String getTot_refund_ser_tax() {
		return tot_refund_ser_tax;
	}
	public void setTot_refund_ser_tax(String tot_refund_ser_tax) {
		this.tot_refund_ser_tax = tot_refund_ser_tax;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public Date getRefund_date() {
		return refund_date;
	}
	public void setRefund_date(Date refund_date) {
		this.refund_date = refund_date;
	}
	public String getRefund_date_s() {
		refund_date_s=ModelUtil.dateTimeYYYYToString(this.refund_date);
		return refund_date_s;
	}
	public void setRefund_date_s(String refund_date_s) {
		this.refund_date_s = refund_date_s;
		this.refund_date=ModelUtil.stringToDateTimeYYYY(this.refund_date_s);
	}
	public Date getEndorse_date() {
		return endorse_date;
	}
	public void setEndorse_date(Date endorse_date) {
		this.endorse_date = endorse_date;
	}
	public String getEndorse_date_s() {
		endorse_date_s=ModelUtil.dateTimeYYYYToString(this.endorse_date);
		return endorse_date_s;
	}
	public void setEndorse_date_s(String endorse_date_s) {
		this.endorse_date_s = endorse_date_s;
		this.endorse_date=ModelUtil.stringToDateTimeYYYY(this.endorse_date_s);
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public List<RailRefundDtlEBean> getRefundDtl() {
		return refundDtl;
	}
	public void setRefundDtl(List<RailRefundDtlEBean> refundDtl) {
		this.refundDtl = refundDtl;
	}
	public String getAssessed_amt() {
		return assessed_amt;
	}
	public void setAssessed_amt(String assessed_amt) {
		this.assessed_amt = assessed_amt;
	}
	public String getAssessed_tot_amt() {
		return assessed_tot_amt;
	}
	public void setAssessed_tot_amt(String assessed_tot_amt) {
		this.assessed_tot_amt = assessed_tot_amt;
	}
	public String getAssessed_tot_ser_tax() {
		return assessed_tot_ser_tax;
	}
	public void setAssessed_tot_ser_tax(String assessed_tot_ser_tax) {
		this.assessed_tot_ser_tax = assessed_tot_ser_tax;
	}
	public String getActual_amt() {
		return actual_amt;
	}
	public void setActual_amt(String actual_amt) {
		this.actual_amt = actual_amt;
	}
	public String getActual_tot_amt() {
		return actual_tot_amt;
	}
	public void setActual_tot_amt(String actual_tot_amt) {
		this.actual_tot_amt = actual_tot_amt;
	}
	public String getActual_tot_ser_tax() {
		return actual_tot_ser_tax;
	}
	public void setActual_tot_ser_tax(String actual_tot_ser_tax) {
		this.actual_tot_ser_tax = actual_tot_ser_tax;
	}
	public String getNet_refund_amt() {
		return net_refund_amt;
	}
	public void setNet_refund_amt(String net_refund_amt) {
		this.net_refund_amt = net_refund_amt;
	}
	public String getAuthorized_by() {
		return authorized_by;
	}
	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}
	public String getIncome_code() {
		return income_code;
	}
	public void setIncome_code(String income_code) {
		this.income_code = income_code;
	}
	public String getAgentNm() {
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	
	
	
}
