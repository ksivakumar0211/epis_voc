package model.portOperation.transaction.rentalEndorsement;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.AllotmentOrderVacationVwEBean;
import model.view.PortAssessmentCargoContainerViewEBean;
import model.view.PortAssessmentLocationTypeViewEBean;
import model.view.PortAssessmentPaymentModeViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_RENTAL_ENDORSE")
public class RentalEndorseHeaderEBean implements IAuditEBean, Serializable{
	
		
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
	
	private String endorsement_amt;
	private String caution_deposit_amount;
	private String adjust_flag;
	
	/* New DB fields added by Soumita on 28.05.2013 */
	@Temporal(TemporalType.DATE)
	private Date vacation_date;
	@Transient private String vacation_date_s;
	private String vacation_status;
	private String remarks;
	/* Adding Ends : Soumita */
	
	/* Added by Soumita on 28.05.2013 as per spec sent on 28.05.2013*/
	@Transient private String vacationStatusDesc;
	@Transient private String allotment_order_date;
	@Transient private String rent_basis;
	@Transient private String category;
	@Transient private String import_export;
	@Transient private String area;
	@Transient private String advance_amt;
	@Transient private String rdn_to_be_raised;
	@Transient private String rdn_raised;
	@Transient private String rdn_paid;
	@Transient private String rdn_pending;
	@Transient private String plot;
	@Transient private String msg_file_name;
	/* Adding Ends : Soumita */
	
	@Transient private String rent_basis_desc;
	
	@Transient private String allotOrderNo;
	
	@Transient private String message_field;
	
	public String getEndorsement_amt() {
		return endorsement_amt;
	}
	public void setEndorsement_amt(String endorsement_amt) {
		this.endorsement_amt = endorsement_amt;
	}
	public String getCaution_deposit_amount() {
		return caution_deposit_amount;
	}
	public void setCaution_deposit_amount(String caution_deposit_amount) {
		this.caution_deposit_amount = caution_deposit_amount;
	}
	public String getAdjust_flag() {
		return adjust_flag;
	}
	public void setAdjust_flag(String adjust_flag) {
		this.adjust_flag = adjust_flag;
	}
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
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
		@OneToMany(mappedBy="rentalEndorseHeaderEBean",cascade=CascadeType.ALL)
		private List<RentalEndorseDetailEBean> actualDetailEBean;
				
	
		public List<RentalEndorseDetailEBean> getActualDetailEBean() {
		return actualDetailEBean;
		}
		public void setActualDetailEBean(
				List<RentalEndorseDetailEBean> actualDetailEBean) {
			this.actualDetailEBean = actualDetailEBean;
		}
		// Assessment Detail
		@OneToMany(mappedBy="rentalEndorseHeaderEBean",cascade=CascadeType.ALL)
	    private List<RentalAssessEndorseDetailEBean> assessmentDetailEBean;
		
		
		
		public List<RentalAssessEndorseDetailEBean> getAssessmentDetailEBean() {
			return assessmentDetailEBean;
		}
		public void setAssessmentDetailEBean(
				List<RentalAssessEndorseDetailEBean> assessmentDetailEBean) {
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
		
		@Transient
		private String adjustDesc;
		
		
		public String getAdjustDesc() {
			if(this.adjust_flag != null)
			{
				if(this.adjust_flag.equals("Y"))
					return "Yes";	
				else 
					if(this.adjust_flag.equals("N"))
						return "No";
					else
						return "...";
			}
			return adjustDesc;
		}
		public void setAdjustDesc(String adjustDesc) {
			this.adjustDesc = adjustDesc;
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
		@JoinColumn(name = "appl_no", insertable = false, updatable = false)
		private AllotmentOrderVacationVwEBean allotmentOrderVacationVw;
			
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "payment_mode", insertable = false, updatable = false)
		private PortAssessmentPaymentModeViewEBean payment;
		
//		@NotFound(action=NotFoundAction.IGNORE)
//		@OneToOne(fetch = FetchType.EAGER)
//		@JoinColumn(name = "appl_no", insertable = false, updatable = false)
//		private PortAssessmentApplicationNoViewEBean portAssmntApllNo;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "cargo_cont_type", insertable = false, updatable = false)
		private PortAssessmentCargoContainerViewEBean cargoContainerType;
		
		@NotFound(action=NotFoundAction.IGNORE)
		@OneToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "ref_refund_no", insertable = false, updatable = false)
		private CounterPaymentEBean invoice;
		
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
			if (this.allotmentOrderVacationVw != null)
			{
				return this.allotmentOrderVacationVw.getAgent_nm();
			}
			return agent_customer_name;
		}
		public void setAgent_customer_name(String agent_customer_name) {
			this.agent_customer_name = agent_customer_name;
		}
		public String getAppl_type_desc() {
			/*if (this.portAssmntApllNo != null)
			{
				return this.portAssmntApllNo.getAppl_type_desc();
			}*/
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
	/*public PortAssessmentApplicationNoViewEBean getPortAssmntApllNo() {
		return portAssmntApllNo;
	}
	public void setPortAssmntApllNo(
			PortAssessmentApplicationNoViewEBean portAssmntApllNo) {
		this.portAssmntApllNo = portAssmntApllNo;
	}*/
	public AllotmentOrderVacationVwEBean getAllotmentOrderVacationVw() {
		return allotmentOrderVacationVw;
	}
	public void setAllotmentOrderVacationVw(
			AllotmentOrderVacationVwEBean allotmentOrderVacationVw) {
		this.allotmentOrderVacationVw = allotmentOrderVacationVw;
	}
	public String getAllotOrderNo() {
		return allotOrderNo;
	}
	public void setAllotOrderNo(String allotOrderNo) {
		this.allotOrderNo = allotOrderNo;
	}
	public Date getVacation_date() {
		return vacation_date;
	}
	public void setVacation_date(Date vacation_date) {
		this.vacation_date = vacation_date;
	}
	public String getVacation_status() {
		return vacation_status;
	}
	public void setVacation_status(String vacation_status) {
		this.vacation_status = vacation_status;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getVacationStatusDesc() {
		if(this.vacation_status != null)
		{
			if(this.vacation_status.equals(" "))
				return "Occupied";
			else
				return "Vacant";
		}
		return vacationStatusDesc;
	}
	public void setVacationStatusDesc(String vacationStatusDesc) {
		this.vacationStatusDesc = vacationStatusDesc;
	}
	public String getAllotment_order_date() {
		if (this.allotmentOrderVacationVw != null)
		{
			return this.allotmentOrderVacationVw.getAllotment_order_date_s();
		}
		return allotment_order_date;
	}
	public void setAllotment_order_date(String allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	public String getRent_basis() {
		return rent_basis;
	}
	public void setRent_basis(String rent_basis) {
		this.rent_basis = rent_basis;
	}
	public String getCategory() {
		if (this.allotmentOrderVacationVw != null)
		{
			return this.allotmentOrderVacationVw.getWarehouse_type_desc();
		}
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getImport_export() {
		if (this.allotmentOrderVacationVw != null)
		{
			return this.allotmentOrderVacationVw.getImp_exp_flag();
		}
		return import_export;
	}
	public void setImport_export(String import_export) {
		this.import_export = import_export;
	}
	public String getArea() {
		if (this.allotmentOrderVacationVw != null)
		{
			return this.allotmentOrderVacationVw.getArea();
		}
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public String getAdvance_amt() {
		if (this.allotmentOrderVacationVw != null)
		{
			return this.allotmentOrderVacationVw.getAdvance_amt();
		}
		return advance_amt;
	}
	public void setAdvance_amt(String advance_amt) {
		this.advance_amt = advance_amt;
	}
	public String getVacation_date_s() {
		vacation_date_s=ModelUtil.dateYYYYToString(this.vacation_date);
		return vacation_date_s;
	}
	public void setVacation_date_s(String vacation_date_s) {
		this.vacation_date_s = vacation_date_s;
		this.vacation_date=ModelUtil.stringToDateYYYY(this.vacation_date_s);
	}
	public String getRdn_to_be_raised() {
		return rdn_to_be_raised;
	}
	public void setRdn_to_be_raised(String rdn_to_be_raised) {
		this.rdn_to_be_raised = rdn_to_be_raised;
	}
	public String getRdn_raised() {
		return rdn_raised;
	}
	public void setRdn_raised(String rdn_raised) {
		this.rdn_raised = rdn_raised;
	}
	public String getRdn_paid() {
		return rdn_paid;
	}
	public void setRdn_paid(String rdn_paid) {
		this.rdn_paid = rdn_paid;
	}
	public String getRdn_pending() {
		return rdn_pending;
	}
	public void setRdn_pending(String rdn_pending) {
		this.rdn_pending = rdn_pending;
	}
	public String getPlot() {
		if (this.allotmentOrderVacationVw != null)
		{
			return this.allotmentOrderVacationVw.getPlot();
		}
		return plot;
	}
	public void setPlot(String plot) {
		this.plot = plot;
	}
	
	public CounterPaymentEBean getInvoice() {
		return invoice;
	}
	public void setInvoice(CounterPaymentEBean invoice) {
		this.invoice = invoice;
	}
	public String getMsg_file_name() {
		return msg_file_name;
	}
	public void setMsg_file_name(String msg_file_name) {
		this.msg_file_name = msg_file_name;
	}
	public String getRent_basis_desc() {
		return rent_basis_desc;
	}
	public void setRent_basis_desc(String rent_basis_desc) {
		this.rent_basis_desc = rent_basis_desc;
	}
	public String getMessage_field() {
		return message_field;
	}
	public void setMessage_field(String message_field) {
		this.message_field = message_field;
	}
	
	
	
}
