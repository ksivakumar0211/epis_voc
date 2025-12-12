package model.containerOperations.transaction.coprar;

import java.io.File;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;





import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CoprarPK.class)
@Table(name="CT_TH_COPRAR_PCS")
public class CoprarEBean implements IAuditEBean, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
@Id private String  coprar_document_number,coprar_amendment_number;
	

	private String  sender_qualifier;
	private String sender_id;
	private String receiver_id_qualifier;
	private String receiver_id;
	private String version_number;
	private String test_production_flag;
	private String message_id;
	private String control_number;
	private String sent_date;
	private String sent_time; 
	private String coprar_common_ref_number;
	private String message_type;
	private String custom_house_code;
	private String vcn;
	private String imo_no;
	private String vessel_code;
	private String voyge_number;
	private String terminal_op_dock_code;
	private String country_code;
	private String agent_code;
	private String igm_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;
	private String rotation_no;
	@Temporal(TemporalType.TIMESTAMP)
	private Date rotation_date;
	private String tot_no_of_cont;
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;
	private String status_flag;
	private String coprar_closure;
	private String coprar_activity; 
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;
	private String zone_id;
	
	@OneToMany(mappedBy="coprarEBean",cascade=CascadeType.ALL)
	private List<CoprarDtlEBean> coprarDtlEBeanList;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	//@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	@Transient
	private String statusFlagDesc,vesselCountryName,vesselAgentName,igm_date_s,rotation_date_s,calinf_document_number;//,vesselName
	
	
	public String getCalinf_document_number() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getCalinf_document_number();
		}
		return calinf_document_number;
	}


	public void setCalinf_document_number(String calinf_document_number) {
		this.calinf_document_number = calinf_document_number;
	}


	public String getRotation_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.rotation_date);
		//return rotation_date_s;
	}


	public void setRotation_date_s(String rotation_date_s) {
		this.rotation_date = ModelUtil.stringToDateTime(rotation_date_s);
	//	this.rotation_date_s = rotation_date_s;
	}


	public String getIgm_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.igm_date);
		
	}


	public void setIgm_date_s(String igm_date_s) {
		this.igm_date = ModelUtil.stringToDateTime(igm_date_s);
		this.igm_date_s = igm_date_s;
	}


	public String getVesselAgentName() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getAgent_name();
		}
		return vesselAgentName;
	}


	public void setVesselAgentName(String vesselAgentName) {
		this.vesselAgentName = vesselAgentName;
	}


	public String getVesselCountryName() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getCountry_name();
		}
		
		return vesselCountryName;
	}


	public void setVesselCountryName(String vesselCountryName) {
		this.vesselCountryName = vesselCountryName;
	}
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	@Transient private CoprarVcnVWEBean coprarVcnVWEBean;
	
	


	public CoprarVcnVWEBean getCoprarVcnVWEBean() {
		return coprarVcnVWEBean;
	}


	public void setCoprarVcnVWEBean(CoprarVcnVWEBean coprarVcnVWEBean) {
		this.coprarVcnVWEBean = coprarVcnVWEBean;
	}


	/*public String getVesselName() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getVessel_name();
		}
		return vesselName;
	}


	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}*/


	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	
	
	public List<CoprarDtlEBean> getCoprarDtlEBeanList() {
		return coprarDtlEBeanList;
	}


	public void setCoprarDtlEBeanList(List<CoprarDtlEBean> coprarDtlEBeanList) {
		this.coprarDtlEBeanList = coprarDtlEBeanList;
	}


	public String getXmlPath_msg() {
		return xmlPath_msg;
	}


	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}


	public File getXmlPath() {
		return xmlPath;
	}


	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}


	public String getXmlPathContentType() {
		return xmlPathContentType;
	}


	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}


	public String getXmlPathFileName() {
		return xmlPathFileName;
	}


	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}


	public String getXmlPath_file() {
		return xmlPath_file;
	}


	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}


	/*private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (ParseException e) {
		}
		return date;
	}*/


	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}
	
	/*public List<CoprarDtlEBean> getCoprarDtlEBean() {
		return coprarDtlEBeanList;
	}
	public void setCoprarDtlEBean(List<CoprarDtlEBean> coprarDtlEBean) {
		this.coprarDtlEBeanList = coprarDtlEBean;
	}*/
	public String getCoprar_document_number() {
		return coprar_document_number;
	}
	public void setCoprar_document_number(String coprar_document_number) {
		this.coprar_document_number = coprar_document_number;
	}
	public String getCoprar_amendment_number() {
		return coprar_amendment_number;
	}
	public void setCoprar_amendment_number(String coprar_amendment_number) {
		this.coprar_amendment_number = coprar_amendment_number;
	}
	public String getSender_qualifier() {
		return sender_qualifier;
	}
	public void setSender_qualifier(String sender_qualifier) {
		this.sender_qualifier = sender_qualifier;
	}
	public String getSender_id() {
		return sender_id;
	}
	public void setSender_id(String sender_id) {
		this.sender_id = sender_id;
	}
	public String getReceiver_id_qualifier() {
		return receiver_id_qualifier;
	}
	public void setReceiver_id_qualifier(String receiver_id_qualifier) {
		this.receiver_id_qualifier = receiver_id_qualifier;
	}
	public String getReceiver_id() {
		return receiver_id;
	}
	public void setReceiver_id(String receiver_id) {
		this.receiver_id = receiver_id;
	}
	public String getVersion_number() {
		return version_number;
	}
	public void setVersion_number(String version_number) {
		this.version_number = version_number;
	}
	public String getTest_production_flag() {
		return test_production_flag;
	}
	public void setTest_production_flag(String test_production_flag) {
		this.test_production_flag = test_production_flag;
	}
	public String getMessage_id() {
		return message_id;
	}
	public void setMessage_id(String message_id) {
		this.message_id = message_id;
	}
	public String getControl_number() {
		return control_number;
	}
	public void setControl_number(String control_number) {
		this.control_number = control_number;
	}
	public String getSent_date() {
		return sent_date;
	}
	public void setSent_date(String sent_date) {
		this.sent_date = sent_date;
	}
	public String getSent_time() {
		return sent_time;
	}
	public void setSent_time(String sent_time) {
		this.sent_time = sent_time;
	}
	public String getCoprar_common_ref_number() {
		return coprar_common_ref_number;
	}
	public void setCoprar_common_ref_number(String coprar_common_ref_number) {
		this.coprar_common_ref_number = coprar_common_ref_number;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	public String getCustom_house_code() {
		return custom_house_code;
	}
	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getImo_no() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getImo_number();
		}
		return imo_no;
	}
	public void setImo_no(String imo_no) {
		this.imo_no = imo_no;
	}
	public String getVessel_code() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getCall_sign();
		}
		return vessel_code;
	}
	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}
	public String getVoyge_number() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getVoyage_number();
		}
		return voyge_number;
	}
	public void setVoyge_number(String voyge_number) {
		this.voyge_number = voyge_number;
	}
	public String getTerminal_op_dock_code() {
		return terminal_op_dock_code;
	}
	public void setTerminal_op_dock_code(String terminal_op_dock_code) {
		this.terminal_op_dock_code = terminal_op_dock_code;
	}
	public String getCountry_code() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getCountry_code();
		}
		return country_code;
	}
	public void setCountry_code(String country_code) {
		this.country_code = country_code;
	}
	public String getAgent_code() {
		if(this.coprarVcnVWEBean != null)
		{
			return this.coprarVcnVWEBean.getAgent_code();
		}
		return agent_code;
	}
	public void setAgent_code(String agent_code) {
		this.agent_code = agent_code;
	}
	public String getIgm_no() {
		return igm_no;
	}
	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}
	public Date getIgm_date() {
		return igm_date;
	}
	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}
	public String getRotation_no() {
		return rotation_no;
	}
	public void setRotation_no(String rotation_no) {
		this.rotation_no = rotation_no;
	}
	
	public Date getRotation_date() {
		return rotation_date;
	}


	public void setRotation_date(Date rotation_date) {
		this.rotation_date = rotation_date;
	}


	public String getTot_no_of_cont() {
		return tot_no_of_cont;
	}
	public void setTot_no_of_cont(String tot_no_of_cont) {
		this.tot_no_of_cont = tot_no_of_cont;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getCoprar_closure() {
		return coprar_closure;
	}
	public void setCoprar_closure(String coprar_closure) {
		this.coprar_closure = coprar_closure;
	}
	public String getCoprar_activity() {
		return coprar_activity;
	}
	public void setCoprar_activity(String coprar_activity) {
		this.coprar_activity = coprar_activity;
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
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}


}
