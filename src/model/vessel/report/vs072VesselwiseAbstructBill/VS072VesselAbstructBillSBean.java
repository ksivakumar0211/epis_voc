package model.vessel.report.vs072VesselwiseAbstructBill;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class VS072VesselAbstructBillSBean
 */
@Stateless
public class VS072VesselAbstructBillSBean implements VS072VesselAbstructBillSBeanRemote, VS072VesselAbstructBillSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public VS072VesselAbstructBillSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
	public Object lookupVesselNo(Object obj) {
		
		//String s="SELECT c FROM ContainerVesselInfoEBean c ORDER BY c.vessel_no";
    	
    	String sql = "SELECT DISTINCT VESSEL_NO,MT_MV||' '||VESSEL_NAME VESSEL_NAME "+
    				" FROM (SELECT A.VESSEL_NO,C.MT_MV,A.VESSEL_NAME "+
    				" FROM GN_TH_INVOICE A,GN_TH_BILL B,VS_VSINFO_ENDR_VW C "+
    				" WHERE SUBSTR(A.REF_ENDORSEMENT_NO,-3) IN ('PDE','PLE','BHE','ANE','POE','LGE','POE','TGE','WTE') "+
    				" AND A.VESSEL_NO = C.VESSEL_NO "+
    				" AND A.TRANSACTION_NO = B.TRANSACTION_NO "+
    				" AND NVL(A.REF_ACTUAL_TOT_AMT,0) > 0 ) "+
    				" ORDER BY VESSEL_NO DESC  ";
    	Query query = em.createNativeQuery(sql);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   		ArrayList<VesselAbstructBillDummyEBean> list = new ArrayList<VesselAbstructBillDummyEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			VesselAbstructBillDummyEBean abEBean = new VesselAbstructBillDummyEBean();
			abEBean=(VesselAbstructBillDummyEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name"},VesselAbstructBillDummyEBean.class.getName());

		    list.add(abEBean);
		}
		
		return list;
		//return resultList;
		
	}

}
