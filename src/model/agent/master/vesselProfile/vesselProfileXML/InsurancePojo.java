package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class InsurancePojo implements Serializable{
    public InsurancePojo() {
    }
    private String RecordType,RecordNumber,PIClubName,PIInsuranceValidity,PIClubLocalName;

    public void setRecordType(String recordType) {
        this.RecordType = recordType;
    }

    public String getRecordType() {
        return RecordType;
    }

    public void setRecordNumber(String recordNumber) {
        this.RecordNumber = recordNumber;
    }

    public String getRecordNumber() {
        return RecordNumber;
    }

    public void setPIInsuranceValidity(String pIInsuranceValidity) {
        this.PIInsuranceValidity = pIInsuranceValidity;
    }

    public String getPIInsuranceValidity() {
        return PIInsuranceValidity;
    }

    public void setPIClubName(String pIClubName) {
        this.PIClubName = pIClubName;
    }

    public String getPIClubName() {
        return PIClubName;
    }

    public void setPIClubLocalName(String pIClubLocalName) {
        this.PIClubLocalName = pIClubLocalName;
    }

    public String getPIClubLocalName() {
        return PIClubLocalName;
    }
}
