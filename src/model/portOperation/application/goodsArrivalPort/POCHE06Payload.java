
package model.portOperation.application.goodsArrivalPort;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="documentheader">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="SenderIdQualifier" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SenderId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ReceiverIdQualifier" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ReceiverId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="VersionNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="TestProductionFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="MessageId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ControlNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SentDate" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                   &lt;element name="SentTime" type="{http://www.w3.org/2001/XMLSchema}byte"/>
 *                   &lt;element name="PCSCommonRefNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="cargoentry" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="goodsreg" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CustomsHouseCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="SB_NO" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="SB_DT" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="DateOfReceiptOfGoods" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="NatureOfCargo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="TotalNumberOfPackages" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="GrossWeight" type="{http://www.w3.org/2001/XMLSchema}float"/>
 *                             &lt;element name="UnitOfWeight" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="container" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CustomsHouseCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="SB_NO" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="SB_DT" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *                             &lt;element name="ContainerNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ContainerSealNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "documentheader",
    "cargoentry"
})
@XmlRootElement(name = "POCHE06Payload")
public class POCHE06Payload implements Serializable {

    @XmlElement(required = true)
    protected POCHE06Payload.Documentheader documentheader;
    protected List<POCHE06Payload.Cargoentry> cargoentry;

    /**
     * Gets the value of the documentheader property.
     * 
     * @return
     *     possible object is
     *     {@link POCHE06Payload.Documentheader }
     *     
     */
    public POCHE06Payload.Documentheader getDocumentheader() {
        return documentheader;
    }

    /**
     * Sets the value of the documentheader property.
     * 
     * @param value
     *     allowed object is
     *     {@link POCHE06Payload.Documentheader }
     *     
     */
    public void setDocumentheader(POCHE06Payload.Documentheader value) {
        this.documentheader = value;
    }

    /**
     * Gets the value of the cargoentry property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cargoentry property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCargoentry().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link POCHE06Payload.Cargoentry }
     * 
     * 
     */
    public List<POCHE06Payload.Cargoentry> getCargoentry() {
        if (cargoentry == null) {
            cargoentry = new ArrayList<POCHE06Payload.Cargoentry>();
        }
        return this.cargoentry;
    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="goodsreg" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CustomsHouseCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="SB_NO" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="SB_DT" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="DateOfReceiptOfGoods" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="NatureOfCargo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="TotalNumberOfPackages" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="GrossWeight" type="{http://www.w3.org/2001/XMLSchema}float"/>
     *                   &lt;element name="UnitOfWeight" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="container" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CustomsHouseCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="SB_NO" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="SB_DT" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *                   &lt;element name="ContainerNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ContainerSealNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "goodsreg",
        "container"
    })
    public static class Cargoentry {

        protected List<POCHE06Payload.Cargoentry.Goodsreg> goodsreg;
        protected List<POCHE06Payload.Cargoentry.Container> container;

        /**
         * Gets the value of the goodsreg property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the goodsreg property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getGoodsreg().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link POCHE06Payload.Cargoentry.Goodsreg }
         * 
         * 
         */
        public List<POCHE06Payload.Cargoentry.Goodsreg> getGoodsreg() {
            if (goodsreg == null) {
                goodsreg = new ArrayList<POCHE06Payload.Cargoentry.Goodsreg>();
            }
            return this.goodsreg;
        }

        /**
         * Gets the value of the container property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the container property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getContainer().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link POCHE06Payload.Cargoentry.Container }
         * 
         * 
         */
        public List<POCHE06Payload.Cargoentry.Container> getContainer() {
            if (container == null) {
                container = new ArrayList<POCHE06Payload.Cargoentry.Container>();
            }
            return this.container;
        }


        /**
         * <p>Java class for anonymous complex type.
         * 
         * <p>The following schema fragment specifies the expected content contained within this class.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CustomsHouseCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="SB_NO" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="SB_DT" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="ContainerNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ContainerSealNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "messageType",
            "customsHouseCode",
            "sbno",
            "sbdt",
            "containerNo",
            "containerSealNo"
        })
        public static class Container {

            @XmlElement(name = "MessageType", required = true)
            protected String messageType;
            @XmlElement(name = "CustomsHouseCode", required = true)
            protected String customsHouseCode;
            @XmlElement(name = "SB_NO")
            protected int sbno;
            @XmlElement(name = "SB_DT")
            protected int sbdt;
            @XmlElement(name = "ContainerNo", required = true)
            protected String containerNo;
            @XmlElement(name = "ContainerSealNo", required = true)
            protected String containerSealNo;

            /**
             * Gets the value of the messageType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMessageType() {
                return messageType;
            }

            /**
             * Sets the value of the messageType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMessageType(String value) {
                this.messageType = value;
            }

            /**
             * Gets the value of the customsHouseCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCustomsHouseCode() {
                return customsHouseCode;
            }

            /**
             * Sets the value of the customsHouseCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCustomsHouseCode(String value) {
                this.customsHouseCode = value;
            }

            /**
             * Gets the value of the sbno property.
             * 
             */
            public int getSBNO() {
                return sbno;
            }

            /**
             * Sets the value of the sbno property.
             * 
             */
            public void setSBNO(int value) {
                this.sbno = value;
            }

            /**
             * Gets the value of the sbdt property.
             * 
             */
            public int getSBDT() {
                return sbdt;
            }

            /**
             * Sets the value of the sbdt property.
             * 
             */
            public void setSBDT(int value) {
                this.sbdt = value;
            }

            /**
             * Gets the value of the containerNo property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getContainerNo() {
                return containerNo;
            }

            /**
             * Sets the value of the containerNo property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setContainerNo(String value) {
                this.containerNo = value;
            }

            /**
             * Gets the value of the containerSealNo property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getContainerSealNo() {
                return containerSealNo;
            }

            /**
             * Sets the value of the containerSealNo property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setContainerSealNo(String value) {
                this.containerSealNo = value;
            }

        }


        /**
         * <p>Java class for anonymous complex type.
         * 
         * <p>The following schema fragment specifies the expected content contained within this class.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="MessageType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CustomsHouseCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="SB_NO" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="SB_DT" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="DateOfReceiptOfGoods" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="NatureOfCargo" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="TotalNumberOfPackages" type="{http://www.w3.org/2001/XMLSchema}int"/>
         *         &lt;element name="GrossWeight" type="{http://www.w3.org/2001/XMLSchema}float"/>
         *         &lt;element name="UnitOfWeight" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "messageType",
            "customsHouseCode",
            "sbno",
            "sbdt",
            "dateOfReceiptOfGoods",
            "natureOfCargo",
            "totalNumberOfPackages",
            "grossWeight",
            "unitOfWeight"
        })
        public static class Goodsreg {

            @XmlElement(name = "MessageType", required = true)
            protected String messageType;
            @XmlElement(name = "CustomsHouseCode", required = true)
            protected String customsHouseCode;
            @XmlElement(name = "SB_NO")
            protected int sbno;
            @XmlElement(name = "SB_DT")
            protected int sbdt;
            @XmlElement(name = "DateOfReceiptOfGoods")
            protected int dateOfReceiptOfGoods;
            @XmlElement(name = "NatureOfCargo", required = true)
            protected String natureOfCargo;
            @XmlElement(name = "TotalNumberOfPackages")
            protected int totalNumberOfPackages;
            @XmlElement(name = "GrossWeight")
            protected float grossWeight;
            @XmlElement(name = "UnitOfWeight", required = true)
            protected String unitOfWeight;

            /**
             * Gets the value of the messageType property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMessageType() {
                return messageType;
            }

            /**
             * Sets the value of the messageType property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMessageType(String value) {
                this.messageType = value;
            }

            /**
             * Gets the value of the customsHouseCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCustomsHouseCode() {
                return customsHouseCode;
            }

            /**
             * Sets the value of the customsHouseCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCustomsHouseCode(String value) {
                this.customsHouseCode = value;
            }

            /**
             * Gets the value of the sbno property.
             * 
             */
            public int getSBNO() {
                return sbno;
            }

            /**
             * Sets the value of the sbno property.
             * 
             */
            public void setSBNO(int value) {
                this.sbno = value;
            }

            /**
             * Gets the value of the sbdt property.
             * 
             */
            public int getSBDT() {
                return sbdt;
            }

            /**
             * Sets the value of the sbdt property.
             * 
             */
            public void setSBDT(int value) {
                this.sbdt = value;
            }

            /**
             * Gets the value of the dateOfReceiptOfGoods property.
             * 
             */
            public int getDateOfReceiptOfGoods() {
                return dateOfReceiptOfGoods;
            }

            /**
             * Sets the value of the dateOfReceiptOfGoods property.
             * 
             */
            public void setDateOfReceiptOfGoods(int value) {
                this.dateOfReceiptOfGoods = value;
            }

            /**
             * Gets the value of the natureOfCargo property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNatureOfCargo() {
                return natureOfCargo;
            }

            /**
             * Sets the value of the natureOfCargo property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNatureOfCargo(String value) {
                this.natureOfCargo = value;
            }

            /**
             * Gets the value of the totalNumberOfPackages property.
             * 
             */
            public int getTotalNumberOfPackages() {
                return totalNumberOfPackages;
            }

            /**
             * Sets the value of the totalNumberOfPackages property.
             * 
             */
            public void setTotalNumberOfPackages(int value) {
                this.totalNumberOfPackages = value;
            }

            /**
             * Gets the value of the grossWeight property.
             * 
             */
            public float getGrossWeight() {
                return grossWeight;
            }

            /**
             * Sets the value of the grossWeight property.
             * 
             */
            public void setGrossWeight(float value) {
                this.grossWeight = value;
            }

            /**
             * Gets the value of the unitOfWeight property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUnitOfWeight() {
                return unitOfWeight;
            }

            /**
             * Sets the value of the unitOfWeight property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUnitOfWeight(String value) {
                this.unitOfWeight = value;
            }

        }

    }


    /**
     * <p>Java class for anonymous complex type.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="SenderIdQualifier" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SenderId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ReceiverIdQualifier" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ReceiverId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="VersionNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="TestProductionFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="MessageId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ControlNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SentDate" type="{http://www.w3.org/2001/XMLSchema}int"/>
     *         &lt;element name="SentTime" type="{http://www.w3.org/2001/XMLSchema}byte"/>
     *         &lt;element name="PCSCommonRefNumber" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "senderIdQualifier",
        "senderId",
        "receiverIdQualifier",
        "receiverId",
        "versionNumber",
        "testProductionFlag",
        "messageId",
        "controlNumber",
        "sentDate",
        "sentTime",
        "pcsCommonRefNumber"
    })
    public static class Documentheader {

        @XmlElement(name = "SenderIdQualifier", required = true)
        protected String senderIdQualifier;
        @XmlElement(name = "SenderId", required = true)
        protected String senderId;
        @XmlElement(name = "ReceiverIdQualifier", required = true)
        protected String receiverIdQualifier;
        @XmlElement(name = "ReceiverId", required = true)
        protected String receiverId;
        @XmlElement(name = "VersionNumber", required = true)
        protected String versionNumber;
        @XmlElement(name = "TestProductionFlag", required = true)
        protected String testProductionFlag;
        @XmlElement(name = "MessageId", required = true)
        protected String messageId;
        @XmlElement(name = "ControlNumber", required = true)
        protected String controlNumber;
        @XmlElement(name = "SentDate")
        protected int sentDate;
        @XmlElement(name = "SentTime")
        protected byte sentTime;
        @XmlElement(name = "PCSCommonRefNumber", required = true)
        protected String pcsCommonRefNumber;

        /**
         * Gets the value of the senderIdQualifier property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSenderIdQualifier() {
            return senderIdQualifier;
        }

        /**
         * Sets the value of the senderIdQualifier property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSenderIdQualifier(String value) {
            this.senderIdQualifier = value;
        }

        /**
         * Gets the value of the senderId property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSenderId() {
            return senderId;
        }

        /**
         * Sets the value of the senderId property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSenderId(String value) {
            this.senderId = value;
        }

        /**
         * Gets the value of the receiverIdQualifier property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getReceiverIdQualifier() {
            return receiverIdQualifier;
        }

        /**
         * Sets the value of the receiverIdQualifier property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setReceiverIdQualifier(String value) {
            this.receiverIdQualifier = value;
        }

        /**
         * Gets the value of the receiverId property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getReceiverId() {
            return receiverId;
        }

        /**
         * Sets the value of the receiverId property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setReceiverId(String value) {
            this.receiverId = value;
        }

        /**
         * Gets the value of the versionNumber property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVersionNumber() {
            return versionNumber;
        }

        /**
         * Sets the value of the versionNumber property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVersionNumber(String value) {
            this.versionNumber = value;
        }

        /**
         * Gets the value of the testProductionFlag property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTestProductionFlag() {
            return testProductionFlag;
        }

        /**
         * Sets the value of the testProductionFlag property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTestProductionFlag(String value) {
            this.testProductionFlag = value;
        }

        /**
         * Gets the value of the messageId property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMessageId() {
            return messageId;
        }

        /**
         * Sets the value of the messageId property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMessageId(String value) {
            this.messageId = value;
        }

        /**
         * Gets the value of the controlNumber property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getControlNumber() {
            return controlNumber;
        }

        /**
         * Sets the value of the controlNumber property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setControlNumber(String value) {
            this.controlNumber = value;
        }

        /**
         * Gets the value of the sentDate property.
         * 
         */
        public int getSentDate() {
            return sentDate;
        }

        /**
         * Sets the value of the sentDate property.
         * 
         */
        public void setSentDate(int value) {
            this.sentDate = value;
        }

        /**
         * Gets the value of the sentTime property.
         * 
         */
        public byte getSentTime() {
            return sentTime;
        }

        /**
         * Sets the value of the sentTime property.
         * 
         */
        public void setSentTime(byte value) {
            this.sentTime = value;
        }

        /**
         * Gets the value of the pcsCommonRefNumber property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPCSCommonRefNumber() {
            return pcsCommonRefNumber;
        }

        /**
         * Sets the value of the pcsCommonRefNumber property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPCSCommonRefNumber(String value) {
            this.pcsCommonRefNumber = value;
        }

    }

}
