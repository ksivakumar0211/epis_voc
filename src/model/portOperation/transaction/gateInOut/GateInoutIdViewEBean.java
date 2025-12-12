package model.portOperation.transaction.gateInOut;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.master.permitLicenseTollRate.TabdetRateViewPK;
import model.util.ModelUtil;

@Entity
@IdClass(GateInoutIdViewPk.class)
@Table(name="PO_GATE_INOUT_ID_VW") 
public class GateInoutIdViewEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_id;					//pk
	@Id private String shift;					//pk
	private String shift_name;
	private String gate_name;
	private String gate_supervisor;
	private String gate_sentry;
	private String closure_flg;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Id private Date gate_operation_date;			//pk
	@Transient String gate_operation_date_s; 
	
	// Prosenjit start on 29.09.2012.
	// Prosenjit modified on 19.12.2012.
				@OneToOne(cascade = CascadeType.ALL)
//				@JoinColumn(name = "shift_name")
				@JoinColumns({
					@JoinColumn(name="gate_id", referencedColumnName="gate_id", insertable=false, updatable=false),
					@JoinColumn(name="shift", referencedColumnName="shift_id", insertable=false, updatable=false),
					@JoinColumn(name="gate_operation_date", referencedColumnName="gate_inout_time", insertable=false, updatable=false)
						})
				@Transient private GateInOutEBean gateInOutEBeanForGateId;
				
				public GateInOutEBean getGateInOutEBeanForGateId() {
					return gateInOutEBeanForGateId;
				}
				public void setGateInOutEBeanForGateId(
						GateInOutEBean gateInOutEBeanForGateId) {
					this.gateInOutEBeanForGateId = gateInOutEBeanForGateId;
				}
				// Prosenjit end on 29.09.2012.
				// Prosenjit modification end on 19.12.2012.
				
	/**************** Date Field - String TypeCast start **************************/
				
	public String getGate_operation_date_s() {
			return ModelUtil.dateTimeYYYYToString(this.gate_operation_date);		
		} 
				
	public void setGate_operation_date_s(String gate_operation_date_s) {
			this.gate_operation_date_s = gate_operation_date_s;
			this.gate_operation_date = ModelUtil.stringToDateTimeYYYY(gate_operation_date_s);	
		}
	/**************** Date Field - String TypeCast end **************************/
				
				
	public String getGate_id() {
		return gate_id;
	}
	public void setGate_id(String gate_id) {
		this.gate_id = gate_id;
	}
	
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getShift_name() {
		return shift_name;
	}
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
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
	public String getClosure_flg() {
		return closure_flg;
	}
	public void setClosure_flg(String closure_flg) {
		this.closure_flg = closure_flg;
	}
	public Date getGate_operation_date() {
		return gate_operation_date;
	}
	public void setGate_operation_date(Date gate_operation_date) {
		this.gate_operation_date = gate_operation_date;
	}
	public String getGate_name() {
		return gate_name;
	}
	public void setGate_name(String gate_name) {
		this.gate_name = gate_name;
	}
	
	
	
	
	
}
