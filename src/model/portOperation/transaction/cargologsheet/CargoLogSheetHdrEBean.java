package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;
import java.util.ArrayList;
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
import model.chlp.master.shift.CHLPShiftEBean;
import model.equipment.transaction.logsheetEquipmentUsage.LogsheetEquipmentDetailEBean;
import model.portOperation.transaction.cargoLogSheetFinalizationVsWise.POLogsheetShowViewEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;
import model.view.CargoLogSheetLocationViewEBean;
import model.view.PortVesselInfoViewEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_TH_LOGSHEET_TR")
public class CargoLogSheetHdrEBean implements IAuditEBean, Serializable 
{
	private static final long serialVersionUID = 1L;		
	
	@Id private String log_sheet_no; 
	
	@Temporal(TemporalType.DATE)
	private Date logsheet_date;
	@Transient String logsheet_date_s;
	
	private String shift; 
	@Transient private String shift_name;
	@Transient private String shift_start_time_s;
	@Transient private String shift_end_time_s;
	@Transient private String shift_temp; 
	
	private String location; 
	@Transient private String location_name;
	@Transient private String movement_type;
	@Transient private String berth_type;
	@Transient private String berth_in_time_s;
	@Transient private String berth_out_time_s;
	@Transient private String duration_in_hour;
	@Transient private String ref_vessel_no;
	@Transient private String ref_vessel_name;
	
	///////////////////////////
	private String vcn;
	@Transient private String vessel_name;
	@Transient private String vessel_no;
	@Transient private String st_agent;
	
	@Transient private Date sailed_date;
	@Temporal(TemporalType.DATE)
	@Transient private String sailed_date_s;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="vcn",insertable=false,updatable=false)
	private POLogsheetShowViewEBean logsheetShowViewEBean; 
///////////////////////////
	
	public POLogsheetShowViewEBean getLogsheetShowViewEBean() {
		return logsheetShowViewEBean;
	}
	public void setLogsheetShowViewEBean(
			POLogsheetShowViewEBean logsheetShowViewEBean) {
		this.logsheetShowViewEBean = logsheetShowViewEBean;
	}


	private String amend_srlno; 
	private String supervisor_id; 
	private String odc_id;
	private String bunkering;

	@Temporal(TemporalType.TIMESTAMP)
	private Date work_commence_time;
	//	FOR NON - DB Field
	@Transient
	String work_commence_time_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date work_finish_time;
	//	FOR NON - DB Field
	@Transient
	String work_finish_time_s;
	
	@Transient private Date anchorage_date;
	@Temporal(TemporalType.DATE)
	@Transient private String anchorage_date_s;

	
	private String log_sheet_closer;
	
	private String log_sheet_activity;
	@Transient private String log_sheet_activity_desc;
	
	private String zone_id;
	private String logsheet_final;
	
	private String created_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String vessel_type_code;
	@Transient private String vessel_type_desc;
	
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date actual_time_in;
	@Transient private String actual_time_in_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	@Transient private Date actual_time_out;
	@Transient private String actual_time_out_s;
	
	@Transient private String total_available_hours;
	@Transient private String total_available_min;
	@Transient private String total_idle_hours;
	@Transient private String total_idle_min;
	@Transient private String total_effective_hours;
	@Transient private String total_effective_min;
	
	private String draft_aft;
	private String draft_dwt;
	
	@Transient private String import_total_mt;
	@Transient private String export_total_mt;
	
	private String remarks;
	
	@OneToMany(mappedBy="cargoLogSheetHdr",cascade=CascadeType.ALL)
    private List<LogsheetEquipmentDetailEBean> logsheetEquipmentDetailEBean;
	
	// Cargo Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
    private List<CargoLogSheetCargoDetailEBean> cargo;
	
	// Container Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
    private List<CargoLogSheetContainerDetailEBean> container;
	
	// Gang Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetGangDetailEBean> gang;
	
	// Stoppage Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetStoppageDetailEBean> stoppage;
	
	// Equipment Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetEquipmentDetailEBean> equipment;
		
	// Passenger Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetPassengerDetailEBean> passenger;
		
	// Tanker Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetTankerDetailEBean> tanker;
	
	// Employee Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetEmployeeEBean> employee;
	
	// Container Summary Detail
	@OneToMany(mappedBy="cargologSheetHeader",cascade=CascadeType.ALL)
	private List<CargoLogSheetContainerSummaryDetailEBean> containerSummary;
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="shift",insertable=false,updatable=false)
	private CHLPShiftEBean shiftBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="location",insertable=false,updatable=false)
	private LocationEBean locationBean;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="vcn",insertable=false,updatable=false)
	private PortVesselInfoViewEBean calinvVcn;
	
	// Ayan End
	/****************Date Field - String TypeCast**************************/
	
	public String getLogsheet_date_s() {
		return ModelUtil.dateYYYYToString(this.logsheet_date);	
	}
	public void setLogsheet_date_s(String logsheet_date_s) {
		this.logsheet_date=ModelUtil.stringToDateYYYY(logsheet_date_s);		
	}
	public String getWork_commence_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.work_commence_time);	
	}
	public void setWork_commence_time_s(String work_commence_time_s) {
		this.work_commence_time=ModelUtil.stringToDateTimeYYYY(work_commence_time_s);		
	}
	public String getWork_finish_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.work_finish_time);	
	}
	public void setWork_finish_time_s(String work_finish_time_s) {
		this.work_finish_time=ModelUtil.stringToDateTimeYYYY(work_finish_time_s);		
	}
	
	
	/* *****************************************
	* Drop Down List Start
	* *****************************************/
		
		@Transient
		private String bunkeringDesc;
		
		public String getBunkeringDesc() {
			if(this.bunkering != null)
			{
				if(this.bunkering.equals("D"))
					return "Double";	
				else 
					if(this.bunkering.equals("T"))
						return "Triple";				
					else
						return "...";
			}
			return bunkeringDesc;
		}

		public void setBunkeringDesc(String bunkeringDesc) {
			this.bunkeringDesc = bunkeringDesc;
		}
	
	
	/***********************Getter-setter methods ******************************/
	
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	public Date getLogsheet_date() {
		return logsheet_date;
	}
	public void setLogsheet_date(Date logsheet_date) {
		this.logsheet_date = logsheet_date;
	}
	
	public String getShift() {
		return shift;
	}
	public void setShift(String shift) {
		this.shift = shift;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getAmend_srlno() {
		return amend_srlno;
	}
	public void setAmend_srlno(String amend_srlno) {
		this.amend_srlno = amend_srlno;
	}
	public String getSupervisor_id() {
		return supervisor_id;
	}
	public void setSupervisor_id(String supervisor_id) {
		this.supervisor_id = supervisor_id;
	}
	public String getOdc_id() {
		return odc_id;
	}
	public void setOdc_id(String odc_id) {
		this.odc_id = odc_id;
	}
	public String getBunkering() {
		return bunkering;
	}
	public void setBunkering(String bunkering) {
		this.bunkering = bunkering;
	}
	public Date getWork_commence_time() {
		return work_commence_time;
	}
	public void setWork_commence_time(Date work_commence_time) {
		this.work_commence_time = work_commence_time;
	}
	
	public Date getWork_finish_time() {
		return work_finish_time;
	}
	public void setWork_finish_time(Date work_finish_time) {
		this.work_finish_time = work_finish_time;
	}
	
	public String getLog_sheet_closer() {
		return log_sheet_closer;
	}
	public void setLog_sheet_closer(String log_sheet_closer) {
		this.log_sheet_closer = log_sheet_closer;
	}
	public String getLog_sheet_activity() {
		return log_sheet_activity;
	}
	public void setLog_sheet_activity(String log_sheet_activity) {
		this.log_sheet_activity = log_sheet_activity;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public String getLogsheet_final() {
		return logsheet_final;
	}
	public void setLogsheet_final(String logsheet_final) {
		this.logsheet_final = logsheet_final;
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
	public List<LogsheetEquipmentDetailEBean> getLogsheetEquipmentDetailEBean() {
		return logsheetEquipmentDetailEBean;
	}
	public void setLogsheetEquipmentDetailEBean(
			List<LogsheetEquipmentDetailEBean> logsheetEquipmentDetailEBean) {
		this.logsheetEquipmentDetailEBean = logsheetEquipmentDetailEBean;
	}
	
	
	public List<CargoLogSheetCargoDetailEBean> getCargo() {
		return cargo;
	}
	public void setCargo(List<CargoLogSheetCargoDetailEBean> cargo) {
		this.cargo = cargo;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setCargoDetails(CargoLogSheetCargoDetailEBean car) {
		cargo=new ArrayList();
		this.cargo.add(car);
	}
	public List<CargoLogSheetContainerDetailEBean> getContainer() {
		return container;
	}
	public void setContainer(List<CargoLogSheetContainerDetailEBean> container) {
		this.container = container;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setContainerDetails(CargoLogSheetContainerDetailEBean cont) {
		container=new ArrayList();
		this.container.add(cont);
	}
	public List<CargoLogSheetGangDetailEBean> getGang() {
		return gang;
	}
	public void setGang(List<CargoLogSheetGangDetailEBean> gang) {
		this.gang = gang;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setGangDetails(CargoLogSheetGangDetailEBean gng) {
		gang=new ArrayList();
		this.gang.add(gng);
	}
	public List<CargoLogSheetStoppageDetailEBean> getStoppage() {
		return stoppage;
	}
	public void setStoppage(List<CargoLogSheetStoppageDetailEBean> stoppage) {
		this.stoppage = stoppage;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setStoppageDetails(CargoLogSheetStoppageDetailEBean stop) {
		stoppage=new ArrayList();
		this.stoppage.add(stop);
	}
	public String getShift_name() {
		if(this.shiftBean != null)
			return this.shiftBean.getShift_name();
		return shift_name;
	}
	public void setShift_name(String shift_name) {
		this.shift_name = shift_name;
	}
	public String getLocation_name() {
		if(this.locationBean != null)
			return this.locationBean.getLocation_name();
		return location_name;
	}
	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}
	public String getVessel_name() {
		if(this.calinvVcn != null)
			return this.calinvVcn.getVessel_name();
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public CHLPShiftEBean getShiftBean() {
		return shiftBean;
	}
	public void setShiftBean(CHLPShiftEBean shiftBean) {
		this.shiftBean = shiftBean;
	}
	public LocationEBean getLocationBean() {
		return locationBean;
	}
	public void setLocationBean(LocationEBean locationBean) {
		this.locationBean = locationBean;
	}
	public PortVesselInfoViewEBean getCalinvVcn() {
		return calinvVcn;
	}
	public void setCalinvVcn(PortVesselInfoViewEBean calinvVcn) {
		this.calinvVcn = calinvVcn;
	}
	public String getLog_sheet_activity_desc() {
		if(this.log_sheet_activity != null && this.log_sheet_activity.equals("Y"))
			return "Finalize";
		if(this.log_sheet_activity != null && this.log_sheet_activity.equals("N"))
			return "Non&nbsp;Finalize";
		return log_sheet_activity_desc;
	}
	public void setLog_sheet_activity_desc(String log_sheet_activity_desc) {
		this.log_sheet_activity_desc = log_sheet_activity_desc;
	}
	public List<CargoLogSheetEquipmentDetailEBean> getEquipment() {
		return equipment;
	}
	public void setEquipment(List<CargoLogSheetEquipmentDetailEBean> equipment) {
		this.equipment = equipment;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setEquipmentDetails(CargoLogSheetEquipmentDetailEBean equip) {
		equipment=new ArrayList();
		this.equipment.add(equip);
	}
	public List<CargoLogSheetPassengerDetailEBean> getPassenger() {
		return passenger;
	}
	public void setPassenger(List<CargoLogSheetPassengerDetailEBean> passenger) {
		this.passenger = passenger;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setPassengerDetails(CargoLogSheetPassengerDetailEBean pass) {
		passenger=new ArrayList();
		this.passenger.add(pass);
	}
	public List<CargoLogSheetTankerDetailEBean> getTanker() {
		return tanker;
	}
	public void setTanker(List<CargoLogSheetTankerDetailEBean> tanker) {
		this.tanker = tanker;
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void setTankerDetails(CargoLogSheetTankerDetailEBean tank) {
		tanker=new ArrayList();
		this.tanker.add(tank);
	}
	public List<CargoLogSheetEmployeeEBean> getEmployee() {
		return employee;
	}
	public void setEmployee(List<CargoLogSheetEmployeeEBean> employee) {
		this.employee = employee;
	}
	public String getVessel_type_code() {
		if(this.calinvVcn != null)
			return this.calinvVcn.getVessel_type_code();
		return vessel_type_code;
	}
	public void setVessel_type_code(String vessel_type_code) {
		this.vessel_type_code = vessel_type_code;
	}
	public String getVessel_type_desc() {
		if(this.calinvVcn != null)
			return this.calinvVcn.getVessel_type();
		return vessel_type_desc;
	}
	public void setVessel_type_desc(String vessel_type_desc) {
		this.vessel_type_desc = vessel_type_desc;
	}
	public String getShift_start_time_s() {
		if(this.shiftBean != null)
			return this.shiftBean.getShift_start_s();
		return shift_start_time_s;
	}
	public void setShift_start_time_s(String shift_start_time_s) {
		this.shift_start_time_s = shift_start_time_s;
	}
	public String getShift_end_time_s() {
		if(this.shiftBean != null)
			return this.shiftBean.getShift_end_s();
		return shift_end_time_s;
	}
	public void setShift_end_time_s(String shift_end_time_s) {
		this.shift_end_time_s = shift_end_time_s;
	}
	
	
	public Date getActual_time_in() {
		return actual_time_in;
	}
	public void setActual_time_in(Date actual_time_in) {
		this.actual_time_in = actual_time_in;
	}
	public String getActual_time_in_s() {
		actual_time_in_s=ModelUtil.dateTimeYYYYToString(this.actual_time_in);
		return actual_time_in_s;
	}
	public void setActual_time_in_s(String actual_time_in_s) {
		this.actual_time_in_s = actual_time_in_s;
		this.actual_time_in=ModelUtil.stringToDateTimeYYYY(actual_time_in_s);
	}
	public Date getActual_time_out() {
		return actual_time_out;
	}
	public void setActual_time_out(Date actual_time_out) {
		this.actual_time_out = actual_time_out;
	}
	public String getActual_time_out_s() {
		actual_time_out_s=ModelUtil.dateTimeYYYYToString(this.actual_time_out);
		return actual_time_out_s;
	}
	public void setActual_time_out_s(String actual_time_out_s) {
		this.actual_time_out_s = actual_time_out_s;
		this.actual_time_out=ModelUtil.stringToDateTimeYYYY(actual_time_out_s);
	}
	public String getVessel_no() {
		if(this.calinvVcn != null)
			return this.calinvVcn.getVessel_no();
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getSt_agent() {
		if(logsheetShowViewEBean != null){
			return logsheetShowViewEBean.getSteamer_agent();
		}
		return st_agent;
	}
	public void setSt_agent(String st_agent) {
		this.st_agent = st_agent;
	} 
	public Date getAnchorage_date() {
		return anchorage_date;
	}
	public void setAnchorage_date(Date anchorage_date) {
		this.anchorage_date = anchorage_date;
	}
	public String getAnchorage_date_s() {
		return ModelUtil.dateYYYYToString(this.anchorage_date);	
	}
	public void setAnchorage_date_s(String anchorage_date_s) {
		this.anchorage_date = ModelUtil.stringToDateTimeYYYY(anchorage_date_s);	
	}
	public String getTotal_available_hours() {
		return total_available_hours;
	}
	public void setTotal_available_hours(String total_available_hours) {
		this.total_available_hours = total_available_hours;
	}
	public String getTotal_idle_hours() {
		return total_idle_hours;
	}
	public void setTotal_idle_hours(String total_idle_hours) {
		this.total_idle_hours = total_idle_hours;
	}
	public String getTotal_effective_hours() {
		return total_effective_hours;
	}
	public void setTotal_effective_hours(String total_effective_hours) {
		this.total_effective_hours = total_effective_hours;
	}
	public String getMovement_type() {
		return movement_type;
	}
	public void setMovement_type(String movement_type) {
		this.movement_type = movement_type;
	}
	public String getBerth_in_time_s() {
		return berth_in_time_s;
	}
	public void setBerth_in_time_s(String berth_in_time_s) {
		this.berth_in_time_s = berth_in_time_s;
	}
	public String getBerth_out_time_s() {
		return berth_out_time_s;
	}
	public void setBerth_out_time_s(String berth_out_time_s) {
		this.berth_out_time_s = berth_out_time_s;
	}
	public String getDuration_in_hour() {
		return duration_in_hour;
	}
	public void setDuration_in_hour(String duration_in_hour) {
		this.duration_in_hour = duration_in_hour;
	}
	public String getRef_vessel_no() {
		return ref_vessel_no;
	}
	public void setRef_vessel_no(String ref_vessel_no) {
		this.ref_vessel_no = ref_vessel_no;
	}
	public String getRef_vessel_name() {
		return ref_vessel_name;
	}
	public void setRef_vessel_name(String ref_vessel_name) {
		this.ref_vessel_name = ref_vessel_name;
	}
	public String getBerth_type() {
		return berth_type;
	}
	public void setBerth_type(String berth_type) {
		this.berth_type = berth_type;
	}
	public List<CargoLogSheetContainerSummaryDetailEBean> getContainerSummary() {
		return containerSummary;
	}
	public void setContainerSummary(
			List<CargoLogSheetContainerSummaryDetailEBean> containerSummary) {
		this.containerSummary = containerSummary;
	}
	public String getDraft_dwt() {
		return draft_dwt;
	}
	public void setDraft_dwt(String draft_dwt) {
		this.draft_dwt = draft_dwt;
	}
	public String getDraft_aft() {
		return draft_aft;
	}
	public void setDraft_aft(String draft_aft) {
		this.draft_aft = draft_aft;
	}
	public String getImport_total_mt() {
		return import_total_mt;
	}
	public void setImport_total_mt(String import_total_mt) {
		this.import_total_mt = import_total_mt;
	}
	public String getExport_total_mt() {
		return export_total_mt;
	}
	public void setExport_total_mt(String export_total_mt) {
		this.export_total_mt = export_total_mt;
	}
	
	public Date getSailed_date() {
		return sailed_date;
	}
	public void setSailed_date(Date sailed_date) {
		this.sailed_date = sailed_date;
	}
	public String getSailed_date_s() {
		if(logsheetShowViewEBean != null){
			return logsheetShowViewEBean.getSailed_date_s();
		}
		return ModelUtil.dateYYYYToString(this.sailed_date);	
		
	}
	public void setSailed_date_s(String sailed_date_s) {
		this.sailed_date = ModelUtil.stringToDateTimeYYYY(sailed_date_s);	
	}
	public String getShift_temp() {
		if(this.shift != null)
			return this.shift;
		return shift_temp;
	}
	public void setShift_temp(String shift_temp) {
		this.shift_temp = shift_temp;
	}
	public String getTotal_available_min() {
		return total_available_min;
	}
	public void setTotal_available_min(String total_available_min) {
		this.total_available_min = total_available_min;
	}
	public String getTotal_idle_min() {
		return total_idle_min;
	}
	public void setTotal_idle_min(String total_idle_min) {
		this.total_idle_min = total_idle_min;
	}
	public String getTotal_effective_min() {
		return total_effective_min;
	}
	public void setTotal_effective_min(String total_effective_min) {
		this.total_effective_min = total_effective_min;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
}