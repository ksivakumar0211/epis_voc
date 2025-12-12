package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Vector;

public class ServicePojo implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public ServicePojo(){
		
	}
	private String RecordType;
	private String RecordNumber;
	private String ServiceType;
	private String SubServiceType;
	private String CargoType;
	private String HandlingTypes;
	private String Quantity1;
	private String UnitOfMeasurement1;
	private String Quantity2;
	private String UnitOfMeasurement2;
	private String Volume;
	private String UnitOfVolume;
	private String CargoValueCIF;
	private String CargoValueFOB;
	private String NumberOfPackage;
	private String PackageType;
	private String DemurrageWeight;
	private String DemurrageUOM;
	private String DemurrageDate;
	private String GeneralLandingDate;
	private String NoDO;
	private String BackToTown;
	private String DisposalMode;
	private String AreaOccupied;
	private String CharitableParties;
	private String ICDCode;
	private String Destination;
	private String ModeOfOperation;
	
	private ComDet CommodityDetails;
	private ContDet ContainerDetails;
	
	
	
	
	
	public String getRecordType() {
		return RecordType;
	}
	public void setRecordType(String recordType) {
		RecordType = recordType;
	}
	public String getRecordNumber() {
		return RecordNumber;
	}
	public void setRecordNumber(String recordNumber) {
		RecordNumber = recordNumber;
	}
	public String getServiceType() {
		return ServiceType;
	}
	public void setServiceType(String serviceType) {
		ServiceType = serviceType;
	}
	public String getSubServiceType() {
		return SubServiceType;
	}
	public void setSubServiceType(String subServiceType) {
		SubServiceType = subServiceType;
	}
	public String getCargoType() {
		return CargoType;
	}
	public void setCargoType(String cargoType) {
		CargoType = cargoType;
	}
	public String getHandlingTypes() {
		return HandlingTypes;
	}
	public void setHandlingTypes(String handlingTypes) {
		HandlingTypes = handlingTypes;
	}
	public String getQuantity1() {
		return Quantity1;
	}
	public void setQuantity1(String quantity1) {
		Quantity1 = quantity1;
	}
	public String getUnitOfMeasurement1() {
		return UnitOfMeasurement1;
	}
	public void setUnitOfMeasurement1(String unitOfMeasurement1) {
		UnitOfMeasurement1 = unitOfMeasurement1;
	}
	public String getQuantity2() {
		return Quantity2;
	}
	public void setQuantity2(String quantity2) {
		Quantity2 = quantity2;
	}
	public String getUnitOfMeasurement2() {
		return UnitOfMeasurement2;
	}
	public void setUnitOfMeasurement2(String unitOfMeasurement2) {
		UnitOfMeasurement2 = unitOfMeasurement2;
	}
	public String getVolume() {
		return Volume;
	}
	public void setVolume(String volume) {
		Volume = volume;
	}
	public String getUnitOfVolume() {
		return UnitOfVolume;
	}
	public void setUnitOfVolume(String unitOfVolume) {
		UnitOfVolume = unitOfVolume;
	}
	public String getCargoValueCIF() {
		return CargoValueCIF;
	}
	public void setCargoValueCIF(String cargoValueCIF) {
		CargoValueCIF = cargoValueCIF;
	}
	public String getCargoValueFOB() {
		return CargoValueFOB;
	}
	public void setCargoValueFOB(String cargoValueFOB) {
		CargoValueFOB = cargoValueFOB;
	}
	public String getNumberOfPackage() {
		return NumberOfPackage;
	}
	public void setNumberOfPackage(String numberOfPackage) {
		NumberOfPackage = numberOfPackage;
	}
	public String getPackageType() {
		return PackageType;
	}
	public void setPackageType(String packageType) {
		PackageType = packageType;
	}
	public String getDemurrageWeight() {
		return DemurrageWeight;
	}
	public void setDemurrageWeight(String demurrageWeight) {
		DemurrageWeight = demurrageWeight;
	}
	public String getDemurrageUOM() {
		return DemurrageUOM;
	}
	public void setDemurrageUOM(String demurrageUOM) {
		DemurrageUOM = demurrageUOM;
	}
	public String getDemurrageDate() {
		return DemurrageDate;
	}
	public void setDemurrageDate(String demurrageDate) {
		DemurrageDate = demurrageDate;
	}
	public String getGeneralLandingDate() {
		return GeneralLandingDate;
	}
	public void setGeneralLandingDate(String generalLandingDate) {
		GeneralLandingDate = generalLandingDate;
	}
	public String getNoDO() {
		return NoDO;
	}
	public void setNoDO(String noDO) {
		NoDO = noDO;
	}
	public String getBackToTown() {
		return BackToTown;
	}
	public void setBackToTown(String backToTown) {
		BackToTown = backToTown;
	}
	public String getDisposalMode() {
		return DisposalMode;
	}
	public void setDisposalMode(String disposalMode) {
		DisposalMode = disposalMode;
	}
	public String getAreaOccupied() {
		return AreaOccupied;
	}
	public void setAreaOccupied(String areaOccupied) {
		AreaOccupied = areaOccupied;
	}
	public String getCharitableParties() {
		return CharitableParties;
	}
	public void setCharitableParties(String charitableParties) {
		CharitableParties = charitableParties;
	}
	public String getICDCode() {
		return ICDCode;
	}
	public void setICDCode(String iCDCode) {
		ICDCode = iCDCode;
	}
	public String getDestination() {
		return Destination;
	}
	public void setDestination(String destination) {
		Destination = destination;
	}
	public String getModeOfOperation() {
		return ModeOfOperation;
	}
	public void setModeOfOperation(String modeOfOperation) {
		ModeOfOperation = modeOfOperation;
	}
	public ComDet getCommodityDetails() {
		return CommodityDetails;
	}
	public void setCommodityDetails(ComDet commodityDetails) {
		CommodityDetails = commodityDetails;
	}
	public ContDet getContainerDetails() {
		return ContainerDetails;
	}
	public void setContainerDetails(ContDet containerDetails) {
		ContainerDetails = containerDetails;
	}
	
}
