package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Vector;

public class RecPartyDet implements Serializable{
    public RecPartyDet() {
    }
   private Vector ReceivingParty;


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

  
          public String[] getReceivingParty()
           {
                   String[] retThingies = new String[ReceivingParty.size()];
             if (ReceivingParty.size() > 0) ReceivingParty.copyInto(retThingies);
             return retThingies;
           }

           public void setReceivingParty(String[] newThingies)
           {
                   ReceivingParty = new Vector(newThingies.length);
              for (int i=0; i < newThingies.length; i++)
              {
                  ReceivingParty.addElement(newThingies[i]);
              }
           }

           public String getReceivingParty(int i)
           {
             return (String) ReceivingParty.elementAt(i);
           }

           public void setReceivingParty(int index, String value)
           {
                   ReceivingParty.setElementAt(value,index);
           }
}
