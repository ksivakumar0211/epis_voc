package model.portOperation.application.beApplication;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class BEApplicationSBean
 */
@Stateless

public class BEApplicationSBean implements BEApplicationSBeanLocal,BEApplicationSBeanRemote{

	
	
	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
	
    /**
     * Default constructor. 
     */
    public BEApplicationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		14-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
    
    public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		
    	BEApplicationHdrEBean beApplicationEBean = (BEApplicationHdrEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
			/*String docNumber = ModelUtil.getMaxValPK("PO_TH_CHPOI09_BE_SUB_PCS","CHPOI09_DOCUMENT_NUMBER","BE/",10);
			String amndNumber = ModelUtil.getMaxValPK("PO_TH_CHPOI09_BE_SUB_PCS","CHPOI09_AMENDMENT_NUMBER","",3);*/
			String docNumber = ModelUtil.getKeyGenXML("CHPOI09","10","0");
			
			beApplicationEBean.setChpoi09_document_number(docNumber);
			beApplicationEBean.setChpoi09_amendment_number("0");  //modified on 04.12.2012 as instructed by Subhabrata da.
			beApplicationEBean.setMessage_type("F");
			beApplicationEBean.setBe_closure("N");
			beApplicationEBean.setBe_activity("N");
			
			//Records of Cargo Detail Tab will be inserted into DB
			
			//BEApplicationCargoDetailEBean detailEBeanForIgm = new BEApplicationCargoDetailEBean();
			//detailEBeanForIgm.setIgm_no(beApplicationEBean.getIgm_no());
			
			if(beApplicationEBean.getBeApplicationDtl() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)beApplicationEBean.getBeApplicationDtl();
				
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					BEApplicationCargoDetailEBean detailEBean = (BEApplicationCargoDetailEBean)detailList.get(ctr);
	
					String itemSrlNo = Integer.toString(ctr + 1);
					detailEBean.setChpoi09_document_number(beApplicationEBean.getChpoi09_document_number());
					detailEBean.setChpoi09_amendment_number(beApplicationEBean.getChpoi09_amendment_number());
					detailEBean.setChpoi09_item_srl_no(itemSrlNo);
					detailEBean.setMessage_type("F");
					detailEBean.setCustom_house_code(beApplicationEBean.getCustom_house_code());
					detailEBean.setIgm_no(beApplicationEBean.getIgm_no());
					detailEBean.setIgm_date(beApplicationEBean.getIgm_date());
					detailEBean.setLine_no(beApplicationEBean.getLine_no());
					detailEBean.setSub_line_no(beApplicationEBean.getSub_line_no());
					detailEBean.setBl_no(beApplicationEBean.getBl_no());
					detailEBean.setBl_date(beApplicationEBean.getBl_date());
					detailEBean.setCif_value(beApplicationEBean.getCif_value());
					detailEBean.setCreated_by(beApplicationEBean.getCreated_by());
					detailEBean.setCreated_on(beApplicationEBean.getCreated_on());
				}
			}
			
			
			//Records of Container Detail Tab will be inserted into DB
			
			if(beApplicationEBean.getBeApplicationContainerDtl() != null)
			{
				ArrayList detailList = (ArrayList)beApplicationEBean.getBeApplicationContainerDtl();
				
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					BEApplicationContainerDetailEBean detailConEBean = (BEApplicationContainerDetailEBean)detailList.get(ctr);
	
					String contSrlNo = Integer.toString(ctr + 1);
					detailConEBean.setChpoi09_document_number(beApplicationEBean.getChpoi09_document_number());
					detailConEBean.setChpoi09_amendment_number(beApplicationEBean.getChpoi09_amendment_number());
					detailConEBean.setChpoi09_cont_srl_no(contSrlNo);
					detailConEBean.setMessage_type("F");
					detailConEBean.setCustom_house_code(beApplicationEBean.getCustom_house_code());
					detailConEBean.setIgm_no(beApplicationEBean.getIgm_no());
					detailConEBean.setIgm_date(beApplicationEBean.getIgm_date());
					detailConEBean.setLine_no(beApplicationEBean.getLine_no());
					detailConEBean.setSub_line_no(beApplicationEBean.getSub_line_no());
					detailConEBean.setBl_no(beApplicationEBean.getBl_no());
					detailConEBean.setBl_date(beApplicationEBean.getBl_date());
					detailConEBean.setDoc_type(beApplicationEBean.getDoc_type());
					detailConEBean.setCreated_by(beApplicationEBean.getCreated_by());
					detailConEBean.setCreated_on(beApplicationEBean.getCreated_on());
				}
			}
			
			em.persist(beApplicationEBean);
			em.flush();
			return new String[] { "success",beApplicationEBean.getChpoi09_document_number()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
    
    /*********************************************************************
	*
	* Method Name:			getBEDetailItemNo
	* Date of Creation:		14-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	********************************************************************/
    
    
    private int getBEDetailItemNo(String docNo,String amndNo)
	{
		String s="SELECT MAX(conv.chpoi09_item_srl_no) " +
				"FROM BEApplicationCargoDetailEBean conv " +
				"WHERE conv.chpoi09_document_number=?1 " +
				"AND conv.chpoi09_amendment_number=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNo);
		query.setParameter(2, amndNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo=0;
	
		if(max.get(0)!=null)
		{
			maxItemNo = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxItemNo;
	}
	
	private int getBEDetailSerialNumber(String docNo,String amndNo)
	{
		String s="SELECT MAX(cont.chpoi09_cont_srl_no) " +
				"FROM BEApplicationContainerDetailEBean cont " +
				"WHERE cont.chpoi09_document_number=?1 " +
				"AND cont.chpoi09_amendment_number=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNo);
		query.setParameter(2, amndNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxContSrlNo=0;
		if(max.get(0)!=null)
		{
			maxContSrlNo = Integer.parseInt(max.get(0).toString());
		} 
		
		return maxContSrlNo;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		04-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		BEApplicationHdrEBean beApplicationEBean = (BEApplicationHdrEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
			String docNo = beApplicationEBean.getChpoi09_document_number();
			String amndNo = beApplicationEBean.getChpoi09_amendment_number();
			//String igm = beApplicationEBean.getIgm_no();
			
			if(beApplicationEBean.getMessage_type() == null || beApplicationEBean.getMessage_type() != "F")
			{
				beApplicationEBean.setMessage_type("F");
			}			
			
			//Records of Cargo Detail Tab will be modified into DB
			ArrayList detailList = (ArrayList)beApplicationEBean.getBeApplicationDtl();
			
			if(detailList != null)
			{
				int itemNo = this.getBEDetailItemNo(docNo, amndNo);
			
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{					
					BEApplicationCargoDetailEBean detailEBean = (BEApplicationCargoDetailEBean)detailList.get(ctr);
					
					if((detailEBean.getChpoi09_document_number() == null || detailEBean.getChpoi09_document_number().equals(""))
							&& (detailEBean.getChpoi09_amendment_number() == null || detailEBean.getChpoi09_amendment_number().equals(""))
							||(detailEBean.getCustom_house_code()!=null && detailEBean.getCustom_house_code().length()<=0)
							|| (detailEBean.getIgm_no()!=null && detailEBean.getIgm_no().length()<=0)
							|| (detailEBean.getIgm_date_s()!=null && detailEBean.getIgm_date_s().length()<=0)
							|| (detailEBean.getLine_no()!=null && detailEBean.getLine_no().length()<=0)
							|| (detailEBean.getSub_line_no()!=null && detailEBean.getSub_line_no().length()<=0)
							|| (detailEBean.getBl_no()!=null && detailEBean.getBl_no().length()<=0)
							|| (detailEBean.getBl_date_s()!=null && detailEBean.getBl_date_s().length()<=0)
							|| (detailEBean.getCif_value()!=null && detailEBean.getCif_value().length()<=0))
					{					
						detailEBean.setChpoi09_document_number(docNo);
						detailEBean.setChpoi09_amendment_number(amndNo);
						detailEBean.setChpoi09_item_srl_no(Integer.toString((++itemNo)));
						detailEBean.setMessage_type("F");
						//detailEBean.setIgm_no(igm);
						detailEBean.setCustom_house_code(beApplicationEBean.getCustom_house_code());
						detailEBean.setIgm_no(beApplicationEBean.getIgm_no());
						detailEBean.setIgm_date(beApplicationEBean.getIgm_date());
						detailEBean.setLine_no(beApplicationEBean.getLine_no());
						detailEBean.setSub_line_no(beApplicationEBean.getSub_line_no());
						detailEBean.setBl_no(beApplicationEBean.getBl_no());
						detailEBean.setBl_date(beApplicationEBean.getBl_date());
						detailEBean.setCif_value(beApplicationEBean.getCif_value());
						
						/*if(BEApplicationCargoDetailEBean.ge != null && BEApplicationCargoDetailEBean.getUser_id().length() <= 0)
						{//If New Zone Added
							BEApplicationCargoDetailEBean.setUser_id(userEBean.getUser_id());
						}*/
					}
				}// end of for loop.
			}// end of if block.
			
			//Records of Container Detail Tab will be modified into DB
			ArrayList detaiContainerlList = (ArrayList)beApplicationEBean.getBeApplicationContainerDtl();
			if(detaiContainerlList != null)
			{
				int contNo = this.getBEDetailSerialNumber(docNo, amndNo);
			
				for(int ctr = 0;detaiContainerlList !=null && ctr < detaiContainerlList.size();ctr++)
				{					
					BEApplicationContainerDetailEBean detailEBean = (BEApplicationContainerDetailEBean)detaiContainerlList.get(ctr);
					
					if((detailEBean.getChpoi09_document_number() == null || detailEBean.getChpoi09_document_number().equals(""))
							&& (detailEBean.getChpoi09_amendment_number() == null || detailEBean.getChpoi09_amendment_number().equals(""))
							|| (detailEBean.getCustom_house_code()!=null && detailEBean.getCustom_house_code().length()<=0)
							|| (detailEBean.getIgm_no()!=null && detailEBean.getIgm_no().length()<=0)
							|| (detailEBean.getIgm_date_s()!=null && detailEBean.getIgm_date_s().length()<=0)
							|| (detailEBean.getLine_no()!=null && detailEBean.getLine_no().length()<=0)
							|| (detailEBean.getSub_line_no()!=null && detailEBean.getSub_line_no().length()<=0)
							|| (detailEBean.getBl_no()!=null && detailEBean.getBl_no().length()<=0)
							|| (detailEBean.getBl_date_s()!=null && detailEBean.getBl_date_s().length()<=0)
							|| (detailEBean.getDoc_type()!=null && detailEBean.getDoc_type().length()<=0)) 
							
					{					
						detailEBean.setChpoi09_document_number(docNo);
						detailEBean.setChpoi09_amendment_number(amndNo);
						detailEBean.setChpoi09_cont_srl_no(Integer.toString((++contNo)));
						detailEBean.setMessage_type("F");
						//detailEBean.setIgm_no(igm);
						detailEBean.setCustom_house_code(beApplicationEBean.getCustom_house_code());
						detailEBean.setIgm_no(beApplicationEBean.getIgm_no());
						detailEBean.setIgm_date(beApplicationEBean.getIgm_date());
						detailEBean.setLine_no(beApplicationEBean.getLine_no());
						detailEBean.setSub_line_no(beApplicationEBean.getSub_line_no());
						detailEBean.setBl_no(beApplicationEBean.getBl_no());
						detailEBean.setBl_date(beApplicationEBean.getBl_date());
						detailEBean.setDoc_type(beApplicationEBean.getDoc_type());
						
					}
				}// end of for loop.
			}// end of if block.
			
			em.merge(beApplicationEBean);
			em.flush();

			return new String[] { "success", docNo};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	
	
	
	public Object delete(Object obj) {
		try{
		String[] pk=(String[]) obj;
		BEApplicationHdrEBean beAppEBean=
				(BEApplicationHdrEBean) em.find(BEApplicationHdrEBean.class, 
						new BEApplicationHdrPK(pk[0],pk[1]));
		em.remove(beAppEBean);
		return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	/*------ Delete for Cargo Details -------*/
	public Object deleteBEApplicationDtl(Object ob) {
		try{
			String[] pk=(String[]) ob;
			BEApplicationCargoDetailEBean beAppDtl=
					(BEApplicationCargoDetailEBean) em.find(BEApplicationCargoDetailEBean.class, 
							new BEApplicationCargoDetailPK(pk[0],pk[1],pk[2]));
			em.remove(beAppDtl);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	
	/*------ Delete for Container Details -------*/
	
	public Object deleteBEApplicationContainerDtl(Object ob) {
		try{
			String[] pk=(String[]) ob;
			BEApplicationContainerDetailEBean beAppConDtl=
					(BEApplicationContainerDetailEBean) em.find(BEApplicationContainerDetailEBean.class, 
							new BEApplicationContainerPK(pk[0],pk[1],pk[2]));
			em.remove(beAppConDtl);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
    
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String user = (String)ob[0];
		Query query = em
				.createQuery(" SELECT b FROM BEApplicationHdrEBean b"
						+ " WHERE b.created_by = ?1 "
						+ " ORDER BY b.created_on DESC");
		query.setParameter(1, user);
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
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
		
		String igmNo = "%" + (String)ob[0].toUpperCase() + "%";
		String igmDate = "%" + (String)ob[1] + "%";		
		String lineNo = "%" + (String)ob[2].toUpperCase() + "%";	
		String subLineNo = "%" + (String)ob[3].toUpperCase() + "%";
		String blNo = "%" + (String)ob[4] + "%";
		String blDate= "%" + (String)ob[5] + "%";
		String statusFlag = "%" + (String)ob[6] + "%";
		String zoneId=ob[8].toString();
		
		
		String queryStr = " SELECT b FROM BEApplicationHdrEBean b "
						+ " WHERE NVL(UPPER(b.igm_no),' ') LIKE ?1 "
						+ " AND NVL(TO_CHAR(b.igm_date,'DD-MM-YYYY'),' ') LIKE ?2 "
						+ " AND NVL(UPPER(b.line_no),' ') LIKE ?3 "
						+ " AND NVL(UPPER(b.sub_line_no),' ') LIKE ?4 "
						+ " AND NVL(TO_CHAR(b.bl_no),' ') LIKE ?5 "
						+ " AND NVL(TO_CHAR(b.bl_date,'DD-MM-YYYY'),' ') LIKE ?6 "
						+ " AND NVL(UPPER(DECODE(b.status_flag,'D','Draft','S','Submit')),' ') LIKE ?7 "
						+ " AND b.zone_id=NVL('"+zoneId+"','ZONE/1')"
						+ " ORDER BY b.created_on DESC";
		
		
		/*String queryStr = this.getQuery("80", "EQL");*/
		
		Query query = em
				.createQuery(queryStr);
			
		query.setParameter(1, igmNo);
		query.setParameter(2, igmDate);
		query.setParameter(3, lineNo);
		query.setParameter(4, subLineNo);
		query.setParameter(5, blNo);
		query.setParameter(6, blDate);
		query.setParameter(7, statusFlag);
		
		/*query.setParameter(7, "Y");*/
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		System.out.println(resultList);

		return resultList;
	}
    
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	
	/*public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		String[] pkValArry=(String[])obj;
		
		BEApplicationHdrEBean beAppEBean = new BEApplicationHdrEBean();
		beAppEBean = em.find(BEApplicationHdrEBean.class, new BEApplicationHdrPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(beAppEBean.getBEApplicationDtl());		
				
		return beAppEBean;
	}*/
	
	public Object getByPK(Object obj) 
	{
		String[] pk=(String[]) obj;
		BEApplicationHdrEBean beAppEBean=
				(BEApplicationHdrEBean) em.find(BEApplicationHdrEBean.class, 
						new BEApplicationHdrPK(pk[0],pk[1]));
		ModelUtil.loadData(beAppEBean.getBeApplicationDtl());
		ModelUtil.loadData(beAppEBean.getBeApplicationContainerDtl());
		
		/*for(int ctr = 0;beAppEBean.getBeApplicationContainerDtl() !=null && ctr < beAppEBean.getBeApplicationContainerDtl().size();ctr++)
		{
			ModelUtil.loadData(((BEApplicationContainerDetailEBean)beAppEBean.getBeApplicationContainerDtl().get(ctr)).getContainerDOD());
			//ModelUtil.loadData(beAppEBean.getBeApplicationContainerDtl());
			
		}//End of For loop*/
		
		return beAppEBean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			checkBLNo
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkBLNo(Object obj) 
	{
		BEApplicationHdrEBean beApplicationEBean = (BEApplicationHdrEBean) obj;
		String BLNo = beApplicationEBean.getBl_no();
		Date BLDate = beApplicationEBean.getBl_date();
		
		Query query = em
				.createQuery(" SELECT b FROM BEApplicationHdrEBean b "
						+ " WHERE b.bl_no=?1 "
						+ " and b.bl_date=?2");
		
		query.setParameter(1, BLNo);
		query.setParameter(2, BLDate);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return true;
		else			
			return false;
	}
	
	
	
	/*
	*//*********************************************************************
	*
	* Method Name:			populateUnitOfQuantityLookup
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	public Object populateUnitOfQuantityLookup(Object obj) {
		Query query = em
				.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag='N' ORDER BY u.uom_desc");
		//query.setParameter(1, "N");

		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			populateCountryOfOriginLookup
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	public Object populateCountryOfOriginLookup(Object obj) {
		Query query = em
				.createQuery("SELECT c FROM CountryEBean c WHERE c.del_flag='N' ORDER BY c.cmb_srl_no");
		//query.setParameter(1, "N");

		ArrayList<Object> resultList = (ArrayList<Object>) query .getResultList();

		return resultList;
	}

	
	
	
	/*********************************************************************
	*
	* Method Name:			populateIECodeLookup
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	public Object populateIECodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY a.cmb_srl_no");
		//query.setParameter(1, "N");

		ArrayList<Object> resultList = (ArrayList<Object>) query .getResultList();

		return resultList;
	}

	
	
	
	/*********************************************************************
	*
	* Method Name:			populateCHACodeLookup
	* Date of Creation:		15-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	public Object populateCHACodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY a.cmb_srl_no");
		//query.setParameter(1, "N");

		ArrayList<Object> resultList = (ArrayList<Object>) query .getResultList();

		return resultList;
	}

	
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		2-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	* Called:				Upload link clicked on menu
	*
	********************************************************************/
	
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
			/*String delQuery="SELECT d FROM BEApplicationHdrSTEBean d";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				BEApplicationHdrSTEBean headerSt=(BEApplicationHdrSTEBean)resultList.get(i);
				String docNumber=headerSt.getChpoi09_document_number();
				String amendNumber=headerSt.getChpoi09_amendment_number();
				
				BEApplicationHdrSTEBean gEntryOut=(BEApplicationHdrSTEBean) 
						em.find(BEApplicationHdrSTEBean.class,new BEApplicationHdrPK(docNumber,amendNumber));
				
				//em.remove(headerSt);
				
				
			}*/
			
			
			BEApplicationHdrEBean header=(BEApplicationHdrEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null){
				try {
					
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			String fileName=key+"#"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+"CHPOI09.xml";
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"CHPOI09.xsd";
			
			XmlParser parser = new XmlParser();
			CHPOI09Payload chpoi09Load = (CHPOI09Payload) parser.parse(xmlFilePath,	CHPOI09Payload.class);
			
			
			
			
			CHPOI09Payload.DocumentHeader docHr = (CHPOI09Payload.DocumentHeader)chpoi09Load.getDocumentHeader();
			CHPOI09Payload.Manifest manifest = (CHPOI09Payload.Manifest)chpoi09Load.getManifest();
			CHPOI09Payload.Manifest.Be  be = (CHPOI09Payload.Manifest.Be)chpoi09Load.manifest.getBe();
			CHPOI09Payload.Manifest.Be.ImporterAddressType importerAddressType = (CHPOI09Payload.Manifest.Be.ImporterAddressType)chpoi09Load.manifest.be.getImporterAddressType();
			
			
			List<CHPOI09Payload.Manifest.Be.Becont> containerEntryList = (ArrayList<CHPOI09Payload.Manifest.Be.Becont>)chpoi09Load.manifest.be.getBecont();
			
			
			BEApplicationHdrSTEBean headerSt=new BEApplicationHdrSTEBean();
			List<BEcontDetailSTEBean> contDtlList = new ArrayList<BEcontDetailSTEBean>();
			List<BEitemsDetailSTEBean> itemDtlList = new ArrayList<BEitemsDetailSTEBean>();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_CHPOI09_BE_SUB_PCS_ST","CHPOI09_DOCUMENT_NUMBER", "BE", 10);
			headerSt.setChpoi09_document_number("PCS");
			headerSt.setChpoi09_amendment_number("0");
			
			
			headerSt.setMessage_type(be.getMessageType());
			headerSt.setCustom_house_code(be.getCustomHouseCode());
			headerSt.setIgm_no(String.valueOf(be.getIGMNO()));
			headerSt.setIgm_date_s(String.valueOf(be.getIGMDate()));
			headerSt.setLine_no(String.valueOf(be.getLineNumber()));
			headerSt.setSub_line_no(String.valueOf(be.getSubLineNo()));
			headerSt.setBl_no(String.valueOf(be.getBillofEntryNo()));
			headerSt.setBl_date_s(String.valueOf(be.getBillofEntryDate()));
			headerSt.setDoc_type(be.getDocumentType());
			headerSt.setImporter_address(importerAddressType.getImportersAddress());
			headerSt.setImporter_city(importerAddressType.getImpoetersCity());
			headerSt.setPin_code(be.getPINCode());
			headerSt.setCha_code(be.getCHACode());
			headerSt.setNature_of_cargo(be.getNatureOfCargo());
			headerSt.setGross_weight(String.valueOf(be.getGrossWeight()));
			headerSt.setUnit_of_qty(be.getUnitofQuantity());
			headerSt.setNo_of_pack(String.valueOf(be.getNumberofPackages()));
			headerSt.setCountry_of_origin(be.getCountryofOrigin());
			headerSt.setDeclared_assessable_value(String.valueOf(be.getDeclaredAssessableValue()));
			headerSt.setCif_value(String.valueOf(be.getCIFValueImporterDeclared()));
			headerSt.setTot_cus_duty(String.valueOf(be.getTotalCustomsDutyImporterCalculated()));
			headerSt.setHss_ie_code(be.getHSSIEC());
			headerSt.setHss_importer_name(be.getHSSImporterName());
			headerSt.setHss_importer_address(be.getHSSImporterAddress());
			headerSt.setHss_importer_address2(be.getHSSImporterAddress2());
			headerSt.setHss_importer_city(be.getHSSImporterCity());
			headerSt.setHss_pin_code(String.valueOf(be.getHSSImporterPIN()));
			headerSt.setCommon_ref_number(docHr.getPCSCommonRefNumber());
			
			
			headerSt.setIe_code(be.getIECode());
			headerSt.setImporter_name(be.getImportersName());
			//headerSt.setCommon_ref_number (docHr.getPCSCommonRefNumber());
			
			//String chpoi09_document_number = ModelUtil.getMaxValPK("PO_TH_CHPOI09_BE_SUB_PCS_ST","CHPOI09_DOCUMENT_NUMBER", "BE", 10);
			/*headerSt.setChpoi09_document_number("PCS");
			headerSt.setChpoi09_amendment_number(String.valueOf(0));*/
		
			int i = 1;
			int j =1;
			for(CHPOI09Payload.Manifest.Be.Becont becont : containerEntryList  ){
				
				BEcontDetailSTEBean contDtlSt=new BEcontDetailSTEBean();
				
				
				contDtlSt.setChpoi09_document_number(headerSt.getChpoi09_document_number());
				contDtlSt.setChpoi09_amendment_number(headerSt.getChpoi09_amendment_number());
				contDtlSt.setChpoi09_cont_srl_no(Integer.toString(i));
				contDtlSt.setMessage_type(becont.getMessageType());
				contDtlSt.setCustom_house_code(becont.getCustomHouseCode());
				contDtlSt.setIgm_no(String.valueOf(becont.getIGMNO()));
				contDtlSt.setIgm_date_s(String.valueOf(becont.getIGMDate()));
				contDtlSt.setLine_no(String.valueOf(becont.getLineNumber()));
				contDtlSt.setSub_line_no(String.valueOf(becont.getSubLineNo()));
				contDtlSt.setBl_no(String.valueOf(becont.getBillofEntryNo()));
				contDtlSt.setBl_date_s(String.valueOf(becont.getBillofEntryDate()));
				contDtlSt.setContainer_no(String.valueOf(becont.getContainerNo()));
				
				contDtlList.add(contDtlSt);
				i++;
				
				
			
				for(CHPOI09Payload.Manifest.Be.Becont.Beitems beitem: becont.getBeitems()){
			
					
					BEitemsDetailSTEBean itemDtlSt=new BEitemsDetailSTEBean();
					
					itemDtlSt.setChpoi09_document_number(headerSt.getChpoi09_document_number());
					itemDtlSt.setChpoi09_amendment_number(headerSt.getChpoi09_amendment_number());
					itemDtlSt.setChpoi09_item_srl_no(Integer.toString(j));
					//cargoDtlSt.setPoche06_good_reg_no(Integer.toString(i ));
					itemDtlSt.setMessage_type(beitem.getMessageType());
					itemDtlSt.setCustom_house_code(beitem.getCustomHouseCode());
					itemDtlSt.setIgm_no(String.valueOf(beitem.getIGMNO()));
					itemDtlSt.setIgm_date_s(String.valueOf(beitem.getIGMDate()));
					itemDtlSt.setLine_no(String.valueOf(beitem.getLineNumber()));
					itemDtlSt.setSub_line_no(String.valueOf(beitem.getSubLineNo()));
					itemDtlSt.setBl_no(String.valueOf(beitem.getBillofEntryNo()));
					itemDtlSt.setBl_date_s(String.valueOf(beitem.getBillofEntryDate()));
					itemDtlSt.setInvoice_no(beitem.getInvoiceNumber());
					itemDtlSt.setItem_sr_no_in_invoice(String.valueOf(beitem.getItemSrNoInInvoice()));
					itemDtlSt.setItem_desc_as_decl(beitem.getItemDescriptionAsDeclared());
					itemDtlSt.setHs_classification(String.valueOf(beitem.getHSClassification()));
					itemDtlSt.setCif_value(String.valueOf(beitem.getCIFValue()));
					itemDtlSt.setAssessable_value_dec(String.valueOf(beitem.getAssessableValueDeclared()));
					
					itemDtlList.add(itemDtlSt);
					j++;
					//cargoDtlList.add(cargoDtlSt);
					//i++;
				}
			}
				
				/*for(POCHE06Payload.Cargoentry.Container Cont : cargoentry.getContainer() ){
					
					GoodsArrivalPortContainerDtlSTEBean containerDtlSt=new GoodsArrivalPortContainerDtlSTEBean();
					
					containerDtlSt.setPoche06_document_number(header.getPoche06_document_number());
					containerDtlSt.setPoche06_amendment_number(header.getPoche06_amendment_number());
					containerDtlSt.setPoche06_good_cont_no(Integer.toString(j));
					containerDtlSt.setMessage_type(Cont.getMessageType());
					//containerDtlSt.setCustomsHouseCode(Cont.getCustomsHouseCode());
					containerDtlSt.setSb_no(String.valueOf(Cont.getSBNO()));
					containerDtlSt.setSb_date_s(String.valueOf(Cont.getSBDT()));
					containerDtlSt.setContainer_no(Cont.getContainerNo());
					containerDtlSt.setContainer_seal_no(Cont.getContainerSealNo());
					
					contDtlList.add(containerDtlSt);
					j++;
					
				}
				
			}
			*/
			
			
			
			headerSt.setBecontDetail(contDtlList);
			headerSt.setBeitemsDetail(itemDtlList);
			
			//headerSt.setDlyTranSumDtlSt((List)detailSt);
			//headerSt.setGoodsArrivalPortCargoDtlEBean(cargoDtlList);
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			
			
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", "PCS"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
			
			
		
		
	
	
	}
	
	
	
		
		
	







	
