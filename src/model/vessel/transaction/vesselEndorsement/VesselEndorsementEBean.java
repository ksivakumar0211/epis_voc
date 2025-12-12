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
@Table(name="VS_TH_BILL_ENDR")
public class VesselEndorsementEBean implements IAuditEBean, Serializable{

	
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
	private String vessel_cancel;
	private String grt_mt;   
	private String reduced_grt_mt; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date prev_anchorage_dt;
	private String total_assessed_amt;
	private String addl_pay_amt;
	private String refund_amt;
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
	
	
	public String getVessel_cancel() {
		return vessel_cancel;
	}
	public void setVessel_cancel(String vessel_cancel) {
		this.vessel_cancel = vessel_cancel;
	}

	@OneToMany(mappedBy="vesselEndorsementEBean",cascade=CascadeType.ALL)
	private List<VesselEndorsementDetailEBean> vesselEndorsementDetailEBean;
	
   
	
	public List<VesselEndorsementDetailEBean> getVesselEndorsementDetailEBean() {
		return vesselEndorsementDetailEBean;
	}
	public void setVesselEndorsementDetailEBean(
			List<VesselEndorsementDetailEBean> vesselEndorsementDetailEBean) {
		this.vesselEndorsementDetailEBean = vesselEndorsementDetailEBean;
	}

	@Transient
	private String billing_mode_flag_desc,vesseltype,grt,nrt,loa,voyagestatus,anchoragedate,location,berthintype, 
	oustingvesselno,exemptioncode,conversiontype,exchangerate,svagent,imp_exp,cargodesc,ton,format,berthCode;
	
	
	public String getBerthCode() {
		return berthCode;
	}
	public void setBerthCode(String berthCode) {
		this.berthCode = berthCode;
	}
	public String getFormat() {
		return format;
	}
	public void setFormat(String format) {
		this.format = format;
	}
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
	
	@Transient
	 private String  ref_dt_s,bill_endr_dt_s,invoice_dt_s,vessel_name,terms_condt_Details,agent,mv_mt_flag,transaction_dt_s,servicekey,
	 tripNo,voyageConvDt,agentConvDt,prevAgent,prev_anchorage_dt_s,previousAgent,convertAgent;
	
	
	
	
	public String getConvertAgent() {
		return convertAgent;
	}
	public void setConvertAgent(String convertAgent) {
		this.convertAgent = convertAgent;
	}
	public String getPreviousAgent() {
		return previousAgent;
	}
	public void setPreviousAgent(String previousAgent) {
		this.previousAgent = previousAgent;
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
		return prev_anchorage_dt_s;
	}
	public void setPrev_anchorage_dt_s(String prev_anchorage_dt_s) {
		this.prev_anchorage_dt_s = prev_anchorage_dt_s;
	}

	public String getServicekey() {
		return servicekey;
	}
	public void setServicekey(String servicekey) {
		this.servicekey = servicekey;
	}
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
	
	public String getRefund_amt() {
		return refund_amt;
	}
	public void setRefund_amt(String refund_amt) {
		this.refund_amt = refund_amt;
	}
	public String getTotal_assessed_amt() {
		return total_assessed_amt;
	}
	public void setTotal_assessed_amt(String total_assessed_amt) {
		this.total_assessed_amt = total_assessed_amt;
	}

	public String getAddl_pay_amt() {
		return addl_pay_amt;
	}
	public void setAddl_pay_amt(String addl_pay_amt) {
		this.addl_pay_amt = addl_pay_amt;
	}

	@Transient
     private String	serv_req_id_Assessed,service_desc_Assessed,loc_cd_to_Assessed,berth_hire_hour_Assessed,
     rate_Assessed,basic_amt_Assessed,dredging_levy_Assessed,tanker_charge_Assessed,levy_amt_Assessed,cranage_charges_Assessed,
     addl_charges,tot_service_tax_Assessed,gross_amt_Assessed,asst_hour_calc_st_dt_s,asst_hour_calc_end_dt_s,ser_wise_ex_rate_Assessed;


	public String getServ_req_id_Assessed() {
		return serv_req_id_Assessed;
	}
	public void setServ_req_id_Assessed(String serv_req_id_Assessed) {
		this.serv_req_id_Assessed = serv_req_id_Assessed;
	}
	public String getService_desc_Assessed() {
		return service_desc_Assessed;
	}
	public void setService_desc_Assessed(String service_desc_Assessed) {
		this.service_desc_Assessed = service_desc_Assessed;
	}
	public String getLoc_cd_to_Assessed() {
		return loc_cd_to_Assessed;
	}
	public void setLoc_cd_to_Assessed(String loc_cd_to_Assessed) {
		this.loc_cd_to_Assessed = loc_cd_to_Assessed;
	}
	public String getBerth_hire_hour_Assessed() {
		return berth_hire_hour_Assessed;
	}
	public void setBerth_hire_hour_Assessed(String berth_hire_hour_Assessed) {
		this.berth_hire_hour_Assessed = berth_hire_hour_Assessed;
	}
	public String getRate_Assessed() {
		return rate_Assessed;
	}
	public void setRate_Assessed(String rate_Assessed) {
		this.rate_Assessed = rate_Assessed;
	}
	public String getBasic_amt_Assessed() {
		return basic_amt_Assessed;
	}
	public void setBasic_amt_Assessed(String basic_amt_Assessed) {
		this.basic_amt_Assessed = basic_amt_Assessed;
	}
	public String getDredging_levy_Assessed() {
		return dredging_levy_Assessed;
	}
	public void setDredging_levy_Assessed(String dredging_levy_Assessed) {
		this.dredging_levy_Assessed = dredging_levy_Assessed;
	}
	public String getLevy_amt_Assessed() {
		return levy_amt_Assessed;
	}
	public void setLevy_amt_Assessed(String levy_amt_Assessed) {
		this.levy_amt_Assessed = levy_amt_Assessed;
	}
	public String getTot_service_tax_Assessed() {
		return tot_service_tax_Assessed;
	}
	public void setTot_service_tax_Assessed(String tot_service_tax_Assessed) {
		this.tot_service_tax_Assessed = tot_service_tax_Assessed;
	}
	public String getGross_amt_Assessed() {
		return gross_amt_Assessed;
	}
	public void setGross_amt_Assessed(String gross_amt_Assessed) {
		this.gross_amt_Assessed = gross_amt_Assessed;
	}
	public String getTanker_charge_Assessed() {
		return tanker_charge_Assessed;
	}
	public void setTanker_charge_Assessed(String tanker_charge_Assessed) {
		this.tanker_charge_Assessed = tanker_charge_Assessed;
	}
	public String getCranage_charges_Assessed() {
		return cranage_charges_Assessed;
	}
	public void setCranage_charges_Assessed(String cranage_charges_Assessed) {
		this.cranage_charges_Assessed = cranage_charges_Assessed;
	}
	public String getAddl_charges() {
		return addl_charges;
	}
	public void setAddl_charges(String addl_charges) {
		this.addl_charges = addl_charges;
	}
	public String getAsst_hour_calc_st_dt_s() {
		return asst_hour_calc_st_dt_s;
	}
	public void setAsst_hour_calc_st_dt_s(String asst_hour_calc_st_dt_s) {
		this.asst_hour_calc_st_dt_s = asst_hour_calc_st_dt_s;
	}
	public String getAsst_hour_calc_end_dt_s() {
		return asst_hour_calc_end_dt_s;
	}
	public void setAsst_hour_calc_end_dt_s(String asst_hour_calc_end_dt_s) {
		this.asst_hour_calc_end_dt_s = asst_hour_calc_end_dt_s;
	}
	public String getSer_wise_ex_rate_Assessed() {
		return ser_wise_ex_rate_Assessed;
	}
	public void setSer_wise_ex_rate_Assessed(String ser_wise_ex_rate_Assessed) {
		this.ser_wise_ex_rate_Assessed = ser_wise_ex_rate_Assessed;
	}

	
	
	
//	@Transient
//	 private String	servReqIdAssess,rateAssess,billAmtAssess,servicetaxAssess,eduCessAssess,hEduCessAssess,grossAMTAssess;
//
//	public String getServReqIdAssess() {
//		return servReqIdAssess;
//	}
//	public void setServReqIdAssess(String servReqIdAssess) {
//		this.servReqIdAssess = servReqIdAssess;
//	}
//	public String getRateAssess() {
//		return rateAssess;
//	}
//	public void setRateAssess(String rateAssess) {
//		this.rateAssess = rateAssess;
//	}
//	public String getBillAmtAssess() {
//		return billAmtAssess;
//	}
//	public void setBillAmtAssess(String billAmtAssess) {
//		this.billAmtAssess = billAmtAssess;
//	}
//	public String getServicetaxAssess() {
//		return servicetaxAssess;
//	}
//	public void setServicetaxAssess(String servicetaxAssess) {
//		this.servicetaxAssess = servicetaxAssess;
//	}
//	public String getEduCessAssess() {
//		return eduCessAssess;
//	}
//	public void setEduCessAssess(String eduCessAssess) {
//		this.eduCessAssess = eduCessAssess;
//	}
//	public String getHEduCessAssess() {
//		return hEduCessAssess;
//	}
//	public void setHEduCessAssess(String hEduCessAssess) {
//		this.hEduCessAssess = hEduCessAssess;
//	}
//	public String getGrossAMTAssess() {
//		return grossAMTAssess;
//	}
//	public void setGrossAMTAssess(String grossAMTAssess) {
//		this.grossAMTAssess = grossAMTAssess;
//	}
//	public String gethEduCessAssess() {
//	return hEduCessAssess;
//}
//public void sethEduCessAssess(String hEduCessAssess) {
//	this.hEduCessAssess = hEduCessAssess;
//}
	
}
