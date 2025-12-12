package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class DocExDet implements Serializable{
    public DocExDet() {
    }
    private RecPartyDet ReceivingPartyDetails;
    private NotPartyDet NotifyPartyDetails;

    public void setReceivingPartyDetails(RecPartyDet receivingPartyDetails) {
        this.ReceivingPartyDetails = receivingPartyDetails;
    }

    public RecPartyDet getReceivingPartyDetails() {
        if(ReceivingPartyDetails==null) ReceivingPartyDetails = new RecPartyDet();  
        return ReceivingPartyDetails;
    }

    public void setNotifyPartyDetails(NotPartyDet notifyPartyDetails) {
        this.NotifyPartyDetails = notifyPartyDetails;
    }

    public NotPartyDet getNotifyPartyDetails() {
        if(NotifyPartyDetails==null) NotifyPartyDetails = new NotPartyDet();  
        return NotifyPartyDetails;
    }
}
