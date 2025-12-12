package model.view;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="PO_TH_REQCAC_DATA_VW") 
public class WharfageChargesReqcacViewEBean implements Serializable
{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String reqcoc_document_number; 
	private String reqcoc_cargo_number; 
	private String common_ref_number; 
	private String vcn; 
	private String vessel_no; 
	private String vessel_name; 
	
	@Temporal(TemporalType.DATE)
	private Date anchorage_date;
	@Transient private String anchorage_date_s;
	
	private String appl_type_flag;
	@Transient private String appl_type_flag_desc;
	
	private String cargo_type;
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	private String line_no;
	private String sub_line_no;
	private String sb_number;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient private String sb_date_s;
	
	private String agency_code;
	private String agent_nm;
	private String cargo_trade;
	private String comm_desc;
	private String quantity_weight2;
	private String quantity_weight1;
	private String uom2; 
	private String uom2_desc; 
//	private String cargo_value_cif;
//	private String cargo_value_fob;
	
	private String fob_cif_val;
	private String cargo_code;
	private String cargo_description;
	private String no_of_package;
	private String rate;
	
	private String org_des_port;
	private String org_des_port_desc;
	private String org_des_country;
	private String org_des_country_desc;
	private String consignee_exporter_code;
	private String consignee_exporter;
	
	@Temporal(TemporalType.DATE)
	private Date request_date;
	@Transient private String request_date_s;
	
	private String shut_out_flg;
	@Transient private String shut_out_flg_desc;
	
	private String old_ia_ea_no;
	private String ship_store;
	
	@Transient private String zoneId;
	
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}
	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}
	public String getReqcoc_cargo_number() {
		return reqcoc_cargo_number;
	}
	public void setReqcoc_cargo_number(String reqcoc_cargo_number) {
		this.reqcoc_cargo_number = reqcoc_cargo_number;
	}
	public String getCommon_ref_number() {
		return common_ref_number;
	}
	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public Date getAnchorage_date() {
		return anchorage_date;
	}
	public void setAnchorage_date(Date anchorage_date) {
		this.anchorage_date = anchorage_date;
	}
	public String getAppl_type_flag() {
		return appl_type_flag;
	}
	public void setAppl_type_flag(String appl_type_flag) {
		this.appl_type_flag = appl_type_flag;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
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
	public String getSb_number() {
		return sb_number;
	}
	public void setSb_number(String sb_number) {
		this.sb_number = sb_number;
	}
	public Date getSb_date() {
		return sb_date;
	}
	public void setSb_date(Date sb_date) {
		this.sb_date = sb_date;
	}
	public String getAgency_code() {
		return agency_code;
	}
	public void setAgency_code(String agency_code) {
		this.agency_code = agency_code;
	}
	public String getAgent_nm() {
		return agent_nm;
	}
	public void setAgent_nm(String agent_nm) {
		this.agent_nm = agent_nm;
	}
	public String getCargo_trade() {
		return cargo_trade;
	}
	public void setCargo_trade(String cargo_trade) {
		this.cargo_trade = cargo_trade;
	}
	public String getComm_desc() {
		return comm_desc;
	}
	public void setComm_desc(String comm_desc) {
		this.comm_desc = comm_desc;
	}
	public String getQuantity_weight2() {
		return quantity_weight2;
	}
	public void setQuantity_weight2(String quantity_weight2) {
		this.quantity_weight2 = quantity_weight2;
	}
	public String getQuantity_weight1() {
		return quantity_weight1;
	}
	public void setQuantity_weight1(String quantity_weight1) {
		this.quantity_weight1 = quantity_weight1;
	}
	public String getUom2() {
		return uom2;
	}
	public void setUom2(String uom2) {
		this.uom2 = uom2;
	}
//	public String getCargo_value_cif() {
//		return cargo_value_cif;
//	}
//	public void setCargo_value_cif(String cargo_value_cif) {
//		this.cargo_value_cif = cargo_value_cif;
//	}
//	public String getCargo_value_fob() {
//		return cargo_value_fob;
//	}
//	public void setCargo_value_fob(String cargo_value_fob) {
//		this.cargo_value_fob = cargo_value_fob;
//	}
	public String getAppl_type_flag_desc() {
		if(this.appl_type_flag != null)
		{
			if(this.appl_type_flag.equals("I"))
				return "Import";
			if(this.appl_type_flag.equals("E"))
				return "Export";
			if(this.appl_type_flag.equals("T"))
				return "Transhipment";
		}
		return appl_type_flag_desc;
	}
	public void setAppl_type_flag_desc(String appl_type_flag_desc) {
		this.appl_type_flag_desc = appl_type_flag_desc;
	}
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
	}
	public String getAnchorage_date_s() {
		anchorage_date_s=ModelUtil.dateYYYYToString(this.anchorage_date);
		return anchorage_date_s;
	}
	public void setAnchorage_date_s(String anchorage_date_s) {
		this.anchorage_date_s = anchorage_date_s;
		this.anchorage_date=ModelUtil.stringToDateYYYY(anchorage_date_s);
	}
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateYYYY(sb_date_s);
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getCargo_description() {
		return cargo_description;
	}
	public void setCargo_description(String cargo_description) {
		this.cargo_description = cargo_description;
	}
	public String getUom2_desc() {
		return uom2_desc;
	}
	public void setUom2_desc(String uom2_desc) {
		this.uom2_desc = uom2_desc;
	}
	public String getFob_cif_val() {
		return fob_cif_val;
	}
	public void setFob_cif_val(String fob_cif_val) {
		this.fob_cif_val = fob_cif_val;
	}
	public String getNo_of_package() {
		return no_of_package;
	}
	public void setNo_of_package(String no_of_package) {
		this.no_of_package = no_of_package;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getOrg_des_port() {
		return org_des_port;
	}
	public void setOrg_des_port(String org_des_port) {
		this.org_des_port = org_des_port;
	}
	public String getOrg_des_port_desc() {
		return org_des_port_desc;
	}
	public void setOrg_des_port_desc(String org_des_port_desc) {
		this.org_des_port_desc = org_des_port_desc;
	}
	public String getOrg_des_country() {
		return org_des_country;
	}
	public void setOrg_des_country(String org_des_country) {
		this.org_des_country = org_des_country;
	}
	public String getOrg_des_country_desc() {
		return org_des_country_desc;
	}
	public void setOrg_des_country_desc(String org_des_country_desc) {
		this.org_des_country_desc = org_des_country_desc;
	}
	public String getConsignee_exporter_code() {
		return consignee_exporter_code;
	}
	public void setConsignee_exporter_code(String consignee_exporter_code) {
		this.consignee_exporter_code = consignee_exporter_code;
	}
	public String getConsignee_exporter() {
		return consignee_exporter;
	}
	public void setConsignee_exporter(String consignee_exporter) {
		this.consignee_exporter = consignee_exporter;
	}
	public Date getRequest_date() {
		return request_date;
	}
	public void setRequest_date(Date request_date) {
		this.request_date = request_date;
	}
	public String getRequest_date_s() {
		request_date_s=ModelUtil.dateYYYYToString(this.request_date);
		return request_date_s;
	}
	public void setRequest_date_s(String request_date_s) {
		this.request_date_s = request_date_s;
		this.request_date=ModelUtil.stringToDateYYYY(request_date_s);
	}
	public String getShut_out_flg() {
		return shut_out_flg;
	}
	public void setShut_out_flg(String shut_out_flg) {
		this.shut_out_flg = shut_out_flg;
	}
	public String getOld_ia_ea_no() {
		return old_ia_ea_no;
	}
	public void setOld_ia_ea_no(String old_ia_ea_no) {
		this.old_ia_ea_no = old_ia_ea_no;
	}
	public String getShut_out_flg_desc() {
		if(this.shut_out_flg != null)
		{
			if(this.shut_out_flg.equals("Y"))
				return "YES";
			if(this.shut_out_flg.equals("N"))
				return "NO";
		}
		return shut_out_flg_desc;
	}
	public void setShut_out_flg_desc(String shut_out_flg_desc) {
		this.shut_out_flg_desc = shut_out_flg_desc;
	}
	public String getZoneId() {
		if(this.vessel_no != null)
		{
			if(this.vessel_no.startsWith("ZB"))
				return "ZONE/2";
			else
				return "ZONE/1";
		}
		return zoneId;
	}
	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}
	public String getShip_store() {
		return ship_store;
	}
	public void setShip_store(String ship_store) {
		this.ship_store = ship_store;
	}
}
