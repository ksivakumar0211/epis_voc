package model.vessel.transaction.vesselEndorsement;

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
@Table(name="VS_TH_BILL_ENDR_ST")
public class VesselEndorsementStageEBean implements IAuditEBean, Serializable{

	
private static final long serialVersionUID = 1L;
	
	@Id private String bill_endr_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_endr_dt; 
	private String ref_no; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date ref_dt; 
	private String vessel_no; 
	private String party_cd;
	private String status_foreign_coastal;
	private String invoice_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date invoice_dt;
	private String billing_mode_flag; 
	private String total_bill_due_amt; 
	private String exchange_sl_no; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	private String terms_condt_cd; 
	private String asst_remarks; 
	private String transaction_id; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date transaction_dt; 
	private String zone_id; 
	private String calinv_vcn;
	
	
	@OneToMany(mappedBy="vesselEndorsementStageEBean",cascade=CascadeType.ALL)
	private List<VesselEndorsementDetailStageEBean> vesselEndorsementDetailStageEBean;

	public List<VesselEndorsementDetailStageEBean> getVesselEndorsementDetailStageEBean() {
		return vesselEndorsementDetailStageEBean;
	}
	public void setVesselEndorsementDetailStageEBean(
			List<VesselEndorsementDetailStageEBean> vesselEndorsementDetailStageEBean) {
		this.vesselEndorsementDetailStageEBean = vesselEndorsementDetailStageEBean;
	}

	@Transient
	private String billing_mode_flag_desc,vesseltype,grt,nrt,loa,voyagestatus,anchoragedate,location,berthintype, 
	oustingvesselno,exemptioncode,conversiontype,exchangerate ;
	
	public String getVesseltype() {
		return vesseltype;
	}
	public void setVesseltype(String vesseltype) {
		this.vesseltype = vesseltype;
	}
	public String getGrt() {
		return grt;
	}
	public void setGrt(String grt) {
		this.grt = grt;
	}
	public String getNrt() {
		return nrt;
	}
	public void setNrt(String nrt) {
		this.nrt = nrt;
	}
	public String getLoa() {
		return loa;
	}
	public void setLoa(String loa) {
		this.loa = loa;
	}
	public String getVoyagestatus() {
		return voyagestatus;
	}
	public void setVoyagestatus(String voyagestatus) {
		this.voyagestatus = voyagestatus;
	}
	public String getAnchoragedate() {
		return anchoragedate;
	}
	public void setAnchoragedate(String anchoragedate) {
		this.anchoragedate = anchoragedate;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getBerthintype() {
		return berthintype;
	}
	public void setBerthintype(String berthintype) {
		this.berthintype = berthintype;
	}
	public String getOustingvesselno() {
		return oustingvesselno;
	}
	public void setOustingvesselno(String oustingvesselno) {
		this.oustingvesselno = oustingvesselno;
	}
	public String getExemptioncode() {
		return exemptioncode;
	}
	public void setExemptioncode(String exemptioncode) {
		this.exemptioncode = exemptioncode;
	}
	public String getConversiontype() {
		return conversiontype;
	}
	public void setConversiontype(String conversiontype) {
		this.conversiontype = conversiontype;
	}
	public String getExchangerate() {
		return exchangerate;
	}
	public void setExchangerate(String exchangerate) {
		this.exchangerate = exchangerate;
	}
	public String getBilling_mode_flag_desc() {
		if(this.billing_mode_flag != null)
		{
			if(this.billing_mode_flag.equals("P"))
				return "PCS";
			else 
				if(this.billing_mode_flag.equals("E"))
					return "EDI";
				else
					if(this.billing_mode_flag.equals("S"))
						return "SAP";
					else
					    return "...";
		}
		return billing_mode_flag_desc;
	}
	
	public void setBilling_mode_flag_desc(String billing_mode_flag_desc) {
		this.billing_mode_flag_desc = billing_mode_flag_desc;
	}
	
	@Transient
	 private String  ref_dt_s,bill_endr_dt_s,invoice_dt_s,vessel_name,terms_condt_Details,agent,mv_mt_flag,transaction_dt_s;
	
	
	public String getBill_endr_dt_s() {
		bill_endr_dt_s=ModelUtil.dateTimeYYYYToString(this.bill_endr_dt);
		return bill_endr_dt_s;
	}
	public void setBill_endr_dt_s(String bill_endr_dt_s) {
		this.bill_endr_dt_s = bill_endr_dt_s;
		this.bill_endr_dt=ModelUtil.stringToDateTimeYYYY(bill_endr_dt_s);
	}
	
	public String getInvoice_dt_s() {
		invoice_dt_s=ModelUtil.dateTimeYYYYToString(this.invoice_dt);
		return invoice_dt_s;
	}
	public void setInvoice_dt_s(String invoice_dt_s) {
		this.invoice_dt_s = invoice_dt_s;
		this.invoice_dt=ModelUtil.stringToDateTimeYYYY(invoice_dt_s);
	}
	
	
	public String getTransaction_dt_s() {
		transaction_dt_s=ModelUtil.dateTimeYYYYToString(this.transaction_dt);
		return transaction_dt_s;
	}
	public void setTransaction_dt_s(String transaction_dt_s) {
		this.transaction_dt_s = transaction_dt_s;
		this.transaction_dt=ModelUtil.stringToDateTimeYYYY(transaction_dt_s);
	}
	
		
	public String getRef_dt_s() {
		ref_dt_s=ModelUtil.dateTimeYYYYToString(this.ref_dt);
		return ref_dt_s;
	}
	public void setRef_dt_s(String ref_dt_s) {
		this.ref_dt_s = ref_dt_s;
		this.ref_dt=ModelUtil.stringToDateTimeYYYY(ref_dt_s);
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getTerms_condt_Details() {
		return terms_condt_Details;
	}
	public void setTerms_condt_Details(String terms_condt_Details) {
		this.terms_condt_Details = terms_condt_Details;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getMv_mt_flag() {
		return mv_mt_flag;
	}
	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	public String getBill_endr_no() {
		return bill_endr_no;
	}
	public void setBill_endr_no(String bill_endr_no) {
		this.bill_endr_no = bill_endr_no;
	}
	public Date getBill_endr_dt() {
		return bill_endr_dt;
	}
	public void setBill_endr_dt(Date bill_endr_dt) {
		this.bill_endr_dt = bill_endr_dt;
	}
	public String getRef_no() {
		return ref_no;
	}
	public void setRef_no(String ref_no) {
		this.ref_no = ref_no;
	}
	public Date getRef_dt() {
		return ref_dt;
	}
	public void setRef_dt(Date ref_dt) {
		this.ref_dt = ref_dt;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getStatus_foreign_coastal() {
		return status_foreign_coastal;
	}
	public void setStatus_foreign_coastal(String status_foreign_coastal) {
		this.status_foreign_coastal = status_foreign_coastal;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public Date getInvoice_dt() {
		return invoice_dt;
	}
	public void setInvoice_dt(Date invoice_dt) {
		this.invoice_dt = invoice_dt;
	}
	public String getBilling_mode_flag() {
		return billing_mode_flag;
	}
	public void setBilling_mode_flag(String billing_mode_flag) {
		this.billing_mode_flag = billing_mode_flag;
	}
	public String getTotal_bill_due_amt() {
		return total_bill_due_amt;
	}
	public void setTotal_bill_due_amt(String total_bill_due_amt) {
		this.total_bill_due_amt = total_bill_due_amt;
	}
	public String getExchange_sl_no() {
		return exchange_sl_no;
	}
	public void setExchange_sl_no(String exchange_sl_no) {
		this.exchange_sl_no = exchange_sl_no;
	}
	public String getCreated_by() {
		return created_by;
	}
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}
	public Date getCreated_on() {
		return created_on;
	}
	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}
	public String getModified_by() {
		return modified_by;
	}
	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}
	public Date getModified_on() {
		return modified_on;
	}
	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}
	public String getTerms_condt_cd() {
		return terms_condt_cd;
	}
	public void setTerms_condt_cd(String terms_condt_cd) {
		this.terms_condt_cd = terms_condt_cd;
	}
	public String getAsst_remarks() {
		return asst_remarks;
	}
	public void setAsst_remarks(String asst_remarks) {
		this.asst_remarks = asst_remarks;
	}
	public String getTransaction_id() {
		return transaction_id;
	}
	public void setTransaction_id(String transaction_id) {
		this.transaction_id = transaction_id;
	}
	public Date getTransaction_dt() {
		return transaction_dt;
	}
	public void setTransaction_dt(Date transaction_dt) {
		this.transaction_dt = transaction_dt;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getCalinv_vcn() {
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
}
