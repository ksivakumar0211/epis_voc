package model.chlp.application.agentIndent;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.master.spop.CHLPSpecialOperationEBean;
import model.util.IAuditEBean;

@Entity
@IdClass(CHLPAgentInfoDetailPK.class)
@Table(name="CHLP_TD_AGENT_INDENT_INFO")
public class CHLPAgentInfoDetailEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String indent_code; 
	@Id private String gang_number; 
	
	private String mode_of_operation_id; 
	@Transient private String mode_of_operation_name;
	
	private String is_dust_allow; 
	private String is_crane_allow; 
	
	private String obs; 
	@Transient private String obsValue; 
	@Transient private String obsReadOnly; 
	@Transient private String obsDisplay; 
	
	private String tc; 
	@Transient private String tcMin; 
	@Transient private String tcMax;
	@Transient private String tcDisplay;
	
	private String mai; 
	@Transient private String maiMin; 
	@Transient private String maiMax;
	@Transient private String maiDisplay;
	
	private String wm; 
	@Transient private String wmMin; 
	@Transient private String wmMax;
	@Transient private String wmDisplay;
	
	private String sm; 
	@Transient private String smMin; 
	@Transient private String smMax;
	@Transient private String smDisplay;
	
	private String maz; 
	@Transient private String mazMin; 
	@Transient private String mazMax;
	@Transient private String mazDisplay;
	
	private String act_deact_flag; 
	private String created_by; 
	private Date created_on; 
	private String modified_by; 
	private Date modified_on; 
	
	private String spec_op_id;
	@Transient private String spec_op_name;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="mode_of_operation_id",referencedColumnName="mode_of_operation_id",insertable=false, updatable=false)
	private CHLPModeOfOperationEBean modeOfOperation;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="spec_op_id",referencedColumnName="special_op_id",insertable=false, updatable=false)
	private CHLPSpecialOperationEBean specialOperation;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="indent_code",referencedColumnName="indent_code",insertable=false, updatable=false)
				  }
				)
	private CHLPAgentIndentHeaderEBean indentHeader;
	
	public String getIndent_code() {
		return indent_code;
	}
	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}
	public String getGang_number() {
		return gang_number;
	}
	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
	}
	public String getMode_of_operation_id() {
		return mode_of_operation_id;
	}
	public void setMode_of_operation_id(String mode_of_operation_id) {
		this.mode_of_operation_id = mode_of_operation_id;
	}
	public String getIs_dust_allow() {
		return is_dust_allow;
	}
	public void setIs_dust_allow(String is_dust_allow) {
		this.is_dust_allow = is_dust_allow;
	}
	public String getIs_crane_allow() {
		return is_crane_allow;
	}
	public void setIs_crane_allow(String is_crane_allow) {
		this.is_crane_allow = is_crane_allow;
	}
	public String getObs() {
		return obs;
	}
	public void setObs(String obs) {
		this.obs = obs;
	}
	public String getTc() {
		return tc;
	}
	public void setTc(String tc) {
		this.tc = tc;
	}
	public String getMai() {
		return mai;
	}
	public void setMai(String mai) {
		this.mai = mai;
	}
	public String getWm() {
		return wm;
	}
	public void setWm(String wm) {
		this.wm = wm;
	}
	public String getSm() {
		return sm;
	}
	public void setSm(String sm) {
		this.sm = sm;
	}
	public String getMaz() {
		return maz;
	}
	public void setMaz(String maz) {
		this.maz = maz;
	}
	public String getAct_deact_flag() {
		return act_deact_flag;
	}
	public void setAct_deact_flag(String act_deact_flag) {
		this.act_deact_flag = act_deact_flag;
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
	public String getSpec_op_id() {
		return spec_op_id;
	}
	public void setSpec_op_id(String spec_op_id) {
		this.spec_op_id = spec_op_id;
	}
	public CHLPAgentIndentHeaderEBean getIndentHeader() {
		return indentHeader;
	}
	public void setIndentHeader(CHLPAgentIndentHeaderEBean indentHeader) {
		this.indentHeader = indentHeader;
	}
	public String getObsValue() {
		return obsValue;
	}
	public void setObsValue(String obsValue) {
		this.obsValue = obsValue;
	}
	public String getObsReadOnly() {
		return obsReadOnly;
	}
	public void setObsReadOnly(String obsReadOnly) {
		this.obsReadOnly = obsReadOnly;
	}
	public String getTcMin() {
		return tcMin;
	}
	public void setTcMin(String tcMin) {
		this.tcMin = tcMin;
	}
	public String getTcMax() {
		return tcMax;
	}
	public void setTcMax(String tcMax) {
		this.tcMax = tcMax;
	}
	public String getMaiMin() {
		return maiMin;
	}
	public void setMaiMin(String maiMin) {
		this.maiMin = maiMin;
	}
	public String getMaiMax() {
		return maiMax;
	}
	public void setMaiMax(String maiMax) {
		this.maiMax = maiMax;
	}
	public String getWmMin() {
		return wmMin;
	}
	public void setWmMin(String wmMin) {
		this.wmMin = wmMin;
	}
	public String getWmMax() {
		return wmMax;
	}
	public void setWmMax(String wmMax) {
		this.wmMax = wmMax;
	}
	public String getSmMin() {
		return smMin;
	}
	public void setSmMin(String smMin) {
		this.smMin = smMin;
	}
	public String getSmMax() {
		return smMax;
	}
	public void setSmMax(String smMax) {
		this.smMax = smMax;
	}
	public String getMazMin() {
		return mazMin;
	}
	public void setMazMin(String mazMin) {
		this.mazMin = mazMin;
	}
	public String getMazMax() {
		return mazMax;
	}
	public void setMazMax(String mazMax) {
		this.mazMax = mazMax;
	}
	public String getTcDisplay() {
		return tcDisplay;
	}
	public void setTcDisplay(String tcDisplay) {
		this.tcDisplay = tcDisplay;
	}
	public String getMaiDisplay() {
		return maiDisplay;
	}
	public void setMaiDisplay(String maiDisplay) {
		this.maiDisplay = maiDisplay;
	}
	public String getWmDisplay() {
		return wmDisplay;
	}
	public void setWmDisplay(String wmDisplay) {
		this.wmDisplay = wmDisplay;
	}
	public String getSmDisplay() {
		return smDisplay;
	}
	public void setSmDisplay(String smDisplay) {
		this.smDisplay = smDisplay;
	}
	public String getMazDisplay() {
		return mazDisplay;
	}
	public void setMazDisplay(String mazDisplay) {
		this.mazDisplay = mazDisplay;
	}
	public String getObsDisplay() {
		return obsDisplay;
	}
	public void setObsDisplay(String obsDisplay) {
		this.obsDisplay = obsDisplay;
	}
	public String getMode_of_operation_name() {
		if(this.modeOfOperation != null)
			return this.modeOfOperation.getMode_of_operation();
		return mode_of_operation_name;
	}
	public void setMode_of_operation_name(String mode_of_operation_name) {
		this.mode_of_operation_name = mode_of_operation_name;
	}
	public String getSpec_op_name() {
		if(this.specialOperation != null)
			return this.specialOperation.getSpecial_op_desc();
		return spec_op_name;
	}
	public void setSpec_op_name(String spec_op_name) {
		this.spec_op_name = spec_op_name;
	}
	public CHLPModeOfOperationEBean getModeOfOperation() {
		return modeOfOperation;
	}
	public void setModeOfOperation(CHLPModeOfOperationEBean modeOfOperation) {
		this.modeOfOperation = modeOfOperation;
	}
	public CHLPSpecialOperationEBean getSpecialOperation() {
		return specialOperation;
	}
	public void setSpecialOperation(CHLPSpecialOperationEBean specialOperation) {
		this.specialOperation = specialOperation;
	}

}
