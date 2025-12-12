package model.portOperation.transaction.cargologsheet;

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
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.util.IAuditEBean;
import model.vessel.master.location.LocationEBean;
import model.view.CargoLogSheetLocationViewEBean;
import model.view.CargoLogSheetWarfageExemptionViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;


@Entity
@IdClass(CargoLogSheetContainerDetailPK.class)
@Table(name="PO_TD_LOGSHEET_CONT_TR")
public class CargoLogSheetContainerDetailEBean implements IAuditEBean, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String cont_log_srlno; 
	@Id private String log_sheet_no; 
	private String container_no; 
	private String container_type; 
	private String gross_weight; 
	private String tare_weight;
	private String remarks; 
	
	private String container_length_in_foot; 
	private String container_iso_code; 
	private String reffer_cont_flg; 
	private String cont_of_oth_port; 
	private String exemption_flg; 
	
	private String exemption_reason_cd; 
	@Transient private String exemption_reason_name; 
	
	private String literage_flg; 
	
	private String literage_loc; 
	@Transient private String literage_loc_name; 
	
	private String barge_vcn; 
	@Transient private String vessel_name; 
	
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date in_date_time; 
	@Transient private Date in_date_time_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date out_date_time; 
	@Transient private Date out_date_time_s; 
	
	private String railway_receipt;
	private String rake_no; 
	private String agent_cd; 
	private String agent_name;
	private String vcn; 
	private String ia_ea_no; 
	private String approval_by; 
	private String approval_type;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date approval_date; 
	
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
	private String dir_load_land_frm_ship_flg;
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String item_no;
	private String imp_exp_trans_flg;
	@Transient private String impExpTransDesc;
	
	private String cont_load_type;
	@Transient private String cont_load_type_name;
	
	private String no_of_container;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false,updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="exemption_reason_cd",insertable=false,updatable=false)
	private CargoLogSheetWarfageExemptionViewEBean reason;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="literage_loc",insertable=false,updatable=false)
	private LocationEBean location;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="cont_load_type",insertable=false,updatable=false)
	private ContainerLoadEBean load;
	
	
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

	public String getContainer_type() {
		return container_type;
	}

	public void setContainer_type(String container_type) {
		this.container_type = container_type;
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

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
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

	public String getAgent_name() {
		return agent_name;
	}

	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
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

	public Date getApproval_date() {
		return approval_date;
	}

	public void setApproval_date(Date approval_date) {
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

	public String getLocation_name() {
		return location_name;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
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

	public String getDir_load_land_frm_ship_flg() {
		return dir_load_land_frm_ship_flg;
	}

	public void setDir_load_land_frm_ship_flg(String dir_load_land_frm_ship_flg) {
		this.dir_load_land_frm_ship_flg = dir_load_land_frm_ship_flg;
	}

	public String getExemption_reason_name() {
		if(this.reason != null)
			return this.reason.getDescript();
		return exemption_reason_name;
	}

	public void setExemption_reason_name(String exemption_reason_name) {
		this.exemption_reason_name = exemption_reason_name;
	}

	public Date getIn_date_time_s() {
		return in_date_time_s;
	}

	public void setIn_date_time_s(Date in_date_time_s) {
		this.in_date_time_s = in_date_time_s;
	}

	public Date getOut_date_time_s() {
		return out_date_time_s;
	}

	public void setOut_date_time_s(Date out_date_time_s) {
		this.out_date_time_s = out_date_time_s;
	}

	public CargoLogSheetWarfageExemptionViewEBean getReason() {
		return reason;
	}

	public void setReason(CargoLogSheetWarfageExemptionViewEBean reason) {
		this.reason = reason;
	}

	public String getLiterage_loc_name() {
		if(this.location != null)
			return this.location.getLocation_name();
		return literage_loc_name;
	}

	public void setLiterage_loc_name(String literage_loc_name) {
		this.literage_loc_name = literage_loc_name;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public LocationEBean getLocation() {
		return location;
	}

	public void setLocation(LocationEBean location) {
		this.location = location;
	}

	public String getItem_no() {
		return item_no;
	}

	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}

	public String getImp_exp_trans_flg() {
		return imp_exp_trans_flg;
	}

	public void setImp_exp_trans_flg(String imp_exp_trans_flg) {
		this.imp_exp_trans_flg = imp_exp_trans_flg;
	}

	public String getImpExpTransDesc() {
		if(this.imp_exp_trans_flg.equals("I"))
			return "Import";
		if(this.imp_exp_trans_flg.equals("E"))
			return "Export";
		if(this.imp_exp_trans_flg.equals("T"))
			return "Transhipment";
		return impExpTransDesc;
	}

	public void setImpExpTransDesc(String impExpTransDesc) {
		this.impExpTransDesc = impExpTransDesc;
	}

	public String getCont_load_type_name() {
		if(this.load != null)
			return this.load.getCtr_load_desc();
		return cont_load_type_name;
	}

	public void setCont_load_type_name(String cont_load_type_name) {
		this.cont_load_type_name = cont_load_type_name;
	}

	public String getCont_load_type() {
		return cont_load_type;
	}

	public void setCont_load_type(String cont_load_type) {
		this.cont_load_type = cont_load_type;
	}

	public ContainerLoadEBean getLoad() {
		return load;
	}

	public void setLoad(ContainerLoadEBean load) {
		this.load = load;
	}

	public String getNo_of_container() {
		return no_of_container;
	}

	public void setNo_of_container(String no_of_container) {
		this.no_of_container = no_of_container;
	}
}
