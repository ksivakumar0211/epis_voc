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

@Entity
@IdClass(ContainerSummeryDetailsDtlPK.class)
@Table(name = "VS_TD_BERMAN_CONT_PCS_LT")
public class ContainerSummeryDetailsLTEBean implements Serializable{

	public ContainerSummeryDetailsLTEBean() {
		// TODO Auto-generated constructor stub
	}
	
	private static final long serialVersionUID = 1L;
	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	@Id
	private String cont_number;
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
	private String cont_agent_cd;
	private String country_of_origin;
	private String transhipment_port;
	private String cont_destination;
	private String cargo_type;
	private String no_of_tues;
	private String no_of_20ft_load;
	private String no_of_40ft_load;
	private String no_of_oth_load_cont;
	private String no_of_20ft_emt;
	private String no_of_40ft_emt;
	private String no_of_oth_emt_cont;
	private String tot_cont_tonn;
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
	
	// Cargo DOD
		@OneToMany(mappedBy = "cargoSummeryDetails", cascade = CascadeType.ALL)
		private List<BermanApplicationDODLTEBean> cargoDODDetail;
	
	public String getCont_number() {
		return cont_number;
	}
	public void setCont_number(String cont_number) {
		this.cont_number = cont_number;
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
	public String getCont_agent_cd() {
		return cont_agent_cd;
	}
	public void setCont_agent_cd(String cont_agent_cd) {
		this.cont_agent_cd = cont_agent_cd;
	}
	public String getCountry_of_origin() {
		return country_of_origin;
	}
	public void setCountry_of_origin(String country_of_origin) {
		this.country_of_origin = country_of_origin;
	}
	public String getTranshipment_port() {
		return transhipment_port;
	}
	public void setTranshipment_port(String transhipment_port) {
		this.transhipment_port = transhipment_port;
	}
	public String getCont_destination() {
		return cont_destination;
	}
	public void setCont_destination(String cont_destination) {
		this.cont_destination = cont_destination;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getNo_of_tues() {
		return no_of_tues;
	}
	public void setNo_of_tues(String no_of_tues) {
		this.no_of_tues = no_of_tues;
	}
	public String getNo_of_20ft_load() {
		return no_of_20ft_load;
	}
	public void setNo_of_20ft_load(String no_of_20ft_load) {
		this.no_of_20ft_load = no_of_20ft_load;
	}
	public String getNo_of_40ft_load() {
		return no_of_40ft_load;
	}
	public void setNo_of_40ft_load(String no_of_40ft_load) {
		this.no_of_40ft_load = no_of_40ft_load;
	}
	public String getNo_of_oth_load_cont() {
		return no_of_oth_load_cont;
	}
	public void setNo_of_oth_load_cont(String no_of_oth_load_cont) {
		this.no_of_oth_load_cont = no_of_oth_load_cont;
	}
	public String getNo_of_20ft_emt() {
		return no_of_20ft_emt;
	}
	public void setNo_of_20ft_emt(String no_of_20ft_emt) {
		this.no_of_20ft_emt = no_of_20ft_emt;
	}
	public String getNo_of_40ft_emt() {
		return no_of_40ft_emt;
	}
	public void setNo_of_40ft_emt(String no_of_40ft_emt) {
		this.no_of_40ft_emt = no_of_40ft_emt;
	}
	public String getNo_of_oth_emt_cont() {
		return no_of_oth_emt_cont;
	}
	public void setNo_of_oth_emt_cont(String no_of_oth_emt_cont) {
		this.no_of_oth_emt_cont = no_of_oth_emt_cont;
	}
	public String getTot_cont_tonn() {
		return tot_cont_tonn;
	}
	public void setTot_cont_tonn(String tot_cont_tonn) {
		this.tot_cont_tonn = tot_cont_tonn;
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
		} catch (Exception e) {					//'ParseException' has been commented on 26.11.2012.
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
	public List<BermanApplicationDODLTEBean> getCargoDODDetail() {
		return cargoDODDetail;
	}
	public void setCargoDODDetail(List<BermanApplicationDODLTEBean> cargoDODDetail) {
		this.cargoDODDetail = cargoDODDetail;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	

}
