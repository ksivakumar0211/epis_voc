package model.finance.transaction.billGeneration;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="GN_ENDR_BILL_RETRIEVE_ST")
public class BillRetrieveSTEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	
	@Id private String ref_endorsement_no;
	private String vessel_no;
	private String vessel_name;
	private String agent_customer_id;
	private String agent_nm;
	private String bill_amt;
	private String total_refund;
	private String status;
	@Transient private String selector;
	
	@Temporal(TemporalType.DATE)
	private Date ref_endorsement_date;
	@Transient private String ref_endorsement_date_s;
	
	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}
	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getAgent_customer_id() {
		return agent_customer_id;
	}
	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getBill_amt() {
		//DecimalFormat df = new DecimalFormat("#,##,##,###", DecimalFormatSymbols.getInstance(Locale.ENGLISH));//df.format(Integer.parseInt(bill_amt))
		return "<div align=\"right\">"+bill_amt+"</div>";
		//return bill_amt;
	}
	public void setBill_amt(String bill_amt) {
		this.bill_amt = bill_amt;
	}
	public String getTotal_refund() {
		return "<div align=\"right\">"+total_refund+"</div>";
		//return total_refund;
	}
	public void setTotal_refund(String total_refund) {
		this.total_refund = total_refund;
	}
	public String getStatus() {
		if(this.status.equals("1"))
			return "Paid";
		else
			return "Not Paid";
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getSelector() {
		if(this.getStatus().equals("Paid"))
			return "<input type=\"checkbox\" name=\"endr\" value=\""+ this.ref_endorsement_no+"|"+this.getStatus()+ "\" >";
		else
			return "<input type=\"checkbox\" name=\"endr\" disabled=\"true\" value=\""+ this.ref_endorsement_no+"|"+this.getStatus()+ "\" >";
	}
	public void setSelector(String selector) {
		this.selector = selector;
	}
	public Date getRef_endorsement_date() {
		return ref_endorsement_date;
	}
	public void setRef_endorsement_date(Date ref_endorsement_date) {
		this.ref_endorsement_date = ref_endorsement_date;
	}
	public String getRef_endorsement_date_s() {
		ref_endorsement_date_s=ModelUtil.dateYYYYToString(this.ref_endorsement_date);
		return ref_endorsement_date_s;
	}
	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
		this.ref_endorsement_date_s = ref_endorsement_date_s;
		this.ref_endorsement_date=ModelUtil.stringToDateYYYY(ref_endorsement_date_s);
	}
}
