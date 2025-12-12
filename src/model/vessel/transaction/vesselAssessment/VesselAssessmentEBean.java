package model.vessel.transaction.vesselAssessment;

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
@Table(name="VS_TH_BILL_ASST")
public class VesselAssessmentEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String bill_asst_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_asst_dt; 
	private String bill_endr_no; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_endr_dt; 
	private String cfs_no; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date cfs_dt;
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
	private String asst_reasst_flag;
	private String grt_mt;   
	private String reduced_grt_mt; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date prev_anchorage_dt;
	private String prev_party_cd ;   
	private String convt_party_cd;
	
	
	
	
	public String getPrev_party_cd() {
		return prev_party_cd;
	}
	public void setPrev_party_cd(String prev_party_cd) {
		this.prev_party_cd = prev_party_cd;
	}
	public String getConvt_party_cd() {
		return convt_party_cd;
	}
	public void setConvt_party_cd(String convt_party_cd) {
		this.convt_party_cd = convt_party_cd;
	}
	public Date getPrev_anchorage_dt() {
		return prev_anchorage_dt;
	}
	public void setPrev_anchorage_dt(Date prev_anchorage_dt) {
		this.prev_anchorage_dt = prev_anchorage_dt;
	}
	public String getGrt_mt() {
		return grt_mt;
	}
	public void setGrt_mt(String grt_mt) {
		this.grt_mt = grt_mt;
	}
	public String getReduced_grt_mt() {
		return reduced_grt_mt;
	}
	public void setReduced_grt_mt(String reduced_grt_mt) {
		this.reduced_grt_mt = reduced_grt_mt;
	}
	public String getAsst_reasst_flag() {
		return asst_reasst_flag;
	}
	public void setAsst_reasst_flag(String asst_reasst_flag) {
		this.asst_reasst_flag = asst_reasst_flag;
	}


	@OneToMany(mappedBy="vesselAssessmentEBean",cascade=CascadeType.ALL)
	private List<VesselAssessmentDetailEBean> vesselAssessmentDetailEBean;
	
   public List<VesselAssessmentDetailEBean> getVesselAssessmentDetailEBean() {
		return vesselAssessmentDetailEBean;
	}
	public void setVesselAssessmentDetailEBean(
			List<VesselAssessmentDetailEBean> vesselAssessmentDetailEBean) {
		this.vesselAssessmentDetailEBean = vesselAssessmentDetailEBean;
	}
	
	
	@Transient
	private String billing_mode_flag_desc,vesseltype,grt,nrt,loa,voyagestatus,anchoragedate,location,berthintype, 
	oustingvesselno,exemptioncode,conversiontype,exchangerate,svagent,imp_exp,cargodesc,ton, berthCode,ref_vssl_party_cd;
	
	
	public String getBerthCode() {
		return berthCode;
	}
	public void setBerthCode(String berthCode) {
		this.berthCode = berthCode;
	};
	
	
	public String getSvagent() {
		return svagent;
	}
	public void setSvagent(String svagent) {
		this.svagent = svagent;
	}
	public String getImp_exp() {
		return imp_exp;
	}
	public void setImp_exp(String imp_exp) {
		this.imp_exp = imp_exp;
	}
	public String getCargodesc() {
		return cargodesc;
	}
	public void setCargodesc(String cargodesc) {
		this.cargodesc = cargodesc;
	}
	public String getTon() {
		return ton;
	}
	public void setTon(String ton) {
		this.ton = ton;
	}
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
	
	
	
   public String getRef_vssl_party_cd() {
		return ref_vssl_party_cd;
	}
	public void setRef_vssl_party_cd(String ref_vssl_party_cd) {
		this.ref_vssl_party_cd = ref_vssl_party_cd;
	}


@Transient
   private String  bill_asst_dt_s,bill_endr_dt_s,cfs_dt_s,invoice_dt_s,transaction_dt_s,vessel_name,terms_condt_Details,agent,
   vesselType,mv_mt_flag,tripNo,voyageConvDt,agentConvDt,prevAgent,prev_anchorage_dt_s,convertAgent;
   
	
public String getConvertAgent() {
	return convertAgent;
}
public void setConvertAgent(String convertAgent) {
	this.convertAgent = convertAgent;
}
public String getTripNo() {
	return tripNo;
}
public void setTripNo(String tripNo) {
	this.tripNo = tripNo;
}
public String getVoyageConvDt() {
	return voyageConvDt;
}
public void setVoyageConvDt(String voyageConvDt) {
	this.voyageConvDt = voyageConvDt;
}
public String getAgentConvDt() {
	return agentConvDt;
}
public void setAgentConvDt(String agentConvDt) {
	this.agentConvDt = agentConvDt;
}
public String getPrevAgent() {
	return prevAgent;
}
public void setPrevAgent(String prevAgent) {
	this.prevAgent = prevAgent;
}
public String getPrev_anchorage_dt_s() {
	prev_anchorage_dt_s=ModelUtil.dateTimeYYYYToString(this.prev_anchorage_dt);
	return prev_anchorage_dt_s;
}
public void setPrev_anchorage_dt_s(String prev_anchorage_dt_s) {
	this.prev_anchorage_dt_s = prev_anchorage_dt_s;
	this.prev_anchorage_dt=ModelUtil.stringToDateTimeYYYY(prev_anchorage_dt_s);
}
	public String getVesselType() {
		return vesselType;
	}
	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}
	public String getMv_mt_flag() {
		return mv_mt_flag;
	}
	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	public String getAgent() {
	return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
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
	public String getBill_asst_dt_s() {
		bill_asst_dt_s=ModelUtil.dateTimeYYYYToString(this.bill_asst_dt);
		return bill_asst_dt_s;
	}
	public void setBill_asst_dt_s(String bill_asst_dt_s) {
		this.bill_asst_dt_s = bill_asst_dt_s;
		this.bill_asst_dt=ModelUtil.stringToDateTimeYYYY(bill_asst_dt_s);
	}
	
	public String getBill_endr_dt_s() {
		bill_endr_dt_s=ModelUtil.dateTimeYYYYToString(this.bill_endr_dt);
		return bill_endr_dt_s;
	}
	public void setBill_endr_dt_s(String bill_endr_dt_s) {
		this.bill_endr_dt_s = bill_endr_dt_s;
		this.bill_endr_dt=ModelUtil.stringToDateTimeYYYY(bill_endr_dt_s);
	}
	
	public String getCfs_dt_s() {
		cfs_dt_s=ModelUtil.dateTimeYYYYToString(this.cfs_dt);
		return cfs_dt_s;
	}
	public void setCfs_dt_s(String cfs_dt_s) {
		this.cfs_dt_s = cfs_dt_s;
		this.cfs_dt=ModelUtil.stringToDateTimeYYYY(cfs_dt_s);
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
	
	public String getBill_asst_no() {
		return bill_asst_no;
	}
	public void setBill_asst_no(String bill_asst_no) {
		this.bill_asst_no = bill_asst_no;
	}
	public Date getBill_asst_dt() {
		return bill_asst_dt;
	}
	public void setBill_asst_dt(Date bill_asst_dt) {
		this.bill_asst_dt = bill_asst_dt;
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
	public String getCfs_no() {
		return cfs_no;
	}
	public void setCfs_no(String cfs_no) {
		this.cfs_no = cfs_no;
	}
	public Date getCfs_dt() {
		return cfs_dt;
	}
	public void setCfs_dt(Date cfs_dt) {
		this.cfs_dt = cfs_dt;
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
