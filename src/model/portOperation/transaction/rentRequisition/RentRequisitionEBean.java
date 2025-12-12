/*********************************************************************
*
* File Name:				RentRequisitionEBean.java
* Date of Creation:		    04-JUN-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.transaction.rentRequisition;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.vehicleTypeMaster.VSMUOMVWEBean;
import model.portOperation.transaction.allotmentOrderGeneration.AllotmentOrderGenerationEBean;
import model.portOperation.transaction.allotmentOrderGeneration.GroundAllotmentViewEBean;
import model.portOperation.transaction.allotmentOrderGeneration.RentRequisitionViewForAllotmentEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(RentRequisitionPK.class)
@Table(name="PO_T_RENT_REQ_TR")
public class RentRequisitionEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id	private String rent_req_document_no;
	@Id private String rent_req_amend_no;
	private String application_no;
	
	@Temporal(TemporalType.DATE)private Date application_date;//Date
	@Transient private String application_date_s;
	
	private String applicant_name;
	private String party_code;//LOV74
	private String company_name;
	private String licence_no;
	
	// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : starts //
	
	@Transient private String OpenClosedFlag;
	@Transient private String OpenClosedFlagDesc;
	@Transient private String advance_amount;
	@Transient private String w_val;
	@Transient private String m_val;
	private String agent_category;
	
	//added By Nivedita
	@Transient private String activity_flag;
	@Transient private String message;
	//added By Nivedita
	
	private String rate;
	private String ground_location_code;
	@Transient private String groundLocDesc;
	
	/* Added by Soumita on 24.06.2013 as instructed by Subhabrata Da */
	@Transient private String rent_basis_desc;
	@Transient private String multi_fact;
	/* Adding Ends : Soumita */
	
	/* Added by Soumita on 30.07.2013 as instructed by Subhabrata Da */
	@Transient private String min_rate;
	@Transient private String rateUom;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
    @JoinColumns(
			  {
			 	@JoinColumn(name="location_code",referencedColumnName="location_cd",insertable=false, updatable=false),
			 	@JoinColumn(name="rent_basis",referencedColumnName="rent_basis_cd",insertable=false, updatable=false)
			  }
			)
	private LandTypeViewEBean landTypeVwEBean;
	
	//Added by Soumita on 31.03.2013 as instructed by Subhabrata da //
	@Transient private String rent_basis_cd;
	//@Transient private String rentBasis;
	// Soumita : Adding Ends //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "party_code", referencedColumnName = "party_cd", insertable = false, updatable = false)
	@ManyToOne private AgentRegistrationEBean agent;
	
	@Transient private String agent_name;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "position_id", referencedColumnName = "position_id", insertable = false, updatable = false)
	@ManyToOne private GroundAllotmentViewEBean groundAllotment;
		
	// Priyanka Added as per instruction of subhabrata da @ 21.03.2013 : ends //
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "rent_req_document_no", referencedColumnName = "request_no", insertable = false, updatable = false)
	@ManyToOne private RentRequisitionViewForAllotmentEBean reqView;
	
//	@Temporal(TemporalType.DATE)private Date rent_start_date;//Date
//	@Transient private String rent_start_date_s;
	@Temporal(TemporalType.DATE)private Date rent_end_date;//Date
	@Transient private String rent_end_date_s;
	
	private String no_of_periods;
	private String service_cd;//LOV75
	private String location_code;//LOV79
	private String cargo_type_code;//LOV78
	private String cargo_code;//LOV77
	private String quantity;
	private String uom;//LOV76
	private String package_type_code;//LOV182
	private String dangerous_category_type;
	@Transient private String dangerousCategoryTypeDesc;
	private String fresh_allotment;
	@Transient private String freshAllotmentDesc;
	private String previous_allotment_number;
	private String zone_id;
	private String status_flag;
	@Transient private String statusFlagDesc;
	private String routed_to;//LOV82
	private String feedback;
	private String approval_rejection_flag;
	private String rejection_reason;
	private String remarks;
	private String rent_start_date;
	@Transient private String rate_uom;
	@Temporal(TemporalType.TIMESTAMP)private Date approval_rejection_date;//Date
	
	private String approval_rejection_by;
	private String allotment_order_no;
	
	@Temporal(TemporalType.DATE)private Date allotment_order_date;//Date
	@Transient private String allotment_order_date_s;

	private String assessment_number;
	
	@Temporal(TemporalType.TIMESTAMP)private Date assessment_date;//Date
	
	private String vacation_flag;
	
	@Temporal(TemporalType.TIMESTAMP)private Date created_on;//Date
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)private Date modified_on;//Date
	
	private String modified_by;
	private String rent_amt;
	private String vcn;//LOV 183
	
	/** Added By Soumita on 18.12.2012 **/
	private String caution_deposit_opbal;
	private String caution_deposit_clbal;
	
	//New fields added on 23.01.2013/25.01.2013 by Prosenjit as instructed by Subhabrata da.
	private String rent_basis;
	@Transient private String rentBasisDesc;
	
	private String payment_mode;
	@Transient private String paymentModeDesc;
	
	private String dd_chq_csh_flag;
	@Transient private String ddChqCshFlagDesc;
	
	private String instrument_no;
	@Transient private String instrument_no_desc;
	
	@Temporal(TemporalType.DATE)
	private Date instrument_date;
	@Transient private String instrument_date_s;
	@Transient private String instrument_date_s_desc;
	//End of addition on 23.01.2013/25.01.2013 by Prosenjit as instructed by Subhabrata da.
	private String requested_area;
	private String cargo_qty_mt;
	
	/* New DB fields added by Soumita on 26.06.2013 as instructed by Subhabrata Da */
	private String bay_from;
	private String bay_to;
	/* Adding Ends : Soumita */
	
	@Transient private String ground_category;
	@Transient private String unit_length;
	@Transient private String unit_width;
	@Transient private String max_bay;
	
	
	@Transient private String base_rate;
	private String position_id; // Added by Soumita on 29.03.2013 as instructed by Subhabrata Da. //
	
	@Transient private String alloted_area;//Added By Soumita on 01.07.2013 as per CARGO_PRE_UAT_Observations
	/* ***************************************************
	 * Mapping for AllotmentOrderGenerationEBean Ends Here
	 * ***************************************************/

	@OneToMany(mappedBy="rentRequisition",cascade=CascadeType.ALL)
	@OrderBy("allot_order_dtl_no ASC") //Added By Ayan 
	private List<AllotmentOrderGenerationEBean> allotOrderGenEBean;
	
	public List<AllotmentOrderGenerationEBean> getAllotOrderGenEBean() {
		return allotOrderGenEBean;
	}

	public void setAllotOrderGenEBean(
			List<AllotmentOrderGenerationEBean> allotOrderGenEBean) {
		this.allotOrderGenEBean = allotOrderGenEBean;
	}
	
	/* ***************************************************
	 * Mapping for AllotmentOrderGenerationEBean Ends Here
	 * ***************************************************/
	
	//Getter Setters Start
	public String getRent_req_document_no() {
		return rent_req_document_no;
	}

	public void setRent_req_document_no(String rent_req_document_no) {
		this.rent_req_document_no = rent_req_document_no;
	}

	public String getRent_req_amend_no() {
		return rent_req_amend_no;
	}

	public void setRent_req_amend_no(String rent_req_amend_no) {
		this.rent_req_amend_no = rent_req_amend_no;
	}

	public String getApplication_no() {
		return application_no;
	}

	public void setApplication_no(String application_no) {
		this.application_no = application_no;
	}

	public Date getApplication_date() {
		return application_date;
	}

	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}

	public String getApplication_date_s() {
		application_date_s=ModelUtil.dateYYYYToString(this.application_date);
		return application_date_s;
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date=ModelUtil.stringToDateYYYY(application_date_s);
	}

	public String getApplicant_name() {
		return applicant_name;
	}

	public void setApplicant_name(String applicant_name) {
		this.applicant_name = applicant_name;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getCompany_name() {
		return company_name;
	}

	public void setCompany_name(String company_name) {
		this.company_name = company_name;
	}

	public String getLicence_no() {
		return licence_no;
	}

	public void setLicence_no(String licence_no) {
		this.licence_no = licence_no;
	}

	public Date getRent_end_date() {
		return rent_end_date;
	}

	public void setRent_end_date(Date rent_end_date) {
		this.rent_end_date = rent_end_date;
	}

	public String getRent_end_date_s() {
		return ModelUtil.dateYYYYToString(this.rent_end_date);
	}

	public void setRent_end_date_s(String rent_end_date_s) {
		this.rent_end_date_s = rent_end_date_s;
		this.rent_end_date = ModelUtil.stringToDateYYYY(rent_end_date_s);
	}

	public String getNo_of_periods() {
		return no_of_periods;
	}

	public void setNo_of_periods(String no_of_periods) {
		this.no_of_periods = no_of_periods;
	}

	public String getService_cd() {
		return service_cd;
	}

	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}

	public String getLocation_code() {
		return location_code;
	}

	public void setLocation_code(String location_code) {
		this.location_code = location_code;
	}

	public String getCargo_type_code() {
		return cargo_type_code;
	}

	public void setCargo_type_code(String cargo_type_code) {
		this.cargo_type_code = cargo_type_code;
	}

	public String getCargo_code() {
		return cargo_code;
	}

	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getUom() {
		return uom;
	}

	public void setUom(String uom) {
		this.uom = uom;
	}

	public String getPackage_type_code() {
		return package_type_code;
	}

	public void setPackage_type_code(String package_type_code) {
		this.package_type_code = package_type_code;
	}

	public String getDangerous_category_type() {
		return dangerous_category_type;
	}

	public void setDangerous_category_type(String dangerous_category_type) {
		this.dangerous_category_type = dangerous_category_type;
	}

	public String getFresh_allotment() {
		return fresh_allotment;
	}

	public void setFresh_allotment(String fresh_allotment) {
		this.fresh_allotment = fresh_allotment;
	}

	public String getPrevious_allotment_number() {
		return previous_allotment_number;
	}

	public void setPrevious_allotment_number(String previous_allotment_number) {
		this.previous_allotment_number = previous_allotment_number;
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

	public String getRouted_to() {
		return routed_to;
	}

	public void setRouted_to(String routed_to) {
		this.routed_to = routed_to;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}

	public String getApproval_rejection_flag() {
		return approval_rejection_flag;
	}

	public void setApproval_rejection_flag(String approval_rejection_flag) {
		this.approval_rejection_flag = approval_rejection_flag;
	}

	public String getRejection_reason() {
		return rejection_reason;
	}

	public void setRejection_reason(String rejection_reason) {
		this.rejection_reason = rejection_reason;
	}

	public Date getApproval_rejection_date() {
		return approval_rejection_date;
	}

	public void setApproval_rejection_date(Date approval_rejection_date) {
		this.approval_rejection_date = approval_rejection_date;
	}

	public String getApproval_rejection_by() {
		return approval_rejection_by;
	}

	public void setApproval_rejection_by(String approval_rejection_by) {
		this.approval_rejection_by = approval_rejection_by;
	}

	public String getAllotment_order_no() {
		return allotment_order_no;
	}

	public void setAllotment_order_no(String allotment_order_no) {
		this.allotment_order_no = allotment_order_no;
	}

	public Date getAllotment_order_date() {
		return allotment_order_date;
	}

	public void setAllotment_order_date(Date allotment_order_date) {
		this.allotment_order_date = allotment_order_date;
	}
	
	public String getAllotment_order_date_s() {
		return ModelUtil.dateYYYYToString(this.allotment_order_date);
	}

	public void setAllotment_order_date_s(String allotment_order_date_s) {
		this.allotment_order_date_s = allotment_order_date_s;
		this.allotment_order_date = ModelUtil.stringToDateYYYY(allotment_order_date_s);
	}

	public String getAssessment_number() {
		return assessment_number;
	}

	public void setAssessment_number(String assessment_number) {
		this.assessment_number = assessment_number;
	}

	public Date getAssessment_date() {
		return assessment_date;
	}

	public void setAssessment_date(Date assessment_date) {
		this.assessment_date = assessment_date;
	}

	public String getVacation_flag() {
		return vacation_flag;
	}

	public void setVacation_flag(String vacation_flag) {
		this.vacation_flag = vacation_flag;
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

	public String getRent_amt() {
		return rent_amt;
	}

	public void setRent_amt(String rent_amt) {
		this.rent_amt = rent_amt;
	}
	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	//Description Flag Getter Setters
	public String getDangerousCategoryTypeDesc() {
		if(this.dangerous_category_type != null)
		{
			if(this.dangerous_category_type.equals("Y")) {
				
				return "Yes";
			}
			else
				if(this.dangerous_category_type.equals("N")) {
					
					return "No";
				}
				else
					return "...";
		}
		return dangerousCategoryTypeDesc;
	}

	public void setDangerousCategoryTypeDesc(String dangerousCategoryTypeDesc) {
		this.dangerousCategoryTypeDesc = dangerousCategoryTypeDesc;
	}

	public String getFreshAllotmentDesc() {
		if(this.fresh_allotment != null)
		{
			if(this.fresh_allotment.equals("Y")) {
				
				return "Yes";
			}
			else
				if(this.fresh_allotment.equals("N")) {
					
					return "No";
				}
				else
					return "...";
		}
		return freshAllotmentDesc;
	}

	public void setFreshAllotmentDesc(String freshAllotmentDesc) {
		this.freshAllotmentDesc = freshAllotmentDesc;
	}
	
	public String getStatusFlagDesc() {
		if(this.status_flag != null) {
		
			if(this.status_flag.equals("D"))
			return "Draft";
		
			if(this.status_flag.equals("S"))
			return "Submit";
		
			if(this.status_flag.equals("A"))
			return "Approved";
		
			if(this.status_flag.equals("R"))
			return "Rejected";
		
			if(this.status_flag.equals("T"))
			return "Return";
			
			if(this.status_flag.equals("N"))
			return "Pending";
		}
		return statusFlagDesc;
	}
	


	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	public String getCaution_deposit_opbal() {
		return caution_deposit_opbal;
	}

	public void setCaution_deposit_opbal(String caution_deposit_opbal) {
		this.caution_deposit_opbal = caution_deposit_opbal;
	}

	public String getCaution_deposit_clbal() {
		return caution_deposit_clbal;
	}

	public void setCaution_deposit_clbal(String caution_deposit_clbal) {
		this.caution_deposit_clbal = caution_deposit_clbal;
	}
	
	//Getter Setters End
	
	//Look Up Mapping Starts
	
	//For Party CD Lookup (starts)
			@Transient private String agent_nm;
			
//			@OneToOne(fetch = FetchType.EAGER)
//			@JoinColumn(name = "party_code", insertable = false, updatable = false)
// Priyanka added
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "party_code", insertable = false, updatable = false)
			private AgentRegistrationEBean agEBean;
			
	//For Party CD Lookup (ends)
			
	//For Service CD Lookup (starts)
			@Transient private String service_desc;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "service_cd", insertable = false, updatable = false)
			
			private VSMServices1VwEBean vsMServices1VwEBean;
	//For Service CD Lookup (ends)		
	
	//For Cargo Type CD Lookup (starts)
			@Transient private String cargo_type_desc;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "cargo_type_code", insertable = false, updatable = false)
			
			private VSMCargoType1VwEBean vsMCargoType1VwEBean;
	//For Cargo Type CD Lookup (ends)
			
	//For Cargo CD Lookup (starts)
			@Transient private String cargo_cd_desc;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "cargo_code", insertable = false, updatable = false)
			
			private VSMCargoMst1VwEBean vsMCargoMst1VwEBean;
	//For Cargo CD Lookup (ends)
			
	//For Location CD Lookup (starts)
			@Transient private String location_name;
			
			@NotFound(action=NotFoundAction.IGNORE)// Priyanka Added
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "location_code", insertable = false, updatable = false)
			
			private LocMasterVwEBean locMasterVwEBean;

	//For Location CD Lookup (ends)		
			
	//For UOM CD Lookup (starts)
			@Transient private String uom_desc;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "uom", insertable = false, updatable = false)
		
			private VSMUOMVWEBean vsUomVwEBean;
	//For UOM CD Lookup (ends)

	//For Package Type Code Lookup (starts)
			@Transient private String package_type_desc;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "package_type_code", insertable = false, updatable = false)
		
			private PackageTypeVW182EBean packTypeEBean;
	//For Package Type Code Lookup (ends)
			
	//For VCN Lookup (starts)
			@Transient private String vessel_name;
			@Transient private String vessel_no;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "vcn", insertable = false, updatable = false)
		
			private CalinvVcnVW183EBean calinvVcnEBean;
	//For VCN Lookup (ends)		
			
	//For Route To Lookup (starts)
			@Transient private String user_name;
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "routed_to", insertable = false, updatable = false)
		
			private TCGNMUserVwEBean tcgnMUserEBean;
	//For Route To Lookup (ends)			
	
	//Look Up Mapping Ends
			
	//Look Up Getter Setters Start

			public String getAgent_nm() {
				if(this.agEBean !=null){		
					return this.agEBean.getAgent_nm();
				}
				return agent_nm;
			}

			public void setAgent_nm(String agent_nm) {
				this.agent_nm = agent_nm;
			}

			
			public String getService_desc() {
				if(this.vsMServices1VwEBean!=null){		
					return this.vsMServices1VwEBean.getService_desc();
				}
				return service_desc;
			}

			public void setService_desc(String service_desc) {
				this.service_desc = service_desc;
			}

			public VSMServices1VwEBean getVsMServices1VwEBean() {
				return vsMServices1VwEBean;
			}

			public void setVsMServices1VwEBean(VSMServices1VwEBean vsMServices1VwEBean) {
				this.vsMServices1VwEBean = vsMServices1VwEBean;
			}

			public String getCargo_type_desc() {
//				if(this.vsMCargoType1VwEBean !=null){		
//					return this.vsMCargoType1VwEBean.getCargo_type_desc();
//				}
				return cargo_type_desc;
			}

			public void setCargo_type_desc(String cargo_type_desc) {
				this.cargo_type_desc = cargo_type_desc;
			}

			public VSMCargoType1VwEBean getVsMCargoType1VwEBean() {
				return vsMCargoType1VwEBean;
			}

			public void setVsMCargoType1VwEBean(VSMCargoType1VwEBean vsMCargoType1VwEBean) {
				this.vsMCargoType1VwEBean = vsMCargoType1VwEBean;
			}

			public String getCargo_cd_desc() {
				if(this.reqView !=null){		
					return this.reqView.getCargo_cd_desc();
				}
				return cargo_cd_desc;
			}

			public void setCargo_cd_desc(String cargo_cd_desc) {
				this.cargo_cd_desc = cargo_cd_desc;
			}

			public VSMCargoMst1VwEBean getVsMCargoMst1VwEBean() {
				return vsMCargoMst1VwEBean;
			}

			public void setVsMCargoMst1VwEBean(VSMCargoMst1VwEBean vsMCargoMst1VwEBean) {
				this.vsMCargoMst1VwEBean = vsMCargoMst1VwEBean;
			}

			public String getLocation_name() {
				if(this.landTypeVwEBean !=null){		
					return this.landTypeVwEBean.getLocation_name();
				}
				return location_name;
			}

			public void setLocation_name(String location_name) {
				this.location_name = location_name;
			}

			public String getUom_desc() {
				if(this.vsUomVwEBean!=null){		
					return this.vsUomVwEBean.getUom_desc();
				}
				return uom_desc;
			}

			public void setUom_desc(String uom_desc) {
				this.uom_desc = uom_desc;
			}

			public VSMUOMVWEBean getVsUomVwEBean() {
				return vsUomVwEBean;
			}

			public void setVsUomVwEBean(VSMUOMVWEBean vsUomVwEBean) {
				this.vsUomVwEBean = vsUomVwEBean;
			}
			
			public String getUser_name() {
				if(this.tcgnMUserEBean != null) {
					return this.tcgnMUserEBean.getUser_name();
				}
				return user_name;
			}

			public void setUser_name(String user_name) {
				this.user_name = user_name;
			}

			public TCGNMUserVwEBean getTcgnMUserEBean() {
				return tcgnMUserEBean;
			}

			public void setTcgnMUserEBean(TCGNMUserVwEBean tcgnMUserEBean) {
				this.tcgnMUserEBean = tcgnMUserEBean;
			}

			public String getPackage_type_desc() {
				if(this.packTypeEBean != null) {
					return this.packTypeEBean.getPackage_type_desc();
				}
				return package_type_desc;
			}

			public void setPackage_type_desc(String package_type_desc) {
				this.package_type_desc = package_type_desc;
			}

			public PackageTypeVW182EBean getPackTypeEBean() {
				return packTypeEBean;
			}

			public void setPackTypeEBean(PackageTypeVW182EBean packTypeEBean) {
				this.packTypeEBean = packTypeEBean;
			}
			
			public String getVessel_name() {
				if(this.reqView !=null){		
					return this.reqView.getVessel_name();
				}
				return vessel_name;
			}

			public void setVessel_name(String vessel_name) {
				this.vessel_name = vessel_name;
			}

			
			public String getVessel_no() {
				if(this.reqView !=null){		
					return this.reqView.getVessel_no();
				}
				return vessel_no;
			}

			public void setVessel_no(String vessel_no) {
				this.vessel_no = vessel_no;
			}

			public CalinvVcnVW183EBean getCalinvVcnEBean() {
				return calinvVcnEBean;
			}

			public void setCalinvVcnEBean(CalinvVcnVW183EBean calinvVcnEBean) {
				this.calinvVcnEBean = calinvVcnEBean;
			}

			//Get-set Start by Prosenjit on 23.01.2013/25.01.2013
			public String getRent_basis() {
				return rent_basis;
			}

			public void setRent_basis(String rent_basis) {
				this.rent_basis = rent_basis;
			}
			public String getRentBasisDesc() {
				if(this.rent_basis != null)
				{
					if(this.rent_basis.equals("W"))
						return "Weekly";	
					else 
						if(this.rent_basis.equals("M"))
							return "Monthly";
						else
							return "Days";
				}
				return rentBasisDesc;
			}

			public void setRentBasisDesc(String rentBasisDesc) {
				this.rentBasisDesc = rentBasisDesc;
			}

			public String getPayment_mode() {
				return payment_mode;
			}

			public void setPayment_mode(String payment_mode) {
				this.payment_mode = payment_mode;
			}

			public String getDd_chq_csh_flag() {
				return dd_chq_csh_flag;
			}

			public void setDd_chq_csh_flag(String dd_chq_csh_flag) {
				this.dd_chq_csh_flag = dd_chq_csh_flag;
			}

			public String getInstrument_no() {
				return instrument_no;
			}

			public void setInstrument_no(String instrument_no) {
				this.instrument_no = instrument_no;
			}

			public Date getInstrument_date() {
				return instrument_date;
			}

			public void setInstrument_date(Date instrument_date) {
				this.instrument_date = instrument_date;
			}
			public String getPaymentModeDesc() {
				if(this.payment_mode != null)
				{
					if(this.payment_mode.equals("E"))
						return "EDI";	
					else 
						if(this.payment_mode.equals("S"))
							return "Counter";
						else
							return "...";
				}
				return paymentModeDesc;
			}

			public void setPaymentModeDesc(String paymentModeDesc) {
				this.paymentModeDesc = paymentModeDesc;
			}
			public String getDdChqCshFlagDesc() {
				if(this.dd_chq_csh_flag != null)
				{
					if(this.dd_chq_csh_flag.equals("D"))
						return "DD";	
					else 
						if(this.dd_chq_csh_flag.equals("Q"))
							return "Cheque";
						else
							if(this.dd_chq_csh_flag.equals("C"))
								return "Cash";
							else
							return "...";
				}
				return ddChqCshFlagDesc;
			}

			public void setDdChqCshFlagDesc(String ddChqCshFlagDesc) {
				this.ddChqCshFlagDesc = ddChqCshFlagDesc;
			}
			public String getInstrument_date_s() {
				return ModelUtil.dateYYYYToString(this.instrument_date);
			}
			public void setInstrument_date_s(String instrument_date_s) {
				this.instrument_date_s = instrument_date_s;
				this.instrument_date = ModelUtil.stringToDateYYYY(instrument_date_s);
			}
			
			public String getInstrument_no_desc() {
				return instrument_no_desc;
			}

			public void setInstrument_no_desc(String instrument_no_desc) {
				this.instrument_no_desc = instrument_no_desc;
			}

			public String getInstrument_date_s_desc() {
				return instrument_date_s_desc;
			}

			public void setInstrument_date_s_desc(String instrument_date_s_desc) {
				this.instrument_date_s_desc = instrument_date_s_desc;
			}
			//End by Prosenjit on 23.01.2013/25.01.2013

			public AgentRegistrationEBean getAgEBean() {
				return agEBean;
			}

			public void setAgEBean(AgentRegistrationEBean agEBean) {
				this.agEBean = agEBean;
			}

			public LocMasterVwEBean getLocMasterVwEBean() {
				return locMasterVwEBean;
			}

			public void setLocMasterVwEBean(LocMasterVwEBean locMasterVwEBean) {
				this.locMasterVwEBean = locMasterVwEBean;
			}

			public String getOpenClosedFlag() {
				return OpenClosedFlag;
			}

			public void setOpenClosedFlag(String openClosedFlag) {
				OpenClosedFlag = openClosedFlag;
			}

			public String getOpenClosedFlagDesc() {
				return OpenClosedFlagDesc;
			}

			public void setOpenClosedFlagDesc(String openClosedFlagDesc) {
				OpenClosedFlagDesc = openClosedFlagDesc;
			}

			public LandTypeViewEBean getLandTypeVwEBean() {
				return landTypeVwEBean;
			}

			public void setLandTypeVwEBean(LandTypeViewEBean landTypeVwEBean) {
				this.landTypeVwEBean = landTypeVwEBean;
			}

			public String getRate() {
				return rate;
			}

			public void setRate(String rate) {
				this.rate = rate;
			}

			public String getGround_location_code() {
				return ground_location_code;
			}

			public void setGround_location_code(String ground_location_code) {
				this.ground_location_code = ground_location_code;
			}

			public String getGroundLocDesc() {
				if(this.groundAllotment !=null){		
					return this.groundAllotment.getWarehouse_desc();
				}
				return groundLocDesc;
			}

			public void setGroundLocDesc(String groundLocDesc) {
				this.groundLocDesc = groundLocDesc;
			}

			public RentRequisitionViewForAllotmentEBean getReqView() {
				return reqView;
			}

			public void setReqView(RentRequisitionViewForAllotmentEBean reqView) {
				this.reqView = reqView;
			}

			public GroundAllotmentViewEBean getGroundAllotment() {
				return groundAllotment;
			}

			public void setGroundAllotment(GroundAllotmentViewEBean groundAllotment) {
				this.groundAllotment = groundAllotment;
			}

			public String getPosition_id() {
				return position_id;
			}

			public void setPosition_id(String position_id) {
				this.position_id = position_id;
			}

			public String getAdvance_amount() {
				return advance_amount;
			}

			public void setAdvance_amount(String advance_amount) {
				this.advance_amount = advance_amount;
			}

			public String getW_val() {
				return w_val;
			}

			public void setW_val(String w_val) {
				this.w_val = w_val;
			}

			public String getM_val() {
				return m_val;
			}

			public void setM_val(String m_val) {
				this.m_val = m_val;
			}

			public String getRent_basis_cd() {
				return rent_basis_cd;
			}

			public void setRent_basis_cd(String rent_basis_cd) {
				this.rent_basis_cd = rent_basis_cd;
			}

			public String getRemarks() {
				return remarks;
			}

			public void setRemarks(String remarks) {
				this.remarks = remarks;
			}

			public String getRent_start_date() {
				return rent_start_date;
			}

			public void setRent_start_date(String rent_start_date) {
				this.rent_start_date = rent_start_date;
			}

			public String getAgent_category() {
				return agent_category;
			}

			public void setAgent_category(String agent_category) {
				this.agent_category = agent_category;
			}

			public String getRate_uom() {
				if(this.groundAllotment != null)
					return this.groundAllotment.getRate_uom();
				return rate_uom;
			}

			public void setRate_uom(String rate_uom) {
				this.rate_uom = rate_uom;
			}

			public String getCargo_qty_mt() {
				return cargo_qty_mt;
			}

			public void setCargo_qty_mt(String cargo_qty_mt) {
				this.cargo_qty_mt = cargo_qty_mt;
			}

			public String getRequested_area() {
				return requested_area;
			}

			public void setRequested_area(String requested_area) {
				this.requested_area = requested_area;
			}

			public String getRent_basis_desc() {
				if(this.reqView !=null){		
					return this.reqView.getRent_basis_desc();
				}
				return rent_basis_desc;
			}

			public void setRent_basis_desc(String rent_basis_desc) {
				this.rent_basis_desc = rent_basis_desc;
			}

			public String getMulti_fact() {
				return multi_fact;
			}

			public void setMulti_fact(String multi_fact) {
				this.multi_fact = multi_fact;
			}

			public String getBay_from() {
				return bay_from;
			}

			public void setBay_from(String bay_from) {
				this.bay_from = bay_from;
			}

			public String getBay_to() {
				return bay_to;
			}

			public void setBay_to(String bay_to) {
				this.bay_to = bay_to;
			}

			public String getGround_category() {
				return ground_category;
			}

			public void setGround_category(String ground_category) {
				this.ground_category = ground_category;
			}

			public String getUnit_length() {
				return unit_length;
			}

			public void setUnit_length(String unit_length) {
				this.unit_length = unit_length;
			}

			public String getUnit_width() {
				return unit_width;
			}

			public void setUnit_width(String unit_width) {
				this.unit_width = unit_width;
			}

			public String getMax_bay() {
				return max_bay;
			}

			public void setMax_bay(String max_bay) {
				this.max_bay = max_bay;
			}


			public String getBase_rate() {
				return base_rate;
			}

			public void setBase_rate(String base_rate) {
				this.base_rate = base_rate;
			}


			public String getAlloted_area() {
				return alloted_area;
			}

			public void setAlloted_area(String alloted_area) {
				this.alloted_area = alloted_area;
			}

			public AgentRegistrationEBean getAgent() {
				return agent;
			}

			public void setAgent(AgentRegistrationEBean agent) {
				this.agent = agent;
			}

			public String getAgent_name() {
				if(this.agent !=null){		
					return this.agent.getAgent_nm();
				}
				return agent_name;
			}

			public void setAgent_name(String agent_name) {
				this.agent_name = agent_name;
			}

			public String getMin_rate() {
				return min_rate;
			}

			public void setMin_rate(String min_rate) {
				this.min_rate = min_rate;
			}

			public String getRateUom() {
				return rateUom;
			}

			public void setRateUom(String rateUom) {
				this.rateUom = rateUom;
			}

			public String getActivity_flag() {
				return activity_flag;
			}

			public void setActivity_flag(String activity_flag) {
				this.activity_flag = activity_flag;
			}

			public String getMessage() {
				return message;
			}

			public void setMessage(String message) {
				this.message = message;
			}

			

		/*	public String getRentBasis() {
				return rentBasis;
			}

			public void setRentBasis(String rentBasis) {
				this.rentBasis = rentBasis;
			}*/
			
			
			
}
