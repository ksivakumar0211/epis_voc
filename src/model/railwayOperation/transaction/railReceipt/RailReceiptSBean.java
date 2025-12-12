/*********************************************************************
*
* File Name:				RailReceiptSBean.java
* Date of Creation:		    26-JUL-2011
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.railwayOperation.transaction.railReceipt;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.agent.master.registration.AgentRegistrationEBean;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.util.ModelUtil;


/**
 * Session Bean implementation class RailReceiptSBean
 */
@Stateless
public class RailReceiptSBean implements RailReceiptSBeanRemote, RailReceiptSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public RailReceiptSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			getAutoGenPKForSrlNo
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPKForSrlNo()
	{
		Query query = em
		.createQuery(" select (max(to_number(r.srl_no)))+1 from RailReceiptEBean r");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String maxPk="1"; // Default value; when no data in the Table.
		if(resultList.get(0) != null)
		{

			maxPk = resultList.get(0).toString();
		}
		
		return maxPk;
	}
	
	
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	RailReceiptEBean railReceiptEBean = (RailReceiptEBean) obj;
    	int total = 0;
		try {
			String srl = this.getAutoGenPKForSrlNo();
			
			railReceiptEBean.setSrl_no(srl);

			// Detail Starts
			
			if(railReceiptEBean.getWagonEBean() != null)
			{
				ArrayList wagon = (ArrayList)railReceiptEBean.getWagonEBean();
				for(int i=0;i<wagon.size();i++)
				{
					WagonEBean wagonEBean=(WagonEBean) wagon.get(i);
					if (wagonEBean.getChargeable_wt()==null || wagonEBean.getChargeable_wt().length() == 0){
						wagonEBean.setChargeable_wt("0");
					}
					total = total + Integer.parseInt(wagonEBean.getChargeable_wt());
					wagonEBean.setRr_no(railReceiptEBean.getRr_no());
					wagonEBean.setSrl_no(railReceiptEBean.getSrl_no());
					wagonEBean.setCreated_on(new Date());
					wagonEBean.setCreated_by(railReceiptEBean.getCreated_by());
				}
		
			}	
			railReceiptEBean.setTotal_chargeable_wt(String.valueOf(total));
			em.persist(railReceiptEBean);
			em.flush();
				

    } catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
		return null;
	}
    
  
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		RailReceiptEBean railReceiptEBean = (RailReceiptEBean) obj;
		int total = 0;
		try {
			if(railReceiptEBean.getWagonEBean() != null)
			{								
				ArrayList wagonList = (ArrayList)railReceiptEBean.getWagonEBean();
				
				for(int ctr = 0;wagonList != null && ctr < wagonList.size();ctr++)
				{
				
					WagonEBean wagonEBean = (WagonEBean)wagonList.get(ctr);
					if (wagonEBean.getChargeable_wt().length() == 0){
						wagonEBean.setChargeable_wt("0");
					}
						total = total + Integer.parseInt(wagonEBean.getChargeable_wt());
						wagonEBean.setRr_no(railReceiptEBean.getRr_no());
						wagonEBean.setSrl_no(railReceiptEBean.getSrl_no());
						wagonEBean.setCreated_on(new Date());
						wagonEBean.setCreated_by(railReceiptEBean.getCreated_by());
		         }
			}
			railReceiptEBean.setTotal_chargeable_wt(String.valueOf(total));
			em.merge(railReceiptEBean);
			em.flush();
			return new String[] { "success"};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
			}
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
   	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try {
			if(((String[])obj).length == 2)
			{
			RailReceiptEBean railReceiptEBean = em.find(RailReceiptEBean.class,new RailReceiptPK(((String[])obj)[0],((String[])obj)[1]));
				if(railReceiptEBean != null)
				{
				  em.remove(railReceiptEBean);
				
			}// end of outer most if-else block.
//				if(((String[])obj).length == 3)
//				{
//					WagonEBean wagonEBean = em.find(WagonEBean.class,new WagonPK(
//		                       ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
//				if(wagonEBean != null)
//				{
//					em.remove(wagonEBean);
//				}				
//			}// end of outer most if-else block.
			
			return new String[] { "success"};
			}
			else
				return new String[] { "err", obj.toString()};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}
	
	/*********************************************************************
	*
	* Method Name:			deleteWagon
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object deleteWagon(Object obj) {
		try{
			if(((String[])obj).length == 3)
				{
					WagonEBean wagonEBean = em.find(WagonEBean.class,new WagonPK(
		                       ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
				if(wagonEBean != null)
				{
					em.remove(wagonEBean);
				}				
			}
					return new String[] {"success"};
			
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		
		
		String[] pkValArry=(String[])obj;
		RailReceiptEBean railReceiptEBean = new RailReceiptEBean();
		railReceiptEBean = (RailReceiptEBean)em.find(RailReceiptEBean.class, new RailReceiptPK(pkValArry[0],pkValArry[1]));

		ModelUtil.loadData(railReceiptEBean.getWagonEBean());
		
		
		return railReceiptEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupOwingRailway
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/
	
	@Override
	public Object lookupOwingRailway(Object obj) {
		Query query = em.createQuery("SELECT o FROM OwingRailwayEBean o WHERE o.or_cd<>'NULL' ORDER BY o.or_desc ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupWagonType
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupWagonType(Object obj) {
		
		Query query = em.createQuery("SELECT r FROM WagonTypeEBean r WHERE r.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupAgent(Object obj) {
		
	/*	Query query = em.createQuery("SELECT r FROM AgentRegistrationEBean r WHERE r.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;*/
Query query = em.createNativeQuery("select B.AGENT_CATEGORY,A.AGENT_NM,A.PARTY_CD FROM PO_MH_AGENT A,PO_MD_AGENT_BANK B WHERE A.PARTY_CD=B.PARTY_CD AND  A.DEL_FLAG ='N' ORDER BY B.AGENT_CATEGORY,A.AGENT_NM ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			AgentRegistrationEBean agentRegistrationEBean=new AgentRegistrationEBean();		
			
			agentRegistrationEBean.setAgent_category(result[0].toString());
			agentRegistrationEBean.setAgent_nm(result[1].toString());
			agentRegistrationEBean.setParty_cd(result[2].toString());
			newList.add(agentRegistrationEBean);			
		}
			
		return newList;
	}
	
	
	@Override
	public String lookUPAgent(String[] params) {
	
		String s ="select a.agent_nm,a.party_cd,b.agent_category "+
											" from AgentRegistrationEBean a,AgentBankDetailsEBean b  "+
											" where a.party_cd=b.party_cd  "+
											" and  a.del_flag ='N'  "+
											" and  upper(a.agent_nm) like upper(:agent)  "+
											" order by b.agent_category,a.agent_nm ";
	
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	
 	/*********************************************************************
	*
	* Method Name:			lookupStation
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupStation(Object obj) {
		
		Query query = em.createQuery("SELECT r FROM RailwayStationEBean r WHERE r.stn_cd<>'NULL' ORDER BY r.stn_name ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	public String lookUPFromStation(String[] params) {
		
		String s ="select a.stn_name,a.stn_cd "+
											" from RailwayStationEBean a  "+
											" where a.stn_cd<>'NULL'  "+
											" and  a.del_flag ='N'  "+
											" and  upper(a.stn_name) like upper(:fromStation)  "+
											" order by a.stn_name,a.stn_cd ";
	
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	
	public String lookUPToStation(String[] params) {
		
		String s ="select a.stn_name,a.stn_cd "+
							" from RailwayStationEBean a  "+
							" where a.stn_cd<>'NULL'  "+
							" and  a.del_flag ='N'  "+
							" and  upper(a.stn_name) like upper(:toStation)  "+
							" order by a.stn_name,a.stn_cd ";

         return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpConsignee
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpConsignee(Object ob) {

		Query query = em.createQuery("SELECT consignee FROM AgentRegistrationEBean consignee where consignee.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpConsignor
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpConsignor(Object ob) {

		Query query = em.createQuery("SELECT consignor FROM AgentRegistrationEBean consignor where consignor.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoCode
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpCargoCode(Object ob) {

		String s="";
		
		if(ob.toString().equals(""))
		{
			s=("SELECT cargo FROM CargoEBean cargo where cargo.del_flag='N' ");
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s=("SELECT cargo FROM CargoEBean cargo  where cargo.del_flag='N' AND cargo.cargo_type_cd=?1 ");
			Query query = em.createQuery(s);
			query.setParameter(1, ob);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpCargoType(Object ob) {

		Query query = em.createQuery("SELECT cargoType FROM POScargoTypeEBean cargoType where cargoType.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpRakeNo
	* Date of Creation:		04-03-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				return Rake Number
	*
	********************************************************************/	
	
	@Override
	public Object lookUpRakeNo(Object ob) {

		/*Query query = em.createQuery("SELECT a from RakeGenerationHdrEBean a  WHERE  a.endr_bill_no is null  ") ;
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;*/
		 
         Query query = em.createNativeQuery("SELECT RAKE_NO,AGENT_NM,AGENT_CD,AGENT_CATEGORY FROM RO_RAKE_AGENT_ASS_VW ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<RakeGenerationHdrEBean> newList = new ArrayList<RakeGenerationHdrEBean>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			RakeGenerationHdrEBean rakeGenerationHdrEBean=new RakeGenerationHdrEBean();		
			
			rakeGenerationHdrEBean.setRake_no(result[0] ==null ?"": result[0].toString());
			rakeGenerationHdrEBean.setAgentNm(result[1] ==null ?"": result[1].toString());
			rakeGenerationHdrEBean.setAgent_cd(result[2] ==null ?"": result[2].toString());
			rakeGenerationHdrEBean.setAgent_category(result[3] ==null ?"": result[3].toString());
			newList.add(rakeGenerationHdrEBean);			
		}
			
		return newList;
		
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String rrNo = (String)ob[0];
		String rrDt_s = (String)ob[1];
		String rrRecvDt_s = (String)ob[2];
//		String handleAgent = (String)ob[3];
		String agent = (String)ob[3];
		String total_chargeable_wt = (String)ob[4];
		
		rrNo = "%" + (String)ob[0].toUpperCase() + "%";
		rrDt_s = "%" + (String)ob[1].toUpperCase() + "%";
		rrRecvDt_s  = "%" + (String)ob[2].toUpperCase() + "%";
//		handleAgent = "%" + (String)ob[3].toUpperCase() + "%";
		agent = "%" + (String)ob[3].toUpperCase() + "%";
		total_chargeable_wt = "%" + (String)ob[4].toUpperCase() + "%";
		
		Query query = null;
		String 	q = (" SELECT r.rr_no,r.rr_dt,r.rr_recv_dt,a.agent_nm,a.party_cd,r.total_chargeable_wt,r.srl_no "+ 
						" FROM RailReceiptEBean r,AgentRegistrationEBean a "+ 
						" WHERE UPPER(r.rr_no) LIKE ?1 "+
						" AND UPPER(TO_CHAR(r.rr_dt,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+
						" AND UPPER(TO_CHAR(r.rr_recv_dt,'dd-MM-yyyy HH24:mi')) LIKE ?3 "+
//						" AND UPPER(NVL(r.handle_agent_cd,' ')) LIKE ?4 "+
						" AND UPPER(a.agent_nm) LIKE ?4 "+
						" AND UPPER(NVL(r.total_chargeable_wt,'-99999')) LIKE ?5"+
						" AND r.agent_cd=a.party_cd "+
						" ORDER BY r.created_on DESC ");
		
		query = em.createQuery(q);	
		
		query.setParameter(1, rrNo);
		query.setParameter(2, rrDt_s);
		query.setParameter(3, rrRecvDt_s);
//		query.setParameter(4, handleAgent);
		query.setParameter(4, agent);
		query.setParameter(5, total_chargeable_wt);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<resultList.size();i++)
		{
			Object[] data=(Object[]) resultList.get(i);
			RailReceiptEBean d=new RailReceiptEBean();
			
			d.setRr_no(data[0].toString().toUpperCase());
			d.setRr_dt_s(ModelUtil.dateYYYYToString(((Date)data[1])));
			d.setRr_dt((Date)data[1]);
			d.setRr_recv_dt_s(ModelUtil.dateYYYYToString((Date)data[2]));
			d.setRr_recv_dt((Date)data[2]);
//			if(data[3]!=null)
//				d.setHandle_agent_cd(data[3].toString().toUpperCase());
			d.setAgentNm(data[3].toString().toUpperCase());
			d.setTotal_chargeable_wt(data[5].toString().toUpperCase());
			d.setSrl_no(data[6].toString().toUpperCase());
			newList.add(d);
		}
		
		return newList;
		
	}


	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		24-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }
	

	/*********************************************************************
	*
	* Method Name:			getLOV
	* Date of Creation:		26-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String, String
	* Outputs:				String
	* Purpose:				To get LOV
	*
	********************************************************************/		
	@Override
	public String getLOV(String lovName, String param){
		String result = null;
		String q =  " select  WAGON_NO,A.CARGO_CD,B.CARGO_CD_DESC,A.CARGO_TYPE_CD,CARGO_QUANTITY," +
					" CARGO_CONT_FLAG,CONT_NO1, CONT_NO2,CONT_SIZE1,CONT_SIZE2, " +
					" A.OR_CD,E.OR_DESC,A.WAGON_TYPE_CD,F.WAGON_TYPE_DESC,LOAD_EMP_FLAG,CONT1_LOAD_EMPTY_FLAG,CONT2_LOAD_EMPTY_FLAG " +
					" from  RO_TD_WAGON_PLACE_LOAD A,VS_M_CARGOMST B,VS_M_CARGOTYPE C,VS_M_UOM D,RO_M_OR_RAIL E,RO_M_WAGON_TYPE F " +
					" where A.CARGO_CD = B.CARGO_CD(+) " +
					" and   A.CARGO_TYPE_CD = C.CARGO_TYPE_CD(+) " +
					" and   A.UOM_CD = D.UOM_CD(+) " +
					" and   A.OR_CD = E.OR_CD(+) " +
					" and   A.WAGON_TYPE_CD = F.WAGON_TYPE_CD " +
					" and   RAKE_NO = :rake_no "+
					" UNION "+
					"  select  WAGON_NO,A.CARGO_CD,B.CARGO_CD_DESC,A.CARGO_TYPE_CD,CARGO_QUANTITY,  "+
					"  CARGO_CONT_FLAG,CONT_NO1, CONT_NO2,CONT_SIZE1,CONT_SIZE2, "+ 
					"  A.OR_CD,E.OR_DESC,A.WAGON_TYPE_CD,F.WAGON_TYPE_DESC,LOAD_EMP_FLAG,CONT1_LOAD_EMPTY_FLAG,CONT2_LOAD_EMPTY_FLAG  "+
					"  from  RO_TD_WAGON_PLACE_UNLOAD A,VS_M_CARGOMST B,VS_M_CARGOTYPE C,VS_M_UOM D,RO_M_OR_RAIL E,RO_M_WAGON_TYPE F   "+
					"  where A.CARGO_CD = B.CARGO_CD(+)  "+
					"  and   A.CARGO_TYPE_CD = C.CARGO_TYPE_CD(+)  "+
					"  and   A.UOM_CD = D.UOM_CD(+)  "+
					"  and   A.OR_CD = E.OR_CD(+)  "+
					"  and   A.WAGON_TYPE_CD = F.WAGON_TYPE_CD  "+
					"  and   RAKE_NO =  :rake_no  ";
		if(lovName.equals("DETAILS")){
			result = ModelUtil.getJSONString(em, q,"wagon_no,cargo_cd,cargoDesc,cargo_type,actual_cargo_qty,cargo_cont_flag,cont_no1,cont_no2,cont_size1,cont_size2,or_cd,orDesc,wagon_type,wagonType,load_empty_flag,cont1_load_empty_flag,cont2_load_empty_flag",param.split(","));
		}
		return result;
	}
	

}
