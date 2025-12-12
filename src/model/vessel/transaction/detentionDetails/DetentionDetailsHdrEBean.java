package model.vessel.transaction.detentionDetails;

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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import javax.persistence.Table;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;

@Entity
@Table(name="VS_TH_DETENTION")
public class DetentionDetailsHdrEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	private String dtn_id;
	private String vessel_no, party_code, del_flag, total_dtn_time;
	@Temporal(TemporalType.TIMESTAMP)
	private Date anchorage_dt,pilot_board_dt,berth_dt;
	
	private String zone_id;
	
	@Transient private String totalDtnTimeDisplay;
	
	
	public Date getAnchorage_dt() {
		return anchorage_dt;
	}
	public void setAnchorage_dt(Date anchorage_dt) {
		this.anchorage_dt = anchorage_dt;
	}
	public Date getPilot_board_dt() {
		return pilot_board_dt;
	}
	public void setPilot_board_dt(Date pilot_board_dt) {
		this.pilot_board_dt = pilot_board_dt;
	}
	public Date getBerth_dt() {
		return berth_dt;
	}
	public void setBerth_dt(Date berth_dt) {
		this.berth_dt = berth_dt;
	}
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;

	@OneToMany(mappedBy="detentionHdr",cascade=CascadeType.ALL)
    private List<DetentionDetailsDtlEBean> detentionDTL;
	
///////////////////////////////////////////////////////////////////////////
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	private VesselNoEBean vslNoEBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	@Transient private AgentRegistrationEBean agRegEBean;
	
	@Transient
	private String agent_nm;
	
	@Transient
	private String vessel_name, calinv_vcn, mv_mt_flag,voyageNo;
	
	
//////////////////////////////////////////////////////////////////////////
// subhajit 	
	
	/** Prosenjit start addition on 05.11.2012. **/
	/** transient field added on 05.11.12,by Prosenjit as instructed by Suvahsis da. **/
	@Transient
	private String vcn,imoNumber, vslTypeName,  mt_mv, vslName;	
	@Transient
	private String anchorageDate_s,pilot_board_dt_s,berth_dt_s;
	
    
    public String getAnchorageDate_s() {
    	anchorageDate_s=ModelUtil.dateTimeYYYYToString(this.anchorage_dt);
		return anchorageDate_s;
	}
	public void setAnchorageDate_s(String anchorageDate_s) {
		this.anchorage_dt=ModelUtil.stringToDateTimeYYYY(anchorageDate_s);
		this.anchorageDate_s = anchorageDate_s;
	}
	public String getPilot_board_dt_s() {
		pilot_board_dt_s=ModelUtil.dateTimeYYYYToString(this.pilot_board_dt);
		return pilot_board_dt_s;
	}
	public void setPilot_board_dt_s(String pilot_board_dt_s) {
		this.pilot_board_dt=ModelUtil.stringToDateTimeYYYY(pilot_board_dt_s);
		this.pilot_board_dt_s = pilot_board_dt_s;
	}
	public String getBerth_dt_s() {
		berth_dt_s=ModelUtil.dateTimeYYYYToString(this.berth_dt);
		return berth_dt_s;
	}
	public void setBerth_dt_s(String berth_dt_s) {
		this.berth_dt =ModelUtil.stringToDateTimeYYYY(berth_dt_s);
		this.berth_dt_s = berth_dt_s;
	}
	//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	@Transient private VesselInfoViewEBean vesInfoVwEBean;
	public VesselInfoViewEBean getVesInfoVwEBean() {
		return vesInfoVwEBean;
	}
	public void setVesInfoVwEBean(VesselInfoViewEBean vesInfoVwEBean) {
		this.vesInfoVwEBean = vesInfoVwEBean;
	}

	public String getVcn() {
		if (this.vesInfoVwEBean != null)
		{
			return this.vesInfoVwEBean.getCalinv_vcn();
		}
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getImoNumber() {
		if (this.vesInfoVwEBean != null)
		{
			return this.vesInfoVwEBean.getImo_number();
		}
		return imoNumber;
	}
	public void setImoNumber(String imoNumber) {
		this.imoNumber = imoNumber;
	}
	public String getVslTypeName() {
		if (this.vesInfoVwEBean != null)
		{
			return this.vesInfoVwEBean.getVessel_typenm();
		}
		return vslTypeName;
	}
	public void setVslTypeName(String vslTypeName) {
		this.vslTypeName = vslTypeName;
	}
	
	public String getMt_mv() {
		if (this.vesInfoVwEBean != null)
		{
			return this.vesInfoVwEBean.getMt_mv();
		}
		return mt_mv;
	}
	public void setMt_mv(String mt_mv) {
		this.mt_mv = mt_mv;
	}
	public String getVslName() {
		if (this.vesInfoVwEBean != null)
		{
			return this.vesInfoVwEBean.getVessel_name();
		}
		return vslName;
	}
	public void setVslName(String vslName) {
		this.vslName = vslName;
	}
	
	/** Prosenjit start addition on 05.11.2012. **/
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}

	public String getMv_mt_flag() {
		return mv_mt_flag;
	}

	public void setMv_mt_flag(String mv_mt_flag) {
		this.mv_mt_flag = mv_mt_flag;
	}
//subhajit	
	public String getDtn_id() {
		return dtn_id;
	}

	public void setDtn_id(String dtn_id) {
		this.dtn_id = dtn_id;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getParty_code() {
		return party_code;
	}

	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDelFlagDesc() {
		return delFlagDesc;
	}

	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}

	public List<DetentionDetailsDtlEBean> getDetentionDTL() {
		return detentionDTL;
	}

	public void setDetentionDTL(List<DetentionDetailsDtlEBean> detentionDTL) {
		this.detentionDTL = detentionDTL;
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

	public VesselNoEBean getVslNoEBean() {
		return vslNoEBean;
	}

	public void setVslNoEBean(VesselNoEBean vslNoEBean) {
		this.vslNoEBean = vslNoEBean;
	}

	public String getTotal_dtn_time() {
		return total_dtn_time;
	}

	public void setTotal_dtn_time(String total_dtn_time) {
		this.total_dtn_time = total_dtn_time;
	}
///////////////////////////////////////////////////////////////////
	
	public AgentRegistrationEBean getAgRegEBean() {
		return agRegEBean;
	}

	public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
		this.agRegEBean = agRegEBean;
	}

	public String getAgent_nm() {
		if (this.agRegEBean != null)
		{
			return this.agRegEBean.getAgent_nm();
		}
		return agent_nm;
	}
	

	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	public String getTotalDtnTimeDisplay() {
		if(this.total_dtn_time != null)
		{
			try {
				int dtnDurationInMin=Integer.parseInt(this.total_dtn_time);
				int hr=dtnDurationInMin/60;
				int min=dtnDurationInMin%60;
				
				String hour =  ((hr < 10) ? "0"+hr : hr).toString();
				String minute = ((min < 10) ? "0"+min : min).toString();
				
				String dtnDurationWords=hour+":"+minute;
				
				return dtnDurationWords;
			} catch (NumberFormatException e) {
				return total_dtn_time;
			}
		}
		return totalDtnTimeDisplay;
	}
	public void setTotalDtnTimeDisplay(String totalDtnTimeDisplay) {
		this.totalDtnTimeDisplay = totalDtnTimeDisplay;
	}
	
//////////////////////////////////////////////////////////////////
	
}
