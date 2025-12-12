package model.containerOperations.transaction.containerGateIn;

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

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.containerOperations.master.sicalLine.SicalLineEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.port.PortEBean;

@Entity
@Table(name = "CT_T_CONTAINER_IN_PORT_AREA")
public class ContainerGateInEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id private String chit_no;
	private String vehicle_no;
	private String from_loc_id;
	private String to_loc_id;
	private String vessel_no;
	@Transient private String vessel_name;
	@Transient private String vcn;
	
	private String party_cd;
	@Transient private String party_name;// Added By Ayan
	
	private String origin_port;
	private String trn_shp_port;
	private String shipper;
	private String eir;
	private String ia_ea_no;
	private String boe_no;
	private String authorised_by;
	private String local_origin;
	private String container_no;
	private String cargo_code;
	private String bags;
	private String quantity;
	private String sical_vessel_no;
	private String sical_voyage_no;
	private String sical_vessel_name;
	private String sical_line_code;
	private String sical_line_name;
	private String sical_agent_name;
	private String sical_agent_code;
	private String rent_id;
	private String gate_out_through;
	/* New DB field added by Soumita on 26-06-2014 as instructed by Supratim Da*/
	private String terminal_operator;
	
	
	@Transient private String fromLocationName;
	@Transient private String toLocationName;
	@Transient private String originPortName;
	@Transient private String transhipmentPortName;
	@Transient private String agentNm;
	@Transient private String cargoDesc;
	
	private String del_flag;
	@Transient private String delFlagDesc;
	
	private String gate_in_through;
	@Transient private String gateInThroughDesc;
	
	private String container_size;
	@Transient private String containerSizeDesc;
	
	private String loading_status;
	@Transient private String loadingStatusDesc;
	@Transient private String containerStatusDesc;
	
	private String foreign_coastal_flag;
	@Transient private String foreignCoastalFlagDesc;
	
	private String hazardous;
	@Transient private String hazardousDesc;
	
	private String customs_examinations;
	@Transient private String customsExaminationsDesc;
	
	private String reffer_cont_flg;
	@Transient private String refferContFlgDesc;
	
	private String icd_cfs_fsc_none;
	@Transient private String icdCfsFscNoneDesc;
	
	private String port_in_through;
	@Transient private String portInThroughDesc;
	
	private String port_out_through;
	@Transient private String portOutThroughDesc;
	
	private String security_wall;
	@Transient private String securityWallDesc;
	
	private String in_port_status;
	@Transient private String inPortStatusDesc;
	
	private String weighment_flag;
	@Transient private String weighmentFlagDesc;
	
	private String imp_exp_trns;
	@Transient private String impExpTrnsDesc;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_in_date_time;
	@Transient private String gate_in_date_time_s,gate_in_dt_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date gate_out_date_time;
	@Transient private String gate_out_date_time_s,gate_out_dt_time_s;
	
	public String getGate_in_dt_time_s() {
		return gate_in_dt_time_s;
	}
	public void setGate_in_dt_time_s(String gate_in_dt_time_s) {
		this.gate_in_dt_time_s = gate_in_dt_time_s;
	}
	public String getGate_out_dt_time_s() {
		return gate_out_dt_time_s;
	}
	public void setGate_out_dt_time_s(String gate_out_dt_time_s) {
		this.gate_out_dt_time_s = gate_out_dt_time_s;
	}

	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_in_date_time;
	@Transient private String sical_in_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_out_date_time;
	@Transient private String sical_out_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date sical_landing_date_time;
	@Transient private String sical_landing_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vessel_in_date_time;
	@Transient private String vessel_in_date_time_s;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date vessel_out_date_time;
	@Transient private String vessel_out_date_time_s;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Temporal(TemporalType.DATE)
	@Transient private Date gga_creation_date;
	@Transient private String gga_creation_date_s;
	@Transient private String terminalOperator;
	
	// GGA FILE CREATION
	@Transient private String ggaPath_msg;
	@Transient private File ggaPath;
	@Transient private String ggaPathContentType;
	@Transient private String ggaPathFileName;
	@Transient private String ggaPath_file;
	// GGA FILE CREATION
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "from_loc_id", insertable = false, updatable = false)
	private LocationEBean locEBeanFromLoc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "to_loc_id", insertable = false, updatable = false)
	private LocationEBean locEBeanToLoc;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "origin_port", insertable = false, updatable = false)
	private PortEBean originPort;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "trn_shp_port", insertable = false, updatable = false)
	private PortEBean transhipmentPort;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_cd", insertable = false, updatable = false)
	private AgentRegistrationEBean agent;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "cargo_code", insertable = false, updatable = false)
	private CargoEBean cargo;
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vessel_no", insertable = false, updatable = false)
	//private ContainerVesselInfoEBean containerVesselInfo;
	private VesselInfoEBean vesselInfoEBean;
	
	// Ayan Start
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "sical_line_code", insertable = false, updatable = false)
	private SicalLineEBean sical;
	
	// Ayan End
	
	//Added By Nivedita
	private String shut_out;
	@Transient private String shutOutDesc;
	//Added By Nivedita
	
	public String getChit_no() {
		return chit_no;
	}
	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
	}
	public String getVehicle_no() {
		return vehicle_no;
	}
	public void setVehicle_no(String vehicle_no) {
		this.vehicle_no = vehicle_no;
	}
	public String getFrom_loc_id() {
		return from_loc_id;
	}
	public void setFrom_loc_id(String from_loc_id) {
		this.from_loc_id = from_loc_id;
	}
	public String getTo_loc_id() {
		return to_loc_id;
	}
	public void setTo_loc_id(String to_loc_id) {
		this.to_loc_id = to_loc_id;
	}

	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getOrigin_port() {
		return origin_port;
	}
	public void setOrigin_port(String origin_port) {
		this.origin_port = origin_port;
	}
	public String getTrn_shp_port() {
		return trn_shp_port;
	}
	public void setTrn_shp_port(String trn_shp_port) {
		this.trn_shp_port = trn_shp_port;
	}
	public String getShipper() {
		return shipper;
	}
	public void setShipper(String shipper) {
		this.shipper = shipper;
	}
	public String getEir() {
		return eir;
	}
	public void setEir(String eir) {
		this.eir = eir;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getBoe_no() {
		return boe_no;
	}
	public void setBoe_no(String boe_no) {
		this.boe_no = boe_no;
	}
	public String getAuthorised_by() {
		return authorised_by;
	}
	public void setAuthorised_by(String authorised_by) {
		this.authorised_by = authorised_by;
	}
	public String getLocal_origin() {
		return local_origin;
	}
	public void setLocal_origin(String local_origin) {
		this.local_origin = local_origin;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getContainer_size() {
		return container_size;
	}
	public void setContainer_size(String container_size) {
		this.container_size = container_size;
	}
	public String getCargo_code() {
		return cargo_code;
	}
	public void setCargo_code(String cargo_code) {
		this.cargo_code = cargo_code;
	}
	public String getBags() {
		return bags;
	}
	public void setBags(String bags) {
		this.bags = bags;
	}
	public String getQuantity() {
		return quantity;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public String getSical_vessel_no() {
		return sical_vessel_no;
	}
	public void setSical_vessel_no(String sical_vessel_no) {
		this.sical_vessel_no = sical_vessel_no;
	}
	public String getSical_voyage_no() {
		return sical_voyage_no;
	}
	public void setSical_voyage_no(String sical_voyage_no) {
		this.sical_voyage_no = sical_voyage_no;
	}
	public String getSical_vessel_name() {
		return sical_vessel_name;
	}
	public void setSical_vessel_name(String sical_vessel_name) {
		this.sical_vessel_name = sical_vessel_name;
	}
	public String getSical_line_code() {
		return sical_line_code;
	}
	public void setSical_line_code(String sical_line_code) {
		this.sical_line_code = sical_line_code;
	}
	public String getSical_line_name() {
		return sical_line_name;
	}
	public void setSical_line_name(String sical_line_name) {
		this.sical_line_name = sical_line_name;
	}
	public String getSical_agent_name() {
		return sical_agent_name;
	}
	public void setSical_agent_name(String sical_agent_name) {
		this.sical_agent_name = sical_agent_name;
	}
	public String getSical_agent_code() {
		return sical_agent_code;
	}
	public void setSical_agent_code(String sical_agent_code) {
		this.sical_agent_code = sical_agent_code;
	}
	public String getLoading_status() {
		return loading_status;
	}
	public void setLoading_status(String loading_status) {
		this.loading_status = loading_status;
	}
	public String getForeign_coastal_flag() {
		return foreign_coastal_flag;
	}
	public void setForeign_coastal_flag(String foreign_coastal_flag) {
		this.foreign_coastal_flag = foreign_coastal_flag;
	}
	public String getHazardous() {
		return hazardous;
	}
	public void setHazardous(String hazardous) {
		this.hazardous = hazardous;
	}
	public String getHazardousDesc() {
		return hazardousDesc;
	}
	public void setHazardousDesc(String hazardousDesc) {
		this.hazardousDesc = hazardousDesc;
	}
	public String getCustoms_examinations() {
		return customs_examinations;
	}
	public void setCustoms_examinations(String customs_examinations) {
		this.customs_examinations = customs_examinations;
	}
	public String getCustomsExaminationsDesc() {
		return customsExaminationsDesc;
	}
	public void setCustomsExaminationsDesc(String customsExaminationsDesc) {
		this.customsExaminationsDesc = customsExaminationsDesc;
	}
	public String getReffer_cont_flg() {
		return reffer_cont_flg;
	}
	public void setReffer_cont_flg(String reffer_cont_flg) {
		this.reffer_cont_flg = reffer_cont_flg;
	}
	public String getRefferContFlgDesc() {
		return refferContFlgDesc;
	}
	public void setRefferContFlgDesc(String refferContFlgDesc) {
		this.refferContFlgDesc = refferContFlgDesc;
	}
	public String getIcd_cfs_fsc_none() {
		return icd_cfs_fsc_none;
	}
	public void setIcd_cfs_fsc_none(String icd_cfs_fsc_none) {
		this.icd_cfs_fsc_none = icd_cfs_fsc_none;
	}
	public String getIcdCfsFscNoneDesc() {
		return icdCfsFscNoneDesc;
	}
	public void setIcdCfsFscNoneDesc(String icdCfsFscNoneDesc) {
		this.icdCfsFscNoneDesc = icdCfsFscNoneDesc;
	}
	public String getPort_in_through() {
		return port_in_through;
	}
	public void setPort_in_through(String port_in_through) {
		this.port_in_through = port_in_through;
	}
	public String getPortInThroughDesc() {
		return portInThroughDesc;
	}
	public void setPortInThroughDesc(String portInThroughDesc) {
		this.portInThroughDesc = portInThroughDesc;
	}
	public String getPort_out_through() {
		return port_out_through;
	}
	public void setPort_out_through(String port_out_through) {
		this.port_out_through = port_out_through;
	}
	public String getPortOutThroughDesc() {
		return portOutThroughDesc;
	}
	public void setPortOutThroughDesc(String portOutThroughDesc) {
		this.portOutThroughDesc = portOutThroughDesc;
	}
	public String getSecurity_wall() {
		return security_wall;
	}
	public void setSecurity_wall(String security_wall) {
		this.security_wall = security_wall;
	}
	public String getSecurityWallDesc() {
		return securityWallDesc;
	}
	public void setSecurityWallDesc(String securityWallDesc) {
		this.securityWallDesc = securityWallDesc;
	}
	public String getIn_port_status() {
		return in_port_status;
	}
	public void setIn_port_status(String in_port_status) {
		this.in_port_status = in_port_status;
	}
	public String getInPortStatusDesc() {
		return inPortStatusDesc;
	}
	public void setInPortStatusDesc(String inPortStatusDesc) {
		this.inPortStatusDesc = inPortStatusDesc;
	}
	public String getWeighment_flag() {
		return weighment_flag;
	}
	public void setWeighment_flag(String weighment_flag) {
		this.weighment_flag = weighment_flag;
	}
	public String getWeighmentFlagDesc() {
		return weighmentFlagDesc;
	}
	public void setWeighmentFlagDesc(String weighmentFlagDesc) {
		this.weighmentFlagDesc = weighmentFlagDesc;
	}
	public String getImp_exp_trns() {
		return imp_exp_trns;
	}
	public void setImp_exp_trns(String imp_exp_trns) {
		this.imp_exp_trns = imp_exp_trns;
	}
	public String getImpExpTrnsDesc() {
		return impExpTrnsDesc;
	}
	public void setImpExpTrnsDesc(String impExpTrnsDesc) {
		this.impExpTrnsDesc = impExpTrnsDesc;
	}
	public Date getGate_in_date_time() {
		return gate_in_date_time;
	}
	public void setGate_in_date_time(Date gate_in_date_time) {
		this.gate_in_date_time = gate_in_date_time;
	}
	/** modified on 03.06.2013 **/
	public String getGate_in_date_time_s() {
		gate_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.gate_in_date_time);
		return gate_in_date_time_s;
	}
	public void setGate_in_date_time_s(String gate_in_date_time_s) {
		this.gate_in_date_time_s = gate_in_date_time_s;
		this.gate_in_date_time=ModelUtil.stringToDateTimeYYYY(gate_in_date_time_s);
	}
	public Date getGate_out_date_time() {
		return gate_out_date_time;
	}
	public void setGate_out_date_time(Date gate_out_date_time) {
		this.gate_out_date_time = gate_out_date_time;
	}
	public String getGate_out_date_time_s() {
		gate_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.gate_out_date_time);
		return gate_out_date_time_s;
	}
	public void setGate_out_date_time_s(String gate_out_date_time_s) {
		this.gate_out_date_time_s = gate_out_date_time_s;	
		this.gate_out_date_time=ModelUtil.stringToDateTimeYYYY(gate_out_date_time_s);
	}
	public Date getSical_in_date_time() {
		return sical_in_date_time;
	}
	public void setSical_in_date_time(Date sical_in_date_time) {
		this.sical_in_date_time = sical_in_date_time;
	}
	public String getSical_in_date_time_s() {
		sical_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_in_date_time);
		return sical_in_date_time_s;
	}
	public void setSical_in_date_time_s(String sical_in_date_time_s) {
		this.sical_in_date_time_s = sical_in_date_time_s;
		this.sical_in_date_time=ModelUtil.stringToDateTimeYYYY(sical_in_date_time_s);
	}
	public Date getSical_out_date_time() {
		return sical_out_date_time;
	}
	public void setSical_out_date_time(Date sical_out_date_time) {
		this.sical_out_date_time = sical_out_date_time;
	}
	public String getSical_out_date_time_s() {
		sical_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_out_date_time);
		return sical_out_date_time_s;
	}
	public void setSical_out_date_time_s(String sical_out_date_time_s) {
		this.sical_out_date_time_s = sical_out_date_time_s;
		this.sical_out_date_time=ModelUtil.stringToDateTimeYYYY(sical_out_date_time_s);
	}
	public Date getSical_landing_date_time() {
		return sical_landing_date_time;
	}
	public void setSical_landing_date_time(Date sical_landing_date_time) {
		this.sical_landing_date_time = sical_landing_date_time;
	}
	public String getSical_landing_date_time_s() {
		sical_landing_date_time_s=ModelUtil.dateTimeYYYYToString(this.sical_landing_date_time);
		return sical_landing_date_time_s;
	}
	public void setSical_landing_date_time_s(String sical_landing_date_time_s) {
		this.sical_landing_date_time_s = sical_landing_date_time_s;
		this.sical_landing_date_time=ModelUtil.stringToDateTimeYYYY(sical_landing_date_time_s);
	}
	public Date getVessel_in_date_time() {
		return vessel_in_date_time;
	}
	public void setVessel_in_date_time(Date vessel_in_date_time) {
		this.vessel_in_date_time = vessel_in_date_time;
	}
	public String getVessel_in_date_time_s() {
		vessel_in_date_time_s=ModelUtil.dateTimeYYYYToString(this.vessel_in_date_time);
		return vessel_in_date_time_s;
	}
	public void setVessel_in_date_time_s(String vessel_in_date_time_s) {
		this.vessel_in_date_time_s = vessel_in_date_time_s;
		this.vessel_in_date_time=ModelUtil.stringToDateTimeYYYY(vessel_in_date_time_s);
	}
	public Date getVessel_out_date_time() {
		return vessel_out_date_time;
	}
	public void setVessel_out_date_time(Date vessel_out_date_time) {
		this.vessel_out_date_time = vessel_out_date_time;
	}
	public String getVessel_out_date_time_s() {
		vessel_out_date_time_s=ModelUtil.dateTimeYYYYToString(this.vessel_out_date_time);
		return vessel_out_date_time_s;
	}
	public void setVessel_out_date_time_s(String vessel_out_date_time_s) {
		this.vessel_out_date_time_s = vessel_out_date_time_s;
		this.vessel_out_date_time=ModelUtil.stringToDateTimeYYYY(vessel_out_date_time_s);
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
	public String getForeignCoastalFlagDesc() {
		if(this.foreign_coastal_flag != null)
		{
			if(this.foreign_coastal_flag.equals("F"))
				return "Foreign";
			else 
				if(this.foreign_coastal_flag.equals("C"))
					return "Coastal";
				else
					return "...";
		}
		return foreignCoastalFlagDesc;
	}
	public void setForeignCoastalFlagDesc(String foreignCoastalFlagDesc) {
		this.foreignCoastalFlagDesc = foreignCoastalFlagDesc;
	}
	//Flag value changed on 19.03.2013,as instructed by Supratim da.
	public String getContainerSizeDesc() {
		if(this.container_size != null)
		{
			if(this.container_size.equals("20"))
				return "20 Feet";
			else 
				if(this.container_size.equals("40"))
					return "40 Feet";
				else
					if(this.container_size.equals("Above 40"))
						return "Above 40 Feet";
					else
						return "...";
		}
		return containerSizeDesc;
	}
	public void setContainerSizeDesc(String containerSizeDesc) {
		this.containerSizeDesc = containerSizeDesc;
	}
	public String getLoadingStatusDesc() {
		if(this.loading_status != null)
		{
			if(this.loading_status.equals("Empty"))
				return "Empty";
			else 
				if(this.loading_status.equals("Load"))
					return "Load";
				else
					return "...";
		}
		return loadingStatusDesc;
	}
	public void setLoadingStatusDesc(String loadingStatusDesc) {
		this.loadingStatusDesc = loadingStatusDesc;
	}
	
	
	
	public String getContainerStatusDesc() {

		if(this.loading_status != null)
		{
			if(this.loading_status.equals("Empty"))
				return "Empty";
			else 
				if(this.loading_status.equals("Load"))
					return "Load";
				else
					return "...";
		}
		return containerStatusDesc;
	}
	public void setContainerStatusDesc(String containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}
	
	
	public String getFromLocationName() {
		if (this.locEBeanFromLoc != null)
		{
			return this.locEBeanFromLoc.getLocation_name();
		}
		return fromLocationName;
	}
	public void setFromLocationName(String fromLocationName) {
		this.fromLocationName = fromLocationName;
	}
	public String getRent_id() {
		return rent_id;
	}
	public void setRent_id(String rent_id) {
		this.rent_id = rent_id;
	}
	public String getGate_in_through() {
		return gate_in_through;
	}
	public void setGate_in_through(String gate_in_through) {
		this.gate_in_through = gate_in_through;
	}
	public String getGate_out_through() {
		return gate_out_through;
	}
	public void setGate_out_through(String gate_out_through) {
		this.gate_out_through = gate_out_through;
	}
	public String getToLocationName() {
		if (this.locEBeanToLoc != null)
		{
			return this.locEBeanToLoc.getLocation_name();
		}
		return toLocationName;
	}
	public void setToLocationName(String toLocationName) {
		this.toLocationName = toLocationName;
	}
	public String getOriginPortName() {
		if (this.originPort != null)
		{
			return this.originPort.getPort_nm();
		}
		return originPortName;
	}
	public void setOriginPortName(String originPortName) {
		this.originPortName = originPortName;
	}
	public String getTranshipmentPortName() {
		if (this.transhipmentPort != null)
		{
			return this.transhipmentPort.getPort_nm();
		}
		return transhipmentPortName;
	}
	public void setTranshipmentPortName(String transhipmentPortName) {
		this.transhipmentPortName = transhipmentPortName;
	}
	public String getAgentNm() {
		if (this.agent != null)
		{
			return this.agent.getAgent_nm();
		}
		return agentNm;
	}
	public void setAgentNm(String agentNm) {
		this.agentNm = agentNm;
	}
	public String getCargoDesc() {
		if (this.cargo != null)
		{
			return this.cargo.getCargo_cd_desc();
		}
		return cargoDesc;
	}
	public void setCargoDesc(String cargoDesc) {
		this.cargoDesc = cargoDesc;
	}
	public String getGateInThroughDesc() {
		return gateInThroughDesc;
	}
	public void setGateInThroughDesc(String gateInThroughDesc) {
		this.gateInThroughDesc = gateInThroughDesc;
	}
	public LocationEBean getLocEBeanFromLoc() {
		return locEBeanFromLoc;
	}
	public void setLocEBeanFromLoc(LocationEBean locEBeanFromLoc) {
		this.locEBeanFromLoc = locEBeanFromLoc;
	}
	public LocationEBean getLocEBeanToLoc() {
		return locEBeanToLoc;
	}
	public void setLocEBeanToLoc(LocationEBean locEBeanToLoc) {
		this.locEBeanToLoc = locEBeanToLoc;
	}
	public PortEBean getOriginPort() {
		return originPort;
	}
	public void setOriginPort(PortEBean originPort) {
		this.originPort = originPort;
	}
	public PortEBean getTranshipmentPort() {
		return transhipmentPort;
	}
	public void setTranshipmentPort(PortEBean transhipmentPort) {
		this.transhipmentPort = transhipmentPort;
	}
	public AgentRegistrationEBean getAgent() {
		return agent;
	}
	public void setAgent(AgentRegistrationEBean agent) {
		this.agent = agent;
	}
	public CargoEBean getCargo() {
		return cargo;
	}
	public void setCargo(CargoEBean cargo) {
		this.cargo = cargo;
	}
	public String getDel_flag() {
		return del_flag;
	}
	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}
	public String getDelFlagDesc() {
		return delFlagDesc;
	}
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
	}
	public String getGgaPath_msg() {
		return ggaPath_msg;
	}
	public void setGgaPath_msg(String ggaPath_msg) {
		this.ggaPath_msg = ggaPath_msg;
	}
	public File getGgaPath() {
		return ggaPath;
	}
	public void setGgaPath(File ggaPath) {
		this.ggaPath = ggaPath;
	}
	public String getGgaPathContentType() {
		return ggaPathContentType;
	}
	public void setGgaPathContentType(String ggaPathContentType) {
		this.ggaPathContentType = ggaPathContentType;
	}
	public String getGgaPathFileName() {
		return ggaPathFileName;
	}
	public void setGgaPathFileName(String ggaPathFileName) {
		this.ggaPathFileName = ggaPathFileName;
	}
	public String getGgaPath_file() {
		return ggaPath_file;
	}
	public void setGgaPath_file(String ggaPath_file) {
		this.ggaPath_file = ggaPath_file;
	}
	public Date getGga_creation_date() {
		return gga_creation_date;
	}
	public void setGga_creation_date(Date gga_creation_date) {
		this.gga_creation_date = gga_creation_date;
	}
	public String getGga_creation_date_s() {
		gga_creation_date_s=ModelUtil.dateYYYYToString(this.gga_creation_date);
		return gga_creation_date_s;
	}
	public void setGga_creation_date_s(String gga_creation_date_s) {
		this.gga_creation_date_s = gga_creation_date_s;
		this.gga_creation_date=ModelUtil.stringToDateYYYY(gga_creation_date_s);
	}
	public String getVessel_no() {
		if (this.vesselInfoEBean != null)
		{
			return this.vesselInfoEBean.getVessel_no();
		}
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVessel_name() {
		if (this.vesselInfoEBean != null)
		{
			return this.vesselInfoEBean.getVessel_name();
		}
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	
	
	public String getVcn() {
		if (this.vesselInfoEBean != null)
		{
			return this.vesselInfoEBean.getCalinv_vcn();
		}
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public VesselInfoEBean getVesselInfoEBean() {
		return vesselInfoEBean;
	}
	public void setVesselInfoEBean(VesselInfoEBean vesselInfoEBean) {
		this.vesselInfoEBean = vesselInfoEBean;
	}
	public String getParty_name() {
	/*	if(this.sical != null)
			return this.sical.getParty_name();*/

		if (this.agent != null)
		{
			return this.agent.getAgent_nm();
		}
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public SicalLineEBean getSical() {
		return sical;
	}
	public void setSical(SicalLineEBean sical) {
		this.sical = sical;
	}
	public String getShut_out() {
		return shut_out;
	}
	
	public void setShut_out(String shut_out) {
		this.shut_out = shut_out;
	}
	
	public String getShutOutDesc() {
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
	public String getTerminal_operator() {
		return terminal_operator;
	}
	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}
	public String getTerminalOperator() {
		return terminalOperator;
	}
	public void setTerminalOperator(String terminalOperator) {
		this.terminalOperator = terminalOperator;
	}
	

	
}
