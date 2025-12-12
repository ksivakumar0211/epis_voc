package model.railwayOperation.transaction.placementForLoading;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;

import model.railwayOperation.master.line.LineEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.util.IAuditEBean;
import model.vessel.master.uom.UOMEBean;


@Entity
@IdClass(PlacementForLoadingHPK.class)
@Table(name="RO_TH_WAGON_PLACE_LOAD")
public class PlacementForLoadingEBean implements IAuditEBean,Serializable{
	
	private static final long serialVersionUID = 1L;

	@Id private String rake_no;
	@Id private String side_cd;
	
	/*//For Siding (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "rake_no", insertable = false, updatable = false)
	private RakeGenerationHdrEBean rakeGenerationHdrEBean;
	*/
	
	
	@Transient private String side_desc;
	//For Siding (starts)
	
	
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name ="side_cd" , insertable = false, updatable = false)
	
	@NotFound(action=NotFoundAction.IGNORE)
	@JoinColumn(name = "side_cd", referencedColumnName = "side_cd", insertable = false, updatable = false)
	@ManyToOne
	private SideEBean sideEBean;
	//For Siding (ends)
	

	@OneToMany(mappedBy="placementForLoadingEBean",cascade=CascadeType.ALL)
	private  List<PlacementForLoadingDetailEBean> detailList;
	
	
	
	private String agent_cd;
	@Transient private String agent;
	//For Unit Of Measurement(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	//For Unit Of Measurement(ends)
	
	private String line_cd;
	@Transient private String line_desc;
	//For Line Number (starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "line_cd", insertable = false, updatable = false)
	private LineEBean lineEBean;
	//For Line Number (ends)
	
	private String inside_out_flag;
	@Transient private String insideOutFlagDesc;
	
	private String total_cargo_qty;
	
	private String uom_cd;
	@Transient private String uom;
	//For Unit Of Measurement(starts)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_cd", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	//For Unit Of Measurement(ends)
	
	
	
	
	private String zone_id;
	private String remark;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	@Transient private String file_path;
	@Transient private String file_pathFileName;
	@Transient private String file_pathContentType;
	
	
	
	public List<PlacementForLoadingDetailEBean> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<PlacementForLoadingDetailEBean> detailList) {
		this.detailList = detailList;
	}
	
	//Getter Setter Methods starts
	public String getRake_no() {
		return rake_no;
	}
	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	public String getSide_cd() {
		return side_cd;
	}
	public void setSide_cd(String side_cd) {
		this.side_cd = side_cd;
	}
	public String getSide_desc() {
		if (this.sideEBean != null)
		{
			return this.sideEBean.getSide_desc();
		}
		return side_desc;
	}
	public void setSide_desc(String side_desc) {
		this.side_desc = side_desc;
	}
	
	public String getLine_cd() {
		return line_cd;
	}
	public void setLine_cd(String line_cd) {
		this.line_cd = line_cd;
	}
	public String getLine_desc() {
		if (this.lineEBean != null)
		{
			return this.lineEBean.getLine_desc();
		}
		return line_desc;
	}
	public void setLine_desc(String line_desc) {
		this.line_desc = line_desc;
	}
	public String getInside_out_flag() {
		return inside_out_flag;
	}
	public void setInside_out_flag(String inside_out_flag) {
		this.inside_out_flag = inside_out_flag;
	}
	public String getInsideOutFlagDesc() {
		if(this.inside_out_flag != null)
		{
			if(this.inside_out_flag.equals("I"))
				return "Inside";
			else 
				if(this.inside_out_flag.equals("O"))
					return "Outside";
				else
					return "...";
		}
		return insideOutFlagDesc;
	}
	public void setInsideOutFlagDesc(String insideOutFlagDesc) {
		this.insideOutFlagDesc = insideOutFlagDesc;
	}
	public String getTotal_cargo_qty() {
		return total_cargo_qty;
	}
	public void setTotal_cargo_qty(String total_cargo_qty) {
		this.total_cargo_qty = total_cargo_qty;
	}
	public String getUom_cd() {
		return uom_cd;
	}
	public void setUom_cd(String uom_cd) {
		this.uom_cd = uom_cd;
	}
	public String getUom() {
		if (this.uomEBean != null)
		{
			return this.uomEBean.getUom_desc();
		}
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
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
	public SideEBean getSideEBean() {
		return sideEBean;
	}
	public void setSideEBean(SideEBean sideEBean) {
		this.sideEBean = sideEBean;
	}
	public LineEBean getLineEBean() {
		return lineEBean;
	}
	public void setLineEBean(LineEBean lineEBean) {
		this.lineEBean = lineEBean;
	}
	/*public RakeGenerationHdrEBean getRakeGenerationHdrEBean() {
		return rakeGenerationHdrEBean;
	}
	public void setRakeGenerationHdrEBean(
			RakeGenerationHdrEBean rakeGenerationHdrEBean) {
		this.rakeGenerationHdrEBean = rakeGenerationHdrEBean;
	}*/
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getAgent() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public String getFile_path() {
		return file_path;
	}
	public void setFile_path(String file_path) {
		this.file_path = file_path;
	}
	public String getFile_pathFileName() {
		return file_pathFileName;
	}
	public void setFile_pathFileName(String file_pathFileName) {
		this.file_pathFileName = file_pathFileName;
	}
	public String getFile_pathContentType() {
		return file_pathContentType;
	}
	public void setFile_pathContentType(String file_pathContentType) {
		this.file_pathContentType = file_pathContentType;
	}
	
	
	
	//Getter Setter Methods ends
}
