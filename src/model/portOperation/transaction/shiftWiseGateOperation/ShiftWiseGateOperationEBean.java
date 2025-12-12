package model.portOperation.transaction.shiftWiseGateOperation;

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

import model.chlp.master.shift.CHLPShiftEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_GATE_OPERATION") 
public class ShiftWiseGateOperationEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_operation_id;
	
	@Temporal(TemporalType.DATE)
	private Date gate_operation_date; 
	@Transient String gate_operation_date_s; 
	
	
	private String gate_id;
	@Transient String gate_id_name; 
	
	private String gate_supervisor;
	private String gate_sentry;
	private String shift;
	@Transient String shift_name;
	
	private String closure_flg;
	@Transient String closureFlagDesc;
	
	private String zone_id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	private String modified_by;
	
	

	
	/**************** Date Field - String TypeCast start **************************/
	
	public String getGate_operation_date_s() {
		return ModelUtil.dateYYYYToString(this.gate_operation_date);		
	}

	public void setGate_operation_date_s(String gate_operation_date_s) {
		this.gate_operation_date=ModelUtil.stringToDateYYYY(gate_operation_date_s);	
		this.gate_operation_date_s = gate_operation_date_s;
	}
	/**************** Date Field - String TypeCast end **************************/
	
	/* *****************************************
	 * Drop Down List Start
	 * *****************************************/	
	public String getClosureFlagDesc() {
		if(this.closure_flg != null)
		{
			if(this.closure_flg.equals("O"))
				return "Open";	
			else 
				if(this.closure_flg.equals("C"))
					return "Close";
				else
					return "...";
		}
		return closureFlagDesc;
	}
	public void setClosureFlagDesc(String closureFlagDesc) {
		this.closureFlagDesc = closureFlagDesc;
	}
	
	/* *****************************************
	 * Drop Down List End
	 * *****************************************/
	
	/****** One-to-one mapping for LOV fields **********/
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "shift", insertable = false, updatable = false)
	private CHLPShiftEBean shiftEBean;
	
	public CHLPShiftEBean getShiftEBean() {
		return shiftEBean;
	}
	public void setShiftEBean(CHLPShiftEBean shiftEBean) {
		this.shiftEBean = shiftEBean;
	}
	public String getShift_name() {
		if (this.shiftEBean != null)
		{
			return this.shiftEBean.getShift_name();
		}
		return shift_name;
	}
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "gate_id", insertable = false, updatable = false)
	private GateIDNameViewEBean gateIdEBean;
	public GateIDNameViewEBean getGateIdEBean() {
		return gateIdEBean;
	}
	public void setGateIdEBean(GateIDNameViewEBean gateIdEBean) {
		this.gateIdEBean = gateIdEBean;
	}
	public String getGate_id_name() {
		if (this.gateIdEBean != null)
		{
			return this.gateIdEBean.getDescript();
		}
		return gate_id_name;
	}
	public void setGate_id_name(String gate_id_name) {
		this.gate_id_name = gate_id_name;
	}
	
	
	/****** End of One-to-one mapping for Shift LOV fields **********/
	
	
	
	// Get-set methods.
	public String getGate_operation_id() {
		return gate_operation_id;
	}

	public void setGate_operation_id(String gate_operation_id) {
		this.gate_operation_id = gate_operation_id;
	}

	public Date getGate_operation_date() {
		return gate_operation_date;
	}

	public void setGate_operation_date(Date gate_operation_date) {
		this.gate_operation_date = gate_operation_date;
	}

	public String getGate_id() {
		return gate_id;
	}

	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}

	public String getGate_supervisor() {
		return gate_supervisor;
	}

	public void setGate_supervisor(String gate_supervisor) {
		this.gate_supervisor = gate_supervisor;
	}

	public String getGate_sentry() {
		return gate_sentry;
	}

	public void setGate_sentry(String gate_sentry) {
		this.gate_sentry = gate_sentry;
	}

	public String getShift() {
		return shift;
	}

	public void setShift(String shift) {
		this.shift = shift;
	}

	public String getClosure_flg() {
		return closure_flg;
	}

	public void setClosure_flg(String closure_flg) {
		this.closure_flg = closure_flg;
	}


	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	
	
	
	
}
