package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;
import java.util.Vector;

import model.portOperation.transaction.igm.CargoPojo;

public class DocExDet implements Serializable{

	private static final long serialVersionUID = 1L;
	public DocExDet(){
		
	}
	private Vector ReceivingPartyDetails;
    private Vector NotifyPartyDetails;
    
  //For Vector RecPartyDetPojo (starts)
  	public RecPartyDetPojo[] getReceivingPartyDetails() {
  		RecPartyDetPojo[] retThingies = new RecPartyDetPojo[ReceivingPartyDetails.size()];
          if (ReceivingPartyDetails.size() > 0) ReceivingPartyDetails.copyInto(retThingies);
          return retThingies;
  	}

  	public void setReceivingPartyDetails(RecPartyDetPojo[] newThingies) {
  		ReceivingPartyDetails = new Vector(newThingies.length);
            for (int i=0; i < newThingies.length; i++)
            {
            	ReceivingPartyDetails.addElement(newThingies[i]);
            }
  	}
  	
  	public RecPartyDetPojo getReceivingPartyDetails(int i)
      {
          return (RecPartyDetPojo) ReceivingPartyDetails.elementAt(i);
      }

      public void setReceivingPartyDetails(int index, RecPartyDetPojo value)
      {
    	  ReceivingPartyDetails.setElementAt(value,index);
      }
  	//For Vector RecPartyDetPojo (ends)
      
      
      //For Vector NotPartyDetPojo (starts)
    	public NotPartyDetPojo[] getNotifyPartyDetails() {
    		NotPartyDetPojo[] retThingies = new NotPartyDetPojo[NotifyPartyDetails.size()];
            if (NotifyPartyDetails.size() > 0) NotifyPartyDetails.copyInto(retThingies);
            return retThingies;
    	}

    	public void setNotifyPartyDetails(RecPartyDetPojo[] newThingies) {
    		NotifyPartyDetails = new Vector(newThingies.length);
              for (int i=0; i < newThingies.length; i++)
              {
            	  NotifyPartyDetails.addElement(newThingies[i]);
              }
    	}
    	
    	public NotPartyDetPojo getNotifyPartyDetails(int i)
        {
            return (NotPartyDetPojo) NotifyPartyDetails.elementAt(i);
        }

        public void setNotifyPartyDetails(int index, NotPartyDetPojo value)
        {
        	NotifyPartyDetails.setElementAt(value,index);
        }
    	//For Vector NotPartyDetPojo (ends)
 
}
