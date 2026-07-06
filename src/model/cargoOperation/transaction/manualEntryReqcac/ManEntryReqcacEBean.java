package model.cargoOperation.transaction.manualEntryReqcac;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
import model.cargoOperation.master.consigneeExporterMaster.ConsigneeExporterMasterEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.portOperation.master.posCargoType.POScargoTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.uom.UOMEBean;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

@Entity
@Table(name="PO_T_REQCOC_CR")
public class ManEntryReqcacEBean  implements IAuditEBean,Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id	private String reqcoc_document_number;				//PK
	private String vcn;
	@Transient private String vessel_name; 
	@Transient private String vessel_number; 	//new field added on 11.03.2013 as instructed by Suman da.
	
	private String conventional;
	private String appl_type_flag;
	@Transient private String applTypeFlagDesc;
	
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient String igm_date_s; 
	
	private String line_no;
	private String sub_line_no;
	private String bl_no;
	@Temporal(TemporalType.DATE)
	private Date bl_date;
	@Transient String bl_date_s; 
	private String sb_number;
	
	@Temporal(TemporalType.DATE)
	private Date sb_date;
	@Transient String sb_date_s; 
	
	private String agency_code;
	@Transient  String agentNameDesc;
	@Transient  String pcsAgentName;
	@Transient  String agentCategory;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "agency_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegistrationEBean;
	
	private String cargo_trade;
	@Transient  String cargoTradeDesc;
	
	private String comm_code;
	@Transient  String hsCommDesc;
	@Transient  String pcsCommCode;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "comm_code", insertable = false, updatable = false)
	private CargoEBean cargoEBean;
	//private WharfageRateMasterEBean wharfageMasterEbean;
	
	private String cargo_type;
	@Transient  String cargoTypeDescDD;
	
	
	@Transient  String cargoTypeDesc;
	@Transient  String pcsCargoTypeDesc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_type", insertable = false, updatable = false)
	private POScargoTypeEBean cargoTypeEBean;
	
	private String quantity_1;
	
	private String quantity_2;
	
	private String uom_2;
	@Transient  String uom2Desc;
	@Transient  String pcsUom2Desc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "uom_2", insertable = false, updatable = false)
	private UOMEBean uom2EBean;
	
	private String cargo_value_cif;
	private String cargo_value_fob;
	
	private String service_category;
	private String currency_code;
	private String agency_type_qualifier;
	private String tds_deducted;
	private String bill_to_party;
	private String payment_mode;
	private String record_type;
	private String record_number;
	private String service_type;
	private String sub_service_type;
	private String is_charitable;
	private String destination_nepal_bhutan;
	
	private String status_flag;
	//@Transient private String statusFlagDesc;
	
	private String common_ref_number;
	private String zone_id;
	
	private String created_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	@Transient String created_on_s; 
	
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	//New fields added on 14.03.2013, as instructed by Suman da.
	private String consignee_exporter_code;
	@Transient private String consigneeExporterName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "consignee_exporter_code", insertable = false, updatable = false)
	private ConsigneeExporterMasterEBean consignee;
	
	private String org_des_country;
	@Transient private String orgDesCountryName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "org_des_country", insertable = false, updatable = false)
	private CountryEBean country;
	
	private String org_des_port;
	@Transient private String orgDesPortName;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "org_des_port", insertable = false, updatable = false)
	private PortEBean port;
	
	private String no_of_pkg;
	private String be_no;
	
	@Temporal(TemporalType.DATE)
	private Date be_date;
	@Transient String be_date_s; 
	
	
	private String hazardous_flag;		//New field added on 28.03.2013.
	@Transient private String hazardousFlagDesc;
	
	private String assessed_amount;
	private String service_tax;
	@Transient private String payable_amount;
	private String total_amount;
	@Transient private String rate;
	@Transient private String cargo_fob_cif;			//new transient field added on 04.04.2013.
	@Transient private String ref_cfs_no;				//new transient field added on 04.04.2013.
	@Transient private String ref_assessment_date_s;	//new transient field added on 04.04.2013.
	private String ship_store_flg;						//New db field added on 04.04.2013. 
	@Transient private String ship_store_flgDesc;	
	
	@Transient private String org_des_country_name;				//new transient field added on 06.04.2013.
	@Transient private String transhp_cargo_value_cif;
	
	private String shut_out;					//New field added on 23.04.2013,as instructed by Suman da
	@Transient  String shutOutDesc;
	private String old_ia_ea_no;				//New field added on 23.04.2013,as instructed by Suman da
	@Transient private String old_ia_ea_vessel_name;//2 new transient fields added on 30.04.2013.
	@Transient private String old_ia_ea_cargo_desc;
	@Transient private String convertFact;		//added on 06.05.2013.
	
	/*@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "reqcoc_document_number", insertable = false, updatable = false)
	private WharfageChargesCargoEBean wharfgBean;*/
	
	private String consignor; // Added according to Solman ID 8000002349
	
	
	@Transient private String igmsbdDoc_msg;
	@Transient private File igmsbdDoc;//The actual file:auto populated
	@Transient private String igmsbdDocContentType; //The content type of the file:auto populated
	@Transient private String igmsbdDocFileName; //The uploaded file name:auto populated	
	String igmsbd;// to be stored in the table
	
	@Transient private String boeleodDoc_msg;
	@Transient private File boeleodDoc;//The actual file:auto populated
	@Transient private String boeleodDocContentType; //The content type of the file:auto populated
	@Transient private String boeleodDocFileName; //The uploaded file name:auto populated	
	String boeleod;// to be stored in the table
	
	
	
	@Transient private String invodDoc_msg;
	@Transient private File invodDoc;//The actual file:auto populated
	@Transient private String invodDocContentType; //The content type of the file:auto populated
	@Transient private String invodDocFileName; //The uploaded file name:auto populated	
	String invod;// to be stored in the table
	
	@Transient private String pldDoc_msg;
	@Transient private File pldDoc;//The actual file:auto populated
	@Transient private String pldDocContentType; //The content type of the file:auto populated
	@Transient private String pldDocFileName; //The uploaded file name:auto populated	
	String pld;// to be stored in the table
	
	@Transient private String aodDoc_msg;
	@Transient private File aodDoc;//The actual file:auto populated
	@Transient private String aodDocContentType; //The content type of the file:auto populated
	@Transient private String aodDocFileName; //The uploaded file name:auto populated	
	String aod;// to be stored in the table
	
	//End of New fields addition.
	
	
	/** Get-set methods for One-to-One mapping of LOV start. **/
	public AgentRegistrationEBean getAgentRegistrationEBean() {
		return agentRegistrationEBean;
	}
	public void setAgentRegistrationEBean(
			AgentRegistrationEBean agentRegistrationEBean) {
		this.agentRegistrationEBean = agentRegistrationEBean;
	}
	public String getAgentNameDesc() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getAgent_nm();
		}
		return agentNameDesc;
	}

	public void setAgentNameDesc(String agentNameDesc) {
		this.agentNameDesc = agentNameDesc;
	}
	public String getPcsAgentName() {
		if (this.agentRegistrationEBean != null)
		{
			return this.agentRegistrationEBean.getPcs_party_cd();
		}
		return pcsAgentName;
	}

	public void setPcsAgentName(String pcsAgentName) {
		this.pcsAgentName = pcsAgentName;
	}
	
	
	public CargoEBean getCargoEBean() {
		return cargoEBean;
	}
	public void setCargoEBean(CargoEBean cargoEBean) {
		this.cargoEBean = cargoEBean;
	}
	public String getHsCommDesc() {						//has been blocked on 11.03.2013,as value has been changed.
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getCargo_cd_desc();
		}
		return hsCommDesc;
	}
	public void setHsCommDesc(String hsCommDesc) {
		this.hsCommDesc = hsCommDesc;
	}
	/*public String getHsCommDesc() {
		if (this.wharfageMasterEbean != null)
		{
			return this.wharfageMasterEbean.getCargo_desc();
		}
		return hsCommDesc;
	}
	public void setHsCommDesc(String hsCommDesc) {
		this.hsCommDesc = hsCommDesc;
	}*/
	public String getPcsCommCode() {
		if (this.cargoEBean != null)
		{
			return this.cargoEBean.getPcs_cargo_cd();
		}
		return pcsCommCode;
	}
	public void setPcsCommCode(String pcsCommCode) {
		this.pcsCommCode = pcsCommCode;
	}
	
	public POScargoTypeEBean getCargoTypeEBean() {
		return cargoTypeEBean;
	}
	public void setCargoTypeEBean(POScargoTypeEBean cargoTypeEBean) {
		this.cargoTypeEBean = cargoTypeEBean;
	}
	public String getCargoTypeDesc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getCargo_type_desc();
		}
		return cargoTypeDesc;
	}
	public void setCargoTypeDesc(String cargoTypeDesc) {
		this.cargoTypeDesc = cargoTypeDesc;
	}
	public String getPcsCargoTypeDesc() {
		if (this.cargoTypeEBean != null)
		{
			return this.cargoTypeEBean.getPcs_cargo_type_cd();
		}
		return pcsCargoTypeDesc;
	}
	public void setPcsCargoTypeDesc(String pcsCargoTypeDesc) {
		this.pcsCargoTypeDesc = pcsCargoTypeDesc;
	}
	
	public UOMEBean getUom2EBean() {
		return uom2EBean;
	}
	public void setUom2EBean(UOMEBean uom2eBean) {
		uom2EBean = uom2eBean;
	}
	public String getUom2Desc() {
		if (this.uom2EBean != null)
		{
			return this.uom2EBean.getUom_desc();
		}
		return uom2Desc;
	}
	public void setUom2Desc(String uom2Desc) {
		this.uom2Desc = uom2Desc;
	}
	
	public String getPcsUom2Desc() {
		if (this.uom2EBean != null)
		{
			return this.uom2EBean.getPcs_uom_cd();
		}
		return pcsUom2Desc;
	}
	public void setPcsUom2Desc(String pcsUom2Desc) {
		this.pcsUom2Desc = pcsUom2Desc;
	}
	/** Get-set methods for One-to-One mapping of LOV end. **/
	
	
	/** Date-field type cast. **/
	public String getIgm_date_s() {
		igm_date_s=ModelUtil.dateYYYYToString(this.igm_date);
		return igm_date_s;
	}
	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=ModelUtil.stringToDateYYYY(igm_date_s);
	}
	public String getCreated_on_s() {
		created_on_s=ModelUtil.dateYYYYToString(this.created_on);
		return created_on_s;
	}
	public void setCreated_on_s(String created_on_s) {		
		this.created_on=ModelUtil.stringToDateYYYY(created_on_s);
		this.created_on_s = created_on_s;
	}
	
	public String getSb_date_s() {
		sb_date_s=ModelUtil.dateTimeYYYYToString(this.sb_date);
		return sb_date_s;
	}
	public void setSb_date_s(String sb_date_s) {
		this.sb_date_s = sb_date_s;
		this.sb_date=ModelUtil.stringToDateTimeYYYY(sb_date_s);
	}
	
	public String getBe_date_s() {
		be_date_s=ModelUtil.dateYYYYToString(this.be_date);
		return be_date_s;
	}
	public void setBe_date_s(String be_date_s) {
		this.be_date_s = be_date_s;
		this.be_date=ModelUtil.stringToDateYYYY(be_date_s);
	}
	/** Date-field type cast. **/
	
	
	/** Drop-Down Transient fields start. **/
	public String getShutOutDesc() {				//added on 25.04.2013,by prosenjit.
		if(this.shut_out != null)
		{
			if(this.shut_out.equals("Y"))
				return "Yes";	
			else 
				if(this.shut_out.equals("N"))
					return "No";
				else
					return "...";
		}
		return shutOutDesc;
	}
	public void setShutOutDesc(String shutOutDesc) {
		this.shutOutDesc = shutOutDesc;
	}
	
	public String getApplTypeFlagDesc() {
		if(this.appl_type_flag != null)
		{
			if(this.appl_type_flag.equals("I"))
				return "Import";
			else 
				if(this.appl_type_flag.equals("E"))
					return "Export";
				/*else
					if(this.appl_type_flag.equals("B"))
						return "Both";*/
					else
						if(this.appl_type_flag.equals("T"))
							return "Transhipment";
								else
									return "...";
		}
		return applTypeFlagDesc;
	}
	public void setApplTypeFlagDesc(String applTypeFlagDesc) {
		this.applTypeFlagDesc = applTypeFlagDesc;
	}
	
	
	public String getCargoTradeDesc() {
		if(this.cargo_trade != null)
		{
			if(this.cargo_trade.equals("F"))
				return "Foreign";
			else 
				if(this.cargo_trade.equals("C"))
					return "Coastal";
						/*else 
							if(this.cargo_trade.equals("I"))
								return "IWT";*/
									else
										return "...";
		}
		return cargoTradeDesc;
	}
	public void setCargoTradeDesc(String cargoTradeDesc) {
		this.cargoTradeDesc = cargoTradeDesc;
	}
	
	//New drop-down has been added as instructed by Suman da,on 09.03.2013.
	public String getCargoTypeDescDD() {
		if(this.cargo_type != null)
		{
			if(this.cargo_type.equals("B"))
				return "Break Bulk";
			else 
				if(this.cargo_type.equals("D"))
					return "Dry Bulk";
						else 
							if(this.cargo_trade.equals("L"))
								return "Liquid Bulk";
									else
										return "...";
		}
		return cargoTypeDescDD;
	}
	public void setCargoTypeDescDD(String cargoTypeDescDD) {
		this.cargoTypeDescDD = cargoTypeDescDD;
	}
	
	public String getHazardousFlagDesc() {		
		if(this.hazardous_flag != null)
		{
			if(this.hazardous_flag.equals("Y"))
				return "Yes";	
			else 
				if(this.hazardous_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return hazardousFlagDesc;
	}
	public void setHazardousFlagDesc(String hazardousFlagDesc) {
		this.hazardousFlagDesc = hazardousFlagDesc;
	}
	
	public String getShip_store_flgDesc() {		
		if(this.ship_store_flg != null)
		{
			if(this.ship_store_flg.equals("Y"))
				return "Yes";	
			else 
				if(this.ship_store_flg.equals("N"))
					return "No";
				else
					return "...";
		}
		return ship_store_flgDesc;
	}
	public void setShip_store_flgDesc(String ship_store_flgDesc) {
		this.ship_store_flgDesc = ship_store_flgDesc;
	}
	/** Drop-Down Transient fields end. **/
	
	// Get-set methods.
	
	public String getReqcoc_document_number() {
		return reqcoc_document_number;
	}
	public void setReqcoc_document_number(String reqcoc_document_number) {
		this.reqcoc_document_number = reqcoc_document_number;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getAppl_type_flag() {
		return appl_type_flag;
	}
	public void setAppl_type_flag(String appl_type_flag) {
		this.appl_type_flag = appl_type_flag;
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

	public String getBl_date_s() {
	    return bl_date_s;
	}
	public void setBl_date_s(String bl_date_s) {
	    this.bl_date_s = bl_date_s;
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
	
	public String getCargo_trade() {
		return cargo_trade;
	}
	public void setCargo_trade(String cargo_trade) {
		this.cargo_trade = cargo_trade;
	}
	
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	
	public String getCommon_ref_number() {
		return common_ref_number;
	}
	public void setCommon_ref_number(String common_ref_number) {
		this.common_ref_number = common_ref_number;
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
	public String getComm_code() {
		return comm_code;
	}
	public void setComm_code(String comm_code) {
		this.comm_code = comm_code;
	}
	public String getCargo_type() {
		return cargo_type;
	}
	public void setCargo_type(String cargo_type) {
		this.cargo_type = cargo_type;
	}
	public String getQuantity_1() {
		return quantity_1;
	}
	public void setQuantity_1(String quantity_1) {
		this.quantity_1 = quantity_1;
	}
	public String getQuantity_2() {
		return quantity_2;
	}
	public void setQuantity_2(String quantity_2) {
		this.quantity_2 = quantity_2;
	}
	public String getUom_2() {
		return uom_2;
	}
	public void setUom_2(String uom_2) {
		this.uom_2 = uom_2;
	}
	public String getCargo_value_cif() {
		return cargo_value_cif;
	}
	public void setCargo_value_cif(String cargo_value_cif) {
		this.cargo_value_cif = cargo_value_cif;
	}
	public String getCargo_value_fob() {
		return cargo_value_fob;
	}
	public void setCargo_value_fob(String cargo_value_fob) {
		this.cargo_value_fob = cargo_value_fob;
	}
	public String getService_category() {
		return service_category;
	}
	public void setService_category(String service_category) {
		this.service_category = service_category;
	}
	public String getCurrency_code() {
		return currency_code;
	}
	public void setCurrency_code(String currency_code) {
		this.currency_code = currency_code;
	}
	public String getAgency_type_qualifier() {
		return agency_type_qualifier;
	}
	public void setAgency_type_qualifier(String agency_type_qualifier) {
		this.agency_type_qualifier = agency_type_qualifier;
	}
	public String getTds_deducted() {
		return tds_deducted;
	}
	public void setTds_deducted(String tds_deducted) {
		this.tds_deducted = tds_deducted;
	}
	public String getBill_to_party() {
		return bill_to_party;
	}
	public void setBill_to_party(String bill_to_party) {
		this.bill_to_party = bill_to_party;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getService_type() {
		return service_type;
	}
	public void setService_type(String service_type) {
		this.service_type = service_type;
	}
	public String getSub_service_type() {
		return sub_service_type;
	}
	public void setSub_service_type(String sub_service_type) {
		this.sub_service_type = sub_service_type;
	}
	public String getIs_charitable() {
		return is_charitable;
	}
	public void setIs_charitable(String is_charitable) {
		this.is_charitable = is_charitable;
	}
	public String getDestination_nepal_bhutan() {
		return destination_nepal_bhutan;
	}
	public void setDestination_nepal_bhutan(String destination_nepal_bhutan) {
		this.destination_nepal_bhutan = destination_nepal_bhutan;
	}
	/*public String getStatusFlagDesc() {
		return statusFlagDesc;
	}
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;
	}*/
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getConventional() {
		return conventional;
	}
	public void setConventional(String conventional) {
		this.conventional = conventional;
	}
//	public WharfageRateMasterEBean getWharfageMasterEbean() {
//		return wharfageMasterEbean;
//	}
//	public void setWharfageMasterEbean(WharfageRateMasterEBean wharfageMasterEbean) {
//		this.wharfageMasterEbean = wharfageMasterEbean;
//	}
	public String getVessel_number() {
		return vessel_number;
	}
	public void setVessel_number(String vessel_number) {
		this.vessel_number = vessel_number;
	}
	public String getConsignee_exporter_code() {
		return consignee_exporter_code;
	}
	public void setConsignee_exporter_code(String consignee_exporter_code) {
		this.consignee_exporter_code = consignee_exporter_code;
	}
	public String getOrg_des_country() {
		return org_des_country;
	}
	public void setOrg_des_country(String org_des_country) {
		this.org_des_country = org_des_country;
	}
	public String getOrg_des_port() {
		return org_des_port;
	}
	public void setOrg_des_port(String org_des_port) {
		this.org_des_port = org_des_port;
	}
	public String getNo_of_pkg() {
		return no_of_pkg;
	}
	public void setNo_of_pkg(String no_of_pkg) {
		this.no_of_pkg = no_of_pkg;
	}
	public String getBe_no() {
		return be_no;
	}
	public void setBe_no(String be_no) {
		this.be_no = be_no;
	}
	public Date getBe_date() {
		return be_date;
	}
	public void setBe_date(Date be_date) {
		this.be_date = be_date;
	}
	public String getConsigneeExporterName() {
		if(this.consignee != null)
			return this.consignee.getConsign_name();
		return consigneeExporterName;
	}
	public void setConsigneeExporterName(String consigneeExporterName) {
		this.consigneeExporterName = consigneeExporterName;
	}
	public String getOrgDesCountryName() {
		if(this.country != null)
			return this.country.getCountry_name();
		return orgDesCountryName;
	}

	public void setOrgDesCountryName(String orgDesCountryName) {
		this.orgDesCountryName = orgDesCountryName;
	}
	public String getOrgDesPortName() {
		if(this.port != null)
			return this.port.getPort_nm();
		return orgDesPortName;
	}

	public void setOrgDesPortName(String orgDesPortName) {
		this.orgDesPortName = orgDesPortName;
	}
	public ConsigneeExporterMasterEBean getConsignee() {
		return consignee;
	}
	public void setConsignee(ConsigneeExporterMasterEBean consignee) {
		this.consignee = consignee;
	}
	public CountryEBean getCountry() {
		return country;
	}
	public void setCountry(CountryEBean country) {
		this.country = country;
	}
	public PortEBean getPort() {
		return port;
	}
	public void setPort(PortEBean port) {
		this.port = port;
	}
	public String getHazardous_flag() {
		return hazardous_flag;
	}
	public String getAssessed_amount() {
		return assessed_amount;
	}
	public void setAssessed_amount(String assessed_amount) {
		this.assessed_amount = assessed_amount;
	}
	public String getService_tax() {
		return service_tax;
	}
	public void setService_tax(String service_tax) {
		this.service_tax = service_tax;
	}
	public String getPayable_amount() {
		return payable_amount;
	}
	public void setPayable_amount(String payable_amount) {
		this.payable_amount = payable_amount;
	}
	public void setHazardous_flag(String hazardous_flag) {
		this.hazardous_flag = hazardous_flag;
	}
	public String getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(String total_amount) {
		this.total_amount = total_amount;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getCargo_fob_cif() {
		return cargo_fob_cif;
	}
	public void setCargo_fob_cif(String cargo_fob_cif) {
		this.cargo_fob_cif = cargo_fob_cif;
	}
	public String getRef_cfs_no() {
		return ref_cfs_no;
	}
	public void setRef_cfs_no(String ref_cfs_no) {
		this.ref_cfs_no = ref_cfs_no;
	}
	public String getRef_assessment_date_s() {
		return ref_assessment_date_s;
	}
	public void setRef_assessment_date_s(String ref_assessment_date_s) {
		this.ref_assessment_date_s = ref_assessment_date_s;
	}
	public String getShip_store_flg() {
		return ship_store_flg;
	}
	public void setShip_store_flg(String ship_store_flg) {
		this.ship_store_flg = ship_store_flg;
	}
	public String getOrg_des_country_name() {
		return org_des_country_name;
	}
	public void setOrg_des_country_name(String org_des_country_name) {
		this.org_des_country_name = org_des_country_name;
	}
	public String getTranshp_cargo_value_cif() {
		return transhp_cargo_value_cif;
	}
	public void setTranshp_cargo_value_cif(String transhp_cargo_value_cif) {
		this.transhp_cargo_value_cif = transhp_cargo_value_cif;
	}
	public String getShut_out() {
		return shut_out;
	}
	public void setShut_out(String shut_out) {
		this.shut_out = shut_out;
	}
	public String getOld_ia_ea_no() {
		return old_ia_ea_no;
	}
	public void setOld_ia_ea_no(String old_ia_ea_no) {
		this.old_ia_ea_no = old_ia_ea_no;
	}
	public String getOld_ia_ea_vessel_name() {
		return old_ia_ea_vessel_name;
	}
	public void setOld_ia_ea_vessel_name(String old_ia_ea_vessel_name) {
		this.old_ia_ea_vessel_name = old_ia_ea_vessel_name;
	}
	public String getOld_ia_ea_cargo_desc() {
		return old_ia_ea_cargo_desc;
	}
	public void setOld_ia_ea_cargo_desc(String old_ia_ea_cargo_desc) {
		this.old_ia_ea_cargo_desc = old_ia_ea_cargo_desc;
	}
	public String getConvertFact() {
		return convertFact;
	}
	public void setConvertFact(String convertFact) {
		this.convertFact = convertFact;
	}
	public String getAgentCategory() {
		return agentCategory;
	}
	public void setAgentCategory(String agentCategory) {
		this.agentCategory = agentCategory;
	}
	
	/*	Added according to Solman ID 8000002349 */ 
	
	public String getConsignor() {
		return consignor;
	}
	public void setConsignor(String consignor) {
		this.consignor = consignor;
	}
	
	public String getIgmsbdDoc_msg() {
	    return igmsbdDoc_msg;
	}

	public void setIgmsbdDoc_msg(String igmsbdDoc_msg) {
	    this.igmsbdDoc_msg = igmsbdDoc_msg;
	}

	public File getIgmsbdDoc() {
	    return igmsbdDoc;
	}

	public void setIgmsbdDoc(File igmsbdDoc) {
	    this.igmsbdDoc = igmsbdDoc;
	}

	public String getIgmsbdDocContentType() {
	    return igmsbdDocContentType;
	}

	public void setIgmsbdDocContentType(String igmsbdDocContentType) {
	    this.igmsbdDocContentType = igmsbdDocContentType;
	}

	public String getIgmsbdDocFileName() {
	    return igmsbdDocFileName;
	}

	public void setIgmsbdDocFileName(String igmsbdDocFileName) {
	    this.igmsbdDocFileName = igmsbdDocFileName;
	}

	public String getIgmsbd() {
	    return igmsbd;
	}

	public void setIgmsbd(String igmsbd) {
	    this.igmsbd = igmsbd;
	}

	// -------------------------------------------------------------

	public String getBoeleodDoc_msg() {
	    return boeleodDoc_msg;
	}

	public void setBoeleodDoc_msg(String boeleodDoc_msg) {
	    this.boeleodDoc_msg = boeleodDoc_msg;
	}

	public File getBoeleodDoc() {
	    return boeleodDoc;
	}

	public void setBoeleodDoc(File boeleodDoc) {
	    this.boeleodDoc = boeleodDoc;
	}

	public String getBoeleodDocContentType() {
	    return boeleodDocContentType;
	}

	public void setBoeleodDocContentType(String boeleodDocContentType) {
	    this.boeleodDocContentType = boeleodDocContentType;
	}

	public String getBoeleodDocFileName() {
	    return boeleodDocFileName;
	}

	public void setBoeleodDocFileName(String boeleodDocFileName) {
	    this.boeleodDocFileName = boeleodDocFileName;
	}

	public String getBoeleod() {
	    return boeleod;
	}

	public void setBoeleod(String boeleod) {
	    this.boeleod = boeleod;
	}

	// -------------------------------------------------------------

	public String getInvodDoc_msg() {
	    return invodDoc_msg;
	}

	public void setInvodDoc_msg(String invodDoc_msg) {
	    this.invodDoc_msg = invodDoc_msg;
	}

	public File getInvodDoc() {
	    return invodDoc;
	}

	public void setInvodDoc(File invodDoc) {
	    this.invodDoc = invodDoc;
	}

	public String getInvodDocContentType() {
	    return invodDocContentType;
	}

	public void setInvodDocContentType(String invodDocContentType) {
	    this.invodDocContentType = invodDocContentType;
	}

	public String getInvodDocFileName() {
	    return invodDocFileName;
	}

	public void setInvodDocFileName(String invodDocFileName) {
	    this.invodDocFileName = invodDocFileName;
	}

	public String getInvod() {
	    return invod;
	}

	public void setInvod(String invod) {
	    this.invod = invod;
	}

	// -------------------------------------------------------------

	public String getAodDoc_msg() {
	    return aodDoc_msg;
	}

	public void setAodDoc_msg(String aodDoc_msg) {
	    this.aodDoc_msg = aodDoc_msg;
	}

	public File getAodDoc() {
	    return aodDoc;
	}

	public void setAodDoc(File aodDoc) {
	    this.aodDoc = aodDoc;
	}

	public String getAodDocContentType() {
	    return aodDocContentType;
	}

	public void setAodDocContentType(String aodDocContentType) {
	    this.aodDocContentType = aodDocContentType;
	}

	public String getAodDocFileName() {
	    return aodDocFileName;
	}

	public void setAodDocFileName(String aodDocFileName) {
	    this.aodDocFileName = aodDocFileName;
	}

	public String getAod() {
	    return aod;
	}

	public void setAod(String aod) {
	    this.aod = aod;
	}

	public String getPldDoc_msg() {
	    return pldDoc_msg;
	}

	public void setPldDoc_msg(String pldDoc_msg) {
	    this.pldDoc_msg = pldDoc_msg;
	}

	public File getPldDoc() {
	    return pldDoc;
	}

	public void setPldDoc(File pldDoc) {
	    this.pldDoc = pldDoc;
	}

	public String getPldDocContentType() {
	    return pldDocContentType;
	}

	public void setPldDocContentType(String pldDocContentType) {
	    this.pldDocContentType = pldDocContentType;
	}

	public String getPldDocFileName() {
	    return pldDocFileName;
	}

	public void setPldDocFileName(String pldDocFileName) {
	    this.pldDocFileName = pldDocFileName;
	}

	public String getPld() {
	    return pld;
	}

	public void setPld(String pld) {
	    this.pld = pld;
	}
	/*	Added according to Solman ID 8000002349 */ 
	

}
