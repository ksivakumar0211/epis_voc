package model.portOperation.transaction.portEndorsement;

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
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.view.PortEndorsementImportExportApplicationViewEBean;
import model.view.PortEndorsementServiceViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
@Entity
@Table(name="PO_TH_ENDORSEMENT")
public class PortEndorsementHeaderEBean implements IAuditEBean, Serializable 
{	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id private String endorsement_no; 
	
	@Temporal(TemporalType.DATE)
	private Date endorsement_date;
	@Transient private String endorsement_date_s;
	
	private String vcn; 
	private String ia_ea_no; 
	
	private String party_code; 
	@Transient private String party_name;
	
	private String service_code; 
	@Transient private String service_name;
	
	
	private String tot_endorse_amount; 
	private String tot_service_tax_en; 
	private String tot_tds_amt_en;
	private String net_endorse_amount;
	private String tot_assessment_amount;
	private String tot_service_tax_ass;
	private String tot_tds_amt_en_ass;
	private String tot_refund_amt;
	
	private String status_flag;
	@Transient private String status_flag_desc;
	
	@Temporal(TemporalType.DATE)
	private Date created_on; 
	
	private String created_by;
	
	@Temporal(TemporalType.DATE)
	private Date modified_on; 
	
	private String modified_by;
	
	@Transient private Date application_date;
	@Transient private String application_date_s;

	// Endorsement Detail
	@OneToMany(mappedBy="endorsementHeader",cascade=CascadeType.ALL)
    private List<PortEndorsementDetailEBean> detail;
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ia_ea_no", insertable = false, updatable = false)
	private PortEndorsementImportExportApplicationViewEBean  iaEaView;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "service_code", insertable = false, updatable = false)
	private PortEndorsementServiceViewEBean  service;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private AgentRegistrationEBean  agent;
	
	// Ayan End
	
	public String getEndorsement_no() {
		return endorsement_no;
	}

	public void setEndorsement_no(String endorsement_no) {
		this.endorsement_no = endorsement_no;
	}

	public Date getEndorsement_date() {
		return endorsement_date;
	}

	public void setEndorsement_date(Date endorsement_date) {
		this.endorsement_date = endorsement_date;
	}

	public String getEndorsement_date_s() {
		this.endorsement_date_s=ModelUtil.dateTimeYYYYToString(this.endorsement_date);	
		return endorsement_date_s;
	}

	public void setEndorsement_date_s(String endorsement_date_s) {
		this.endorsement_date_s = endorsement_date_s;
		this.endorsement_date = ModelUtil.stringToDateTimeYYYY(endorsement_date_s);	
	}

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getService_code() {
		return service_code;
	}

	public void setService_code(String service_code) {
		this.service_code = service_code;
	}

	public String getTot_endorse_amount() {
		return tot_endorse_amount;
	}

	public void setTot_endorse_amount(String tot_endorse_amount) {
		this.tot_endorse_amount = tot_endorse_amount;
	}

	public String getTot_service_tax_en() {
		return tot_service_tax_en;
	}

	public void setTot_service_tax_en(String tot_service_tax_en) {
		this.tot_service_tax_en = tot_service_tax_en;
	}

	public String getTot_tds_amt_en() {
		return tot_tds_amt_en;
	}

	public void setTot_tds_amt_en(String tot_tds_amt_en) {
		this.tot_tds_amt_en = tot_tds_amt_en;
	}

	public String getNet_endorse_amount() {
		return net_endorse_amount;
	}

	public void setNet_endorse_amount(String net_endorse_amount) {
		this.net_endorse_amount = net_endorse_amount;
	}

	public String getTot_assessment_amount() {
		return tot_assessment_amount;
	}

	public void setTot_assessment_amount(String tot_assessment_amount) {
		this.tot_assessment_amount = tot_assessment_amount;
	}

	public String getTot_service_tax_ass() {
		return tot_service_tax_ass;
	}

	public void setTot_service_tax_ass(String tot_service_tax_ass) {
		this.tot_service_tax_ass = tot_service_tax_ass;
	}

	public String getTot_tds_amt_en_ass() {
		return tot_tds_amt_en_ass;
	}

	public void setTot_tds_amt_en_ass(String tot_tds_amt_en_ass) {
		this.tot_tds_amt_en_ass = tot_tds_amt_en_ass;
	}

	public String getTot_refund_amt() {
		return tot_refund_amt;
	}

	public void setTot_refund_amt(String tot_refund_amt) {
		this.tot_refund_amt = tot_refund_amt;
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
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

	public List<PortEndorsementDetailEBean> getDetail() {
		return detail;
	}

	public void setDetail(List<PortEndorsementDetailEBean> detail) {
		this.detail = detail;
	}

	public String getParty_name() {
		if(this.agent != null)
			return this.agent.getAgent_nm();
		return party_name;
	}

	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}

	public String getService_name() {
		if(this.service != null )
			return this.service.getService_desc();
		return service_name;
	}

	public void setService_name(String service_name) {
		this.service_name = service_name;
	}

	public Date getApplication_date() {
		if(this.iaEaView != null)
			return this.iaEaView.getApplication_date();
		return application_date;
	}

	public void setApplication_date(Date application_date) {
		this.application_date = application_date;
	}

	public String getApplication_date_s() {
		this.application_date_s=ModelUtil.dateTimeYYYYToString(this.getApplication_date());	
		return application_date_s;
	}

	public void setApplication_date_s(String application_date_s) {
		this.application_date_s = application_date_s;
		this.application_date = ModelUtil.stringToDateTimeYYYY(application_date_s);	
	}

	public PortEndorsementImportExportApplicationViewEBean getIaEaView() {
		return iaEaView;
	}

	public void setIaEaView(PortEndorsementImportExportApplicationViewEBean iaEaView) {
		this.iaEaView = iaEaView;
	}

	public PortEndorsementServiceViewEBean getService() {
		return service;
	}

	public void setService(PortEndorsementServiceViewEBean service) {
		this.service = service;
	}

	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		return status_flag_desc;
	}

	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
	}

	public AgentRegistrationEBean getAgent() {
		return agent;
	}

	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	


}
