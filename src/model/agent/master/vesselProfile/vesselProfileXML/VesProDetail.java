package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class VesProDetail implements Serializable{
    public VesProDetail() {
    }
    private String RecordType,MTMV,VesselName,VesselType,IMONumber,CallSign,RegPort,CarrierAgencyFunctionCode,VesselDeliveryDate;
    private String AgencyCode,ExVesselName,ExCallSign,VesselFlag,SatelliteID,SatcomID,FreeBoard,VesselBuildingPlace,DateOfKeelLaying,PermanentValidity;
    private String ShipRegCertNumber,ShipRegValidityDate,SafetyMgmtCertNumber,SafetyMgmtCertValidityDate,VesselHeight,ISPSCompliance,CAPCertificate,Beam,LOA,LBP,MaxDraft,BodyLength;
    private String BowtoMainfold,GRT,NRT,DWT,SummerDeadWeight,TEU,SBT,ReducedGRT,VesselOwner,VesselEmailID,ClassificationSociety,HullInsurCompanyName,HullInsurCompanyValidity,EngineType,NoOfEngines,EnginePower,PropulsionType,Propellers;
    private String NoOfBays,NoOfRowsOnDeck,HatchCoverType,NoOfHatchesorTanks,MaxManeuveringSpeed,BowThruster,TotalNoOfBowThrusters,BowThrusterPower,TotalNoOfSternThrusters,SternThrusterPower,BulbousBow,MMSINumber,PortOfApproval;
    private String ApprovedBy,DateOfApproval; 
    private InsDet InsuranceDetails;
    private VesGearDet VesselGearsDetails;

    public void setRecordType(String recordType) {
        this.RecordType = recordType;
    }

    public String getRecordType() {
        return RecordType;
    }

    public void setVesselDeliveryDate(String vesselDeliveryDate) {
        this.VesselDeliveryDate = vesselDeliveryDate;
    }

    public String getVesselDeliveryDate() {
        return VesselDeliveryDate;
    }

    public void setInsuranceDetails(InsDet insuranceDetails) {
        this.InsuranceDetails = insuranceDetails;
    }

    public InsDet getInsuranceDetails() {
        if(InsuranceDetails==null) InsuranceDetails = new InsDet();
        return InsuranceDetails;
    }

    public void setVesselGearsDetails(VesGearDet vesselGearsDetails) {
        this.VesselGearsDetails = vesselGearsDetails;
    }

    public VesGearDet getVesselGearsDetails() {
        if(VesselGearsDetails==null) VesselGearsDetails = new VesGearDet();
        return VesselGearsDetails;
    }

    public void setMTMV(String mTMV) {
        this.MTMV = mTMV;
    }

    public String getMTMV() {
        return MTMV;
    }

    public void setVesselName(String vesselName) {
        this.VesselName = vesselName;
    }

    public String getVesselName() {
        return VesselName;
    }

    public void setVesselType(String vesselType) {
        this.VesselType = vesselType;
    }

    public String getVesselType() {
        return VesselType;
    }

    public void setIMONumber(String iMONumber) {
        this.IMONumber = iMONumber;
    }

    public String getIMONumber() {
        return IMONumber;
    }

    public void setCallSign(String callSign) {
        this.CallSign = callSign;
    }

    public String getCallSign() {
        return CallSign;
    }

    public void setRegPort(String regPort) {
        this.RegPort = regPort;
    }

    public String getRegPort() {
        return RegPort;
    }

    public void setCarrierAgencyFunctionCode(String carrierAgencyFunctionCode) {
        this.CarrierAgencyFunctionCode = carrierAgencyFunctionCode;
    }

    public String getCarrierAgencyFunctionCode() {
        return CarrierAgencyFunctionCode;
    }

    public void setAgencyCode(String agencyCode) {
        this.AgencyCode = agencyCode;
    }

    public String getAgencyCode() {
        return AgencyCode;
    }

    public void setExVesselName(String exVesselName) {
        this.ExVesselName = exVesselName;
    }

    public String getExVesselName() {
        return ExVesselName;
    }

    public void setExCallSign(String exCallSign) {
        this.ExCallSign = exCallSign;
    }

    public String getExCallSign() {
        return ExCallSign;
    }

    public void setVesselFlag(String vesselFlag) {
        this.VesselFlag = vesselFlag;
    }

    public String getVesselFlag() {
        return VesselFlag;
    }

    public void setSatelliteID(String satelliteID) {
        this.SatelliteID = satelliteID;
    }

    public String getSatelliteID() {
        return SatelliteID;
    }

    public void setSatcomID(String satcomID) {
        this.SatcomID = satcomID;
    }

    public String getSatcomID() {
        return SatcomID;
    }

    public void setFreeBoard(String freeBoard) {
        this.FreeBoard = freeBoard;
    }

    public String getFreeBoard() {
        return FreeBoard;
    }

    public void setVesselBuildingPlace(String vesselBuildingPlace) {
        this.VesselBuildingPlace = vesselBuildingPlace;
    }

    public String getVesselBuildingPlace() {
        return VesselBuildingPlace;
    }

    public void setDateOfKeelLaying(String dateOfKeelLaying) {
        this.DateOfKeelLaying = dateOfKeelLaying;
    }

    public String getDateOfKeelLaying() {
        return DateOfKeelLaying;
    }

    public void setPermanentValidity(String permanentValidity) {
        this.PermanentValidity = permanentValidity;
    }

    public String getPermanentValidity() {
        return PermanentValidity;
    }

    public void setShipRegCertNumber(String shipRegCertNumber) {
        this.ShipRegCertNumber = shipRegCertNumber;
    }

    public String getShipRegCertNumber() {
        return ShipRegCertNumber;
    }

    public void setShipRegValidityDate(String shipRegValidityDate) {
        this.ShipRegValidityDate = shipRegValidityDate;
    }

    public String getShipRegValidityDate() {
        return ShipRegValidityDate;
    }

    public void setSafetyMgmtCertNumber(String safetyMgmtCertNumber) {
        this.SafetyMgmtCertNumber = safetyMgmtCertNumber;
    }

    public String getSafetyMgmtCertNumber() {
        return SafetyMgmtCertNumber;
    }

    public void setSafetyMgmtCertValidityDate(String safetyMgmtCertValidityDate) {
        this.SafetyMgmtCertValidityDate = safetyMgmtCertValidityDate;
    }

    public String getSafetyMgmtCertValidityDate() {
        return SafetyMgmtCertValidityDate;
    }

    public void setVesselHeight(String vesselHeight) {
        this.VesselHeight = vesselHeight;
    }

    public String getVesselHeight() {
        return VesselHeight;
    }

    public void setISPSCompliance(String iSPSCompliance) {
        this.ISPSCompliance = iSPSCompliance;
    }

    public String getISPSCompliance() {
        return ISPSCompliance;
    }

    public void setCAPCertificate(String cAPCertificate) {
        this.CAPCertificate = cAPCertificate;
    }

    public String getCAPCertificate() {
        return CAPCertificate;
    }

    public void setBeam(String beam) {
        this.Beam = beam;
    }

    public String getBeam() {
        return Beam;
    }

    public void setLOA(String lOA) {
        this.LOA = lOA;
    }

    public String getLOA() {
        return LOA;
    }

    public void setLBP(String lBP) {
        this.LBP = lBP;
    }

    public String getLBP() {
        return LBP;
    }

    public void setMaxDraft(String maxDraft) {
        this.MaxDraft = maxDraft;
    }

    public String getMaxDraft() {
        return MaxDraft;
    }

    public void setBodyLength(String bodyLength) {
        this.BodyLength = bodyLength;
    }

    public String getBodyLength() {
        return BodyLength;
    }

    public void setBowtoMainfold(String bowtoMainfold) {
        this.BowtoMainfold = bowtoMainfold;
    }

    public String getBowtoMainfold() {
        return BowtoMainfold;
    }

    public void setGRT(String gRT) {
        this.GRT = gRT;
    }

    public String getGRT() {
        return GRT;
    }

    public void setNRT(String nRT) {
        this.NRT = nRT;
    }

    public String getNRT() {
        return NRT;
    }

    public void setDWT(String dWT) {
        this.DWT = dWT;
    }

    public String getDWT() {
        return DWT;
    }

    public void setSummerDeadWeight(String summerDeadWeight) {
        this.SummerDeadWeight = summerDeadWeight;
    }

    public String getSummerDeadWeight() {
        return SummerDeadWeight;
    }

    public void setTEU(String tEU) {
        this.TEU = tEU;
    }

    public String getTEU() {
        return TEU;
    }

    public void setSBT(String sBT) {
        this.SBT = sBT;
    }

    public String getSBT() {
        return SBT;
    }

    public void setReducedGRT(String reducedGRT) {
        this.ReducedGRT = reducedGRT;
    }

    public String getReducedGRT() {
        return ReducedGRT;
    }

    public void setVesselOwner(String vesselOwner) {
        this.VesselOwner = vesselOwner;
    }

    public String getVesselOwner() {
        return VesselOwner;
    }

    public void setVesselEmailID(String vesselEmailID) {
        this.VesselEmailID = vesselEmailID;
    }

    public String getVesselEmailID() {
        return VesselEmailID;
    }

    public void setClassificationSociety(String classificationSociety) {
        this.ClassificationSociety = classificationSociety;
    }

    public String getClassificationSociety() {
        return ClassificationSociety;
    }

    public void setHullInsurCompanyName(String hullInsurCompanyName) {
        this.HullInsurCompanyName = hullInsurCompanyName;
    }

    public String getHullInsurCompanyName() {
        return HullInsurCompanyName;
    }

    public void setHullInsurCompanyValidity(String hullInsurCompanyValidity) {
        this.HullInsurCompanyValidity = hullInsurCompanyValidity;
    }

    public String getHullInsurCompanyValidity() {
        return HullInsurCompanyValidity;
    }

    public void setEngineType(String engineType) {
        this.EngineType = engineType;
    }

    public String getEngineType() {
        return EngineType;
    }

    public void setNoOfEngines(String noOfEngines) {
        this.NoOfEngines = noOfEngines;
    }

    public String getNoOfEngines() {
        return NoOfEngines;
    }

    public void setEnginePower(String enginePower) {
        this.EnginePower = enginePower;
    }

    public String getEnginePower() {
        return EnginePower;
    }

    public void setPropulsionType(String propulsionType) {
        this.PropulsionType = propulsionType;
    }

    public String getPropulsionType() {
        return PropulsionType;
    }

    public void setPropellers(String propellers) {
        this.Propellers = propellers;
    }

    public String getPropellers() {
        return Propellers;
    }

    public void setNoOfBays(String noOfBays) {
        this.NoOfBays = noOfBays;
    }

    public String getNoOfBays() {
        return NoOfBays;
    }

    public void setNoOfRowsOnDeck(String noOfRowsOnDeck) {
        this.NoOfRowsOnDeck = noOfRowsOnDeck;
    }

    public String getNoOfRowsOnDeck() {
        return NoOfRowsOnDeck;
    }

    public void setHatchCoverType(String hatchCoverType) {
        this.HatchCoverType = hatchCoverType;
    }

    public String getHatchCoverType() {
        return HatchCoverType;
    }

    public void setNoOfHatchesorTanks(String noOfHatchesorTanks) {
        this.NoOfHatchesorTanks = noOfHatchesorTanks;
    }

    public String getNoOfHatchesorTanks() {
        return NoOfHatchesorTanks;
    }

    public void setMaxManeuveringSpeed(String maxManeuveringSpeed) {
        this.MaxManeuveringSpeed = maxManeuveringSpeed;
    }

    public String getMaxManeuveringSpeed() {
        return MaxManeuveringSpeed;
    }

    public void setBowThruster(String bowThruster) {
        this.BowThruster = bowThruster;
    }

    public String getBowThruster() {
        return BowThruster;
    }

    public void setTotalNoOfBowThrusters(String totalNoOfBowThrusters) {
        this.TotalNoOfBowThrusters = totalNoOfBowThrusters;
    }

    public String getTotalNoOfBowThrusters() {
        return TotalNoOfBowThrusters;
    }

    public void setBowThrusterPower(String bowThrusterPower) {
        this.BowThrusterPower = bowThrusterPower;
    }

    public String getBowThrusterPower() {
        return BowThrusterPower;
    }

    public void setTotalNoOfSternThrusters(String totalNoOfSternThrusters) {
        this.TotalNoOfSternThrusters = totalNoOfSternThrusters;
    }

    public String getTotalNoOfSternThrusters() {
        return TotalNoOfSternThrusters;
    }

    public void setSternThrusterPower(String sternThrusterPower) {
        this.SternThrusterPower = sternThrusterPower;
    }

    public String getSternThrusterPower() {
        return SternThrusterPower;
    }

    public void setBulbousBow(String bulbousBow) {
        this.BulbousBow = bulbousBow;
    }

    public String getBulbousBow() {
        return BulbousBow;
    }

    public void setMMSINumber(String mMSINumber) {
        this.MMSINumber = mMSINumber;
    }

    public String getMMSINumber() {
        return MMSINumber;
    }

    public void setPortOfApproval(String portOfApproval) {
        this.PortOfApproval = portOfApproval;
    }

    public String getPortOfApproval() {
        return PortOfApproval;
    }

    public void setApprovedBy(String approvedBy) {
        this.ApprovedBy = approvedBy;
    }

    public String getApprovedBy() {
        return ApprovedBy;
    }

    public void setDateOfApproval(String dateOfApproval) {
        this.DateOfApproval = dateOfApproval;
    }

    public String getDateOfApproval() {
        return DateOfApproval;
    }
}
