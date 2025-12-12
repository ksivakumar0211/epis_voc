package model.containerOperations.transaction.containerDemandNote;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;


@Entity
@IdClass(ContainerDemandNoteDtlPK.class)
@Table(name = "CT_TD_RENT_DEMAND_NOTE")
public class ContainerDemandNoteDtlEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String demand_note_id; 
	@Id private String chit_no;
	
	private String eir;
	private String ia_ea_no;
	private String container_no; 
	private String container_size; 
	private String in_port_status; 
	private String rent_charge; 
	private String demand_note_rent_id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_in_date_time;
	@Transient private String gate_in_date_time_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_out_date_time;
	@Transient private String gate_out_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_in_date_time;
	@Transient private String sical_in_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_out_date_time;
	@Transient private String sical_out_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_landing_date_time; 
	@Transient private String sical_landing_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vessel_in_date_time;
	@Transient private String vessel_in_date_time_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vessel_out_date_time;
	@Transient private String vessel_out_date_time_s; 
	
	@Transient private String portInStatusDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	
	public String getDemand_note_id() {
		return demand_note_id;
	}
	public void setDemand_note_id(String demand_note_id) {
		this.demand_note_id = demand_note_id;
	}
	public String getChit_no() {
		return chit_no;
	}
	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
	}
	public String getEir() {
		return eir;
	}
	public void setEir(String eir) {
		this.eir = eir;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_size() {
		return container_size;
	}
	public void setContainer_size(String container_size) {
		this.container_size = container_size;
	}
	public String getIn_port_status() {
		return in_port_status;
	}
	public void setIn_port_status(String in_port_status) {
		this.in_port_status = in_port_status;
	}
	public String getRent_charge() {
		return rent_charge;
	}
	public void setRent_charge(String rent_charge) {
		this.rent_charge = rent_charge;
	}
	public String getDemand_note_rent_id() {
		return demand_note_rent_id;
	}
	public void setDemand_note_rent_id(String demand_note_rent_id) {
		this.demand_note_rent_id = demand_note_rent_id;
	}
	public Date getGate_in_date_time() {
		return gate_in_date_time;
	}
	public void setGate_in_date_time(Date gate_in_date_time) {
		this.gate_in_date_time = gate_in_date_time;
	}
	public String getGate_in_date_time_s() {
		gate_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.gate_in_date_time);
		return gate_in_date_time_s;
	}
	public void setGate_in_date_time_s(String gate_in_date_time_s) {
		this.gate_in_date_time_s = gate_in_date_time_s;
		this.gate_in_date_time=ModelUtil.stringToDateTimeYYYY(gate_in_date_time_s);
	}
	public Date getGate_out_date_time() {
		return gate_out_date_time;
	}
	public void setGate_out_date_time(Date gate_out_date_time) {
		this.gate_out_date_time = gate_out_date_time;
	}
	public String getGate_out_date_time_s() {
		gate_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.gate_out_date_time);
		return gate_out_date_time_s;
	}
	public void setGate_out_date_time_s(String gate_out_date_time_s) {
		this.gate_out_date_time_s = gate_out_date_time_s;
		this.gate_out_date_time=ModelUtil.stringToDateTimeYYYY(gate_out_date_time_s);
	}
	public Date getSical_in_date_time() {
		return sical_in_date_time;
	}
	public void setSical_in_date_time(Date sical_in_date_time) {
		this.sical_in_date_time = sical_in_date_time;
	}
	public String getSical_in_date_time_s() {
		sical_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_in_date_time);
		return sical_in_date_time_s;
	}
	public void setSical_in_date_time_s(String sical_in_date_time_s) {
		this.sical_in_date_time_s = sical_in_date_time_s;
		this.sical_in_date_time=ModelUtil.stringToDateTimeYYYY(sical_in_date_time_s);
	}
	public Date getSical_out_date_time() {
		return sical_out_date_time;
	}
	public void setSical_out_date_time(Date sical_out_date_time) {
		this.sical_out_date_time = sical_out_date_time;
	}
	public String getSical_out_date_time_s() {
		sical_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_out_date_time);
		return sical_out_date_time_s;
	}
	public void setSical_out_date_time_s(String sical_out_date_time_s) {
		this.sical_out_date_time_s = sical_out_date_time_s;
		this.sical_out_date_time=ModelUtil.stringToDateTimeYYYY(sical_out_date_time_s);
	}
	public Date getSical_landing_date_time() {
		return sical_landing_date_time;
	}
	public void setSical_landing_date_time(Date sical_landing_date_time) {
		this.sical_landing_date_time = sical_landing_date_time;
	}
	public String getSical_landing_date_time_s() {
		sical_landing_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_landing_date_time);
		return sical_landing_date_time_s;
	}
	public void setSical_landing_date_time_s(String sical_landing_date_time_s) {
		this.sical_landing_date_time_s = sical_landing_date_time_s;
		this.sical_landing_date_time=ModelUtil.stringToDateTimeYYYY(sical_landing_date_time_s);
	}
	public Date getVessel_in_date_time() {
		return vessel_in_date_time;
	}
	public void setVessel_in_date_time(Date vessel_in_date_time) {
		this.vessel_in_date_time = vessel_in_date_time;
	}
	public String getVessel_in_date_time_s() {
		vessel_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.vessel_in_date_time);
		return vessel_in_date_time_s;
	}
	public void setVessel_in_date_time_s(String vessel_in_date_time_s) {
		this.vessel_in_date_time_s = vessel_in_date_time_s;
		this.vessel_in_date_time=ModelUtil.stringToDateTimeYYYY(vessel_in_date_time_s);
	}
	public Date getVessel_out_date_time() {
		return vessel_out_date_time;
	}
	public void setVessel_out_date_time(Date vessel_out_date_time) {
		this.vessel_out_date_time = vessel_out_date_time;
	}
	public String getVessel_out_date_time_s() {
		vessel_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.vessel_out_date_time);
		return vessel_out_date_time_s;
	}
	public void setVessel_out_date_time_s(String vessel_out_date_time_s) {
		this.vessel_out_date_time_s = vessel_out_date_time_s;
		this.vessel_out_date_time=ModelUtil.stringToDateTimeYYYY(vessel_out_date_time_s);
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
	public String getPortInStatusDesc() {
		if(this.in_port_status != null)
		{
			if(this.in_port_status.equals("Y"))
				return "Yes";
			else 
				if(this.in_port_status.equals("N"))
					return "No";
				else
					return "...";
		}
		return portInStatusDesc;
	}
	public void setPortInStatusDesc(String portInStatusDesc) {
		this.portInStatusDesc = portInStatusDesc;
	}
	
	
	
}
