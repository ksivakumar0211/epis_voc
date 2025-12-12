/*********************************************************************
*
* File Name:				PlacementForLoadEmptyLoadingHdrEBean.java
* Date of Creation:		    22-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.railwayOperation.transaction.placementForLoadEmptyLoading;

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
import model.railwayOperation.master.line.LineEBean;
import model.railwayOperation.master.sideType.SideEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.util.IAuditEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="RO_TH_WAGON_PLACE_UNLOAD_LOAD")
public class PlacementForLoadEmptyLoadingHdrEBean implements IAuditEBean,Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String rake_no;
	
	private String side_cd;
	private String agent_cd;
	private String line_cd;
	private String inside_out_flag;
	private String total_cargo_qty;
	private String uom_cd;
	private String zone_id;
	private String remark;
	
	@Transient private String insideOutFlagDesc; 
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String uomDesc; //Priyanka Added
	
	@OneToMany(mappedBy="placementForLoadEmptyLoadingHdr",cascade=CascadeType.ALL)
    private List<PlacementForLoadEmptyLoadingDtlEBean> placementForLoadEmptyLoadingDtl;
	
	
	
	public List<PlacementForLoadEmptyLoadingDtlEBean> getPlacementForLoadEmptyLoadingDtl() {
		return placementForLoadEmptyLoadingDtl;
	}
	public void setPlacementForLoadEmptyLoadingDtl(
			List<PlacementForLoadEmptyLoadingDtlEBean> placementForLoadEmptyLoadingDtl) {
		this.placementForLoadEmptyLoadingDtl = placementForLoadEmptyLoadingDtl;
	}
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
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getLine_cd() {
		return line_cd;
	}
	public void setLine_cd(String line_cd) {
		this.line_cd = line_cd;
	}
	public String getInside_out_flag() {
		return inside_out_flag;
	}
	public void setInside_out_flag(String inside_out_flag) {
		this.inside_out_flag = inside_out_flag;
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
	/* Mapping with Side Starts */
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "side_cd", insertable = false, updatable = false)
	private SideEBean sideEBean;
	
	@Transient private String sideDesc;
	/* Mapping with Side Ends */

	public SideEBean getSideEBean() {
		return sideEBean;
	}
	public void setSideEBean(SideEBean sideEBean) {
		this.sideEBean = sideEBean;
	}
	public String getSideDesc() {
		if (this.sideEBean != null)
		{
			return this.sideEBean.getSide_desc();
		}
		return sideDesc;
	}
	public void setSideDesc(String sideDesc) {
		this.sideDesc = sideDesc;
	}
	
	// Mapping with Agent for Agent Name //
	
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
			private AgentRegistrationEBean agRegEBean;
			
			@Transient private String agentNm;
			
		// Mapping with Agent for Agent Name //
			
			public AgentRegistrationEBean getAgRegEBean() {
				return agRegEBean;
			}
			public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
				this.agRegEBean = agRegEBean;
			}
			public String getAgentNm() {
				if (this.agRegEBean != null)
				{
					return this.agRegEBean.getAgent_nm();
				}
				return agentNm;
			}
			public void setAgentNm(String agentNm) {
				this.agentNm = agentNm;
			}
			
			/* Mapping with Line Starts */
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "line_cd", insertable = false, updatable = false)
			private LineEBean lineEBean;
			
			@Transient private String lineDesc;
			/* Mapping with Line Ends */

			public LineEBean getLineEBean() {
				return lineEBean;
			}
			public void setLineEBean(LineEBean lineEBean) {
				this.lineEBean = lineEBean;
			}
			public String getLineDesc() {
				if (this.lineEBean != null)
				{
					return this.lineEBean.getLine_desc();
				}
				return lineDesc;
			}
			public void setLineDesc(String lineDesc) {
				this.lineDesc = lineDesc;
			}
			
			/* Mapping with Rake Starts */
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "rake_no", insertable = false, updatable = false)
			private RakeGenerationHdrEBean rakeEBean;
			
//			@Transient private String trainName;
			/* Mapping with Rake Ends */



			public RakeGenerationHdrEBean getRakeEBean() {
				return rakeEBean;
			}
			public void setRakeEBean(RakeGenerationHdrEBean rakeEBean) {
				this.rakeEBean = rakeEBean;
			}
			public String getUomDesc() {
				return uomDesc;
			}
			public void setUomDesc(String uomDesc) {
				this.uomDesc = uomDesc;
			}

}
