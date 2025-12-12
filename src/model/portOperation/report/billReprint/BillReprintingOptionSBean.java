package model.portOperation.report.billReprint;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class BillReprintingOptionSBean
 */
@Stateless
public class BillReprintingOptionSBean implements BillReprintingOptionSBeanRemote, BillReprintingOptionSBeanLocal {

	
	@PersistenceContext	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public BillReprintingOptionSBean() {
        // TODO Auto-generated constructor stub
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
	
	@Override
	public Object lookupBillNo(Object obj,String agentCd,String extIntFlg) {		
		
		/* Added by Soumita for Agent Filteration */
		String cond = "";
		
		 if(extIntFlg!=null && extIntFlg.equals("E") && agentCd!=null) {
			 cond = agentCd;
		 }
		 /* Adding Ends - Soumita */
		Query query = em
				//.createQuery(" SELECT b FROM BillReprintingOptionEBean b,  ");
				/*.createNativeQuery("select BILL_NO,BILL_DT from GN_TH_BILL_PRINT where BILL_NO in ( "+
							"select a.BILL_NO "+
							"from GN_TH_BILL a, GN_TH_INVOICE b "+
							"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
							"and b.AGENT_CUSTOMER_ID =NVL('',b.AGENT_CUSTOMER_ID) "+
							"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
							"then 'VSL' else substr(END_NO,-3) end= '"+obj+"'  "+
							"group by a.BILL_NO	) "+
							"ORDER BY BILL_DT DESC"	);*/
				/** query modified on 08.10.2013,as resolved for issue **/
				
				.createNativeQuery("select distinct BILL_NO,BILL_DT,VESSEL_NO, "+
						"(select AGENT_NM from po_mh_agent where party_cd=AGENT_CODE) agent_name "+
						"from GN_TH_BILL_PRINT where BILL_NO in ( "+
						"select a.BILL_NO "+
						"from GN_TH_BILL a, GN_TH_INVOICE b "+
						"where a.TRANSACTION_NO=b.TRANSACTION_NO "+
						"and b.AGENT_CUSTOMER_ID =NVL('"+cond+"',b.AGENT_CUSTOMER_ID) "+
						"and CASE when substr(END_NO,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
						"then 'VSL' else substr(END_NO,-3) end= '"+obj+"' "+
						"group by a.BILL_NO    ) "+
						"ORDER BY BILL_DT DESC" );
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			ArrayList<Object> newList=new ArrayList<Object>();
			
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				
				BillReprintingOptionEBean re=new BillReprintingOptionEBean();
				
				if(result[0] != null)
					re.setBill_no(result[0].toString());
				
				if(result[1] != null)
					re.setBill_dt_s(ModelUtil.dateYYYYToString((Date)result[1]));
				
				if(result[2] != null)
					re.setVesselNumber(result[2].toString());
				
				if(result[3] != null)
					re.setAgentName(result[3].toString());
				
				newList.add(re);
			}

			return newList;
		
	}
	
	@Override
	public String lookupAutoBillNo(String[] params) {		
		
		String str = params[3];
		String[] paramNew = {params[0],params[1]};		
		
		/** query modified on 08.10.2013,as resolved for issue **/
		/*String s = //"select bill_no,bill_no as bill_no_2 from BillReprintingOptionEBean r where bill_no in ( "+	//modified on 9/11 as subhabrata da instructed
				"select distinct r.bill_no,to_char(r.bill_dt,'dd-mm-rrrr') r.bill_dt,r.vessel_no, a.agent_nm " +
				" from BillReprintingOptionEBean r,AgentRegistrationEBean a where r.bill_no in ( "+
					"select a.bill_no "+
					"from BillGenEBean a, CounterPaymentEBean b "+
					"where a.transaction_no = b.transaction_no "+
					"and b.agent_customer_id =NVL('',b.agent_customer_id) "+
					"and CASE when substr(end_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					//"then 'VSL' else substr(end_no,-3) end= '"+str+"'  "+
					"then 'VSL' else substr(end_no,-3) end like UPPER(:type)  "+
					"group by a.bill_no	) " +
					"And a.party_cd = r.agent_code  " +
					"And UPPER(r.bill_no) like UPPER(:bill) "+
					"ORDER BY bill_dt DESC"	;*/
		
		/** query modified on 08.11.2013,as 'distinct' has been added **/
		String s = "select distinct r.bill_no,to_char(r.bill_dt,'dd-mm-rrrr') bill_dt,r.vessel_no, a.agent_nm " +
				" from GN_TH_BILL_PRINT r,po_mh_agent a where r.bill_no in ( "+
					"select a.bill_no "+
					"from GN_TH_BILL a, GN_TH_INVOICE b "+
					"where a.transaction_no = b.transaction_no "+
					"and b.agent_customer_id =NVL('',b.agent_customer_id) "+
					"and CASE when substr(end_no,-3) in ('PDE','PLE','BHE','ANE','LGE','POE','TGE','WTE') "+
					//"then 'VSL' else substr(end_no,-3) end= '"+str+"'  "+
					"then 'VSL' else substr(end_no,-3) end like UPPER(:type)  "+
					"group by a.bill_no	) " +
					"And a.party_cd = r.agent_code  " +
					"And UPPER(r.bill_no) like UPPER(:bill) "+
					"ORDER BY bill_dt DESC"	;
		
		System.out.println("Bill No. Reprint- "+s);
		//String k = ModelUtil.getAutoCompleteLOV(em,s,params);
		String k = ModelUtil.getAutoCompleteLOVNative(em,s,params);
		return k.toString();
		
	}
	
	@Override
	public Object lookupChargesType(Object obj) {		
		
		Query query = em
				.createQuery(" SELECT r FROM ReportTypeViewEBean r where r.type_cd != 'VSL' ");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;
		
	}
	@Override
	public String lookUpAutoChargesType(String[] params) {

		String s="SELECT r.bill_type,r.type_cd " +
				" FROM ReportTypeViewEBean r" +
				" Where Upper(r.bill_type) like UPPER(:bill)" +
				" And r.type_cd != 'VSL' ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
	//Not Required.
	@Override
	public String billExist(String bill){
		
		Query q = em.createNativeQuery("Select BILL_NO from GN_TH_BILL_PRINT where BILL_NO = '"+bill+"' ");
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) q.getResultList();
		
		if(result.size()>0) return result.get(0).toString();
		else return "";
		
	}

}
