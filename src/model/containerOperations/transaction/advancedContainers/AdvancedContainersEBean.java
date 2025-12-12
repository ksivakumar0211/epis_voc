package model.containerOperations.transaction.advancedContainers;

import java.io.Serializable;
import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Transient;

import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;

@Entity
@IdClass(AdvancedContainersEBeanPK.class)
@Table(name = "PO_TD_LOGSHEET_CONT_TR")
public class AdvancedContainersEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private String cont_log_srlno;
	@Id
	private String log_sheet_no;

	private String container_no;
	private String container_length_in_foot;
	private String container_iso_code;
	private String container_type;

	private String reffer_cont_flg;
	private String cont_of_oth_port;

	private String exemption_flg;
	private String exemption_reason_cd;

	private String literage_flg;
	private String literage_loc;

	private String barge_vcn;
	private String barge_equip_id;
	private String gross_weight;
	private String tare_weight;
	private String remarks;

	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date in_date_time;
	@Temporal(TemporalType.TIMESTAMP)
	private Date out_date_time;

	private String railway_receipt;
	private String rake_no;

	private String agent_cd;
	private String agent_name;

	private String vcn;
	private String ia_ea_no;
	private String approval_by;
	private String approval_type;
	private String approval_date;
	private String port_in_through;
	private String port_out_through;

	private String location_cd;
	private String location_name;

	private String origin;

	private String loading_status;
	private String security_wall;
	private String hazardous;
	private String handling_operation;
	private String movement;

	private String bill_of_entry;
	private String ado_available;
	private String psa_sical;

	private String total_charges;

	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String created_by;
	
	@Transient 
	private String in_date_time_s;
	@Transient
	private String out_date_time_s;
	
	private String active;
	private String endorsement_ref;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_in_date_time;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date expected_out_date_time;
	
	@Transient 
	private String expected_in_date_time_s;
	@Transient 
	private String expected_out_date_time_s;
	
	
	@Transient
	private String vessel_number;
	@Transient
	private String vessel_name;
	@Transient
	private String is_assest;
	
	private String icd_or_cfs;
	
	private String zone;
	
	private String to_origin;
	
	private String job_order_verified;
	
	public String getJob_order_verified() {
		return job_order_verified;
	}

	public void setJob_order_verified(String job_order_verified) {
		this.job_order_verified = job_order_verified;
	}


	@Transient
	private String rental_hazardous_amt,handling_hazardous_amt,transhipment_charge;//added by jayanta
	
	public String getTo_origin() {
		return to_origin;
	}

	public void setTo_origin(String to_origin) {
		this.to_origin = to_origin;
	}

	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}	
	
	public String getIcd_or_cfs() {
		return icd_or_cfs;
	}

	public void setIcd_or_cfs(String icd_or_cfs) {
		this.icd_or_cfs = icd_or_cfs;
	}

	public Date getExpected_in_date_time() {
		return expected_in_date_time;
	}

	public void setExpected_in_date_time(Date expected_in_date_time) {
		this.expected_in_date_time = expected_in_date_time;
	}

	public Date getExpected_out_date_time() {
		return expected_out_date_time;
	}

	public void setExpected_out_date_time(Date expected_out_date_time) {
		this.expected_out_date_time = expected_out_date_time;
	}

	public String getExpected_in_date_time_s() {
		/*DateFormat formatterDateTimeYYYY = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		if(this.expected_in_date_time != null){
			return formatterDateTimeYYYY.format(this.expected_in_date_time);
		}else return "";*/
		return ModelUtil.dateYYYYToString(this.expected_in_date_time);
	}

	public void setExpected_in_date_time_s(String expected_in_date_time_s) {
		this.expected_in_date_time=ModelUtil.stringToDateYYYY(expected_in_date_time_s);
		this.expected_in_date_time_s = expected_in_date_time_s;
	}

	public String getExpected_out_date_time_s() {
		//return expected_out_date_time_s;
		return ModelUtil.dateYYYYToString(this.expected_out_date_time);
	}

	public void setExpected_out_date_time_s(String expected_out_date_time_s) {
		this.expected_out_date_time=ModelUtil.stringToDateYYYY(expected_out_date_time_s);
		this.expected_out_date_time_s = expected_out_date_time_s;
	}
	
	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public String getIn_date_time_s() {
		/*DateFormat formatterDateTimeYYYY = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		if(this.in_date_time != null){
			return formatterDateTimeYYYY.format(this.in_date_time);
		}else return "";*/
		this.in_date_time_s=ModelUtil.dateTimeYYYYToString(this.in_date_time);
		return this.in_date_time_s;
	}

	public void setIn_date_time_s(String in_date_time_s) {
		
		this.in_date_time = ModelUtil.stringToDateTimeYYYY(in_date_time_s);
		this.in_date_time_s = in_date_time_s;
		
	}

	public String getOut_date_time_s() {
		/*DateFormat formatterDateTimeYYYY = new SimpleDateFormat("dd-MM-yyyy HH:mm");
		if(this.out_date_time != null){
			return formatterDateTimeYYYY.format(this.out_date_time);
		}else
			return "";*/
		this.out_date_time_s=ModelUtil.dateTimeYYYYToString(this.out_date_time);
		return this.out_date_time_s;
		
	}

	public void setOut_date_time_s(String out_date_time_s) {
		
		this.out_date_time = ModelUtil.stringToDateTimeYYYY(out_date_time_s);
		this.out_date_time_s = out_date_time_s;
	}

	public String getCont_log_srlno() {
		return cont_log_srlno;
	}

	public void setCont_log_srlno(String cont_log_srlno) {
		this.cont_log_srlno = cont_log_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getContainer_length_in_foot() {
		return container_length_in_foot;
	}

	public void setContainer_length_in_foot(String container_length_in_foot) {
		this.container_length_in_foot = container_length_in_foot;
	}

	public String getContainer_iso_code() {
		return container_iso_code;
	}

	public void setContainer_iso_code(String container_iso_code) {
		this.container_iso_code = container_iso_code;
	}

	public String getContainer_type() {
		return container_type;
	}

	public void setContainer_type(String container_type) {
		this.container_type = container_type;
	}

	public String getReffer_cont_flg() {
		return reffer_cont_flg;
	}

	public void setReffer_cont_flg(String reffer_cont_flg) {
		this.reffer_cont_flg = reffer_cont_flg;
	}

	public String getCont_of_oth_port() {
		return cont_of_oth_port;
	}

	public void setCont_of_oth_port(String cont_of_oth_port) {
		this.cont_of_oth_port = cont_of_oth_port;
	}

	public String getExemption_flg() {
		return exemption_flg;
	}

	public void setExemption_flg(String exemption_flg) {
		this.exemption_flg = exemption_flg;
	}

	public String getExemption_reason_cd() {
		return exemption_reason_cd;
	}

	public void setExemption_reason_cd(String exemption_reason_cd) {
		this.exemption_reason_cd = exemption_reason_cd;
	}

	public String getLiterage_flg() {
		return literage_flg;
	}

	public void setLiterage_flg(String literage_flg) {
		this.literage_flg = literage_flg;
	}

	public String getLiterage_loc() {
		return literage_loc;
	}

	public void setLiterage_loc(String literage_loc) {
		this.literage_loc = literage_loc;
	}

	public String getBarge_vcn() {
		return barge_vcn;
	}

	public void setBarge_vcn(String barge_vcn) {
		this.barge_vcn = barge_vcn;
	}

	public String getBarge_equip_id() {
		return barge_equip_id;
	}

	public void setBarge_equip_id(String barge_equip_id) {
		this.barge_equip_id = barge_equip_id;
	}

	public String getGross_weight() {
		return gross_weight;
	}

	public void setGross_weight(String gross_weight) {
		this.gross_weight = gross_weight;
	}

	public String getTare_weight() {
		return tare_weight;
	}

	public void setTare_weight(String tare_weight) {
		this.tare_weight = tare_weight;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Date getIn_date_time() {
		return in_date_time;
	}

	public void setIn_date_time(Date in_date_time) {
		this.in_date_time = in_date_time;
	}

	public Date getOut_date_time() {
		return out_date_time;
	}

	public void setOut_date_time(Date out_date_time) {
		this.out_date_time = out_date_time;
	}

	public String getRailway_receipt() {
		return railway_receipt;
	}

	public void setRailway_receipt(String railway_receipt) {
		this.railway_receipt = railway_receipt;
	}

	public String getRake_no() {
		return rake_no;
	}

	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}

	public String getAgent_cd() {
		return agent_cd;
	}

	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}

	

	public String getVcn() {
		return vcn;
	}

	public void setVcn(String vcn) {
		this.vcn = vcn;
	}

	public String getIa_ea_no() {
		return ia_ea_no;
	}

	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}

	public String getApproval_by() {
		return approval_by;
	}

	public void setApproval_by(String approval_by) {
		this.approval_by = approval_by;
	}

	public String getApproval_type() {
		return approval_type;
	}

	public void setApproval_type(String approval_type) {
		this.approval_type = approval_type;
	}

	public String getApproval_date() {
		return approval_date;
	}

	public void setApproval_date(String approval_date) {
		this.approval_date = approval_date;
	}

	public String getPort_in_through() {
		return port_in_through;
	}

	public void setPort_in_through(String port_in_through) {
		this.port_in_through = port_in_through;
	}

	public String getPort_out_through() {
		return port_out_through;
	}

	public void setPort_out_through(String port_out_through) {
		this.port_out_through = port_out_through;
	}

	public String getLocation_cd() {
		return location_cd;
	}

	public void setLocation_cd(String location_cd) {
		this.location_cd = location_cd;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getLoading_status() {
		return loading_status;
	}

	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}

	public String getSecurity_wall() {
		return security_wall;
	}

	public void setSecurity_wall(String security_wall) {
		this.security_wall = security_wall;
	}

	public String getHazardous() {
		return hazardous;
	}

	public void setHazardous(String hazardous) {
		this.hazardous = hazardous;
	}

	public String getHandling_operation() {
		return handling_operation;
	}

	public void setHandling_operation(String handling_operation) {
		this.handling_operation = handling_operation;
	}

	public String getMovement() {
		return movement;
	}

	public void setMovement(String movement) {
		this.movement = movement;
	}

	public String getBill_of_entry() {
		return bill_of_entry;
	}

	public void setBill_of_entry(String bill_of_entry) {
		this.bill_of_entry = bill_of_entry;
	}

	public String getAdo_available() {
		return ado_available;
	}

	public void setAdo_available(String ado_available) {
		this.ado_available = ado_available;
	}

	public String getPsa_sical() {
		return psa_sical;
	}

	public void setPsa_sical(String psa_sical) {
		this.psa_sical = psa_sical;
	}

	public String getTotal_charges() {
		return total_charges;
	}

	public void setTotal_charges(String total_charges) {
		this.total_charges = total_charges;
	}

	@Override
	public String getCreated_by() {
		return created_by;
	}

	@Override
	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	@Override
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

	public String getEndorsement_ref() {
		return endorsement_ref;
	}

	public void setEndorsement_ref(String endorsement_ref) {
		this.endorsement_ref = endorsement_ref;
	}

	public String getVessel_number() {
		return vessel_number;
	}

	public void setVessel_number(String vessel_number) {
		this.vessel_number = vessel_number;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getIs_assest() {
		return is_assest;
	}

	public void setIs_assest(String is_assest) {
		this.is_assest = is_assest;
	}
	
	
			// Mapping with Agent for Agent Name //
	
				@NotFound(action=NotFoundAction.IGNORE)
				@OneToOne(fetch = FetchType.EAGER)
				@JoinColumn(name = "agent_cd", insertable = false, updatable = false)
				private AgentRegistrationEBean agRegEBean;
				

				public AgentRegistrationEBean getAgRegEBean() {
					return agRegEBean;
				}

				public void setAgRegEBean(AgentRegistrationEBean agRegEBean) {
					this.agRegEBean = agRegEBean;
				}

				
				public String getAgent_name() {
					if (this.agRegEBean != null)
						{
							return this.agRegEBean.getAgent_nm();
						}
					return agent_name;
				}

				public void setAgent_name(String agent_name) {
					this.agent_name = agent_name;
				}
				
			// Mapping with Agent for Agent Name //
		
			// Mapping with Location Master for Location Name //
			
			@NotFound(action=NotFoundAction.IGNORE)
			@OneToOne(fetch = FetchType.EAGER)
			@JoinColumn(name = "location_cd", insertable = false, updatable = false)
			private LocationEBean loc;

			public LocationEBean getLoc() {
				return loc;
			}

			public void setLoc(LocationEBean loc) {
				this.loc = loc;
			}
			
			public String getLocation_name() {
				if (this.loc != null)
				{
					return this.loc.getLocation_name();
				}
				return location_name;
			}

			public void setLocation_name(String location_name) {
				this.location_name = location_name;
			}

			public String getRental_hazardous_amt() {
				return rental_hazardous_amt;
			}

			public void setRental_hazardous_amt(String rental_hazardous_amt) {
				this.rental_hazardous_amt = rental_hazardous_amt;
			}

			public String getHandling_hazardous_amt() {
				return handling_hazardous_amt;
			}

			public void setHandling_hazardous_amt(String handling_hazardous_amt) {
				this.handling_hazardous_amt = handling_hazardous_amt;
			}

			public String getTranshipment_charge() {
				return transhipment_charge;
			}

			public void setTranshipment_charge(String transhipment_charge) {
				this.transhipment_charge = transhipment_charge;
			}

			

			
	
}
