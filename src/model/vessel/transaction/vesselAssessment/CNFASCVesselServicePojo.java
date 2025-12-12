package model.vessel.transaction.vesselAssessment;

/*
 *   <RecordType>N</RecordType> 
  <RecordNumber>3</RecordNumber> 
  <ServiceType>P</ServiceType> 
  <SubServiceType>34</SubServiceType> 
  <OperationType>N</OperationType> 
  <Quantity1>5614</Quantity1> 
  <UnitOfMeasurement1>PC</UnitOfMeasurement1> 
  <Rate>.201</Rate> 
  <ServiceAmt>73963</ServiceAmt> 
  <RebateRate>.01</RebateRate> 
  <RebateAmount>.01</RebateAmount> 
  <ServiceAmtAftRebate>.01</ServiceAmtAftRebate> 
  <ContainerNumber>N</ContainerNumber> 
  <ContainerType>NN</ContainerType> 
 * 
 */

public class CNFASCVesselServicePojo {
	private String RecordType;
	private String RecordNumber;
	private String ServiceType;
	private String SubServiceType;
	private String OperationType;
	private String Quantity1;
	private String UnitOfMeasurement1;
	private String Rate;
	private String ServiceAmt;
	private String RebateRate;
	private String RebateAmount;
	private String ServiceAmtAftRebate;
	private String ContainerNumber;
	private String ContainerType;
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
		if(RecordNumber==null)
			RecordNumber="";
		RecordNumber = recordNumber;
	}
	public String getServiceType() {
		return ServiceType;
	}
	public void setServiceType(String serviceType) {
		if(ServiceType==null)
			ServiceType="";
		ServiceType = serviceType;
	}
	public String getSubServiceType() {
		return SubServiceType;
	}
	public void setSubServiceType(String subServiceType) {
		if(SubServiceType==null)
			SubServiceType="";
		SubServiceType = subServiceType;
	}
	public String getOperationType() {
		return OperationType;
	}
	public void setOperationType(String operationType) {
		if(OperationType==null)
			OperationType="";
		OperationType = operationType;
	}
	public String getQuantity1() {
		return Quantity1;
	}
	public void setQuantity1(String quantity1) {
		if(Quantity1==null)
			Quantity1="";
		Quantity1 = quantity1;
	}
	public String getUnitOfMeasurement1() {
		return UnitOfMeasurement1;
	}
	public void setUnitOfMeasurement1(String unitOfMeasurement1) {
		if(UnitOfMeasurement1==null)
			UnitOfMeasurement1="";
		UnitOfMeasurement1 = unitOfMeasurement1;
	}
	public String getRate() {
		return Rate;
	}
	public void setRate(String rate) {
		if(Rate==null)
			Rate="";
		Rate = rate;
	}
	public String getServiceAmt() {
		return ServiceAmt;
	}
	public void setServiceAmt(String serviceAmt) {
		if(ServiceAmt==null)
			ServiceAmt="";
		ServiceAmt = serviceAmt;
	}
	public String getRebateRate() {
		return RebateRate;
	}
	public void setRebateRate(String rebateRate) {
		if(RebateRate==null)
			RebateRate="";
		RebateRate = rebateRate;
	}
	public String getServiceAmtAftRebate() {
		return ServiceAmtAftRebate;
	}
	public void setServiceAmtAftRebate(String serviceAmtAftRebate) {
		if(ServiceAmtAftRebate==null)
			ServiceAmtAftRebate="";
		ServiceAmtAftRebate = serviceAmtAftRebate;
	}
	public String getContainerNumber() {
		return ContainerNumber;
	}
	public void setContainerNumber(String containerNumber) {
		if(ContainerNumber==null)
			ContainerNumber="";
		ContainerNumber = containerNumber;
	}
	public String getContainerType() {
		return ContainerType;
	}
	public void setContainerType(String containerType) {
		if(ContainerType==null)
			ContainerType="";
		ContainerType = containerType;
	}
	public String getRebateAmount() {
		return RebateAmount;
	}
	public void setRebateAmount(String rebateAmount) {
		if(RebateAmount==null)
			RebateAmount="";
		RebateAmount = rebateAmount;
	}

}
