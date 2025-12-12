package model.portOperation.application.bermanApplication;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;





@Entity
@Table(name="PO_VESPRO_CALINV_VW_BERMAN") 
public class BermanVCNViewEBean implements Serializable {
	
		//Used for Serialization purpose
		private static final long serialVersionUID = 1L;
		
		@Id	private String calinv_vcn;
		private String imo_number;
		private String call_sign;
		private String voyage_number;
		private String vessel_name;
		private String agent_code;
		private String agent_name;
		private String pcs_agent_name;
		private String line_mlo_code;
		private String mlo_name;
		private String pcs_mlo_name;
		
		private String vessel_type_code;
		private String vsl_type_name;
		private String pcs_vsl_type_cd;
		private String purpose_of_visit;
		private String purpose_of_visit_desc;
		private String expected_draft;
		private String zone_id;
		//expected_arrival_date, expected_departure_date, expected_draft
		@Temporal(TemporalType.TIMESTAMP)
		private Date expected_arrival_date;
		@Transient
		private String expected_arrival_date_s;
		@Temporal(TemporalType.TIMESTAMP)
		private Date expected_departure_date;
		@Transient
		private String expected_departure_date_s;
		
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "calinv_vcn")
		@Transient private BermanApplicationHdrEBean bermanApplicationEBeanForVCN;	
		public BermanApplicationHdrEBean getBermanApplicationEBeanForVCN() {
			return bermanApplicationEBeanForVCN;
		}
		public void setBermanApplicationEBeanForVCN(
				BermanApplicationHdrEBean bermanApplicationEBeanForVCN) {
			this.bermanApplicationEBeanForVCN = bermanApplicationEBeanForVCN;
		}
		
		/** Date-string field type-cast start. **/
		public String getExpected_arrival_date_s() {
			expected_arrival_date_s = ModelUtil.dateTimeYYYYToString(this.expected_arrival_date);
			return expected_arrival_date_s;
		}

		public void setExpected_arrival_date_s(String expected_arrival_date_s) {
			this.expected_arrival_date_s = expected_arrival_date_s;
			this.expected_arrival_date = ModelUtil.stringToDateTimeYYYY(expected_arrival_date_s);
		}
		
		public String getExpected_departure_date_s() {
			expected_departure_date_s = ModelUtil.dateTimeYYYYToString(this.expected_departure_date);
			return expected_departure_date_s;
		}

		public void setExpected_departure_date_s(String expected_departure_date_s) {
			this.expected_departure_date_s = expected_departure_date_s;
			this.expected_departure_date = ModelUtil.stringToDateTimeYYYY(expected_departure_date_s);
		}
		/** Date-string field type-cast end. **/
		
		
		// Get-set methods.
		public String getCalinv_vcn() {
			return calinv_vcn;
		}
		public void setCalinv_vcn(String calinv_vcn) {
			this.calinv_vcn = calinv_vcn;
		}
		public String getImo_number() {
			return imo_number;
		}
		public void setImo_number(String imo_number) {
			this.imo_number = imo_number;
		}
		public String getCall_sign() {
			return call_sign;
		}
		public void setCall_sign(String call_sign) {
			this.call_sign = call_sign;
		}
		public String getVoyage_number() {
			return voyage_number;
		}
		public void setVoyage_number(String voyage_number) {
			this.voyage_number = voyage_number;
		}
		public String getVessel_name() {
			return vessel_name;
		}
		public void setVessel_name(String vessel_name) {
			this.vessel_name = vessel_name;
		}
		public String getAgent_code() {
			return agent_code;
		}
		public void setAgent_code(String agent_code) {
			this.agent_code = agent_code;
		}
		public String getAgent_name() {
			return agent_name;
		}
		public void setAgent_name(String agent_name) {
			this.agent_name = agent_name;
		}
		public String getPcs_agent_name() {
			return pcs_agent_name;
		}
		public void setPcs_agent_name(String pcs_agent_name) {
			this.pcs_agent_name = pcs_agent_name;
		}
		public String getLine_mlo_code() {
			return line_mlo_code;
		}
		public void setLine_mlo_code(String line_mlo_code) {
			this.line_mlo_code = line_mlo_code;
		}
		public String getMlo_name() {
			return mlo_name;
		}
		public void setMlo_name(String mlo_name) {
			this.mlo_name = mlo_name;
		}
		public String getPcs_mlo_name() {
			return pcs_mlo_name;
		}
		public void setPcs_mlo_name(String pcs_mlo_name) {
			this.pcs_mlo_name = pcs_mlo_name;
		}
		public String getVessel_type_code() {
			return vessel_type_code;
		}
		public void setVessel_type_code(String vessel_type_code) {
			this.vessel_type_code = vessel_type_code;
		}
		public String getVsl_type_name() {
			return vsl_type_name;
		}
		public void setVsl_type_name(String vsl_type_name) {
			this.vsl_type_name = vsl_type_name;
		}
		public String getPcs_vsl_type_cd() {
			return pcs_vsl_type_cd;
		}
		public void setPcs_vsl_type_cd(String pcs_vsl_type_cd) {
			this.pcs_vsl_type_cd = pcs_vsl_type_cd;
		}
		public String getPurpose_of_visit() {
			return purpose_of_visit;
		}
		public void setPurpose_of_visit(String purpose_of_visit) {
			this.purpose_of_visit = purpose_of_visit;
		}
		public String getPurpose_of_visit_desc() {
			return purpose_of_visit_desc;
		}
		public void setPurpose_of_visit_desc(String purpose_of_visit_desc) {
			this.purpose_of_visit_desc = purpose_of_visit_desc;
		}
		public String getExpected_draft() {
			return expected_draft;
		}
		public void setExpected_draft(String expected_draft) {
			this.expected_draft = expected_draft;
		}
		public Date getExpected_arrival_date() {
			return expected_arrival_date;
		}
		public void setExpected_arrival_date(Date expected_arrival_date) {
			this.expected_arrival_date = expected_arrival_date;
		}
		public Date getExpected_departure_date() {
			return expected_departure_date;
		}
		public void setExpected_departure_date(Date expected_departure_date) {
			this.expected_departure_date = expected_departure_date;
		}
		public String getZone_id() {
			return zone_id;
		}
		public void setZone_id(String zone_id) {
			this.zone_id = zone_id;
		}
		
		
		

}
