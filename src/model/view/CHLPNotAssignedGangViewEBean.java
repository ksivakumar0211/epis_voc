package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.chlp.application.agentIndent.CHLPAgentInfoDetailEBean;
import model.chlp.master.mdop.CHLPModeOfOperationEBean;
import model.chlp.master.shift.CHLPShiftEBean;
import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.util.ModelUtil;


import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@IdClass(CHLPNotAssignedGangViewPK.class)
@Table(name="CHLP_NOT_ASSIGNED_GANG_VW") 
public class CHLPNotAssignedGangViewEBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String indent_code; 
	@Id private String gang_number; 
	
	private String type_of_indent; 
	@Transient private String type_of_indent_name;
	
	private String mode_of_operation; 
	@Transient private String mode_of_operation_name;
	
	private String position_code ; 
	private String position_name;
	
	private Date date_of_allotment; 
	@Transient private String date_of_allotment_s;
	
	
	private String zone_id; 
	@Transient private String zone_name; 
	
	
	
	
	private String is_dust_allow; 
	private String is_crane_allow; 
	
	private String vcn;
	@Transient private String vessel_name;
	
	private String value;
	@Transient private String shift_name;
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "value", insertable = false, updatable = false)
	private CHLPShiftEBean shift;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	private EquipmentVcnIndentVWEBean vcnView;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "mode_of_operation", insertable = false, updatable = false)
	private CHLPModeOfOperationEBean modeOfOperation;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns
	(
	  {
	 	@JoinColumn(name="indent_code",referencedColumnName="indent_code",insertable=false, updatable=false),
	 	@JoinColumn(name="gang_number",referencedColumnName="gang_number",insertable=false, updatable=false)
	  }
	)
	@Transient private CHLPAgentInfoDetailEBean indentDetail;
	
	// Ayan End
	
	
	public String getIndent_code() {
		return indent_code;
	}
	public void setIndent_code(String indent_code) {
		this.indent_code = indent_code;
	}
	public String getType_of_indent() {
		return type_of_indent;
	}
	public void setType_of_indent(String type_of_indent) {
		this.type_of_indent = type_of_indent;
	}
	public String getMode_of_operation() {
		return mode_of_operation;
	}
	public void setMode_of_operation(String mode_of_operation) {
		this.mode_of_operation = mode_of_operation;
	}
	public Date getDate_of_allotment() {
		return date_of_allotment;
	}
	public void setDate_of_allotment(Date date_of_allotment) {
		this.date_of_allotment = date_of_allotment;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getGang_number() {
		return gang_number;
	}
	public void setGang_number(String gang_number) {
		this.gang_number = gang_number;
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
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getType_of_indent_name() {
		if(this.type_of_indent.equalsIgnoreCase("N"))
			return "STEVADORE";
		if(this.type_of_indent.equalsIgnoreCase("S"))
			return "SHORE";
		if(this.type_of_indent.equalsIgnoreCase("L"))
			return "CASUAL LABOUR";
		return type_of_indent_name;
	}
	public void setType_of_indent_name(String type_of_indent_name) {
		this.type_of_indent_name = type_of_indent_name;
	}
	public String getMode_of_operation_name() {
		if(this.modeOfOperation != null)
			return this.modeOfOperation.getMode_of_operation();
		return mode_of_operation_name;
	}
	public void setMode_of_operation_name(String mode_of_operation_name) {
		this.mode_of_operation_name = mode_of_operation_name;
	}
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}
	public CHLPShiftEBean getShift() {
		return shift;
	}
	public void setShift(CHLPShiftEBean shift) {
		this.shift = shift;
	}
	public EquipmentVcnIndentVWEBean getVcnView() {
		return vcnView;
	}
	public void setVcnView(EquipmentVcnIndentVWEBean vcnView) {
		this.vcnView = vcnView;
	}
	public CHLPModeOfOperationEBean getModeOfOperation() {
		return modeOfOperation;
	}
	public void setModeOfOperation(CHLPModeOfOperationEBean modeOfOperation) {
		this.modeOfOperation = modeOfOperation;
	}
	public String getVessel_name() {
		if(this.vcnView != null)
			return this.vcnView.getVessel_name();
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getDate_of_allotment_s() {
		date_of_allotment_s=ModelUtil.dateTimeYYYYToString(this.date_of_allotment);
		return date_of_allotment_s;
	}
	public void setDate_of_allotment_s(String date_of_allotment_s) {
		this.date_of_allotment_s = date_of_allotment_s;
		this.date_of_allotment=ModelUtil.stringToDateTimeYYYY(date_of_allotment_s);
	}
	public String getZone_name() {
		return zone_name;
	}
	public void setZone_name(String zone_name) {
		this.zone_name = zone_name;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public String getShift_name() {
		if(this.shift != null)
			return this.shift.getShift_name();
		return shift_name;
	}
	public String getPosition_code() {
		return position_code;
	}
	public void setPosition_code(String position_code) {
		this.position_code = position_code;
	}
	public String getPosition_name() {
		return position_name;
	}
	public void setPosition_name(String position_name) {
		this.position_name = position_name;
	}
	public CHLPAgentInfoDetailEBean getIndentDetail() {
		return indentDetail;
	}
	public void setIndentDetail(CHLPAgentInfoDetailEBean indentDetail) {
		this.indentDetail = indentDetail;
	}
}
