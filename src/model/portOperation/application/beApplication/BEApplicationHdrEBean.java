/*********************************************************************
 *
 * File Name:				BEApplicationHdrEBean.java
 * Date of Creation:		    14-MAY-2012
 * Author Name:				Data Core India Pvt. Ltd.
 * Purpose:					To represent persistent data maintained in a database.  
 * --------------------------------------------------------------------
 * Data Core India Pvt. Ltd.
 * Block DG 
 * Sector II, Plot 4
 * Salt Lake City
 * Calcutta-091
 * --------------------------------------------------------------------
 * Amendment List:
 *
 * Date     Version      Author      CR/Bug        Change Description
 * ----     -------      ------      ------        ------------------
 *
 *********************************************************************/

package model.portOperation.application.beApplication;

import java.io.File;
import java.io.Serializable;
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

import model.agent.master.registration.AgentRegistrationEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.uom.UOMEBean;

@Entity
@IdClass(BEApplicationHdrPK.class)
@Table(name = "PO_TH_CHPOI09_BE_SUB_PCS")
public class BEApplicationHdrEBean implements IAuditEBean, Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private String chpoi09_document_number;// PK
	@Id
	private String chpoi09_amendment_number;// PK
	private String message_id;
	private String message_type;
	private String custom_house_code;
	private String igm_no;

	@Temporal(TemporalType.TIMESTAMP)
	private Date igm_date;

	// FOR NON - DB Field
	@Transient
	private String igm_date_s;

	private String line_no;
	private String sub_line_no;
	private String bl_no;

	@Temporal(TemporalType.TIMESTAMP)
	private Date bl_date;

	// FOR NON - DB Field
	@Transient
	private String bl_date_s;
	
	private String importer_name;
	private String importer_address;
	private String importer_city;
	private String pin_code;
	private String nature_of_cargo;
	private String gross_weight;
	private String unit_of_qty;
	private String declared_assessable_value;
	private String cif_value;
	private String tot_cus_duty;
	private String hss_ie_code;
	private String hss_importer_name;
	private String hss_importer_address;
	private String hss_importer_address2;
	private String hss_importer_city;
	private String hss_pin_code;
	private String doc_type;
	private String no_of_pack;
	
			
	private String ie_code;
	//Transient variable declaration Starts for LOV: AgentRegistrationEBean//	
	
	@Transient
	private String agent_nm1;
	@Transient
	private String pcs_party_cd1;
	@Transient
	private String agent_nm2;
	@Transient
	private String pcs_party_cd2;
	
	//Transient variable declaration Ends for LOV: AgentRegistrationEBean//
	
	
	private String cha_code;
	//Transient variable declaration Starts for LOV: UOMEBean//
	
	@Transient
	private String quantity_uom_name;;
	@Transient
	private String pcs_uom_code;
	
	//Transient variable declaration Ends for LOV: UOMEBean//
	
	private String country_of_origin;
	//Transient variable declaration Starts for LOV: CountryEBean//
	
	@Transient
	private String country_of_origin_name;
	@Transient
	private String pcs_country_of_origin;
	
	
	//Transient variable declaration Ends for LOV: CountryEBean//
	
	

	@Temporal(TemporalType.TIMESTAMP)
	private Date pcs_client_time;

	// FOR NON - DB Field
	@Transient
	private String pcs_client_time_s;

	@Temporal(TemporalType.TIMESTAMP)
	private Date msg_trailer_date;

	// FOR NON - DB Field
	@Transient
	private String msg_trailer_date_s;

	private String status_flag;
	private String be_closure;
	private String be_activity;
	private String created_by;
	private String zone_id;

	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;

	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	@Transient
	private String statusFlagDesc;
	
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;
	

	/* ***************************************************
	 * Mapping for BEApplicationCargoDetail Starts Here
	 * **************************************************
	 */

	@OneToMany(mappedBy = "beApplicationHdr", cascade = CascadeType.ALL)
	private List<BEApplicationCargoDetailEBean> beApplicationDtl;

	/* ****************************************************
	 * Mapping for BEApplicationCargoDetail Ends Here
	 * ***************************************************
	 */

	
	/* ***************************************************
	 * Mapping for BEApplicationContainerDetail Starts Here
	 * **************************************************
	 */
	

	@OneToMany(mappedBy = "beApplicationHdr", cascade = CascadeType.ALL)
	private List<BEApplicationContainerDetailEBean> beApplicationContainerDtl;

	/* ****************************************************
	 * Mapping for BEApplicationContainerDetail Ends Here
	 * ***************************************************
	 */

	/* ***********************************************************************
	 * Mapping for LOV Starts Here
	 * **********************************************************************
	 */

	// LOV for Unit of Quantity
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "unit_of_qty", insertable = false, updatable = false)
	private UOMEBean uomEBean;

	// LOV for Country Of Origin of Container
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "country_of_origin", insertable = false, updatable = false)
	private CountryEBean countryEBean;
	
	
	// LOV for CHA Code of Container
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cha_code", insertable = false, updatable = false)
	 private AgentRegistrationEBean agentRegistrationEBeanForChaCode;

	
	// LOV for IE Code of Container
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "ie_code", insertable = false, updatable = false)
	 private AgentRegistrationEBean agentRegistrationEBean;	
	

	/* ***********************************************************************
	 * Mapping for LOV Ends Here
	 * **********************************************************************
	 */

	
	public void setBeApplicationDtl(List<BEApplicationCargoDetailEBean> beApplicationDtl) {
		this.beApplicationDtl = beApplicationDtl;
	}

	public void setBeApplicationContainerDtl(
			List<BEApplicationContainerDetailEBean> beApplicationContainerDtl) {
		this.beApplicationContainerDtl = beApplicationContainerDtl;
	}
	
	public List<BEApplicationContainerDetailEBean> getBeApplicationContainerDtl() {
		return beApplicationContainerDtl;
	}

	public List<BEApplicationCargoDetailEBean> getBeApplicationDtl() {
		return beApplicationDtl;
	}



	/*******************************************************
	 
	 
	//Getter and Setter Method Starts for LOV//
	 
	*******************************************************/
	
	
	//Getter and Setter Method Starts for AgentRegistraionEBean//		
	
	public String getAgent_nm1() {
		
			if(agentRegistrationEBean!=null){
			
			return agentRegistrationEBean.getAgent_nm();
			}
		return agent_nm1;
	}

	public void setAgent_nm1(String agent_nm1) {
		this.agent_nm1 = agent_nm1;
	}

/*	public String getParty_cd1() {
		
		if(agentRegistrationEBean!=null){
			
			return agentRegistrationEBean.getParty_cd();
			}
		
		return party_cd1;
	}

	public void setParty_cd1(String party_cd1) {
		this.party_cd1 = party_cd1;
	}*/
	public String getPcs_party_cd1() {
		if(agentRegistrationEBean!=null){
			return agentRegistrationEBean.getPcs_party_cd();
			}
		return pcs_party_cd1;
	}

	public void setPcs_party_cd1(String pcs_party_cd1) {
		this.pcs_party_cd1 = pcs_party_cd1;
	}

	
	public String getAgent_nm2() {
		
			if(agentRegistrationEBeanForChaCode!=null){
			
			return agentRegistrationEBeanForChaCode.getAgent_nm();
			}
		
		return agent_nm2;
	}

	public void setAgent_nm2(String agent_nm2) {
		this.agent_nm2 = agent_nm2;
	}

/*	public String getParty_cd2() {
		
			if(agentRegistrationEBeanForChaCode!=null){
			
			return agentRegistrationEBeanForChaCode.getParty_cd();
			}
		return party_cd2;
	}

	public void setParty_cd2(String party_cd2) {
		this.party_cd2 = party_cd2;
	}*/
	public String getPcs_party_cd2() {
		if(agentRegistrationEBeanForChaCode!=null){
			return agentRegistrationEBeanForChaCode.getPcs_party_cd();
			}
		return pcs_party_cd2;
	}

	public void setPcs_party_cd2(String pcs_party_cd2) {
		this.pcs_party_cd2 = pcs_party_cd2;
	}


	//Getter and Setter Method Ends for AgentRegistraionEBean//
	
	
	//Getter and Setter Method Starts for UOMEBean//
	
	public String getQuantity_uom_name() {
		
		if(this.uomEBean != null){
			return this.uomEBean.getUom_desc();
		
		}	
		return quantity_uom_name;
	}

	public void setQuantity_uom_name(String quantity_uom_name) {
		this.quantity_uom_name = quantity_uom_name;
	}

	public String getPcs_uom_code() {
		
		if(this.uomEBean != null){
			return this.uomEBean.getPcs_uom_cd();
		
		}	
		
		return pcs_uom_code;
	}

	public void setPcs_uom_code(String pcs_uom_code) {
		this.pcs_uom_code = pcs_uom_code;
	}

	//Getter and Setter Method Ends for UOMEBean//
	
	
	//Getter and Setter Method Starts for CountryEBean//
	/*** Method modified by Prosenjit on 26-09-2012,as instructed by Subhabrata da. ***/
	public String getCountry_of_origin_name() {
		
		if(this.countryEBean != null){
			return this.countryEBean.getCountry_name();
		}	
		
		return country_of_origin_name;
	}

	public void setCountry_of_origin_name(String country_of_origin_name) {
		this.country_of_origin_name = country_of_origin_name;
	}

	public String getPcs_country_of_origin() {
		
		if(this.countryEBean != null){
			return this.countryEBean.getPcs_country_cd();
		}	
		
		return pcs_country_of_origin;
	}

	public void setPcs_country_of_origin(String pcs_country_of_origin) {
		this.pcs_country_of_origin = pcs_country_of_origin;
	}
	/*** End of Method modification by Prosenjit on 26-09-2012,as instructed by Subhabrata da. ***/
	
	
	//Getter and Setter Method Ends for CountryEBean//
	
	public UOMEBean getUomEBean() {
		return uomEBean;
	}

	
	public void setUomEBean(UOMEBean uomEBean) {
		this.uomEBean = uomEBean;
	}
	
	
	public CountryEBean getCountryEBean() {
		return countryEBean;
	}

	public void setCountryEBean(CountryEBean countryEBean) {
		this.countryEBean = countryEBean;
	}
	
	
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}

	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}

	public AgentRegistrationEBean getAgentRegistrationEBeanForChaCode() {
		return agentRegistrationEBeanForChaCode;
	}

	public void setAgentRegistrationEBeanForChaCode(
			AgentRegistrationEBean agentRegistrationEBeanForChaCode) {
		this.agentRegistrationEBeanForChaCode = agentRegistrationEBeanForChaCode;
	}

	
	/********* Date-string type cast start by Prosenjit on 26-09-12, as instructed by Subhabrata da. ***********/
	public String getIgm_date_s() {
		igm_date_s = ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date = ModelUtil.stringToDateYYYY(igm_date_s);
	}
	public String getBl_date_s() {
		bl_date_s = ModelUtil.dateYYYYToString(this.bl_date);
		return bl_date_s;
	}

	public void setBl_date_s(String bl_date_s) {
		this.bl_date_s = bl_date_s;
		this.bl_date = ModelUtil.stringToDateYYYY(bl_date_s);
	}
	
	/********* End of Date-string type cast by Prosenjit on 26-09-12, as instructed by Subhabrata da. ***********/
	
	
	/************************************************
	
	//Getter and Setter Method Ends for LOV//
	
	************************************************/
	
	
	
	

	public String getChpoi09_document_number() {
		return chpoi09_document_number;
	}

	public void setChpoi09_document_number(String chpoi09_document_number) {
		this.chpoi09_document_number = chpoi09_document_number;
	}

	public String getChpoi09_amendment_number() {
		return chpoi09_amendment_number;
	}

	public void setChpoi09_amendment_number(String chpoi09_amendment_number) {
		this.chpoi09_amendment_number = chpoi09_amendment_number;
	}

	public String getMessage_id() {
		return message_id;
	}

	public void setMessage_id(String message_id) {
		this.message_id = message_id;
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

	

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getSub_line_no() {
		return sub_line_no;
	}

	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}

	public String getBl_no() {
		return bl_no;
	}

	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}

	public Date getBl_date() {
		return bl_date;
	}

	public void setBl_date(Date bl_date) {
		this.bl_date = bl_date;
	}

	

	public String getIe_code() {
		return ie_code;
	}

	public void setIe_code(String ie_code) {
		this.ie_code = ie_code;
	}

	public String getImporter_name() {
		return importer_name;
	}

	public void setImporter_name(String importer_name) {
		this.importer_name = importer_name;
	}

	public String getImporter_address() {
		return importer_address;
	}

	public void setImporter_address(String importer_address) {
		this.importer_address = importer_address;
	}

	public String getImporter_city() {
		return importer_city;
	}

	public void setImporter_city(String importer_city) {
		this.importer_city = importer_city;
	}

	public String getPin_code() {
		return pin_code;
	}

	public void setPin_code(String pin_code) {
		this.pin_code = pin_code;
	}

	public String getCha_code() {
		return cha_code;
	}

	public void setCha_code(String cha_code) {
		this.cha_code = cha_code;
	}

	public String getNature_of_cargo() {
		return nature_of_cargo;
	}

	public void setNature_of_cargo(String nature_of_cargo) {
		this.nature_of_cargo = nature_of_cargo;
	}

	public String getGross_weight() {
		return gross_weight;
	}

	public void setGross_weight(String gross_weight) {
		this.gross_weight = gross_weight;
	}

	public String getUnit_of_qty() {
		return unit_of_qty;
	}

	public void setUnit_of_qty(String unit_of_qty) {
		this.unit_of_qty = unit_of_qty;
	}

	public String getDeclared_assessable_value() {
		return declared_assessable_value;
	}

	public void setDeclared_assessable_value(String declared_assessable_value) {
		this.declared_assessable_value = declared_assessable_value;
	}

	public String getCif_value() {
		return cif_value;
	}

	public void setCif_value(String cif_value) {
		this.cif_value = cif_value;
	}

	public String getTot_cus_duty() {
		return tot_cus_duty;
	}

	public void setTot_cus_duty(String tot_cus_duty) {
		this.tot_cus_duty = tot_cus_duty;
	}

	public String getHss_ie_code() {
		return hss_ie_code;
	}

	public void setHss_ie_code(String hss_ie_code) {
		this.hss_ie_code = hss_ie_code;
	}

	public String getHss_importer_name() {
		return hss_importer_name;
	}

	public void setHss_importer_name(String hss_importer_name) {
		this.hss_importer_name = hss_importer_name;
	}

	public String getHss_importer_address() {
		return hss_importer_address;
	}

	public void setHss_importer_address(String hss_importer_address) {
		this.hss_importer_address = hss_importer_address;
	}

	public String getHss_importer_address2() {
		return hss_importer_address2;
	}

	public void setHss_importer_address2(String hss_importer_address2) {
		this.hss_importer_address2 = hss_importer_address2;
	}

	public String getHss_importer_city() {
		return hss_importer_city;
	}

	public void setHss_importer_city(String hss_importer_city) {
		this.hss_importer_city = hss_importer_city;
	}

	public String getHss_pin_code() {
		return hss_pin_code;
	}

	public void setHss_pin_code(String hss_pin_code) {
		this.hss_pin_code = hss_pin_code;
	}

	public String getDoc_type() {
		return doc_type;
	}

	public void setDoc_type(String doc_type) {
		this.doc_type = doc_type;
	}

	public String getNo_of_pack() {
		return no_of_pack;
	}

	public void setNo_of_pack(String no_of_pack) {
		this.no_of_pack = no_of_pack;
	}

	public String getCountry_of_origin() {
		return country_of_origin;
	}

	public void setCountry_of_origin(String country_of_origin) {
		this.country_of_origin = country_of_origin;
	}

	public Date getPcs_client_time() {
		return pcs_client_time;
	}

	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}

	public String getPcs_client_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.pcs_client_time);
	}

	public void setPcs_client_time_s(String pcs_client_time_s) {
		this.pcs_client_time = ModelUtil.stringToDateTimeYYYY(pcs_client_time_s);
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}

	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}

	public String getMsg_trailer_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.msg_trailer_date);
	}

	public void setMsg_trailer_date_s(String msg_trailer_date_s) {
		this.msg_trailer_date = ModelUtil.stringToDateTimeYYYY(msg_trailer_date_s);
	}

	public String getStatus_flag() {
		return status_flag;
	}

	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}

	public String getBe_closure() {
		return be_closure;
	}

	public void setBe_closure(String be_closure) {
		this.be_closure = be_closure;
	}

	public String getBe_activity() {
		return be_activity;
	}

	public void setBe_activity(String be_activity) {
		this.be_activity = be_activity;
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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getStatusFlagDesc() {
		if (this.status_flag != null) {
			if (this.status_flag.equals("D"))
				return "Draft";
			else if (this.status_flag.equals("S"))
				return "Submit";
			else
				return "...";
		}
		return statusFlagDesc;
	}

	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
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

	public String getZone_id() {
		return zone_id;
	}

	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}

	
	
}
