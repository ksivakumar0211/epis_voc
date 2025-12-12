package model.view;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.chlp.application.agentIndent.CHLPAgentIndentHeaderEBean;
import model.portOperation.master.scheduleOfFreePeriod.ScheduleOfFreePeriodEBean;

@Entity
@IdClass(CHLPVCNWiseCargoViewPK.class)
@Table(name="CHLP_VCN_WISE_CARGO_VW") 
public class CHLPVCNWiseCargoViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5670906655665168141L;
	
	@Id private String vcn;
	private String cargo_cd;
	private String cargo_cd_desc;
	@Id private String manning_scale_id;
	private String operation_desc;

//	@OneToOne(cascade = CascadeType.ALL)
//	@JoinColumn(name = "manning_scale_id")
//	@Transient private CHLPAgentIndentHeaderEBean indentHeaderEBean;
	
	/**
	 * @return the vcn
	 */
	public String getVcn() {
		return vcn;
	}
	/**
	 * @param vcn the vcn to set
	 */
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	
	/**
	 * @return the cargo_cd
	 */
	public String getCargo_cd() {
		return cargo_cd;
	}
	/**
	 * @param cargo_cd the cargo_cd to set
	 */
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	
	/**
	 * @return the cargo_cd_desc
	 */
	public String getCargo_cd_desc() {
		return cargo_cd_desc;
	}
	/**
	 * @param cargo_cd_desc the cargo_cd_desc to set
	 */
	public void setCargo_cd_desc(String cargo_cd_desc) {
		this.cargo_cd_desc = cargo_cd_desc;
	}
	
	/**
	 * @return the manning_scale_id
	 */
	public String getManning_scale_id() {
		return manning_scale_id;
	}
	/**
	 * @param manning_scale_id the manning_scale_id to set
	 */
	public void setManning_scale_id(String manning_scale_id) {
		this.manning_scale_id = manning_scale_id;
	}
	
	/**
	 * @return the indentHeaderEBean
	 */
//	public CHLPAgentIndentHeaderEBean getIndentHeaderEBean() {
//		return indentHeaderEBean;
//	}
	/**
	 * @param indentHeaderEBean the indentHeaderEBean to set
	 */
//	public void setIndentHeaderEBean(CHLPAgentIndentHeaderEBean indentHeaderEBean) {
//		this.indentHeaderEBean = indentHeaderEBean;
//	}
	/**
	 * @return the operation_desc
	 */
	public String getOperation_desc() {
		return operation_desc;
	}
	/**
	 * @param operation_desc the operation_desc to set
	 */
	public void setOperation_desc(String operation_desc) {
		this.operation_desc = operation_desc;
	}	
	
	
}
