package model.portOperation.transaction.deliveryOrder;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;


@Entity
@Table(name="PO_T_DELIVERY_ORDER_TR")
public class DeliveryOrderEBean implements IAuditEBean,Serializable{

	private static final long serialVersionUID = 1L;
	
	// Added by prosenjit on 24.09.2012,as instructed by Subhabrata da.
	@Transient String no_of_do;
	// End of Addition by prosenjit on 24.09.2012,as instructed by Subhabrata da.
	
	@Id
	private String do_doc_number;
	private String cargo_release_id;
	
	@Temporal(TemporalType.DATE)
	private Date release_date;
	@Transient
	private String release_date_s; 
	
	private String ia_ea_no;
	private String item_no;
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient
	private String igm_date_s;
	
	private String line_no; 
	private String sub_line_no; 
	private String sb_no;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient
	private String sb_date_s;
	
	/* Added by Soumita on 15.12.2012 to include Pending Qty in Cargo Release LOV*/
	@Transient
	private String pendingQty;
	/* Adding ends : Soumita */
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date do_time;
	@Transient
	private String do_time_s;
	
	private String do_issued_to;
	private String contact_no; 
	private String party_code; 
	@Transient
	private String agent_name;; 
	private String vechile_no;
	private String cargo_code; 
	@Transient
	private String cargo_code_desc; 
	private String uom;
	@Transient
	private String uom_desc;
	private String package_cd;
	@Transient
	private String package_cd_desc;
	private String zone_id; 
	private String do_clouser; 
	private String do_activity; 
	private String do_qty; 
	private String i_e_flag;
	
	
	@Temporal(TemporalType.DATE)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.DATE)
	private Date modified_on;
	private String modified_by;
	private String gate_pass_number;
	
		
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="uom",referencedColumnName="uom_cd", insertable=false,updatable=false)
	private UOMEBean uomEBean ;
	
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cargo_code",referencedColumnName="cargo_cd", insertable=false,updatable=false)
	private CargoEBean cargoEBean ;
	
	
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="party_code",referencedColumnName="party_cd", insertable=false,updatable=false)
	private AgentRegistrationEBean agentEBean ;
	
	
	

	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="package_cd",referencedColumnName="package_type_code", insertable=false,updatable=false)
	private PCSPackageTypeEBean packageEBean ;
	
	public String getDo_doc_number() {
		return do_doc_number;
	}
	public void setDo_doc_number(String do_doc_number) {
		this.do_doc_number = do_doc_number;
	}
	public String getCargo_release_id() {
		return cargo_release_id;
	}
	public void setCargo_release_id(String cargo_release_id) {
		this.cargo_release_id = cargo_release_id;
	}
	
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	
	public String getLine_no() {
		return line_no;
	}
	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}
	public String getSub_line_no() {
		return sub_line_no;
	}
	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	
	
	public String getDo_issued_to() {
		return do_issued_to;
	}
	public void setDo_issued_to(String do_issued_to) {
		this.do_issued_to = do_issued_to;
	}
	public String getContact_no() {
		return contact_no;
	}
	public void setContact_no(String contact_no) {
		this.contact_no = contact_no;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getVechile_no() {
		return vechile_no;
	}
	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getPackage_cd() {
		return package_cd;
	}
	public void setPackage_cd(String package_cd) {
		this.package_cd = package_cd;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getDo_clouser() {
		return do_clouser;
	}
	public void setDo_clouser(String do_clouser) {
		this.do_clouser = do_clouser;
	}
	public String getDo_activity() {
		return do_activity;
	}
	public void setDo_activity(String do_activity) {
		this.do_activity = do_activity;
	}
	public String getDo_qty() {
		return do_qty;
	}
	public void setDo_qty(String do_qty) {
		this.do_qty = do_qty;
	}
	public String getI_e_flag() {
		if(i_e_flag.equalsIgnoreCase("I"))
			this.i_e_flag="Import";
		else if(i_e_flag.equalsIgnoreCase("E"))
			this.i_e_flag="Export";
		else if(i_e_flag.equalsIgnoreCase("T"))
			this.i_e_flag="Transshipment";
		
		return i_e_flag;
	}
	public void setI_e_flag(String i_e_flag) {
		this.i_e_flag = i_e_flag;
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
	
	
	//=================================Date/Time=====================
	public Date getRelease_date() {
		return release_date;
	}
	public void setRelease_date(Date release_date) {
		this.release_date = release_date;
	}
	public String getRelease_date_s() {
		release_date_s=ModelUtil.dateToString(this.release_date);
		return release_date_s;
	}
	public void setRelease_date_s(String release_date_s) {
		this.release_date_s = release_date_s;
		this.release_date=ModelUtil.stringToDate(release_date_s);
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDate(igm_date_s);
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDate(sb_date_s);
	}
	public Date getDo_time() {
		return do_time;
	}
	public void setDo_time(Date do_time) {
		this.do_time = do_time;
	}
	
	public String getDo_time_s() {
		do_time_s=ModelUtil.dateTimeYYYYToString(this.do_time);
		return do_time_s;
		
	}
	public void setDo_time_s(String do_time_s) {
		this.do_time_s = do_time_s;
		this.do_time=ModelUtil.stringToDateTimeYYYY(do_time_s);
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public String getAgent_name() {
		if(agentEBean!=null)
			this.agent_name=agentEBean.getAgent_nm();
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getPackage_cd_desc() {
		if(packageEBean!=null)
			this.package_cd_desc=packageEBean.getPackage_type_desc();
		
		return package_cd_desc;
	}
	public void setPackage_cd_desc(String package_cd_desc) {
		this.package_cd_desc = package_cd_desc;
	}
	
	public String getCargo_code_desc() {
		
		if(cargoEBean!=null)
			this.cargo_code_desc=cargoEBean.getCargo_cd_desc();
		return cargo_code_desc;
	}
	public void setCargo_code_desc(String cargo_code_desc) {
		this.cargo_code_desc = cargo_code_desc;
	}
	public String getUom_desc() {
		if(uomEBean!=null)
			this.uom_desc=uomEBean.getUom_desc();
		return uom_desc;
	}
	public void setUom_desc(String uom_desc) {
		this.uom_desc = uom_desc;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public AgentRegistrationEBean getAgentEBean() {
		return agentEBean;
	}
	public void setAgentEBean(AgentRegistrationEBean agentEBean) {
		this.agentEBean = agentEBean;
	}
	public PCSPackageTypeEBean getPackageEBean() {
		return packageEBean;
	}
	public void setPackageEBean(PCSPackageTypeEBean packageEBean) {
		this.packageEBean = packageEBean;
	}
	public String getGate_pass_number() {
		return gate_pass_number;
	}
	public void setGate_pass_number(String gate_pass_number) {
		this.gate_pass_number = gate_pass_number;
	}
	
	// Added by prosenjit on 24.09.2012,as instructed by Subhabrata da.
	public String getNo_of_do() {
		return no_of_do;
	}
	public void setNo_of_do(String no_of_do) {
		this.no_of_do = no_of_do;
	}
	// End of Addition by prosenjit on 24.09.2012,as instructed by Subhabrata da.
	
	/* Added by Soumita on 15.12.2012 to include Pending Qty in Cargo Release LOV*/
	public String getPendingQty() {
		return pendingQty;
	}
	
	public void setPendingQty(String pendingQty) {
		this.pendingQty = pendingQty;
	}
	/* Adding ends : Soumita */
	
}
