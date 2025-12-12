package model.vessel.transaction.backLoading;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.agent.master.registration.AgentRegistrationEBean;
import model.portOperation.master.cargo.CargoEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.country.CountryEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.transaction.miscellaneousEndorsement.MiscellaneousEndorsementEBean;

/**
 * Session Bean implementation class VesselBerthManagementSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class BackLoadingSBean implements BackLoadingSBeanLocal,BackLoadingSBeanRemote{
	
	/**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	//ModelUtil modelUtil = new ModelUtil();
   
	public BackLoadingSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		BackLoadingEBean backLoadingEBean=(BackLoadingEBean)obj;
		
		try {
			userTransaction.begin();
			String sql="select max(sl_no) from VS_T_BACK_LOADING";
				Query querySrlNo= em.createNativeQuery(sql);
				ArrayList<Object> resultListSlNo= (ArrayList<Object>) querySrlNo.getResultList();
				if(resultListSlNo==null||resultListSlNo.size()==0||resultListSlNo.get(0)==null||resultListSlNo.get(0).equals(""))	
	    		{
					backLoadingEBean.setSl_no("1");
	    		}
	    		else{
	    			   String slno= resultListSlNo.get(0).toString();
	    			   int var = Integer.parseInt(slno) +1;
	    			   slno =Integer.toString(var);
	    			   backLoadingEBean.setSl_no(slno);
	    		    }
			em.persist(backLoadingEBean);
			em.flush();
			userTransaction.commit();
			return new String[] { "success",backLoadingEBean.getSl_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
   			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
   			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	 /*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		26-JUL-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To edit a record in DataBase.
		*
		********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		BackLoadingEBean backLoadingEBean=(BackLoadingEBean)obj;
		
		try {
			userTransaction.commit();
			em.merge(backLoadingEBean);
			em.flush();
			userTransaction.commit();
			return new String[] { "success",backLoadingEBean.getSl_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
   			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		26-JUL-2011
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
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		BackLoadingEBean backLoadingEBean=new BackLoadingEBean();
		backLoadingEBean = em.find(BackLoadingEBean.class,(String) obj);
					
		return backLoadingEBean;
		
	}

	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object lookUpVesselNumber(Object obj) {
		// TODO Auto-generated method stub
		String zonefiltr=obj.toString();
		
		String s=("SELECT distinct v.vessel_no,v.vessel_name,v.calinv_vcn,v.mt_mv,v.party_cd,a.agent_nm "+
	             " FROM VesselInfoViewEBean v, AgentRegistrationEBean a" +
	             " WHERE v.party_cd=a.party_cd AND nvl(v.zone_id,'ZONE/1')='"+zonefiltr+"' order by v.vessel_no desc ");
		
		Query query = em.createQuery(s);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			BackLoadingEBean bean = new BackLoadingEBean();

			bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name","vcn","mv_mt_flag","party_cd","agent_nm"},BackLoadingEBean.class.getName());

			list.add(bean);
		}
		
		return list;
	}
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate show page
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		String[] ob = (String[])obj;
		String vesselNo= (String)ob[0];
		String vesselNm= (String)ob[1];
		String imp_exp_trns_flg= (String)ob[2];
		String pcs_cargo_desc= (String)ob[3];
		String tot_car_tonn= (String)ob[4];
		String sv_agent_name= (String)ob[5];
		String cargo_dest_nm= (String)ob[6];
		String selectedZoneID= (String)ob[7];
		
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm  = "%" + (String)ob[1].toUpperCase() + "%";
		imp_exp_trns_flg  = "%" + (String)ob[2].toUpperCase() + "%";
		pcs_cargo_desc  = "%" + (String)ob[3].toUpperCase() + "%";
		tot_car_tonn  = "%" + (String)ob[4].toUpperCase() + "%";
		sv_agent_name  = "%" + (String)ob[5].toUpperCase() + "%";
		cargo_dest_nm  = "%" + (String)ob[6].toUpperCase() + "%";
		
		
		
		
		
		
		Query query = null;
		
		String 	q = ("SELECT v.vessel_no,v.vessel_name,bl.imp_exp_trns_flg,c.cargo_cd_desc,bl.tot_car_tonn,a.agent_nm,b.port_nm "+
					 " FROM BackLoadingEBean bl,VesselInfoViewEBean v,CargoEBean c,AgentRegistrationEBean a,PortEBean b "+
					 " WHERE UPPER(v.vessel_no) LIKE ?1 "+
					 " AND UPPER(v.vessel_name) LIKE ?2 "+
					 " AND UPPER(DECODE(bl.imp_exp_trns_flg,'I','Import','E','Export','T','Transhipment')) LIKE ?3 "+
					 " AND UPPER(c.cargo_cd_desc) LIKE ?4 "+
					 " AND UPPER(bl.tot_car_tonn) LIKE ?5 "+
					 " AND UPPER(a.agent_nm) LIKE ?6 "+
					 " AND UPPER(b.port_nm) LIKE ?7 "+ 
					 " AND bl.vcn = v.calinv_vcn "+
					 " AND bl.party_cd = a.party_cd "+
					 " AND bl.pcs_cargo_cd = c.pcs_cargo_cd "+
					 " AND bl.cargo_dest = b.port_cd "+
					 " AND nvl(bl.zone_id,'ZONE/1') = ?8 "+
					 " ORDER BY v.vessel_no desc ");
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, imp_exp_trns_flg);
			query.setParameter(4, pcs_cargo_desc);
			query.setParameter(5, tot_car_tonn);
			query.setParameter(6, sv_agent_name);
			query.setParameter(7, cargo_dest_nm);
			query.setParameter(8, selectedZoneID);
			
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
        ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			BackLoadingEBean bean = new BackLoadingEBean();

			bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name","imp_exp_trns_flg","pcs_cargo_desc","tot_car_tonn","sv_agent_name","cargo_dest_nm"},BackLoadingEBean.class.getName());
            String flag=bean.getImp_exp_trns_flg();
            if(flag.equals("I"))
            {
            	bean.setImp_exp_trns_flg("Import");
            }else 
            	if(flag.equals("E"))
            	{
            		bean.setImp_exp_trns_flg("Export");
            	}else
            		if(flag.equals("T"))
            		{
            			bean.setImp_exp_trns_flg("Transhipment");
            		}
            	
			list.add(bean);
		}
		
		return list;
	
	}

	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object lookUpAgent(Object obj) {
		// TODO Auto-generated method stub
		
         String s=(" Select distinct a.PARTY_CD, AGENT_NM from PO_MH_AGENT a, PO_MD_AGENT_BANK b, PO_T_CALINV_PCS  c "+
        		   " where a.PARTY_CD = b.PARTY_CD and c.AGENT_CODE = a.PARTY_CD and c.AGENT_CODE = b.PARTY_CD "+
                   " and b.AGENT_CATEGORY = 'ST' and c.CALINV_VCN = (select vw.CALINV_VCN from VS_VSINFO_VW vw where vw.VESSEL_NO = '"+obj.toString()+"') "+
                   " order by a.PARTY_CD");
		
		Query query = em.createNativeQuery(s);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			BackLoadingEBean bean = new BackLoadingEBean();

			bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"party_cd","agent_nm"},BackLoadingEBean.class.getName());

			list.add(bean);
		}
		
		return list;
		
	}
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object lookUpCargo(Object obj) {
		// TODO Auto-generated method stub
		 String s=("select a.PCS_CARGO_CD, a.CARGO_CD_DESC from VS_M_CARGOMST a where a.DEL_FLAG ='N' order by a.CARGO_CD_DESC  ");
			
			Query query = em.createNativeQuery(s);
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			
			ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
			
			for(int i=0;i<resultList.size();i++){
				
				BackLoadingEBean bean = new BackLoadingEBean();

				bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"pcs_cargo_cd","pcs_cargo_desc"},BackLoadingEBean.class.getName());

				list.add(bean);
			}
			
			return list;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpSVAgent
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object lookUpSVAgent(Object obj) {
		// TODO Auto-generated method stub
		 String s=("Select a.PARTY_CD, AGENT_NM from PO_MH_AGENT a, PO_MD_AGENT_BANK b where a.PARTY_CD = b.PARTY_CD and b.AGENT_CATEGORY = 'SV' and a.DEL_FLAG='N' order by AGENT_NM ");
			
			Query query = em.createNativeQuery(s);
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			
			ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
			
			for(int i=0;i<resultList.size();i++){
				
				BackLoadingEBean bean = new BackLoadingEBean();

				bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"sv_agent_cd","sv_agent_name"},BackLoadingEBean.class.getName());

				list.add(bean);
			}
			
			return list;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpCargoOriginCountry
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object lookUpCargoOriginCountry(Object obj) {
		// TODO Auto-generated method stub
		    String s=("Select MAN_COUNTRY_CD, COUNTRY_NAME from VS_M_COUNTRY where DEL_FLAG ='N' order by COUNTRY_NAME");
			
			Query query = em.createNativeQuery(s);
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			
			ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
			
			for(int i=0;i<resultList.size();i++){
				
				BackLoadingEBean bean = new BackLoadingEBean();

				bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"origin_country_cd","origin_Country_nm"},BackLoadingEBean.class.getName());

				list.add(bean);
			}
			
			return list;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpTranshipment
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public String lookUpTranshipment(Map<?,?> param) {
		// TODO Auto-generated method stub
//		 String s=(" Select PORT_NM , MAN_PORT_CD from VS_M_PORT where DEL_FLAG = 'N' order by PORT_NM");
//			
//			Query query = em.createNativeQuery(s);
//			
//			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//			
//			
//			ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
//			
//			for(int i=0;i<resultList.size();i++){
//				
//				BackLoadingEBean bean = new BackLoadingEBean();
//
//				bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"trans_port_nm","trans_port_cd"},BackLoadingEBean.class.getName());
//
//				list.add(bean);
//			}
//			
//			return list;
		
		
		
			String sql = 
			"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C " +
			//"WHERE ( UPPER(T.MAN_PORT_CD||T.PORT_NM||C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
			"WHERE ( UPPER(T.MAN_PORT_CD) LIKE UPPER(:sl_txt) OR UPPER(T.PORT_NM) LIKE UPPER(:sl_txt) OR UPPER(C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
			"AND  T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
			return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0");
		
		
	}
	/*********************************************************************
	*
	* Method Name:			LookUpTranshipment
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public String LookUpTranshipment(String[] params) {
		
		String s="";
		
		s="SELECT p.port_nm,p.man_port_cd FROM PortEBean p WHERE p.del_flag='N' AND  UPPER(p.port_nm) like UPPER(?1) ORDER BY p.port_nm ASC";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	/*********************************************************************
	*
	* Method Name:			lookUpCargoDestination
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public String lookUpCargoDestination(Map<?,?> param) {
		// TODO Auto-generated method stub
//		 String s=("Select PORT_NM, MAN_PORT_CD from VS_M_PORT where DEL_FLAG = 'N' ORDER BY PORT_NM");
//			
//			Query query = em.createNativeQuery(s);
//			
//			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//			
//			
//			ArrayList<BackLoadingEBean> list = new ArrayList<BackLoadingEBean>();
//			
//			for(int i=0;i<resultList.size();i++){
//				
//				BackLoadingEBean bean = new BackLoadingEBean();
//
//				bean=(BackLoadingEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"cargo_dest_nm","cargo_dest"},BackLoadingEBean.class.getName());
//
//				list.add(bean);
//			}
//			
//			return list;
		
		String sql = 
				"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C " +
				//"WHERE ( UPPER(T.MAN_PORT_CD||T.PORT_NM||C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
				"WHERE ( UPPER(T.MAN_PORT_CD) LIKE UPPER(:sl_txt) OR UPPER(T.PORT_NM) LIKE UPPER(:sl_txt) OR UPPER(C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
				"AND  T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
				return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0");
	}
	
	/*********************************************************************
	*
	* Method Name:			LookUpCargoDestination
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public String LookUpCargoDestination(String[] params) {
		
		String s="";
		
		s="SELECT p.port_nm,p.man_port_cd FROM PortEBean p WHERE p.del_flag='N' AND  UPPER(p.port_nm) like UPPER(?1) ORDER BY p.port_nm ASC";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

	/*********************************************************************
	*
	* Method Name:			allTransientfieldValue
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/
	@Override
	public Object allTransientfieldValue(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] param =(Object[])obj;
		String vcn=param[0].toString();
		String sv_agent_cd=param[1].toString();
		String party_cd=param[2].toString();
		String pcs_cargo_cd=param[3].toString();
		String origin_country_cd=param[4].toString();
		String trans_port_cd=param[5].toString();
		String cargo_dest=param[6].toString();
		
		//============== Start: vesselNo,VesselName,mv/mt flag ============================================
		   VesselInfoViewEBean vsslVwBean=new VesselInfoViewEBean();
		   vsslVwBean = em.find(VesselInfoViewEBean.class, vcn);
		   String vessel_no=vsslVwBean.getVessel_no();
		   String vessel_name=vsslVwBean.getVessel_name();
			String mv_mt_flag=vsslVwBean.getMt_mv();
		//============== End ==============================================================================
		
		//============== Start: cargo_dest_nm =============================================================
		   PortEBean portEBean=new PortEBean();
		   portEBean = em.find(PortEBean.class, cargo_dest);
		   String cargo_dest_nm=portEBean.getPort_nm();
		//============== End ==============================================================================
		
		//============== Start: trans_port_nm =============================================================
		   PortEBean prtEBean=new PortEBean();
		   prtEBean = em.find(PortEBean.class, trans_port_cd);
		   String trans_port_nm =prtEBean.getPort_nm();
		//============== End ==============================================================================
		
		//============== Start: origin_Country_nm =============================================================
		   CountryEBean countryEBean=new CountryEBean();
		   countryEBean = em.find(CountryEBean.class, origin_country_cd);
		   String origin_Country_nm =countryEBean.getCountry_name();
		//============== End ==============================================================================
		
		//============== Start: agent_nm =============================================================
		   AgentRegistrationEBean agntEBean=new AgentRegistrationEBean();
		   agntEBean = em.find(AgentRegistrationEBean.class, party_cd);
		   String agent_nm =agntEBean.getAgent_nm();
		
		//============== End ==============================================================================
		
		//============== Start: pcs_cargo_desc =============================================================
		   CargoEBean cargoEBean=new CargoEBean();
		   cargoEBean = em.find(CargoEBean.class, pcs_cargo_cd);
		   String pcs_cargo_desc=cargoEBean.getCargo_cd_desc();
		//============== End ==============================================================================
		
		//============== Start: sv_agent_name =============================================================
		  AgentRegistrationEBean agentEBean=new AgentRegistrationEBean();
		  agentEBean = em.find(AgentRegistrationEBean.class, sv_agent_cd);
		  String sv_agent_name=agentEBean.getAgent_nm();
		//============== End ==============================================================================
	
		return new String[] {sv_agent_name,pcs_cargo_desc,agent_nm,origin_Country_nm,trans_port_nm,cargo_dest_nm,vessel_no,vessel_name,mv_mt_flag};
	}
	

}
