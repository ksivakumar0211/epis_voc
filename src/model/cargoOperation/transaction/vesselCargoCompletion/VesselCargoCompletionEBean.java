package model.cargoOperation.transaction.vesselCargoCompletion;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;


@Entity
@Table(name="PO_T_VESSEL_COMPLITION_CR") 
public class VesselCargoCompletionEBean implements IAuditEBean,Serializable {
	

	private static final long serialVersionUID = 1L;
	
	@Id	private String vcc_id; 						// PK		 
	
	private String vessel_no;	
	@Transient String vesselNameDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date imp_comp_date;
	@Transient String imp_comp_date_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date exp_comp_date;
	@Transient String exp_comp_date_s; 
	
	//New Date fields have been added by Prosenjit on 07.03.2013,as per UATMOM.
	@Temporal(TemporalType.TIMESTAMP)
	private Date import_cargo_commence_date;
	@Transient String import_cargo_commence_date_s; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date export_cargo_commence_date;
	@Transient String export_cargo_commence_date_s; 
	//End of Addition.

	@Transient  String anchorage_dt_s; 		// New fields added on 07.03.2013 as per UATMOM used for LOV.
	
	
	private String zone_id;
	
	String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cnf_start_time;
	@Transient private String cnf_start_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date cnf_end_time;
	@Transient private String cnf_end_time_s;
	
	// Lov one-to-one mapping

//	@NotFound(action=NotFoundAction.IGNORE)
//	@OneToOne(fetch = FetchType.EAGER)
//	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	
	//@Transient private VesselInfoViewEBean vesselVwEBean;
	@Transient private VesselNoCompletionViewEBean vesselVwEBean;
	
	
	/**	Date-string type cast **/
	public String getImp_comp_date_s() {
		imp_comp_date_s = ModelUtil.dateTimeYYYYToString(this.imp_comp_date);
		return imp_comp_date_s;
	}
	public void setImp_comp_date_s(String imp_comp_date_s) {
		this.imp_comp_date_s = imp_comp_date_s;
		this.imp_comp_date = ModelUtil.stringToDateTimeYYYY(imp_comp_date_s);
	}	
	
	public String getExp_comp_date_s() {
		exp_comp_date_s = ModelUtil.dateTimeYYYYToString(this.exp_comp_date);
		return exp_comp_date_s;
	}
	public void setExp_comp_date_s(String exp_comp_date_s) {
		this.exp_comp_date_s = exp_comp_date_s;
		this.exp_comp_date = ModelUtil.stringToDateTimeYYYY(exp_comp_date_s);
	}
	
	public String getAnchorage_dt_s() {
		return anchorage_dt_s;
	}
	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
	}
	
	public String getImport_cargo_commence_date_s() {
		import_cargo_commence_date_s = ModelUtil.dateTimeYYYYToString(this.import_cargo_commence_date);
		return import_cargo_commence_date_s;
	}
	public void setImport_cargo_commence_date_s(String import_cargo_commence_date_s) {
		this.import_cargo_commence_date_s = import_cargo_commence_date_s;
		this.import_cargo_commence_date = ModelUtil.stringToDateTimeYYYY(import_cargo_commence_date_s);
	}
	public String getExport_cargo_commence_date_s() {
		export_cargo_commence_date_s = ModelUtil.dateTimeYYYYToString(this.export_cargo_commence_date);
		return export_cargo_commence_date_s;
	}
	public void setExport_cargo_commence_date_s(String export_cargo_commence_date_s) {
		this.export_cargo_commence_date_s = export_cargo_commence_date_s;
		this.export_cargo_commence_date = ModelUtil.stringToDateTimeYYYY(export_cargo_commence_date_s);
	}
	/*public String getAnchorage_dt_s() {
		anchorage_dt_s=ModelUtil.dateTimeYYYYToString(this.anchorage_dt);
		return anchorage_dt_s;
	}
	public void setAnchorage_dt_s(String anchorage_dt_s) {
		this.anchorage_dt_s = anchorage_dt_s;
		this.anchorage_dt=ModelUtil.stringToDateTimeYYYY(anchorage_dt_s);	
	}*/
	/**	Date-string type cast end **/
	
	//Get-set methods
	public String getVcc_id() {
		return vcc_id;
	}
	public void setVcc_id(String vcc_id) {
		this.vcc_id = vcc_id;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public Date getImp_comp_date() {
		return imp_comp_date;
	}
	public void setImp_comp_date(Date imp_comp_date) {
		this.imp_comp_date = imp_comp_date;
	}
	public Date getExp_comp_date() {
		return exp_comp_date;
	}
	public void setExp_comp_date(Date exp_comp_date) {
		this.exp_comp_date = exp_comp_date;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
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
	public String getVesselNameDesc() {
		if(this.vesselVwEBean != null)
			return this.vesselVwEBean.getVessel_name();
		
		return vesselNameDesc;
	}
	public void setVesselNameDesc(String vesselNameDesc) {
		this.vesselNameDesc = vesselNameDesc;
	}
	public VesselNoCompletionViewEBean getVesselVwEBean() {
		return vesselVwEBean;
	}
	public void setVesselVwEBean(VesselNoCompletionViewEBean vesselVwEBean) {
		this.vesselVwEBean = vesselVwEBean;
	}
	public Date getImport_cargo_commence_date() {
		return import_cargo_commence_date;
	}
	public void setImport_cargo_commence_date(Date import_cargo_commence_date) {
		this.import_cargo_commence_date = import_cargo_commence_date;
	}
	public Date getExport_cargo_commence_date() {
		return export_cargo_commence_date;
	}
	public void setExport_cargo_commence_date(Date export_cargo_commence_date) {
		this.export_cargo_commence_date = export_cargo_commence_date;
	}
	public Date getCnf_start_time() {
		return cnf_start_time;
	}
	public void setCnf_start_time(Date cnf_start_time) {
		this.cnf_start_time = cnf_start_time;
	}
	public String getCnf_start_time_s() {
		cnf_start_time_s = ModelUtil.dateTimeYYYYToString(this.cnf_start_time);
		return cnf_start_time_s;
	}
	public void setCnf_start_time_s(String cnf_start_time_s) {
		this.cnf_start_time_s = cnf_start_time_s;
		this.cnf_start_time = ModelUtil.stringToDateTimeYYYY(cnf_start_time_s);
	}
	public Date getCnf_end_time() {
		return cnf_end_time;
	}
	public void setCnf_end_time(Date cnf_end_time) {
		this.cnf_end_time = cnf_end_time;
	}
	public String getCnf_end_time_s() {
		cnf_end_time_s = ModelUtil.dateTimeYYYYToString(this.cnf_end_time);
		return cnf_end_time_s;
	}
	public void setCnf_end_time_s(String cnf_end_time_s) {
		this.cnf_end_time_s = cnf_end_time_s;
		this.cnf_end_time = ModelUtil.stringToDateTimeYYYY(cnf_end_time_s);
	}
}
