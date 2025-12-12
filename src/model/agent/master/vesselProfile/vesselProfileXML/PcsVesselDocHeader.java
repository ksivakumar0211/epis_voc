package model.agent.master.vesselProfile.vesselProfileXML;

import java.io.Serializable;

public class PcsVesselDocHeader implements Serializable{
    public PcsVesselDocHeader() {
    }
    private String unh, rpd, npd;

    public void setUnh(String unh) {
        this.unh = unh;
    }

    public String getUnh() {
        return unh;
    }

    public void setRpd(String rpd) {
        this.rpd = rpd;
    }

    public String getRpd() {
        return rpd;
    }

    public void setNpd(String npd) {
        this.npd = npd;
    }

    public String getNpd() {
        return npd;
    }
}
