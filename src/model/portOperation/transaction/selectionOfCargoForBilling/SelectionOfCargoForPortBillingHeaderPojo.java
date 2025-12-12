package model.portOperation.transaction.selectionOfCargoForBilling;

import java.util.ArrayList;

public class SelectionOfCargoForPortBillingHeaderPojo {
	private String RecordType;
	private String VCN;
	private String PortGeneratedAssessmentNumber;
	private String AssessmentDate;
	private String ValidDateTime;
	private String ServiceCategory;
	private String CurrencyCode;
	private String ExchangeRate;
	private String AgencyTypeQualifierCode;
	private String AgencyCode;
	private String ImporterOrExporterCode;
	private String LineCode;
	private String GrossTotal;
	private String Remission;
	private String TotalServiceTax;
	private String EducationCess;
	private String HigherEducationCess;
	private String OtherTaxes;
	private String TotalPayableInINR ;
	private String ApplicableTDSPercentage;
	private String ApplicableTDS;
	private String NetPayableInINR;
	private String MICRCode;
	private String IFSCCode;
	private String PortBankAccountNumber;
	private String PDAccountNumber;
	private String PDBalancePosition;
	
	@SuppressWarnings("rawtypes")
	private ArrayList cargoDetailPojoList;
	
	public String getRecordType() {
		return RecordType;
	}
	public void setRecordType(String recordType) {
		if(recordType==null)
			RecordType="";
		else
			RecordType = recordType;
	}
	public String getVCN() {
		return VCN;
	}
	public void setVCN(String vCN) {
		if(vCN==null)
			VCN="";
		else
			VCN = vCN;
	}
	public String getPortGeneratedAssessmentNumber() {
		return PortGeneratedAssessmentNumber;
	}
	public void setPortGeneratedAssessmentNumber(
			String portGeneratedAssessmentNumber) {
		
		if(portGeneratedAssessmentNumber==null)
			PortGeneratedAssessmentNumber="";
		else
			PortGeneratedAssessmentNumber = portGeneratedAssessmentNumber;
	}
	public String getAssessmentDate() {
		return AssessmentDate;
	}
	public void setAssessmentDate(String assessmentDate) {
		if(assessmentDate==null)
			AssessmentDate="";
		else
			AssessmentDate = assessmentDate;
	}
	public String getValidDateTime() {
		return ValidDateTime;
	}
	public void setValidDateTime(String validDateTime) {
		if(validDateTime==null)
			ValidDateTime="";
		else
			ValidDateTime = validDateTime;
	}
	public String getServiceCategory() {
		return ServiceCategory;
	}
	public void setServiceCategory(String serviceCategory) {
		if(serviceCategory==null)
			ServiceCategory="";
		else
			ServiceCategory = serviceCategory;
	}
	public String getCurrencyCode() {
		return CurrencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		if(currencyCode==null)
			CurrencyCode="";
		else
			CurrencyCode = currencyCode;
	}
	public String getExchangeRate() {
		return ExchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		if(exchangeRate==null)
			ExchangeRate="";
		else
			ExchangeRate = exchangeRate;
	}
	public String getAgencyTypeQualifierCode() {
		return AgencyTypeQualifierCode;
	}
	public void setAgencyTypeQualifierCode(String agencyTypeQualifierCode) {
		if(agencyTypeQualifierCode==null)
			AgencyTypeQualifierCode="";
		else
			AgencyTypeQualifierCode = agencyTypeQualifierCode;
	}
	public String getAgencyCode() {
		return AgencyCode;
	}
	public void setAgencyCode(String agencyCode) {
		if(agencyCode==null)
			AgencyCode="";
		else
			AgencyCode = agencyCode;
	}
	public String getImporterOrExporterCode() {
		return ImporterOrExporterCode;
	}
	public void setImporterOrExporterCode(String importerOrExporterCode) {
		if(importerOrExporterCode==null)
			ImporterOrExporterCode="";
		else
			ImporterOrExporterCode = importerOrExporterCode;
	}
	public String getLineCode() {
		return LineCode;
	}
	public void setLineCode(String lineCode) {
		if(lineCode==null)
			LineCode="";
		else
			LineCode = lineCode;
	}
	public String getGrossTotal() {
		return GrossTotal;
	}
	public void setGrossTotal(String grossTotal) {
		if(grossTotal==null)
			GrossTotal="";
		else
			GrossTotal = grossTotal;
	}
	public String getRemission() {
		return Remission;
	}
	public void setRemission(String remission) {
		if(remission==null)
			Remission="";
		else
			Remission = remission;
	}
	public String getTotalServiceTax() {
		return TotalServiceTax;
	}
	public void setTotalServiceTax(String totalServiceTax) {
		if(totalServiceTax==null)
			TotalServiceTax="";
		else
			TotalServiceTax = totalServiceTax;
	}
	public String getEducationCess() {
		return EducationCess;
	}
	public void setEducationCess(String educationCess) {
		if(educationCess==null)
			EducationCess="";
		else
			EducationCess = educationCess;
	}
	public String getHigherEducationCess() {
		return HigherEducationCess;
	}
	public void setHigherEducationCess(String higherEducationCess) {
		if(higherEducationCess==null)
			HigherEducationCess="";
		else
			HigherEducationCess = higherEducationCess;
	}
	public String getOtherTaxes() {
		return OtherTaxes;
	}
	public void setOtherTaxes(String otherTaxes) {
		if(otherTaxes==null)
			OtherTaxes="";
		else
			OtherTaxes = otherTaxes;
	}
	public String getTotalPayableInINR() {
		return TotalPayableInINR;
	}
	public void setTotalPayableInINR(String totalPayableInINR) {
		if(totalPayableInINR==null)
			TotalPayableInINR="";
		else
			TotalPayableInINR = totalPayableInINR;
	}
	public String getApplicableTDSPercentage() {
		return ApplicableTDSPercentage;
	}
	public void setApplicableTDSPercentage(String applicableTDSPercentage) {
		if(applicableTDSPercentage==null)
			ApplicableTDSPercentage="";
		else
		ApplicableTDSPercentage = applicableTDSPercentage;
	}
	public String getApplicableTDS() {
		return ApplicableTDS;
	}
	public void setApplicableTDS(String applicableTDS) {
		if(applicableTDS==null)
			ApplicableTDS="";
		else
			ApplicableTDS = applicableTDS;
	}
	public String getNetPayableInINR() {
		return NetPayableInINR;
	}
	public void setNetPayableInINR(String netPayableInINR) {
		if(netPayableInINR==null)
			NetPayableInINR="";
		else
			NetPayableInINR = netPayableInINR;
	}
	public String getMICRCode() {
		return MICRCode;
	}
	public void setMICRCode(String mICRCode) {
		if(mICRCode==null)
			MICRCode="";
		else
		MICRCode = mICRCode;
	}
	public String getIFSCCode() {
		return IFSCCode;
	}
	public void setIFSCCode(String iFSCCode) {
		if(iFSCCode==null)
			IFSCCode="";
		else
			IFSCCode = iFSCCode;
	}
	public String getPortBankAccountNumber() {
		return PortBankAccountNumber;
	}
	public void setPortBankAccountNumber(String portBankAccountNumber) {
		if(portBankAccountNumber==null)
			PortBankAccountNumber="";
		else
			PortBankAccountNumber = portBankAccountNumber;
	}
	public String getPDAccountNumber() {
		return PDAccountNumber;
	}
	public void setPDAccountNumber(String pDAccountNumber) {
		if(pDAccountNumber==null)
			PDAccountNumber="";
		else
			PDAccountNumber = pDAccountNumber;
	}
	public String getPDBalancePosition() {
		return PDBalancePosition;
	}
	public void setPDBalancePosition(String pDBalancePosition) {
		if(pDBalancePosition==null)
			PDBalancePosition="";
		else
			PDBalancePosition = pDBalancePosition;
	}
	@SuppressWarnings("rawtypes")
	public ArrayList getCargoDetailPojoList() {
		return cargoDetailPojoList;
	}
	@SuppressWarnings("rawtypes")
	public void setCargoDetailPojoList(ArrayList cargoDetailPojoList) {
		this.cargoDetailPojoList = cargoDetailPojoList;
	}
}
