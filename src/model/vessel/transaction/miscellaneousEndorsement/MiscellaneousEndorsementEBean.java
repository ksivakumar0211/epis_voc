package model.vessel.transaction.miscellaneousEndorsement;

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
@Table(name="VS_TH_MISC_END")
public class MiscellaneousEndorsementEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String endr_no;
	
	private String vessel_no;
	private String agent_cd;
	private String authorized_by;
	private String zone_id;
	private String agent_cat;
	
	private String actual_gtot_amt;
	private String refund_gtot_amt;
	
	private String marine_trafic_flag;
	@Transient private String marineTrafficFlagDesc,tot_amt;
	
	private String billing_mode_flag;
	@Transient private String billingModeFlagDesc;
	
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date endorse_date;
	@Transient private String endorse_date_s;
	
	@Transient private String agent;
	
	@Transient private String vessel_name;
	@Transient private String mv_mt_flag;
	@Transient private String vcn;
	@Transient private String voyagestatus;
	@Transient private String grt;
	@Transient private String nrt;
	@Transient private String loa;
	
	@Transient private String account_no;
	
	
	@OneToMany(mappedBy="miscEndorsementEBean",cascade=CascadeType.ALL)
	private List<MiscellaneousEndorsementDetailEBean> miscEndorsementDtlEBean;
	
	
	public String getEndr_no() {
		return endr_no;
	}
	public void setEndr_no(String endr_no) {
		this.endr_no = endr_no;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getAuthorized_by() {
		return authorized_by;
	}
	public void setAuthorized_by(String authorized_by) {
		this.authorized_by = authorized_by;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getBilling_mode_flag() {
		return billing_mode_flag;
	}
	public void setBilling_mode_flag(String billing_mode_flag) {
		this.billing_mode_flag = billing_mode_flag;
	}
	public String getBillingModeFlagDesc() {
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
		return billingModeFlagDesc;
	}
	public void setBillingModeFlagDesc(String billingModeFlagDesc) {
		this.billingModeFlagDesc = billingModeFlagDesc;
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
		this.endorse_date=ModelUtil.stringToDateTimeYYYY(endorse_date_s);
	}
	public List<MiscellaneousEndorsementDetailEBean> getMiscEndorsementDtlEBean() {
		return miscEndorsementDtlEBean;
	}
	public void setMiscEndorsementDtlEBean(
			List<MiscellaneousEndorsementDetailEBean> miscEndorsementDtlEBean) {
		this.miscEndorsementDtlEBean = miscEndorsementDtlEBean;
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
	public String getMv_mt_flag() {
		return mv_mt_flag;
	}
	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVoyagestatus() {
		return voyagestatus;
	}
	public void setVoyagestatus(String voyagestatus) {
		this.voyagestatus = voyagestatus;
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
	public String getMarine_trafic_flag() {
		return marine_trafic_flag;
	}
	public void setMarine_trafic_flag(String marine_trafic_flag) {
		this.marine_trafic_flag = marine_trafic_flag;
	}
	public String getMarineTrafficFlagDesc() {
		return marineTrafficFlagDesc;
	}
	public void setMarineTrafficFlagDesc(String marineTrafficFlagDesc) {
		this.marineTrafficFlagDesc = marineTrafficFlagDesc;
	}
	public String getAgent_cat() {
		return agent_cat;
	}
	public void setAgent_cat(String agent_cat) {
		this.agent_cat = agent_cat;
	}
	public String getActual_gtot_amt() {
		return actual_gtot_amt;
	}
	public void setActual_gtot_amt(String actual_gtot_amt) {
		this.actual_gtot_amt = actual_gtot_amt;
	}
	public String getRefund_gtot_amt() {
		return refund_gtot_amt;
	}
	public void setRefund_gtot_amt(String refund_gtot_amt) {
		this.refund_gtot_amt = refund_gtot_amt;
	}
	public String getTot_amt() {
		return tot_amt;
	}
	public void setTot_amt(String tot_amt) {
		this.tot_amt = tot_amt;
	}
	public String getAccount_no() {
		return account_no;
	}
	public void setAccount_no(String account_no) {
		this.account_no = account_no;
	}
	
	
}
