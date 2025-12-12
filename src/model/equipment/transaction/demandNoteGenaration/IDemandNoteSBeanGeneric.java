package model.equipment.transaction.demandNoteGenaration;

import java.sql.Date;

public interface IDemandNoteSBeanGeneric {
	
	public Object generateDemanNoteOnBatch(String generationDate, String zoneId, String createdBy, String rentOrderNo);
	
	public Object populateRentOrderNoLookup();

}
