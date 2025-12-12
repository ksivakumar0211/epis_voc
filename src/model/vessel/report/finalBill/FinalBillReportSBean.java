package model.vessel.report.finalBill;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.gateInMovement.GateInMovementEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.view.EnorsementReportVwEBean;

/**
 * Session Bean implementation class FinalBillReportSBean
 */
@Stateless
public class FinalBillReportSBean implements FinalBillReportSBeanRemote, FinalBillReportSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public FinalBillReportSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
	public Object lookupVesselNo(String agentCd,String extIntFlg) {
    	
    	String cond = " ";
		
		 if(extIntFlg!=null && extIntFlg.equals("E") && agentCd!=null) {
			 cond = " and gn.AGENT_CUSTOMER_ID = '"+agentCd+"' ";
		 }

		//String s="SELECT distinct(c.vessel_no),c.vessel_name FROM VS_RPT_ENDR_H1_VW c, GN_TH_INVOICE gn where c.VESSEL_NO = gn.VESSEL_NO and gn.AGENT_CATEGORY = 'ST' and gn.BILL_NO is not null order by c.vessel_no desc";
    	String s = " select vessel_no, vessel_name,to_char(trunc(bill_dt),'dd-MM-rrrr') bill_dt "+
    			   " from( "+    
    			   " SELECT DISTINCT (c.vessel_no), c.vessel_name,(select min(b.bill_dt) from gn_th_invoice a,GN_TH_BILL b "+
                   " where a.TRANSACTION_NO = b.TRANSACTION_NO "+
                   " and c.vessel_no = a.vessel_no) bill_dt "+
                   " FROM vs_rpt_endr_h1_vw c, gn_th_invoice gn "+
                   " WHERE c.vessel_no = gn.vessel_no "+
                   " AND gn.agent_category = 'ST' "+
                   " AND gn.bill_no IS NOT NULL "+
                   " "+cond+" "+
                   " ) "+
                   " ORDER BY vessel_no DESC,bill_dt ";
    	
   		Query query = em.createNativeQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			EnorsementReportVwEBean rep = new EnorsementReportVwEBean();
			
			rep.setVessel_no(result[0].toString());
			rep.setVessel_name(result[1].toString());
			rep.setBill_endr_dt(ModelUtil.stringToDateYYYY(result[2].toString()));
			//rep.setBill_endr_dt_s(ModelUtil.dateYYYYToString((Date)result[2]));
			
			newList.add(rep);
		}

		return newList;
		
	}
    
    @Override
	public Object lookupVesselNoFwdingAncHours(Object obj) {
		String ZoneFiltr =obj.toString();
		String s="SELECT c.vessel_no ,c.vessel_name FROM VesselInfoViewEBean c "+
				 "	where nvl(c.zone_id, 'ZONE/1') ='"+ZoneFiltr+"' "+
				 "	order by c.vessel_no desc ";
   		Query query = em.createQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		ArrayList<VesselInfoViewEBean> newList=new ArrayList<VesselInfoViewEBean>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselInfoViewEBean rep = new VesselInfoViewEBean();
			
			rep.setVessel_no(result[0].toString());
			rep.setVessel_name(result[1].toString());
			
			newList.add(rep);
		}

		return newList;
		
		
	}
    
    @Override
	public Object lookupAgent(Object obj) {
		
		String s="SELECT UNIQUE c.actual_party_cd,c.party_nm FROM EnorsementReportVwEBean c";
   		Query query = em.createQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
		
	}

}
