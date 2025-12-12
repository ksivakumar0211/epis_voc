package model.portOperation.application.shutOutCargo;

import java.io.Serializable;

public class ShutcontPojo implements Serializable {
    public ShutcontPojo() {
    }
    
    private String DocumentMessageTypeCode;
    private String CustomsOfficeSiteIDCode;
    private String ShippingBillID;
    private String ShippingBillDate;
    private String ContainerID;
    private String PackageNumber;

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

    public void setContainerID(String containerID) {
        this.ContainerID = containerID;
    }

    public String getContainerID() {
        return ContainerID;
    }

    public void setPackageNumber(String packageNumber) {
        this.PackageNumber = packageNumber;
    }

    public String getPackageNumber() {
        return PackageNumber;
    }
}
