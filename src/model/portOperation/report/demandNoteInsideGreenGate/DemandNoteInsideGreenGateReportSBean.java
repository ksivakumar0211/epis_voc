package model.portOperation.report.demandNoteInsideGreenGate;


import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.gateInMovement.GateInMovementEBean;
import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.portOperation.transaction.licenseRentDemandNoteGeneration.LicenseRentDemandNoteGenerationEBean;
import model.util.ModelUtil;
import model.vessel.master.location.LocationEBean;
import model.view.EnorsementReportVwEBean;


/**
 * Session Bean implementation class DemandNoteInsideGreenGateReportSBean
 */
@Stateless

public class DemandNoteInsideGreenGateReportSBean implements DemandNoteInsideGreenGateReportSBeanRemote, DemandNoteInsideGreenGateReportSBeanLocal {

	  /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
  
    public DemandNoteInsideGreenGateReportSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object lookupID(Object obj) {
		
		/*String s="select a.demand_note_id, a.assess_date, b.agent_nm from po_demand_note_data a, po_mh_agent b where a.party_code = b.party_cd";
   		Query query = em.createNativeQuery(s);*/
   		
   		Query query = em
				.createQuery(" select a.demand_note_id, a.assess_date, b.agent_nm "
					+ " from LicenseRentDemandNoteGenerationEBean a, AgentRegistrationEBean b " 	
					+ " where a.party_code = b.party_cd "
					+ " and a.demand_note_type like 'R' ");
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			LicenseRentDemandNoteGenerationEBean bean=new LicenseRentDemandNoteGenerationEBean();
			if(result[0]!=null)
				bean.setDemand_note_id(result[0].toString());
			if(result[1]!=null)
				bean.setAssess_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
			if(result[2]!=null)
				bean.setAgent_nm(result[2].toString());
			newList.add(bean);
		}
   		
		return newList;
		
		
	}

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}


    
    
    
    
    
}
