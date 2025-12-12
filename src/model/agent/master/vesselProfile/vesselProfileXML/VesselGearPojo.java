package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

import java.util.Date;

public class VesselGearPojo implements Serializable{
    public VesselGearPojo() {
    }
    
  //  private CommonModelBeanUtil commonMBUtil= new CommonModelBeanUtil();
    private String RecordType,RecordNumber,VesselGear;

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

   public void setVesselGear(String vesselGear) {
        this.VesselGear = vesselGear;
    }

    public String getVesselGear() {
        return VesselGear;
    }

/*    public void setVesselGear(Date vesselGear) {
        this.VesselGear = vesselGear;
    }

    public Date getVesselGear() {
        return VesselGear;
    }

    public void setVesselGear_s(String VesselGear_s)
    {
      this.VesselGear_s = VesselGear_s;
      this.VesselGear = commonMBUtil.setDateString(VesselGear_s);
    }


    public String getVesselGear_s()
    {
      //return date_of_delivery_s;
      return commonMBUtil.getDateString(this.VesselGear);
    }*/

  
  
}
