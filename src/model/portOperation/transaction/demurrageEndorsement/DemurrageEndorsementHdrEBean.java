package model.portOperation.transaction.demurrageEndorsement;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortAssessmentApplicationNoViewEBean;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_DEMU_ENDORSEMENT")
public class DemurrageEndorsementHdrEBean  implements IAuditEBean, Serializable{
	
		
	private static final long serialVersionUID = 1L;
	
	@Id private String ref_endorsement_no; 
	
	@Temporal(TemporalType.DATE)
	private Date ref_endorsement_date; 
	@Transient String ref_endorsement_date_s; 
	
	private String ref_assessment_no;	
	private String ref_refund_no;
	
	@Temporal(TemporalType.DATE)
	private Date ref_refund_date; 
	@Transient String ref_refund_date_s;
	
	private String vcn;
	private String vessel_no;	
	private String vessel_name;
	private String appl_name;	
	@Transient private String applNameDesc;
	
	private String appl_no;
	private String appl_type;	
	@Transient private String appl_type_desc;
	
	private String location_type;
	@Transient private String location_type_name;
	
	private String cargo_cont_type;
	@Transient private String cargo_cont_type_name;
	
	private String bill_no;
	private String ref_assess_amt;	
	private String ref_assess_st;
	private String ref_assess_edu_cess;	
	private String ref_assess_h_edu_cess;
	private String ref_assess_tds;	
	private String ref_assess_tot_amt;
	private String ref_assess_dd_cash_chq_flg;
	@Transient private String ddCashChequeDesc;
	
	private String ref_assess_inst_no;	
	@Temporal(TemporalType.DATE)
	private Date ref_assess_inst_date; 
	@Transient private String ref_assess_inst_date_s;
	
		
	private String ref_actual_amt;
	private String ref_actual_st;	
	private String ref_actual_edu_cess;
	private String ref_actual_h_edu_cess;	
	private String ref_actual_tds;
	private String ref_actual_tot_amt;	
	private String ref_actual_dd_cash_chq_flg;
	@Transient private String actDdCashChequeDesc;
	
	private String ref_actual_inst_no;		
	@Temporal(TemporalType.DATE)
	private Date ref_actual_inst_date; 
	@Transient private String ref_actual_inst_date_s;
	
		
	private String ref_refund_amt;
	private String ref_refund_st;	
	private String ref_refund_edu_cess;
	private String ref_refund_h_edu_cess;	
	private String ref_refund_tds;
	private String ref_refund_tot_amt;	
	private String ref_refund_dd_cash_chq_flg;
	@Transient private String rfndDdCashChequeDesc;
	
	private String ref_refund_inst_no;		
	@Temporal(TemporalType.DATE)
	private Date ref_refund_inst_date; 
	@Transient private String ref_refund_inst_date_s;
	
	private String payment_mode;
	@Transient private String payment_mode_desc;
	
	private String agent_customer_id;	
	@Transient private String agent_customer_name;
	
	private String bill_to_party_id;
	@Transient private String bill_to_party_name;
	
	private String service_code;	
	@Transient private String service_code_name;
	
	private String sub_service_code;
	private String gl_code;	
	private String type_of_transaction;
	private String zone_id;		
	private String status_flag;	
	private String payment_flag;
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
//	private String demand_note_id;			//New field added on 26.01.2013 by Prosenjit.
	
	/* Added by Soumita on 03.07.2013 as per CARGO_PRE_UAT_observations */
	@Transient private String cargo_desc;
	@Transient private String filed_quantity;
	@Transient private String quantity_uom;
	@Transient private String free_period;
	/* Adding Ends : Soumita */ 
	
	/** Date-string field type cast. **/
	public String getRef_endorsement_date_s() {
		return ModelUtil.dateYYYYToString(this.ref_endorsement_date);		
	}
	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
		this.ref_endorsement_date_s = ref_endorsement_date_s;
		this.ref_endorsement_date = ModelUtil.stringToDateYYYY(ref_endorsement_date_s);			
	}
	
	public String getRef_refund_date_s() {
		return ModelUtil.dateYYYYToString(this.ref_refund_date);		
	}
	public void setRef_refund_date_s(String ref_refund_date_s) {
		this.ref_refund_date_s = ref_refund_date_s;
		this.ref_refund_date = ModelUtil.stringToDateYYYY(ref_refund_date_s);	
	}
	
	public String getRef_assess_inst_date_s() {
		return ModelUtil.dateYYYYToString(this.ref_assess_inst_date);		
	}
	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
		this.ref_assess_inst_date = ModelUtil.stringToDateYYYY(ref_assess_inst_date_s);	
	}
	
	public String getRef_actual_inst_date_s() {
		return ModelUtil.dateYYYYToString(this.ref_actual_inst_date);		
	}
	public void setRef_actual_inst_date_s(String ref_actual_inst_date_s) {
		this.ref_actual_inst_date_s = ref_actual_inst_date_s;
		this.ref_actual_inst_date = ModelUtil.stringToDateYYYY(ref_actual_inst_date_s);	
	}
	
	public String getRef_refund_inst_date_s() {
		return ModelUtil.dateYYYYToString(this.ref_refund_inst_date);		
	}
	public void setRef_refund_inst_date_s(String ref_refund_inst_date_s) {
		this.ref_refund_inst_date_s = ref_refund_inst_date_s;
		this.ref_refund_inst_date = ModelUtil.stringToDateYYYY(ref_refund_inst_date_s);	
	}
	/** end of Date-string field type cast. **/
	
	/* *****************************************
	 * Detail Part Mapping Start
	 * *****************************************/
		// Actual Detail
		@OneToMany(mappedBy="demrgEndorsHeaderEBean",cascade=CascadeType.ALL)
		private List<DemurrageEndorsementActualDtlEBean> actualDetailEBean;
				
		public List<DemurrageEndorsementActualDtlEBean> getActualDetailEBean() {
			return actualDetailEBean;
		}
		public void setActualDetailEBean(
				List<DemurrageEndorsementActualDtlEBean> actualDetailEBean) {
			this.actualDetailEBean = actualDetailEBean;
		}
		
		
		// Assessment Detail
		@OneToMany(mappedBy="assesmntHeaderEBean",cascade=CascadeType.ALL)
	    private List<DemurrageEndorsementAssessDtlEBean> assessmentDetailEBean;
		
		public List<DemurrageEndorsementAssessDtlEBean> getAssessmentDetailEBean() {
			return assessmentDetailEBean;
		}
		public void setAssessmentDetailEBean(
				List<DemurrageEndorsementAssessDtlEBean> assessmentDetailEBean) {
			this.assessmentDetailEBean = assessmentDetailEBean;
		}
		
	/* *******************************************
	 * Detail Part Mapping End
	 * *******************************************/
	/** Get-set of Drop down. **/
		@Transient
		private String statusDesc;
		
		public String getStatusDesc() {
			if(this.status_flag != null)
			{
				if(this.status_flag.equals("D"))
					return "Draft";	
				else 
					if(this.status_flag.equals("S"))
						return "Submit";
					else
						return "...";
			}
			return statusDesc;
		}

		public void setStatusDesc(String statusDesc) {
			this.statusDesc = statusDesc;
		}
		
		public String getDdCashChequeDesc() {
			if(this.ref_assess_dd_cash_chq_flg != null)
			{
				if(this.ref_assess_dd_cash_chq_flg.equals("D"))
					return "DD";	
				else 
					if(this.ref_assess_dd_cash_chq_flg.equals("C"))
						return "Cash";
					else
						if(this.ref_assess_dd_cash_chq_flg.equals("Q"))
							return "Cheque";	
						else 
							return "...";
			}
			return ddCashChequeDesc;
		}

		public void setDdCashChequeDesc(String ddCashChequeDesc) {
			this.ddCashChequeDesc = ddCashChequeDesc;
		}
		
		public String getActDdCashChequeDesc() {
			if(this.ref_actual_dd_cash_chq_flg != null)
			{
				if(this.ref_actual_dd_cash_chq_flg.equals("D"))
					return "DD";	
				else 
					if(this.ref_actual_dd_cash_chq_flg.equals("C"))
						return "Cash";
					else
						if(this.ref_actual_dd_cash_chq_flg.equals("Q"))
							return "Cheque";	
						else 
							return "...";
			}
			return actDdCashChequeDesc;
		}

		public void setActDdCashChequeDesc(String actDdCashChequeDesc) {
			this.actDdCashChequeDesc = actDdCashChequeDesc;
		}
		
		public String getRfndDdCashChequeDesc() {
			if(this.ref_refund_dd_cash_chq_flg != null)
			{
				if(this.ref_refund_dd_cash_chq_flg.equals("D"))
					return "DD";	
				else 
					if(this.ref_refund_dd_cash_chq_flg.equals("C"))
						return "Cash";
					else
						if(this.ref_refund_dd_cash_chq_flg.equals("Q"))
							return "Cheque";	
						else 
							return "...";
			}
			return rfndDdCashChequeDesc;
		}

		public void setRfndDdCashChequeDesc(String rfndDdCashChequeDesc) {
			this.rfndDdCashChequeDesc = rfndDdCashChequeDesc;
		}
		
	/** end of Get-set of Drop down. **/
		
	/* One-to-one mapping. */
//		@NotFound(action=NotFoundAction.IGNORE)
//		@OneToOne(fetch = FetchType.EAGER)
//		@JoinColumn(name = "agent_customer_id", insertable = false, updatable = false)
//		private AgentRegistrationEBean agentCustomer;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "bill_to_party_id", insertable = false, updatable = false)
		private AgentRegistrationEBean billToParty;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "location_type", insertable = false, updatable = false)
		private PortAssessmentLocationTypeViewEBean locationType;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "cargo_cont_type", insertable = false, updatable = false)
		private PortAssessmentCargoContainerViewEBean cargoContainerType;
			
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "payment_mode", insertable = false, updatable = false)
		private PortAssessmentPaymentModeViewEBean payment;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "appl_no", insertable = false, updatable = false)
		private PortAssessmentApplicationNoViewEBean portAssmntApllNo;
		
	/* One-to-one mapping end. */
		
	///// getter-setter of the Transient fields. /////
		public String getBill_to_party_name() {
			if (this.billToParty != null)
			{
				return this.billToParty.getAgent_nm();
			}
			return bill_to_party_name;
		}
		public void setBill_to_party_name(String bill_to_party_name) {
			this.bill_to_party_name = bill_to_party_name;
		}
	//----------------------------
		public String getLocation_type_name() {
			if (this.locationType != null)
			{
				return this.locationType.getDescript();
			}
			return location_type_name;
		}
		public void setLocation_type_name(String location_type_name) {
			this.location_type_name = location_type_name;
		}
	//-----------------------------
		public String getCargo_cont_type_name() {
			if (this.cargoContainerType != null)
			{
				return this.cargoContainerType.getDescript();
			}
			return cargo_cont_type_name;
		}
		public void setCargo_cont_type_name(String cargo_cont_type_name) {
			this.cargo_cont_type_name = cargo_cont_type_name;
		}
	//-------------------------------
		public String getPayment_mode_desc() {
			if (this.payment != null)
			{
				return this.payment.getDescript();
			}
			return payment_mode_desc;
		}
		public void setPayment_mode_desc(String payment_mode_desc) {
			this.payment_mode_desc = payment_mode_desc;
		}
	//-------------------------------
		public String getAgent_customer_name() {
			if (this.portAssmntApllNo != null)
			{
				return this.portAssmntApllNo.getParty_name();
			}
			return agent_customer_name;
		}
		public void setAgent_customer_name(String agent_customer_name) {
			this.agent_customer_name = agent_customer_name;
		}
		public String getAppl_type_desc() {
			if (this.portAssmntApllNo != null)
			{
				return this.portAssmntApllNo.getAppl_type_desc();
			}
			return appl_type_desc;
		}
		public void setAppl_type_desc(String appl_type_desc) {
			this.appl_type_desc = appl_type_desc;
		}
		
		
	///// End of getter-setter of the Transient fields. /////
	
	
	/** Get-set methods for db fields. **/
	public String getRef_endorsement_no() {
		return ref_endorsement_no;
	}
	public void setRef_endorsement_no(String ref_endorsement_no) {
		this.ref_endorsement_no = ref_endorsement_no;
	}
	public Date getRef_endorsement_date() {
		return ref_endorsement_date;
	}
	public void setRef_endorsement_date(Date ref_endorsement_date) {
		this.ref_endorsement_date = ref_endorsement_date;
	}
//	public String getRef_endorsement_date_s() {
//		return ref_endorsement_date_s;
//	}
//	public void setRef_endorsement_date_s(String ref_endorsement_date_s) {
//		this.ref_endorsement_date_s = ref_endorsement_date_s;
//	}
	public String getRef_assessment_no() {
		return ref_assessment_no;
	}
	public void setRef_assessment_no(String ref_assessment_no) {
		this.ref_assessment_no = ref_assessment_no;
	}
	public String getRef_refund_no() {
		return ref_refund_no;
	}
	public void setRef_refund_no(String ref_refund_no) {
		this.ref_refund_no = ref_refund_no;
	}
	public Date getRef_refund_date() {
		return ref_refund_date;
	}
	public void setRef_refund_date(Date ref_refund_date) {
		this.ref_refund_date = ref_refund_date;
	}
//	public String getRef_refund_date_s() {
//		return ref_refund_date_s;
//	}
//	public void setRef_refund_date_s(String ref_refund_date_s) {
//		this.ref_refund_date_s = ref_refund_date_s;
//	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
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
	public String getAppl_name() {
		return appl_name;
	}
	public void setAppl_name(String appl_name) {
		this.appl_name = appl_name;
	}
	public String getAppl_no() {
		return appl_no;
	}
	public void setAppl_no(String appl_no) {
		this.appl_no = appl_no;
	}
	public String getAppl_type() {
		return appl_type;
	}
	public void setAppl_type(String appl_type) {
		this.appl_type = appl_type;
	}
	public String getLocation_type() {
		return location_type;
	}
	public void setLocation_type(String location_type) {
		this.location_type = location_type;
	}
	public String getCargo_cont_type() {
		return cargo_cont_type;
	}
	public void setCargo_cont_type(String cargo_cont_type) {
		this.cargo_cont_type = cargo_cont_type;
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public String getRef_assess_amt() {
		return ref_assess_amt;
	}
	public void setRef_assess_amt(String ref_assess_amt) {
		this.ref_assess_amt = ref_assess_amt;
	}
	public String getRef_assess_st() {
		return ref_assess_st;
	}
	public void setRef_assess_st(String ref_assess_st) {
		this.ref_assess_st = ref_assess_st;
	}
	public String getRef_assess_edu_cess() {
		return ref_assess_edu_cess;
	}
	public void setRef_assess_edu_cess(String ref_assess_edu_cess) {
		this.ref_assess_edu_cess = ref_assess_edu_cess;
	}
	public String getRef_assess_h_edu_cess() {
		return ref_assess_h_edu_cess;
	}
	public void setRef_assess_h_edu_cess(String ref_assess_h_edu_cess) {
		this.ref_assess_h_edu_cess = ref_assess_h_edu_cess;
	}
	public String getRef_assess_tds() {
		return ref_assess_tds;
	}
	public void setRef_assess_tds(String ref_assess_tds) {
		this.ref_assess_tds = ref_assess_tds;
	}
	public String getRef_assess_tot_amt() {
		return ref_assess_tot_amt;
	}
	public void setRef_assess_tot_amt(String ref_assess_tot_amt) {
		this.ref_assess_tot_amt = ref_assess_tot_amt;
	}
	public String getRef_assess_dd_cash_chq_flg() {
		return ref_assess_dd_cash_chq_flg;
	}
	public void setRef_assess_dd_cash_chq_flg(String ref_assess_dd_cash_chq_flg) {
		this.ref_assess_dd_cash_chq_flg = ref_assess_dd_cash_chq_flg;
	}
	public String getRef_assess_inst_no() {
		return ref_assess_inst_no;
	}
	public void setRef_assess_inst_no(String ref_assess_inst_no) {
		this.ref_assess_inst_no = ref_assess_inst_no;
	}
	public Date getRef_assess_inst_date() {
		return ref_assess_inst_date;
	}
	public void setRef_assess_inst_date(Date ref_assess_inst_date) {
		this.ref_assess_inst_date = ref_assess_inst_date;
	}
//	public String getRef_assess_inst_date_s() {
//		return ref_assess_inst_date_s;
//	}
//	public void setRef_assess_inst_date_s(String ref_assess_inst_date_s) {
//		this.ref_assess_inst_date_s = ref_assess_inst_date_s;
//	}
	public String getRef_actual_amt() {
		return ref_actual_amt;
	}
	public void setRef_actual_amt(String ref_actual_amt) {
		this.ref_actual_amt = ref_actual_amt;
	}
	public String getRef_actual_st() {
		return ref_actual_st;
	}
	public void setRef_actual_st(String ref_actual_st) {
		this.ref_actual_st = ref_actual_st;
	}
	public String getRef_actual_edu_cess() {
		return ref_actual_edu_cess;
	}
	public void setRef_actual_edu_cess(String ref_actual_edu_cess) {
		this.ref_actual_edu_cess = ref_actual_edu_cess;
	}
	public String getRef_actual_h_edu_cess() {
		return ref_actual_h_edu_cess;
	}
	public void setRef_actual_h_edu_cess(String ref_actual_h_edu_cess) {
		this.ref_actual_h_edu_cess = ref_actual_h_edu_cess;
	}
	public String getRef_actual_tds() {
		return ref_actual_tds;
	}
	public void setRef_actual_tds(String ref_actual_tds) {
		this.ref_actual_tds = ref_actual_tds;
	}
	public String getRef_actual_tot_amt() {
		return ref_actual_tot_amt;
	}
	public void setRef_actual_tot_amt(String ref_actual_tot_amt) {
		this.ref_actual_tot_amt = ref_actual_tot_amt;
	}
	public String getRef_actual_dd_cash_chq_flg() {
		return ref_actual_dd_cash_chq_flg;
	}
	public void setRef_actual_dd_cash_chq_flg(String ref_actual_dd_cash_chq_flg) {
		this.ref_actual_dd_cash_chq_flg = ref_actual_dd_cash_chq_flg;
	}
	public String getRef_actual_inst_no() {
		return ref_actual_inst_no;
	}
	public void setRef_actual_inst_no(String ref_actual_inst_no) {
		this.ref_actual_inst_no = ref_actual_inst_no;
	}
	public Date getRef_actual_inst_date() {
		return ref_actual_inst_date;
	}
	public void setRef_actual_inst_date(Date ref_actual_inst_date) {
		this.ref_actual_inst_date = ref_actual_inst_date;
	}
//	public String getRef_actual_inst_date_s() {
//		return ref_actual_inst_date_s;
//	}
//	public void setRef_actual_inst_date_s(String ref_actual_inst_date_s) {
//		this.ref_actual_inst_date_s = ref_actual_inst_date_s;
//	}
	public String getRef_refund_amt() {
		return ref_refund_amt;
	}
	public void setRef_refund_amt(String ref_refund_amt) {
		this.ref_refund_amt = ref_refund_amt;
	}
	public String getRef_refund_st() {
		return ref_refund_st;
	}
	public void setRef_refund_st(String ref_refund_st) {
		this.ref_refund_st = ref_refund_st;
	}
	public String getRef_refund_edu_cess() {
		return ref_refund_edu_cess;
	}
	public void setRef_refund_edu_cess(String ref_refund_edu_cess) {
		this.ref_refund_edu_cess = ref_refund_edu_cess;
	}
	public String getRef_refund_h_edu_cess() {
		return ref_refund_h_edu_cess;
	}
	public void setRef_refund_h_edu_cess(String ref_refund_h_edu_cess) {
		this.ref_refund_h_edu_cess = ref_refund_h_edu_cess;
	}
	public String getRef_refund_tds() {
		return ref_refund_tds;
	}
	public void setRef_refund_tds(String ref_refund_tds) {
		this.ref_refund_tds = ref_refund_tds;
	}
	public String getRef_refund_tot_amt() {
		return ref_refund_tot_amt;
	}
	public void setRef_refund_tot_amt(String ref_refund_tot_amt) {
		this.ref_refund_tot_amt = ref_refund_tot_amt;
	}
	public String getRef_refund_dd_cash_chq_flg() {
		return ref_refund_dd_cash_chq_flg;
	}
	public void setRef_refund_dd_cash_chq_flg(String ref_refund_dd_cash_chq_flg) {
		this.ref_refund_dd_cash_chq_flg = ref_refund_dd_cash_chq_flg;
	}
	public String getRef_refund_inst_no() {
		return ref_refund_inst_no;
	}
	public void setRef_refund_inst_no(String ref_refund_inst_no) {
		this.ref_refund_inst_no = ref_refund_inst_no;
	}
	public Date getRef_refund_inst_date() {
		return ref_refund_inst_date;
	}
	public void setRef_refund_inst_date(Date ref_refund_inst_date) {
		this.ref_refund_inst_date = ref_refund_inst_date;
	}
//	public String getRef_refund_inst_date_s() {
//		return ref_refund_inst_date_s;
//	}
//	public void setRef_refund_inst_date_s(String ref_refund_inst_date_s) {
//		this.ref_refund_inst_date_s = ref_refund_inst_date_s;
//	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getAgent_customer_id() {
		return agent_customer_id;
	}
	public void setAgent_customer_id(String agent_customer_id) {
		this.agent_customer_id = agent_customer_id;
	}
	public String getBill_to_party_id() {
		return bill_to_party_id;
	}
	public void setBill_to_party_id(String bill_to_party_id) {
		this.bill_to_party_id = bill_to_party_id;
	}
	public String getService_code() {
		return service_code;
	}
	public void setService_code(String service_code) {
		this.service_code = service_code;
	}
	public String getSub_service_code() {
		return sub_service_code;
	}
	public void setSub_service_code(String sub_service_code) {
		this.sub_service_code = sub_service_code;
	}
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getType_of_transaction() {
		return type_of_transaction;
	}
	public void setType_of_transaction(String type_of_transaction) {
		this.type_of_transaction = type_of_transaction;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getPayment_flag() {
		return payment_flag;
	}
	public void setPayment_flag(String payment_flag) {
		this.payment_flag = payment_flag;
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
	public String getService_code_name() {
		return service_code_name;
	}
	public void setService_code_name(String service_code_name) {
		this.service_code_name = service_code_name;
	}
//	public String getAppl_type_desc() {
//		return appl_type_desc;
//	}
//	public void setAppl_type_desc(String appl_type_desc) {
//		this.appl_type_desc = appl_type_desc;
//	}
	public String getApplNameDesc() {
		if(this.appl_name != null)
		{
			if(this.appl_name.equals("IA_EA"))
				return "Import/Export Application";
			else
				return "...";
		}
		return applNameDesc;
	}
	public void setApplNameDesc(String applNameDesc) {
		this.applNameDesc = applNameDesc;
	}
	public AgentRegistrationEBean getBillToParty() {
		return billToParty;
	}
	public void setBillToParty(AgentRegistrationEBean billToParty) {
		this.billToParty = billToParty;
	}
	public PortAssessmentLocationTypeViewEBean getLocationType() {
		return locationType;
	}
	public void setLocationType(PortAssessmentLocationTypeViewEBean locationType) {
		this.locationType = locationType;
	}
	public PortAssessmentCargoContainerViewEBean getCargoContainerType() {
		return cargoContainerType;
	}
	public void setCargoContainerType(
			PortAssessmentCargoContainerViewEBean cargoContainerType) {
		this.cargoContainerType = cargoContainerType;
	}
	public PortAssessmentPaymentModeViewEBean getPayment() {
		return payment;
	}
	public void setPayment(PortAssessmentPaymentModeViewEBean payment) {
		this.payment = payment;
	}
	public PortAssessmentApplicationNoViewEBean getPortAssmntApllNo() {
		return portAssmntApllNo;
	}
	public void setPortAssmntApllNo(
			PortAssessmentApplicationNoViewEBean portAssmntApllNo) {
		this.portAssmntApllNo = portAssmntApllNo;
	}
	public String getCargo_desc() {
		if (this.portAssmntApllNo != null)
		{
			return this.portAssmntApllNo.getCargo_desc();
		}
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getFiled_quantity() {
		if (this.portAssmntApllNo != null)
		{
			return this.portAssmntApllNo.getFiled_quantity();
		}
		return filed_quantity;
	}
	public void setFiled_quantity(String filed_quantity) {
		this.filed_quantity = filed_quantity;
	}
	public String getQuantity_uom() {
		if (this.portAssmntApllNo != null)
		{
			return this.portAssmntApllNo.getQuantity_uom();
		}
		return quantity_uom;
	}
	public void setQuantity_uom(String quantity_uom) {
		this.quantity_uom = quantity_uom;
	}
	public String getFree_period() {
		if (this.portAssmntApllNo != null)
		{
			return this.portAssmntApllNo.getFree_period();
		}
		return free_period;
	}
	public void setFree_period(String free_period) {
		this.free_period = free_period;
	}
	
	
	
}
