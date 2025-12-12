package model.vessel.master.vesselNo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;

@Entity
@Table(name="VS_T_VESSEL_NUMBER") 

public class VesselNoEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String vessel_no; // PK
	
	private String calinv_vcn;
	private String voyage_number;
	private String party_cd;

	private String flg_sail_out;
	private String del_flag;
	
	private String zone_id; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String flag_vsl_allow_without_asst; // Priyanka Added
	@Transient private String flagVslAllowWithoutAsstDesc; // Priyanka Added
	
	private String cancel_flag; // Priyanka Added
	@Transient private String cancelFlagDesc,svagent,imp_exp,cargodesc,ton,status_foreign_coastal_reg; // Priyanka Added
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cancel_dt;
	@Transient private String cancel_dt_s;
	

	public String getStatus_foreign_coastal_reg() {
		if(this.status_foreign_coastal_reg != null)
		{
			if(this.status_foreign_coastal_reg.equals("F"))
				return "Foreign";
			else 
				if(this.status_foreign_coastal_reg.equals("C"))
					return "Coastal";
				else
					return "...";
		}
		
		return status_foreign_coastal_reg;
	}

	public void setStatus_foreign_coastal_reg(String status_foreign_coastal_reg) {
		this.status_foreign_coastal_reg = status_foreign_coastal_reg;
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

	private String allow_remarks; // Priyanka Added
	private String cancel_remarks; // Priyanka Added
	   

	//Priyanka Starts:Mapping For Agent and vessel name//
	
		@Transient	private String agent_nm;
		@Transient	private String vessel_name;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "vessel_no")
		@Transient private DetentionDetailsHdrEBean dtnHdrEBean;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "vessel_no")
		@Transient private BerthPlanningHdrEBean berthPlanningHdrEBean;
		
	//Priyanka Ends:Mapping For Agent and vessel name//
		
	
	// Ayan Start
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vessel_no")
	@Transient private ImportExportApplicationHeaderEBean importExport;
	
	// Ayan End
	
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

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getVoyage_number() {
		return voyage_number;
	}

	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getFlg_sail_out() {
		return flg_sail_out;
	}

	public void setFlg_sail_out(String flg_sail_out) {
		this.flg_sail_out = flg_sail_out;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public DetentionDetailsHdrEBean getDtnHdrEBean() {
		return dtnHdrEBean;
	}

	public void setDtnHdrEBean(DetentionDetailsHdrEBean dtnHdrEBean) {
		this.dtnHdrEBean = dtnHdrEBean;
	}

	//Priyanka Starts:Mapping For Agent and vessel name//
	
	public String getAgent_nm() {
		return agent_nm;
	}
	
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	
	//Priyanka Ends:Mapping For Agent and vessel name//
	public ImportExportApplicationHeaderEBean getImportExport() {
		return importExport;
	}

	public void setImportExport(ImportExportApplicationHeaderEBean importExport) {
		this.importExport = importExport;
	}
	//Priyanka Starts:Mapping//
	
	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	//Priyanka Ends:Mapping//

	public BerthPlanningHdrEBean getBerthPlanningHdrEBean() {
		return berthPlanningHdrEBean;
	}

	public void setBerthPlanningHdrEBean(BerthPlanningHdrEBean berthPlanningHdrEBean) {
		this.berthPlanningHdrEBean = berthPlanningHdrEBean;
	}

	public String getFlag_vsl_allow_without_asst() {
		return flag_vsl_allow_without_asst;
	}

	public void setFlag_vsl_allow_without_asst(String flag_vsl_allow_without_asst) {
		this.flag_vsl_allow_without_asst = flag_vsl_allow_without_asst;
	}

	public String getFlagVslAllowWithoutAsstDesc() {
		if(this.flag_vsl_allow_without_asst != null)
		{
			if(this.flag_vsl_allow_without_asst.equals("Y"))
				return "Yes";
			else 
				if(this.flag_vsl_allow_without_asst.equals("N"))
					return "No";
				else
					return "...";
		}
		return flagVslAllowWithoutAsstDesc;
	}

	public void setFlagVslAllowWithoutAsstDesc(String flagVslAllowWithoutAsstDesc) {
		this.flagVslAllowWithoutAsstDesc = flagVslAllowWithoutAsstDesc;
	}

	public String getCancel_flag() {
		return cancel_flag;
	}

	public void setCancel_flag(String cancel_flag) {
		this.cancel_flag = cancel_flag;
	}

	public String getCancelFlagDesc() {
		if(this.cancel_flag != null)
		{
			if(this.cancel_flag.equals("Y"))
				return "Yes";
			else 
				if(this.cancel_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return cancelFlagDesc;
	}
	
	public void setCancelFlagDesc(String cancelFlagDesc) {
		this.cancelFlagDesc = cancelFlagDesc;
	}

	public String getAllow_remarks() {
		return allow_remarks;
	}

	public void setAllow_remarks(String allow_remarks) {
		this.allow_remarks = allow_remarks;
	}

	public String getCancel_remarks() {
		return cancel_remarks;
	}

	public void setCancel_remarks(String cancel_remarks) {
		this.cancel_remarks = cancel_remarks;
	}

	public Date getCancel_dt() {
		return cancel_dt;
	}

	public void setCancel_dt(Date cancel_dt) {
		this.cancel_dt = cancel_dt;
	}

	public String getCancel_dt_s() {
		cancel_dt_s=ModelUtil.dateTimeYYYYToString(this.cancel_dt);
		return cancel_dt_s;
	}

	public void setCancel_dt_s(String cancel_dt_s) {
		this.cancel_dt_s = cancel_dt_s;
		this.cancel_dt=ModelUtil.stringToDateTimeYYYY(cancel_dt_s);
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

}
