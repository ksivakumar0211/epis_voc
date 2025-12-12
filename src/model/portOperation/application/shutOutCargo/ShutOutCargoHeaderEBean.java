package model.portOperation.application.shutOutCargo;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(ShutOutCargoHeaderPK.class)
@Table(name="PO_TH_CHPOE09_SHUT_OUT_PCS")
public class ShutOutCargoHeaderEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String chpoe09_document_number; 
	@Id private String chpoe09_amendment_number; 
	
	private String sender_qualifier; 
	private String sender_id; 
	private String receiver_id_qualifier; 
	private String receiver_id; 
	private String version_number; 
	private String test_production_flag; 
	private String message_id; 
	private String control_number; 
	private String sent_date; 
	private String sent_time; 
	private String chpoe09_common_ref_number; 
	private String message_type; 
	private String site_id; 
	private String sb_no; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sb_date; 
	@Transient private String sb_date_s; 
	
	private String nature_of_cargo; 
	private String qty_shut_out; 
	private String unit_qty; 
	
	//Added LOV for Rework ON 22.08.2012. -PROSENJIT [As instructed by Shubhabrata da].
	@Transient private String uomDesc;		
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_qty", insertable = false, updatable = false)
	private UOMEBean uomEBean;
	//End of Addition of new fields for Rework.
	
	
	private String cargo_back_to_town; 
	
	private String status_flag; 
	@Transient private String status_flag_desc;
	
	private String chpoe09_closure; 
	private String chpoe09_activity; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date; 
	
	private String zone_id;
	
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	
	// Shut Out Cargo Detail
	@OneToMany(mappedBy="shutOutCargoHeader",cascade=CascadeType.ALL)
    private List<ShutOutCargoDetailEBean> shutOutDetail;

	
	public String getChpoe09_document_number() {
		return chpoe09_document_number;
	}
	public void setChpoe09_document_number(String chpoe09_document_number) {
		this.chpoe09_document_number = chpoe09_document_number;
	}
	public String getChpoe09_amendment_number() {
		return chpoe09_amendment_number;
	}
	public void setChpoe09_amendment_number(String chpoe09_amendment_number) {
		this.chpoe09_amendment_number = chpoe09_amendment_number;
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
	public String getChpoe09_common_ref_number() {
		return chpoe09_common_ref_number;
	}
	public void setChpoe09_common_ref_number(String chpoe09_common_ref_number) {
		this.chpoe09_common_ref_number = chpoe09_common_ref_number;
	}
	public String getMessage_type() {
		return message_type;
	}
	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}
	public String getSite_id() {
		return site_id;
	}
	public void setSite_id(String site_id) {
		this.site_id = site_id;
	}
	public String getSb_no() {
		return sb_no;
	}
	public void setSb_no(String sb_no) {
		this.sb_no = sb_no;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateTimeYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
	}
	public String getNature_of_cargo() {
		return nature_of_cargo;
	}
	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}
	public String getQty_shut_out() {
		return qty_shut_out;
	}
	public void setQty_shut_out(String qty_shut_out) {
		this.qty_shut_out = qty_shut_out;
	}
	public String getUnit_qty() {
		return unit_qty;
	}
	public void setUnit_qty(String unit_qty) {
		this.unit_qty = unit_qty;
	}
	public String getCargo_back_to_town() {
		return cargo_back_to_town;
	}
	public void setCargo_back_to_town(String cargo_back_to_town) {
		this.cargo_back_to_town = cargo_back_to_town;
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getChpoe09_closure() {
		return chpoe09_closure;
	}
	public void setChpoe09_closure(String chpoe09_closure) {
		this.chpoe09_closure = chpoe09_closure;
	}
	public String getChpoe09_activity() {
		return chpoe09_activity;
	}
	public void setChpoe09_activity(String chpoe09_activity) {
		this.chpoe09_activity = chpoe09_activity;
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
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	public List<ShutOutCargoDetailEBean> getShutOutDetail() {
		return shutOutDetail;
	}
	public void setShutOutDetail(List<ShutOutCargoDetailEBean> shutOutDetail) {
		this.shutOutDetail = shutOutDetail;
	}
	public void setShutOutCargoDetails(ShutOutCargoDetailEBean detail) {
		shutOutDetail=new ArrayList();
		this.shutOutDetail.add(detail);
	}
	public String getStatus_flag_desc() {
		if(this.status_flag.equals("D"))
			return "Draft";
		if(this.status_flag.equals("S"))
			return "Submit";
		if(this.status_flag.equals("A"))
			return "Approve";
		if(this.status_flag.equals("N"))
			return "Reject";
		if(this.status_flag.equals("B"))
			return "Return";
		return status_flag_desc;
	}
	public void setStatus_flag_desc(String status_flag_desc) {
		this.status_flag_desc = status_flag_desc;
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
	//---------------------------------------------- Added by PROSENJIT on 22.08.2012
			public String getUomDesc() {
				if (this.uomEBean != null)
				{
					return this.uomEBean.getUom_desc();
				}
				return uomDesc;
			}
			public void setUomDesc(String uomDesc) {
				this.uomDesc = uomDesc;
			}
	public UOMEBean getUomEBean() {
		return uomEBean;
	}
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
}
