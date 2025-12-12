
/*********************************************************************
*
* File Name:				VesProCalINVEBean.java
* Date of Creation:		    25-MAY-2012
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

//This EBean is created for View Level Operation

package model.portOperation.application.dailyTransactionSummary;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.portOperation.application.allotmentOfRotationNumber.AllotmentOfRotationNumberEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ContainerSummeryDetailsDtlEBean;
import model.portOperation.application.stowagePlan.StowagePlanHdrEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;


@Entity
@Table(name="PO_VESPRO_CALINV_VW") 
public class VesProCalINVEBean implements Serializable { 
	
	
	//Used for Serialization purpose
	private static final long serialVersionUID = 1L;
	
	@Id
	private String calinv_vcn;
	private String imo_number;
	private String call_sign;
	private String voyage_number;
	private String vessel_name;
	
		
	//Amritava Start
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "calinv_vcn")
		@Transient private DailyTransactionSummaryDtlEBean dailyTranSumDtlEBean;
		
   //Amritava End
		
				//Sunando Start For Stowage Plan
		
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "calinv_vcn")
				@Transient private StowagePlanHdrEBean stowageHdrEBean;
				
				//Sunando End For Stowage Plan
				
		
				//Sunando Start For Allotment Of Rotation Number
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "calinv_vcn")
				@Transient private AllotmentOfRotationNumberEBean allotEBean;
								
		     public AllotmentOfRotationNumberEBean getAllotEBean() {
					return allotEBean;
				}

				public void setAllotEBean(AllotmentOfRotationNumberEBean allotEBean) {
					this.allotEBean = allotEBean;
				}

				//Sunando End For Allotment Of Rotation Number
				
				
				//Ranjan Start
				/*@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "calinv_vcn")
				@Transient private BermanApplicationHdrEBean BermanApplication;*/
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "calinv_vcn")
				@Transient private CargoSummeryDetailsDtlEBean cargoSummeryDetailsDtl;
				
				@OneToOne(cascade = CascadeType.ALL)
				@JoinColumn(name = "calinv_vcn")
				@Transient private ContainerSummeryDetailsDtlEBean containerSummeryDetailsDtl;
				
				/*public BermanApplicationHdrEBean getBermanApplication() {
					return BermanApplication;
				}

				public void setBermanApplication(BermanApplicationHdrEBean bermanApplication) {
					BermanApplication = bermanApplication;
				}*/

				public CargoSummeryDetailsDtlEBean getCargoSummeryDetailsDtl() {
					return cargoSummeryDetailsDtl;
				}

				public void setCargoSummeryDetailsDtl(
						CargoSummeryDetailsDtlEBean cargoSummeryDetailsDtl) {
					this.cargoSummeryDetailsDtl = cargoSummeryDetailsDtl;
				}

				public ContainerSummeryDetailsDtlEBean getContainerSummeryDetailsDtl() {
					return containerSummeryDetailsDtl;
				}

				public void setContainerSummeryDetailsDtl(
						ContainerSummeryDetailsDtlEBean containerSummeryDetailsDtl) {
					this.containerSummeryDetailsDtl = containerSummeryDetailsDtl;
				}
				
		   //Ranjan End
	
	
	//Getters Setters Start Here

	
	public String getImo_number() {
		return imo_number;
	}

	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	
	public String getCalinv_vcn() {
		return calinv_vcn;
	}

	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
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

	
	//Amritava Starts : For Mapping
	public DailyTransactionSummaryDtlEBean getDailyTranSumDtlEBean() {
		return dailyTranSumDtlEBean;
	}

	public void setDailyTranSumDtlEBean(
			DailyTransactionSummaryDtlEBean dailyTranSumDtlEBean) {
		this.dailyTranSumDtlEBean = dailyTranSumDtlEBean;
	}

	
	//Amritava Ends : For Mapping
	
	//Getters Setters End Here
	
	
	//Getter & Setter Starts:Sunando ****
	
	public StowagePlanHdrEBean getStowageHdrEBean() {
		return stowageHdrEBean;
	}

	public void setStowageHdrEBean(StowagePlanHdrEBean stowageHdrEBean) {
		this.stowageHdrEBean = stowageHdrEBean;
	}

	
	//Getter & Setter End:Sunando ****
	

}
