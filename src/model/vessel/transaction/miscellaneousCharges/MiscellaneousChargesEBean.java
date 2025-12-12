package model.vessel.transaction.miscellaneousCharges;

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
@Table(name="VS_TH_BILL_MISC_ASS")
public class MiscellaneousChargesEBean implements IAuditEBean, Serializable {
	
	
private static final long serialVersionUID = 1L;
	
	@Id private String bill_misc_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date bill_misc_dt;
//	private String cfs_no; //commenting as per instruction of suvashis da because these are deleted from db //
	private String vessel_no;
	private String agent_cd; 
	private String billing_mode_flag;
	//commenting as per instruction of suvashis da because these are deleted from db //
//	private String tot_amt; 
//	private String tot_st_amt; 
//	private String grant_tot_amt;
	private String endor_appli_flag; 
	private String authorized_by; 
	private String zone_id ;
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@OneToMany(mappedBy="miscellaneousChargesEBean",cascade=CascadeType.ALL)
	private List<MiscellaneousChargesDetailEBean> miscellaneousChargesDetailEBean;
	
   
	
	public List<MiscellaneousChargesDetailEBean> getMiscellaneousChargesDetailEBean() {
		return miscellaneousChargesDetailEBean;
	}
	public void setMiscellaneousChargesDetailEBean(
			List<MiscellaneousChargesDetailEBean> miscellaneousChargesDetailEBean) {
		this.miscellaneousChargesDetailEBean = miscellaneousChargesDetailEBean;
	}
	
	@Transient private String billing_mode_flag_desc,endor_appli_flag_desc,bill_misc_dt_s,vessel_name,mv_mt_flag,agent,vcn,voyagestatus,grt,nrt,loa;
	
	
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
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getBill_misc_dt_s() {
		bill_misc_dt_s=ModelUtil.dateTimeYYYYToString(this.bill_misc_dt);
		return bill_misc_dt_s;
	}
	public void setBill_misc_dt_s(String bill_misc_dt_s) {
		this.bill_misc_dt_s = bill_misc_dt_s;
		this.bill_misc_dt=ModelUtil.stringToDateTimeYYYY(bill_misc_dt_s);
	}
	
	public String getEndor_appli_flag_desc() {
		
		if(this.endor_appli_flag != null)
		{
			if(this.endor_appli_flag.equals("Y"))
				return "Yes";
			else 
				if(this.endor_appli_flag.equals("N"))
					return "No";
				 else
					    return "...";
		}
		return endor_appli_flag_desc;
	}

	public void setEndor_appli_flag_desc(String endor_appli_flag_desc) {
		this.endor_appli_flag_desc = endor_appli_flag_desc;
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
	
	public String getBill_misc_no() {
		return bill_misc_no;
	}
	public void setBill_misc_no(String bill_misc_no) {
		this.bill_misc_no = bill_misc_no;
	}
	public Date getBill_misc_dt() {
		return bill_misc_dt;
	}
	public void setBill_misc_dt(Date bill_misc_dt) {
		this.bill_misc_dt = bill_misc_dt;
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
	public String getBilling_mode_flag() {
		return billing_mode_flag;
	}
	public void setBilling_mode_flag(String billing_mode_flag) {
		this.billing_mode_flag = billing_mode_flag;
	}
	public String getEndor_appli_flag() {
		return endor_appli_flag;
	}
	public void setEndor_appli_flag(String endor_appli_flag) {
		this.endor_appli_flag = endor_appli_flag;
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
	
	

}
