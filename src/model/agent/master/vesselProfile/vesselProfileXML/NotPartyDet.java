package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

import java.util.Vector;

public class NotPartyDet implements Serializable{
    public NotPartyDet() {
    }
//    private String NotifyParty;
//
//    public void setNotifyParty(String NotifyParty) {
//        this.NotifyParty = NotifyParty;
//    }
//
//    public String getNotifyParty() {
//        return NotifyParty;
//    }
    
 //---------------------------------------------------------------//
  private Vector NotifyParty;


  //    public void setReceivingParty(String ReceivingParty) {
  //        this.ReceivingParty = ReceivingParty;
  //    }
  //
  //    public String getReceivingParty() {
  //        return ReceivingParty;
  //    }
  //
  //    private Vector RecPartyDet;
  //

  
         public String[] getNotifyParty()
          {
            String[] retThingies = new String[NotifyParty.size()];
            if (NotifyParty.size() > 0) NotifyParty.copyInto(retThingies);
            return retThingies;
          }

          public void setNotifyParty(String[] newThingies)
          {
                  NotifyParty = new Vector(newThingies.length);
             for (int i=0; i < newThingies.length; i++)
             {
                 NotifyParty.addElement(newThingies[i]);
             }
          }

          public String getReceivingParty(int i)
          {
            return (String) NotifyParty.elementAt(i);
          }

          public void setReceivingParty(int index, String value)
          {
                  NotifyParty.setElementAt(value,index);
          }
    
}
