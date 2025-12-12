package model.vessel.transaction.vesselEndorsement;

import java.io.Serializable;


public class VesselBillInternalCalculationPK implements Serializable{
		
		private static final long serialVersionUID = 1L;
		private String imo_number,service_type_cd,entry_sl_no; 
		
		public VesselBillInternalCalculationPK() {super();}

		public VesselBillInternalCalculationPK(String imo_number, String service_type_cd, String entry_sl_no) {
			super();
		
			this.imo_number = imo_number;
			this.service_type_cd = service_type_cd;
			this.entry_sl_no = entry_sl_no;
		}

		
		
		public String getImo_number() {
			return imo_number;
		}

		public void setImo_number(String imo_number) {
			this.imo_number = imo_number;
		}

		public String getService_type_cd() {
			return service_type_cd;
		}

		public void setService_type_cd(String service_type_cd) {
			this.service_type_cd = service_type_cd;
		}

		public String getEntry_sl_no() {
			return entry_sl_no;
		}

		public void setEntry_sl_no(String entry_sl_no) {
			this.entry_sl_no = entry_sl_no;
		}

		public int hashCode() {
	        return (int) imo_number.hashCode()+ service_type_cd.hashCode() + entry_sl_no.hashCode();
	    }

	    public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof VesselBillInternalCalculationPK)) return false;
	        VesselBillInternalCalculationPK pk = (VesselBillInternalCalculationPK) obj;
	        return pk.imo_number.equals(imo_number) && pk.service_type_cd.equals(service_type_cd) && pk.entry_sl_no.equals(entry_sl_no);
	    }

}
