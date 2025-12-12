package model.vessel.transaction.berthPilotageMovementMod;

import java.io.Serializable;

public class BerthPilotageMovementModPOJO implements Serializable{
	
	private static final long serialVersionUID = 1L;

	//Header 
	private String vessel_no,imoNo,vessel_name,voyageNo,cargo,grt,status,ancDt,berthDt,sailDt,agentConvDt,voyageConv,
	voyageCancelledonDate,directBerth,anchorageHours,lighteningHours,tripNo,previousVesselNo,previousAnchoredDate,importTonnage,exportTonnage,anchorageDt,berthingDt,berthHireAssedUpto;
	
	
	public String getAnchorageDt() {
		return anchorageDt;
	}

	public void setAnchorageDt(String anchorageDt) {
		this.anchorageDt = anchorageDt;
	}

	public String getBerthingDt() {
		return berthingDt;
	}

	public void setBerthingDt(String berthingDt) {
		this.berthingDt = berthingDt;
	}

	public String getVessel_no() {
		return vessel_no;
	}

	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}

	public String getImoNo() {
		return imoNo;
	}

	public void setImoNo(String imoNo) {
		this.imoNo = imoNo;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public String getGrt() {
		return grt;
	}

	public void setGrt(String grt) {
		this.grt = grt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAncDt() {
		return ancDt;
	}

	public void setAncDt(String ancDt) {
		this.ancDt = ancDt;
	}

	public String getBerthDt() {
		return berthDt;
	}

	public void setBerthDt(String berthDt) {
		this.berthDt = berthDt;
	}

	public String getSailDt() {
		return sailDt;
	}

	public void setSailDt(String sailDt) {
		this.sailDt = sailDt;
	}

	public String getAgentConvDt() {
		return agentConvDt;
	}

	public void setAgentConvDt(String agentConvDt) {
		this.agentConvDt = agentConvDt;
	}

	public String getVoyageConv() {
		return voyageConv;
	}

	public void setVoyageConv(String voyageConv) {
		this.voyageConv = voyageConv;
	}
	

	public String getVoyageCancelledonDate() {
		return voyageCancelledonDate;
	}

	public void setVoyageCancelledonDate(String voyageCancelledonDate) {
		this.voyageCancelledonDate = voyageCancelledonDate;
	}

	public String getDirectBerth() {
		return directBerth;
	}

	public void setDirectBerth(String directBerth) {
		this.directBerth = directBerth;
	}

	public String getAnchorageHours() {
		return anchorageHours;
	}

	public void setAnchorageHours(String anchorageHours) {
		this.anchorageHours = anchorageHours;
	}

	public String getLighteningHours() {
		return lighteningHours;
	}

	public void setLighteningHours(String lighteningHours) {
		this.lighteningHours = lighteningHours;
	}

	public String getTripNo() {
		return tripNo;
	}

	public void setTripNo(String tripNo) {
		this.tripNo = tripNo;
	}

	public String getPreviousVesselNo() {
		return previousVesselNo;
	}

	public void setPreviousVesselNo(String previousVesselNo) {
		this.previousVesselNo = previousVesselNo;
	}

	public String getPreviousAnchoredDate() {
		return previousAnchoredDate;
	}

	public void setPreviousAnchoredDate(String previousAnchoredDate) {
		this.previousAnchoredDate = previousAnchoredDate;
	}

	public String getImportTonnage() {
		return importTonnage;
	}

	public void setImportTonnage(String importTonnage) {
		this.importTonnage = importTonnage;
	}

	public String getExportTonnage() {
		return exportTonnage;
	}

	public void setExportTonnage(String exportTonnage) {
		this.exportTonnage = exportTonnage;
	}


	// Berth Detail veiw
	private String serviceType,berthCode,fromTime,toTime,duration,berthType,refVesselNo,refVesselName;

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getBerthCode() {
		return berthCode;
	}

	public void setBerthCode(String berthCode) {
		this.berthCode = berthCode;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getBerthType() {
		return berthType;
	}

	public void setBerthType(String berthType) {
		this.berthType = berthType;
	}

	public String getRefVesselNo() {
		return refVesselNo;
	}

	public void setRefVesselNo(String refVesselNo) {
		this.refVesselNo = refVesselNo;
	}

	public String getRefVesselName() {
		return refVesselName;
	}

	public void setRefVesselName(String refVesselName) {
		this.refVesselName = refVesselName;
	}
	
	// Pilotage Movement  Detail veiw
		private String sl,movement,berthfrom,berthTo,certfType,anchorAweighVacatedDate,berthedSecuredDate,coldMove,detentionFrom,detentionTo,on_accOf,vesslnm;

		

		public String getBerthfrom() {
			return berthfrom;
		}

		public void setBerthfrom(String berthfrom) {
			this.berthfrom = berthfrom;
		}

		public String getBerthTo() {
			return berthTo;
		}

		public void setBerthTo(String berthTo) {
			this.berthTo = berthTo;
		}

		public String getOn_accOf() {
			return on_accOf;
		}

		public void setOn_accOf(String on_accOf) {
			this.on_accOf = on_accOf;
		}

		public String getVesslnm() {
			return vesslnm;
		}

		public void setVesslnm(String vesslnm) {
			this.vesslnm = vesslnm;
		}

		public String getSl() {
			return sl;
		}

		public void setSl(String sl) {
			this.sl = sl;
		}

		public String getMovement() {
			return movement;
		}

		public void setMovement(String movement) {
			this.movement = movement;
		}

		public String getCertfType() {
			return certfType;
		}

		public void setCertfType(String certfType) {
			this.certfType = certfType;
		}

		public String getAnchorAweighVacatedDate() {
			return anchorAweighVacatedDate;
		}

		public void setAnchorAweighVacatedDate(String anchorAweighVacatedDate) {
			this.anchorAweighVacatedDate = anchorAweighVacatedDate;
		}

		public String getBerthedSecuredDate() {
			return berthedSecuredDate;
		}

		public void setBerthedSecuredDate(String berthedSecuredDate) {
			this.berthedSecuredDate = berthedSecuredDate;
		}

		public String getColdMove() {
			return coldMove;
		}

		public void setColdMove(String coldMove) {
			this.coldMove = coldMove;
		}

		public String getDetentionFrom() {
			return detentionFrom;
		}

		public void setDetentionFrom(String detentionFrom) {
			this.detentionFrom = detentionFrom;
		}

		public String getDetentionTo() {
			return detentionTo;
		}

		public void setDetentionTo(String detentionTo) {
			this.detentionTo = detentionTo;
		}
		
		// Berth Cancel  Detail veiw
				private String movementType,fromBerth,toBerth,meetingDate,amdNo,remarksberth;


				public String getMovementType() {
					return movementType;
				}

				public void setMovementType(String movementType) {
					this.movementType = movementType;
				}

				public String getFromBerth() {
					return fromBerth;
				}

				public void setFromBerth(String fromBerth) {
					this.fromBerth = fromBerth;
				}

				public String getToBerth() {
					return toBerth;
				}

				public void setToBerth(String toBerth) {
					this.toBerth = toBerth;
				}

				public String getMeetingDate() {
					return meetingDate;
				}

				public void setMeetingDate(String meetingDate) {
					this.meetingDate = meetingDate;
				}

				public String getAmdNo() {
					return amdNo;
				}

				public void setAmdNo(String amdNo) {
					this.amdNo = amdNo;
				}

				public String getRemarksberth() {
					return remarksberth;
				}

				public void setRemarksberth(String remarksberth) {
					this.remarksberth = remarksberth;
				}
	
				
				// Berth Cancel  Detail veiw
				private String operationDate,bargeNo,bargeName,cargolightn,tonnage,remarkslight;


				public String getOperationDate() {
					return operationDate;
				}

				public void setOperationDate(String operationDate) {
					this.operationDate = operationDate;
				}

				public String getBargeNo() {
					return bargeNo;
				}

				public void setBargeNo(String bargeNo) {
					this.bargeNo = bargeNo;
				}

				public String getBargeName() {
					return bargeName;
				}

				public void setBargeName(String bargeName) {
					this.bargeName = bargeName;
				}

				public String getCargolightn() {
					return cargolightn;
				}

				public void setCargolightn(String cargolightn) {
					this.cargolightn = cargolightn;
				}

				public String getTonnage() {
					return tonnage;
				}

				public void setTonnage(String tonnage) {
					this.tonnage = tonnage;
				}

				public String getRemarkslight() {
					return remarkslight;
				}

				public void setRemarkslight(String remarkslight) {
					this.remarkslight = remarkslight;
				}

				public String getBerthHireAssedUpto() {
					return berthHireAssedUpto;
				}

				public void setBerthHireAssedUpto(String berthHireAssedUpto) {
					this.berthHireAssedUpto = berthHireAssedUpto;
				}
				
}
