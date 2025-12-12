package model.portOperation.application.shutOutCargo;
import java.io.Serializable;

import java.util.Vector;

public class ShutOutCargoHdr implements Serializable {
    public ShutOutCargoHdr() {
    }
    
   private String DocumentMessageTypeCode;
   private String CustomsOfficeSiteIDCode;
   private String ShippingBillID;
   private String ShippingBillDate;
   private String NatureOfCargoCode;
   private String ShutoutQuantity;
   private String UnitOfQuantity;
   private String WhetherCargoBackToTownIndicator;

    public void setDocumentMessageTypeCode(String documentMessageTypeCode) {
        this.DocumentMessageTypeCode = documentMessageTypeCode;
    }

    public String getDocumentMessageTypeCode() {
        return DocumentMessageTypeCode;
    }

    public void setCustomsOfficeSiteIDCode(String customsOfficeSiteIDCode) {
        this.CustomsOfficeSiteIDCode = customsOfficeSiteIDCode;
    }

    public String getCustomsOfficeSiteIDCode() {
        return CustomsOfficeSiteIDCode;
    }

    public void setShippingBillID(String shippingBillID) {
        this.ShippingBillID = shippingBillID;
    }

    public String getShippingBillID() {
        return ShippingBillID;
    }

    public void setShippingBillDate(String shippingBillDate) {
        this.ShippingBillDate = shippingBillDate;
    }

    public String getShippingBillDate() {
        return ShippingBillDate;
    }

    public void setNatureOfCargoCode(String natureOfCargoCode) {
        this.NatureOfCargoCode = natureOfCargoCode;
    }

    public String getNatureOfCargoCode() {
        return NatureOfCargoCode;
    }

    public void setShutoutQuantity(String shutoutQuantity) {
        this.ShutoutQuantity = shutoutQuantity;
    }

    public String getShutoutQuantity() {
        return ShutoutQuantity;
    }

    public void setUnitOfQuantity(String unitOfQuantity) {
        this.UnitOfQuantity = unitOfQuantity;
    }

    public String getUnitOfQuantity() {
        return UnitOfQuantity;
    }

    public void setWhetherCargoBackToTownIndicator(String whetherCargoBackToTownIndicator) {
        this.WhetherCargoBackToTownIndicator = whetherCargoBackToTownIndicator;
    }

    public String getWhetherCargoBackToTownIndicator() {
        return WhetherCargoBackToTownIndicator;
    }
    
    
    // shutcont
    
     private Vector shutcont;
     
    public ShutcontPojo[] getShutcont()
            {
                ShutcontPojo[] retThingies = new ShutcontPojo[shutcont.size()];
                if (shutcont.size() > 0) shutcont.copyInto(retThingies);
                return retThingies;
            }

            public void setShutcont(ShutcontPojo[] newThingies)
            {
                shutcont = new Vector(newThingies.length);
                for (int i=0; i < newThingies.length; i++)
                {
                    shutcont.addElement(newThingies[i]);
                }
            }

            public ShutcontPojo getOoccont(int i)
            {
                return (ShutcontPojo) shutcont.elementAt(i);
            }

            public void setShutcont(int index, ShutcontPojo value)
            {
                shutcont.setElementAt(value,index);
            }

}
