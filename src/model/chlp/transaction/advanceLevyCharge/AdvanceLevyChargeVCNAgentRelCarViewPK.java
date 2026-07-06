package model.chlp.transaction.advanceLevyCharge;

import java.io.Serializable;

public class AdvanceLevyChargeVCNAgentRelCarViewPK implements Serializable {

    private static final long serialVersionUID = 1L;

    private String calinv_vcn;
    private String party_cd;
    private String cargo_cd;
    private String ia_ea_no;

    public AdvanceLevyChargeVCNAgentRelCarViewPK() {}

    public AdvanceLevyChargeVCNAgentRelCarViewPK(String calinv_vcn,
                                                 String party_cd,
                                                 String cargo_cd,
                                                 String ia_ea_no) {
        this.calinv_vcn = calinv_vcn;
        this.party_cd = party_cd;
        this.cargo_cd = cargo_cd;
        this.ia_ea_no = ia_ea_no;
    }

    public String getCalinv_vcn() { return calinv_vcn; }
    public void setCalinv_vcn(String calinv_vcn) { this.calinv_vcn = calinv_vcn; }

    public String getParty_cd() { return party_cd; }
    public void setParty_cd(String party_cd) { this.party_cd = party_cd; }

    public String getCargo_cd() { return cargo_cd; }
    public void setCargo_cd(String cargo_cd) { this.cargo_cd = cargo_cd; }

    public String getIa_ea_no() { return ia_ea_no; }
    public void setIa_ea_no(String ia_ea_no) { this.ia_ea_no = ia_ea_no; }

    public int hashCode() {
        int result = 17;
        result = 31 * result + (calinv_vcn == null ? 0 : calinv_vcn.hashCode());
        result = 31 * result + (party_cd == null ? 0 : party_cd.hashCode());
        result = 31 * result + (cargo_cd == null ? 0 : cargo_cd.hashCode());
        result = 31 * result + (ia_ea_no == null ? 0 : ia_ea_no.hashCode());
        return result;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof AdvanceLevyChargeVCNAgentRelCarViewPK))
            return false;

        AdvanceLevyChargeVCNAgentRelCarViewPK other =
            (AdvanceLevyChargeVCNAgentRelCarViewPK) obj;

        if (calinv_vcn == null) {
            if (other.calinv_vcn != null) return false;
        } else if (!calinv_vcn.equals(other.calinv_vcn)) return false;

        if (party_cd == null) {
            if (other.party_cd != null) return false;
        } else if (!party_cd.equals(other.party_cd)) return false;

        if (cargo_cd == null) {
            if (other.cargo_cd != null) return false;
        } else if (!cargo_cd.equals(other.cargo_cd)) return false;

        if (ia_ea_no == null) {
            if (other.ia_ea_no != null) return false;
        } else if (!ia_ea_no.equals(other.ia_ea_no)) return false;

        return true;
    }
}