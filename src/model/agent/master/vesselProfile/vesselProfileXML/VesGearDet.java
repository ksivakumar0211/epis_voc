package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

import java.util.Vector;

public class VesGearDet implements Serializable{
    public VesGearDet() {
    }
    private Vector VesselGear;
    public VesselGearPojo[] getVesselGear()
              {
                      VesselGearPojo[] retThingies = new VesselGearPojo[VesselGear.size()];
                if (VesselGear.size() > 0) VesselGear.copyInto(retThingies);
                return retThingies;
              }

              public void setVesselGear(VesselGearPojo[] newThingies)
              {
                      VesselGear = new Vector(newThingies.length);
                 for (int i=0; i < newThingies.length; i++)
                 {
                     VesselGear.addElement(newThingies[i]);
                 }
              }

              public VesselGearPojo getVesselGear(int i)
              {
                return (VesselGearPojo) VesselGear.elementAt(i);
              }

              public void setVesselGear(int index, VesselGearPojo value)
              {
                      VesselGear.setElementAt(value,index);
              }
}
