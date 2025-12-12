package model.vessel.transaction.creditNote;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
@Entity
@Table(name="VS_T_CREDIT_NOTE")
public class CreditNoteEBean implements IAuditEBean,Serializable{

	
	private static final long serialVersionUID = 1L;
	
	@Id private String credit_note_no; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date credit_note_date;
	private String vessel_no; 
	private String party_cd; 
	private String gl_code; 
	private String credit_note_amt;
	private String st_applicable; 
	private String tds_applicable; 
	private String st_amt; 
	private String edu_cess;
	private String h_edu_cess; 
	private String tds_amt;
	private String grand_tot_amt;
	private String approved_by; 
	private String refund_order_no; 
	private String remarks; 
	private String edi_gen_flag; 
	private String created_by; 
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String zone_id;         
	private String agent_category;
	private String marine_trafic_flag;
	
	@Transient private String account_no;
	@Transient private String credit_note_date_s;
	
	@Transient
	String dummy;
	
	public String getDummy() {
		return "yes";
	}

	public void setDummy(String dummy) {
		this.dummy = "yes";
	}

	
	public String getMarine_trafic_flag() {
		return marine_trafic_flag;
	}
	public void setMarine_trafic_flag(String marine_trafic_flag) {
		this.marine_trafic_flag = marine_trafic_flag;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getAgent_category() {
		return agent_category;
	}
	public void setAgent_category(String agent_category) {
		this.agent_category = agent_category;
	}
	@Transient private String agent,mt_mv,vessel_name,mv_mt_flag,vcn,voyagestatus,nrt,grt,loa,gl_description;
	
	public String getGl_description() {
		return gl_description;
	}
	public void setGl_description(String gl_description) {
		this.gl_description = gl_description;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getMt_mv() {
		return mt_mv;
	}
	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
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
	public String getNrt() {
		return nrt;
	}
	public void setNrt(String nrt) {
		this.nrt = nrt;
	}
	public String getGrt() {
		return grt;
	}
	public void setGrt(String grt) {
		this.grt = grt;
	}
	public String getLoa() {
		return loa;
	}
	public void setLoa(String loa) {
		this.loa = loa;
	}
	public String getCredit_note_no() {
		return credit_note_no;
	}
	public void setCredit_note_no(String credit_note_no) {
		this.credit_note_no = credit_note_no;
	}
	public Date getCredit_note_date() {
		return credit_note_date;
	}
	public void setCredit_note_date(Date credit_note_date) {
		this.credit_note_date = credit_note_date;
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
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getCredit_note_amt() {
		return credit_note_amt;
	}
	public void setCredit_note_amt(String credit_note_amt) {
		this.credit_note_amt = credit_note_amt;
	}
	public String getSt_applicable() {
		return st_applicable;
	}
	public void setSt_applicable(String st_applicable) {
		this.st_applicable = st_applicable;
	}
	public String getTds_applicable() {
		return tds_applicable;
	}
	public void setTds_applicable(String tds_applicable) {
		this.tds_applicable = tds_applicable;
	}
	public String getSt_amt() {
		return st_amt;
	}
	public void setSt_amt(String st_amt) {
		this.st_amt = st_amt;
	}
	public String getEdu_cess() {
		return edu_cess;
	}
	public void setEdu_cess(String edu_cess) {
		this.edu_cess = edu_cess;
	}
	public String getH_edu_cess() {
		return h_edu_cess;
	}
	public void setH_edu_cess(String h_edu_cess) {
		this.h_edu_cess = h_edu_cess;
	}
	public String getTds_amt() {
		return tds_amt;
	}
	public void setTds_amt(String tds_amt) {
		this.tds_amt = tds_amt;
	}
	public String getGrand_tot_amt() {
		return grand_tot_amt;
	}
	public void setGrand_tot_amt(String grand_tot_amt) {
		this.grand_tot_amt = grand_tot_amt;
	}
	public String getApproved_by() {
		return approved_by;
	}
	public void setApproved_by(String approved_by) {
		this.approved_by = approved_by;
	}
	public String getRefund_order_no() {
		return refund_order_no;
	}
	public void setRefund_order_no(String refund_order_no) {
		this.refund_order_no = refund_order_no;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getEdi_gen_flag() {
		return edi_gen_flag;
	}
	public void setEdi_gen_flag(String edi_gen_flag) {
		this.edi_gen_flag = edi_gen_flag;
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

	public String getAccount_no() {
		return account_no;
	}

	public void setAccount_no(String account_no) {
		this.account_no = account_no;
	}

	public String getCredit_note_date_s() {
		credit_note_date_s=ModelUtil.dateYYYYToString(this.credit_note_date);
		return credit_note_date_s;
	}

	public void setCredit_note_date_s(String credit_note_date_s) {
		this.credit_note_date_s = credit_note_date_s;
		this.credit_note_date=ModelUtil.stringToDateYYYY(credit_note_date_s);
	}
	
	
	

}
