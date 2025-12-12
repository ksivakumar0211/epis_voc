package model.portOperation.application.bermanOutgoingXml.logTable;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.application.bermanApplication.BermanApplicationHdrSTEBean;


@Entity
@IdClass(CargoSummeryDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_CAR_PCS_LT")
public class CargoSummeryDetailsLTEBean implements Serializable{
	CargoSummeryDetailsLTEBean(){}
	
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	private static final long serialVersionUID = 1L;
	
	@Id
	private String car_sum_number;
	@Id
	private String berman_document_number;
	@Id
	private String berman_ammendment_number;
	private String record_type;
	private String vcn;
	private String call_sign;
	private String imo_no;
	private String voyage_no;
	private String imp_exp_trns_flg;
	private String cargo_desc;
	private String tot_car_tonn;
	private String agent_cd;
	private String origin_country_cd;
	private String trans_port_cd;
	private String cargo_dest;
	private String cargo_type;
	private String message;
	
	private String created_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Transient
	private String created_on_s;

	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Transient
	private String modified_on_s;
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name = "berman_document_number", referencedColumnName = "berman_document_number", insertable = false, updatable = false),
			@JoinColumn(name = "berman_ammendment_number", referencedColumnName = "berman_ammendment_number", insertable = false, updatable = false) })
	private BermanApplicationHdrLTEBean bermanApplicationSTEHdr;
	
	@OneToMany(mappedBy = "cargoSummeryDetails", cascade = CascadeType.ALL)
	private List<BermanApplicationDODLTEBean> cargoDOD;
	
	
	
	public List<BermanApplicationDODLTEBean> getCargoDOD() {
		return cargoDOD;
	}
	public void setCargoDOD(List<BermanApplicationDODLTEBean> cargoDOD) {
		this.cargoDOD = cargoDOD;
	}
	public String getCar_sum_number() {
		return car_sum_number;
	}
	public void setCar_sum_number(String car_sum_number) {
		this.car_sum_number = car_sum_number;
	}
	public String getBerman_document_number() {
		return berman_document_number;
	}
	public void setBerman_document_number(String berman_document_number) {
		this.berman_document_number = berman_document_number;
	}
	public String getBerman_ammendment_number() {
		return berman_ammendment_number;
	}
	public void setBerman_ammendment_number(String berman_ammendment_number) {
		this.berman_ammendment_number = berman_ammendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getCall_sign() {
		return call_sign;
	}
	public void setCall_sign(String call_sign) {
		this.call_sign = call_sign;
	}
	public String getImo_no() {
		return imo_no;
	}
	public void setImo_no(String imo_no) {
		this.imo_no = imo_no;
	}
	public String getVoyage_no() {
		return voyage_no;
	}
	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}
	public String getImp_exp_trns_flg() {
		return imp_exp_trns_flg;
	}
	public void setImp_exp_trns_flg(String imp_exp_trns_flg) {
		this.imp_exp_trns_flg = imp_exp_trns_flg;
	}
	public String getCargo_desc() {
		return cargo_desc;
	}
	public void setCargo_desc(String cargo_desc) {
		this.cargo_desc = cargo_desc;
	}
	public String getTot_car_tonn() {
		return tot_car_tonn;
	}
	public void setTot_car_tonn(String tot_car_tonn) {
		this.tot_car_tonn = tot_car_tonn;
	}
	public String getAgent_cd() {
		return agent_cd;
	}
	public void setAgent_cd(String agent_cd) {
		this.agent_cd = agent_cd;
	}
	public String getOrigin_country_cd() {
		return origin_country_cd;
	}
	public void setOrigin_country_cd(String origin_country_cd) {
		this.origin_country_cd = origin_country_cd;
	}
	public String getTrans_port_cd() {
		return trans_port_cd;
	}
	public void setTrans_port_cd(String trans_port_cd) {
		this.trans_port_cd = trans_port_cd;
	}
	public String getCargo_dest() {
		return cargo_dest;
	}
	public void setCargo_dest(String cargo_dest) {
		this.cargo_dest = cargo_dest;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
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
	public String getCreated_on_s() {
		created_on_s=this.pcsDateFormatString(this.created_on);
		return created_on_s;
	}
	public void setCreated_on_s(String created_on_s) {
		this.created_on_s = created_on_s;
		this.created_on=this.stringPcsDateFormat(created_on_s);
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
	public String getModified_on_s() {
		modified_on_s=this.pcsDateFormatString(this.modified_on);
		return modified_on_s;
	}
	public void setModified_on_s(String modified_on_s) {
		this.modified_on_s = modified_on_s;
		this.modified_on=this.stringPcsDateFormat(modified_on_s);
	}
	
	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (Exception e) {				//'ParseException' has been commented on 26.11.2012.
		}
		return date;
	}
	public BermanApplicationHdrLTEBean getBermanApplicationSTEHdr() {
		return bermanApplicationSTEHdr;
	}
	public void setBermanApplicationSTEHdr(
			BermanApplicationHdrLTEBean bermanApplicationSTEHdr) {
		this.bermanApplicationSTEHdr = bermanApplicationSTEHdr;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}

}
