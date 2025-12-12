package model.vessel.transaction.vslClrCrt;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;


@Entity
@Table(name = "VS_T_CLEARANCE_CERTF")

public class VesselClearanceCertificateEBean implements IAuditEBean,Serializable  {
    private static final long serialVersionUID = 1L;
    @Id
    private String clr_certf_no;
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date clr_certf_dt;
    @Transient
    private String clr_certf_dt_s;
   
    @Temporal(TemporalType.TIMESTAMP)
    private Date clearance_dt;
    @Transient
    private String  clearance_dt_s;
    private String captain_name;

    private String vessel_no;
    @Transient
    private String vessel_name;

    private String calinv_vcn;
 
    private String party_cd;
  
    private String bound_to;
   
    private String port_clr_to;

    private String no_of_crew;

    private String nrt;

    private String grt;
 
    private String mv_mt_flag;
    @Transient private String mvMtFlagDesc;//Priyanka added as per instruction of suvashish da @ 08.05.2013//
    
    private String rev_no;

    private String zone_id; //Priyanka added as per instruction of suvashish da @ 03.04.2013//
    
    private String del_flag,entry_certf_no,marin_dues_flag,remarks;
    @Transient
    private String agentName,loa,beam,anchorage_dt_s,berth_dt_s,lastportofcall,nextportofcall;
    
    String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String dummy; //Added By Priyanka
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date validity_dt; 
	@Transient private String validity_dt_s;
	
	private String exp_cargo_list;
	private String berth_hire_dues;
	
	
	private String cargo_ballast_flag;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="bound_to",insertable=false,updatable=false)
	private PortEBean lastPort;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="port_clr_to",insertable=false,updatable=false)
	private PortEBean nextPort;
	
	
//------- Added: Subhajit Starts -----------------------------------	
	@Transient
	private String marin_dues_flagDesc,voyage_number;
	
	public String getMarin_dues_flagDesc() {
		if(this.marin_dues_flag != null)
		{
			if(this.marin_dues_flag.equals("Y"))
				return "Yes";
			else 
				if(this.marin_dues_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return marin_dues_flagDesc;
	}
	
	public void setMarin_dues_flagDesc(String marin_dues_flagDesc) {
		this.marin_dues_flagDesc = marin_dues_flagDesc;
	}
	
//------- Added: Subhajit Ends --------------------------------------	
	
	 @Transient
		private String delFlagDesc;
		
		public String getDelFlagDesc() {
			if(this.del_flag != null)
			{
				if(this.del_flag.equals("N"))
					return "Yes";
				else 
					if(this.del_flag.equals("Y"))
						return "No";
					else
						return "...";
			}
			return delFlagDesc;
		}
    
    @Transient
    private String mtMvList;
	
	public String getMtMvList() {
		if(this.mv_mt_flag!=null)
		{
			if(this.mv_mt_flag.equals("T"))
				return "MT";
			else if(this.mv_mt_flag.equals("V"))
				return "MV";
			else
				return "...";
		}
		
		
		
		return mtMvList;
	}

	public void setMtMvList(String mtMvList) {
		this.mtMvList = mtMvList;
	}

	public String getClr_certf_no() {
		return clr_certf_no;
	}

	public void setClr_certf_no(String clr_certf_no) {
		this.clr_certf_no = clr_certf_no;
	}

	public Date getClr_certf_dt() {
		return clr_certf_dt;
	}

	public void setClr_certf_dt(Date clr_certf_dt) {
		this.clr_certf_dt = clr_certf_dt;
	}

	public Date getClearance_dt() {
		return clearance_dt;
	}

	public void setClearance_dt(Date clearance_dt) {
		this.clearance_dt = clearance_dt;
	}

	public String getCaptain_name() {
		return captain_name;
	}

	public void setCaptain_name(String captain_name) {
		this.captain_name = captain_name;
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

	public String getParty_cd() {
		return party_cd;
	}

	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}

	public String getBound_to() {
		return bound_to;
	}

	public void setBound_to(String bound_to) {
		this.bound_to = bound_to;
	}

	public String getPort_clr_to() {
		return port_clr_to;
	}

	public void setPort_clr_to(String port_clr_to) {
		this.port_clr_to = port_clr_to;
	}

	public String getNo_of_crew() {
		return no_of_crew;
	}

	public void setNo_of_crew(String no_of_crew) {
		this.no_of_crew = no_of_crew;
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

	public String getMv_mt_flag() {
		return mv_mt_flag;
	}

	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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

	public String getClr_certf_dt_s() {
		clr_certf_dt_s=ModelUtil.dateTimeYYYYToString(this.clr_certf_dt);
		return clr_certf_dt_s;
	}

	public void setClr_certf_dt_s(String clr_certf_dt_s) {
		
		this.clr_certf_dt=ModelUtil.stringToDateTimeYYYY(clr_certf_dt_s);
		this.clr_certf_dt_s = clr_certf_dt_s;
	
		
	}

	public String getClearance_dt_s() {
		clearance_dt_s=ModelUtil.dateTimeYYYYToString(this.clearance_dt);
		return clearance_dt_s;
	}

	public void setClearance_dt_s(String clearance_dt_s) {
		
		this.clearance_dt=ModelUtil.stringToDateTimeYYYY(clearance_dt_s);
		this.clearance_dt_s = clearance_dt_s;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public String getLoa() {
		return loa;
	}

	public void setLoa(String loa) {
		this.loa = loa;
	}

	public String getBeam() {
		return beam;
	}

	public void setBeam(String beam) {
		this.beam = beam;
	}

	public String getAnchorage_dt_s() {
		return anchorage_dt_s;
	}

	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
	}

	public String getBerth_dt_s() {
		return berth_dt_s;
	}

	public void setBerth_dt_s(String berth_dt_s) {
		this.berth_dt_s = berth_dt_s;
	}

	public String getLastportofcall() {
		if(this.lastPort != null)
			return this.lastPort.getPort_nm();
		return lastportofcall;
	}

	public void setLastportofcall(String lastportofcall) {
		this.lastportofcall = lastportofcall;
	}

	public String getNextportofcall() {
		if(this.nextPort != null)
			return this.nextPort.getPort_nm();
		return nextportofcall;
	}

	public void setNextportofcall(String nextportofcall) {
		this.nextportofcall = nextportofcall;
	}

	public String getEntry_certf_no() {
		return entry_certf_no;
	}

	public void setEntry_certf_no(String entry_certf_no) {
		this.entry_certf_no = entry_certf_no;
	}

	public String getMarin_dues_flag() {
		return marin_dues_flag;
	}

	public void setMarin_dues_flag(String marin_dues_flag) {
		this.marin_dues_flag = marin_dues_flag;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getDummy() {
		return dummy;
	}

	public void setDummy(String dummy) {
		this.dummy = dummy;
	}

	public String getRev_no() {
		return rev_no;
	}

	public void setRev_no(String rev_no) {
		this.rev_no = rev_no;
	}

	public String getVoyage_number() {
		return voyage_number;
	}

	public void setVoyage_number(String voyage_number) {
		this.voyage_number = voyage_number;
	}

	public Date getValidity_dt() {
		return validity_dt;
	}

	public void setValidity_dt(Date validity_dt) {
		this.validity_dt = validity_dt;
	}

	public String getValidity_dt_s() {
		validity_dt_s=ModelUtil.dateTimeYYYYToString(this.validity_dt);
		return validity_dt_s;
	}

	public void setValidity_dt_s(String validity_dt_s) {
		this.validity_dt_s = validity_dt_s;
		this.validity_dt=ModelUtil.stringToDateTimeYYYY(validity_dt_s);
	}

	public String getExp_cargo_list() {
		return exp_cargo_list;
	}

	public void setExp_cargo_list(String exp_cargo_list) {
		this.exp_cargo_list = exp_cargo_list;
	}

	public String getBerth_hire_dues() {
		return berth_hire_dues;
	}

	public void setBerth_hire_dues(String berth_hire_dues) {
		this.berth_hire_dues = berth_hire_dues;
	}

	public String getCargo_ballast_flag() {
		return cargo_ballast_flag;
	}

	public void setCargo_ballast_flag(String cargo_ballast_flag) {
		this.cargo_ballast_flag = cargo_ballast_flag;
	}

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	public PortEBean getLastPort() {
		return lastPort;
	}

	public void setLastPort(PortEBean lastPort) {
		this.lastPort = lastPort;
	}

	public PortEBean getNextPort() {
		return nextPort;
	}

	public void setNextPort(PortEBean nextPort) {
		this.nextPort = nextPort;
	}

	public String getMvMtFlagDesc() {
		if(this.mv_mt_flag != null)
		{
			if(this.mv_mt_flag.equals("V"))
				return "MV";
			else 
				if(this.mv_mt_flag.equals("T"))
					return "MT";
				else
					return "...";
		}
		return mvMtFlagDesc;
	}

	public void setMvMtFlagDesc(String mvMtFlagDesc) {
		this.mvMtFlagDesc = mvMtFlagDesc;
	}
   
}
