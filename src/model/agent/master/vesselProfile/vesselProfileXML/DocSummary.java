package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class DocSummary implements Serializable{
    public DocSummary() {
    }
    
    private String IssuedDateTime;

    public void setIssuedDateTime(String issuedDateTime) {
        this.IssuedDateTime = issuedDateTime;
    }

    public String getIssuedDateTime() {
        return IssuedDateTime;
    }
}
