package model.vessel.common;

import java.io.Serializable;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import model.util.ModelUtil;


@Entity
@Table(name = "VS_VOYAGE_CANCEL_VW")
public class VoyageCancelViewEBean implements Serializable{
	 
		private static final long serialVersionUID = 1L;

	
	    
		@Id
		private String vessel_no;//PK

		private String calinv_vcn;
		private String vessel_name; 
		private String party_cd; 
		private String agent_name; 
		private String voyage_number; 
		private String imo_number; 
		private String vessel_type; 
		private String vsl_type_nm; 
		private String status_foreign_coastal; 
		private String departure_port; 
		private String dept_port_nm; 
		private String last_port; 
		private String last_port_nm; 
		private String expected_draft; 
		private String purpose_of_visit; 
		private String call_sign; 
		private String tot_num_20_ft_import; 
		private String tot_num_20_ft_export; 
		private String tot_num_40_ft_import; 
		private String tot_num_40_ft_export; 
		private String tot_container_tonnage; 
		private String cargo_desc; 
		private String cargo_tonnage; 
		private String ship_operation_type; 
		private String berthing;
		private String berth_type; 
		private String voyage_type; 
		private String deck_cargo_tonnage; 
		private String ballast_cargo_bc;
		private String cancel_dt;
		private String zone_id; //Priyanka added for resolving bug as per instruction of suvashish da @ 03.04.2013
		
		private Date expected_arrival_date; 
		@Transient private String expected_arrival_date_s; 
		
		private Date expected_departure_date; 
		@Transient private String expected_departure_date_s;
		
		@Transient private String flagVslAllowWithoutAsst;
		@Transient private String flagVslAllowWithoutAsstDesc;
		
		@Transient private String statusForeignCoastalDesc;
		@Transient private String ballastCargoBcDesc;
		@Transient private String berthTypeDesc;
		
		@Transient private String shipOpTypeDesc;
		@Transient private String berthingTypeDesc;
		@Transient private String voyageTypeDesc;
		
		@Transient private String allowRemarks;
		@Transient private String cancellationRemarks;
		
		@Transient private String cancellationFlag;
		@Transient private String cancellationFlagDesc;
		
		@Transient private Date cancellationTime;
		@Transient private String cancellationTime_s;
		
		@Transient private String voyageNo;
		
		
		public String getCalinv_vcn() {
			return calinv_vcn;
		}
		public void setCalinv_vcn(String calinv_vcn) {
			this.calinv_vcn = calinv_vcn;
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
		public String getParty_cd() {
			return party_cd;
		}
		public void setParty_cd(String party_cd) {
			this.party_cd = party_cd;
		}
		public String getAgent_name() {
			return agent_name;
		}
		public void setAgent_name(String agent_name) {
			this.agent_name = agent_name;
		}
		public String getVoyage_number() {
			return voyage_number;
		}
		public void setVoyage_number(String voyage_number) {
			this.voyage_number = voyage_number;
		}
		public String getImo_number() {
			return imo_number;
		}
		public void setImo_number(String imo_number) {
			this.imo_number = imo_number;
		}
		public String getVessel_type() {
			return vessel_type;
		}
		public void setVessel_type(String vessel_type) {
			this.vessel_type = vessel_type;
		}
		public String getVsl_type_nm() {
			return vsl_type_nm;
		}
		public void setVsl_type_nm(String vsl_type_nm) {
			this.vsl_type_nm = vsl_type_nm;
		}
		public String getStatus_foreign_coastal() {
			return status_foreign_coastal;
		}
		public void setStatus_foreign_coastal(String status_foreign_coastal) {
			this.status_foreign_coastal = status_foreign_coastal;
		}
		public String getDeparture_port() {
			return departure_port;
		}
		public void setDeparture_port(String departure_port) {
			this.departure_port = departure_port;
		}
		public String getDept_port_nm() {
			return dept_port_nm;
		}
		public void setDept_port_nm(String dept_port_nm) {
			this.dept_port_nm = dept_port_nm;
		}
		public String getLast_port() {
			return last_port;
		}
		public void setLast_port(String last_port) {
			this.last_port = last_port;
		}
		public String getLast_port_nm() {
			return last_port_nm;
		}
		public void setLast_port_nm(String last_port_nm) {
			this.last_port_nm = last_port_nm;
		}
		public String getExpected_draft() {
			return expected_draft;
		}
		public void setExpected_draft(String expected_draft) {
			this.expected_draft = expected_draft;
		}
		public String getPurpose_of_visit() {
			return purpose_of_visit;
		}
		public void setPurpose_of_visit(String purpose_of_visit) {
			this.purpose_of_visit = purpose_of_visit;
		}
		public String getCall_sign() {
			return call_sign;
		}
		public void setCall_sign(String call_sign) {
			this.call_sign = call_sign;
		}
		public String getTot_num_20_ft_import() {
			return tot_num_20_ft_import;
		}
		public void setTot_num_20_ft_import(String tot_num_20_ft_import) {
			this.tot_num_20_ft_import = tot_num_20_ft_import;
		}
		public String getTot_num_20_ft_export() {
			return tot_num_20_ft_export;
		}
		public void setTot_num_20_ft_export(String tot_num_20_ft_export) {
			this.tot_num_20_ft_export = tot_num_20_ft_export;
		}
		public String getTot_num_40_ft_import() {
			return tot_num_40_ft_import;
		}
		public void setTot_num_40_ft_import(String tot_num_40_ft_import) {
			this.tot_num_40_ft_import = tot_num_40_ft_import;
		}
		public String getTot_num_40_ft_export() {
			return tot_num_40_ft_export;
		}
		public void setTot_num_40_ft_export(String tot_num_40_ft_export) {
			this.tot_num_40_ft_export = tot_num_40_ft_export;
		}
		public String getTot_container_tonnage() {
			return tot_container_tonnage;
		}
		public void setTot_container_tonnage(String tot_container_tonnage) {
			this.tot_container_tonnage = tot_container_tonnage;
		}
		public String getCargo_desc() {
			return cargo_desc;
		}
		public void setCargo_desc(String cargo_desc) {
			this.cargo_desc = cargo_desc;
		}
		public String getCargo_tonnage() {
			return cargo_tonnage;
		}
		public void setCargo_tonnage(String cargo_tonnage) {
			this.cargo_tonnage = cargo_tonnage;
		}
		public String getShip_operation_type() {
			return ship_operation_type;
		}
		public void setShip_operation_type(String ship_operation_type) {
			this.ship_operation_type = ship_operation_type;
		}
		public String getBerthing() {
			return berthing;
		}
		public void setBerthing(String berthing) {
			this.berthing = berthing;
		}
		public String getBerth_type() {
			return berth_type;
		}
		public void setBerth_type(String berth_type) {
			this.berth_type = berth_type;
		}
		public String getVoyage_type() {
			return voyage_type;
		}
		public void setVoyage_type(String voyage_type) {
			this.voyage_type = voyage_type;
		}
		public String getDeck_cargo_tonnage() {
			return deck_cargo_tonnage;
		}
		public void setDeck_cargo_tonnage(String deck_cargo_tonnage) {
			this.deck_cargo_tonnage = deck_cargo_tonnage;
		}
		public String getBallast_cargo_bc() {
			return ballast_cargo_bc;
		}
		public void setBallast_cargo_bc(String ballast_cargo_bc) {
			this.ballast_cargo_bc = ballast_cargo_bc;
		}
		public Date getExpected_arrival_date() {
			return expected_arrival_date;
		}
		public void setExpected_arrival_date(Date expected_arrival_date) {
			this.expected_arrival_date = expected_arrival_date;
		}
		public String getExpected_arrival_date_s() {
			expected_arrival_date_s=ModelUtil.dateTimeYYYYToString(this.expected_arrival_date);
			return expected_arrival_date_s;
		}
		public void setExpected_arrival_date_s(String expected_arrival_date_s) {
			this.expected_arrival_date_s = expected_arrival_date_s;
			this.expected_arrival_date=ModelUtil.stringToDateTimeYYYY(expected_arrival_date_s);
		}
		public Date getExpected_departure_date() {
			return expected_departure_date;
		}
		public void setExpected_departure_date(Date expected_departure_date) {
			this.expected_departure_date = expected_departure_date;
		}
		public String getExpected_departure_date_s() {
			expected_departure_date_s=ModelUtil.dateTimeYYYYToString(this.expected_departure_date);
			return expected_departure_date_s;
		}
		public void setExpected_departure_date_s(String expected_departure_date_s) {
			this.expected_departure_date_s = expected_departure_date_s;
			this.expected_departure_date=ModelUtil.stringToDateTimeYYYY(expected_departure_date_s);
		}
		public static long getSerialversionuid() {
			return serialVersionUID;
		}
		public String getFlagVslAllowWithoutAsst() {
			return flagVslAllowWithoutAsst;
		}
		public void setFlagVslAllowWithoutAsst(String flagVslAllowWithoutAsst) {
			this.flagVslAllowWithoutAsst = flagVslAllowWithoutAsst;
		}
		public String getFlagVslAllowWithoutAsstDesc() {
			if(this.flagVslAllowWithoutAsst != null)
			{
				if(this.flagVslAllowWithoutAsst.equals("Y"))
					return "Yes";
				else 
					if(this.flagVslAllowWithoutAsst.equals("N"))
						return "No";
					else
						return "...";
			}
			return flagVslAllowWithoutAsstDesc;
		}
		public void setFlagVslAllowWithoutAsstDesc(String flagVslAllowWithoutAsstDesc) {
			this.flagVslAllowWithoutAsstDesc = flagVslAllowWithoutAsstDesc;
		}
		public String getStatusForeignCoastalDesc() {
			if(this.status_foreign_coastal != null)
			{
				if(this.status_foreign_coastal.equals("F"))
					return "Foreign";
				else 
					if(this.status_foreign_coastal.equals("C"))
						return "Coastal";
					else
						return "...";
			}
			return statusForeignCoastalDesc;
		}
		public void setStatusForeignCoastalDesc(String statusForeignCoastalDesc) {
			this.statusForeignCoastalDesc = statusForeignCoastalDesc;
		}
		public String getBallastCargoBcDesc() {
			if(this.ballast_cargo_bc != null)
			{
				if(this.ballast_cargo_bc.equals("B"))
					return "Ballast";
				else 
					if(this.ballast_cargo_bc.equals("C"))
						return "Cargo";
					else
						return "...";
			}
			return ballastCargoBcDesc;
		}
		public void setBallastCargoBcDesc(String ballastCargoBcDesc) {
			this.ballastCargoBcDesc = ballastCargoBcDesc;
		}
		public String getBerthTypeDesc() {
			if(this.berth_type != null)
			{
				if(this.berth_type.equals("N"))
					return "Normal";
				else 
					if(this.berth_type.equals("P"))
						return "Priority";
					else 
						if(this.berth_type.equals("O"))
							return "Outsting Priority";
					else
						return "...";
			}
			return berthTypeDesc;
		}
		public void setBerthTypeDesc(String berthTypeDesc) {
			this.berthTypeDesc = berthTypeDesc;
		}
		public String getShipOpTypeDesc() {
			return shipOpTypeDesc;
		}
		public void setShipOpTypeDesc(String shipOpTypeDesc) {
			this.shipOpTypeDesc = shipOpTypeDesc;
		}
		public String getBerthingTypeDesc() {
			return berthingTypeDesc;
		}
		public void setBerthingTypeDesc(String berthingTypeDesc) {
			this.berthingTypeDesc = berthingTypeDesc;
		}
		public String getVoyageTypeDesc() {
			return voyageTypeDesc;
		}
		public void setVoyageTypeDesc(String voyageTypeDesc) {
			this.voyageTypeDesc = voyageTypeDesc;
		}
		public String getAllowRemarks() {
			return allowRemarks;
		}
		public void setAllowRemarks(String allowRemarks) {
			this.allowRemarks = allowRemarks;
		}
		public String getCancellationRemarks() {
			return cancellationRemarks;
		}
		public void setCancellationRemarks(String cancellationRemarks) {
			this.cancellationRemarks = cancellationRemarks;
		}
		public String getCancellationFlag() {
			return cancellationFlag;
		}
		public void setCancellationFlag(String cancellationFlag) {
			this.cancellationFlag = cancellationFlag;
		}
		public String getCancellationFlagDesc() {
			if(this.cancellationFlag != null)
			{
				if(this.cancellationFlag.equals("Y"))
					return "Yes";
				else 
					if(this.cancellationFlag.equals("N"))
						return "No";
					else
						return "...";
			}
			return cancellationFlagDesc;
		}
		public void setCancellationFlagDesc(String cancellationFlagDesc) {
			this.cancellationFlagDesc = cancellationFlagDesc;
		}
		public String getVoyageNo() {
			return voyageNo;
		}
		public void setVoyageNo(String voyageNo) {
			this.voyageNo = voyageNo;
		}
		public Date getCancellationTime() {
			return cancellationTime;
		}
		public void setCancellationTime(Date cancellationTime) {
			this.cancellationTime = cancellationTime;
		}
		public String getCancellationTime_s() {
			cancellationTime_s=ModelUtil.dateTimeYYYYToString(this.cancellationTime);
			return cancellationTime_s;
		}
		public void setCancellationTime_s(String cancellationTime_s) {
			this.cancellationTime_s = cancellationTime_s;
			this.cancellationTime=ModelUtil.stringToDateTimeYYYY(cancellationTime_s);
		}
		public String getCancel_dt() {
			return cancel_dt;
		}
		public void setCancel_dt(String cancel_dt) {
			this.cancel_dt = cancel_dt;
		}
		public String getZone_id() {
			return zone_id;
		}
		public void setZone_id(String zone_id) {
			this.zone_id = zone_id;
		}

		
		
		
		
}
