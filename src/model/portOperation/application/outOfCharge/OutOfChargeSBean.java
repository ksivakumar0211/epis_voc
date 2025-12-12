/*********************************************************************
*
* File Name:				OutOfChargeSBean.java
* Date of Creation:		    11-MAY-2012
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

package model.portOperation.application.outOfCharge;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.outOfCharge.CHPOI10Payload.Manifest;
import model.portOperation.application.outOfCharge.CHPOI10Payload.Manifest.Ooc;
import model.portOperation.application.outOfCharge.CHPOI10Payload.Manifest.Ooc.Ooccont;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class OutOfChargeSBean
 */
@Stateless

public class OutOfChargeSBean implements OutOfChargeSBeanRemote, OutOfChargeSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	
	String zero = "0";
	
	DateFormat  formatterYear = new SimpleDateFormat("yyyy");
    DateFormat  formatterMonth = new SimpleDateFormat("MM");
    DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
//    DateFormat ddMMyyyyHHMMSS = new SimpleDateFormat("ddMMyyyyHHMMSS");
    String year = formatterYear.format(new Date());
    String month = formatterMonth.format(new Date());
    DateFormat formatterHHMMYYYY = new SimpleDateFormat("ddMMyyyyHHmm");	
	
    /**
     * Default constructor. 
     */
    public OutOfChargeSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		
		OutOfChargeHdrEBean oocHdrEBean = (OutOfChargeHdrEBean) obj;
		
		try
		{			
			//Records of Header Tab will be inserted into DB
			
			String docNumber = ModelUtil.getKeyGenXML("CHPOI10","10","0");
			oocHdrEBean.setChpoi10_document_number(docNumber);
			oocHdrEBean.setChpoi10_amendment_number("0");
			oocHdrEBean.setSender_qualifier("ZZ");
			oocHdrEBean.setReceiver_id_qualifier("ZZ");
			oocHdrEBean.setMessage_type("F");
			oocHdrEBean.setOoc_activity("N");
			oocHdrEBean.setOoc_closure("N");
			
			//Records of Cargo Detail Tab will be inserted into DB
			if(oocHdrEBean.getOutOfChargeCargoDtl() != null)
			{
				ArrayList cargoDetailList = (ArrayList)oocHdrEBean.getOutOfChargeCargoDtl();
				
				for(int ctr = 0;cargoDetailList != null && ctr < cargoDetailList.size();ctr++)
				{
					OutOfChargeCargoDtlEBean cargoDetailEBean = (OutOfChargeCargoDtlEBean)cargoDetailList.get(ctr);
	
					String serialNo = Integer.toString(ctr + 1);
					cargoDetailEBean.setChpoi10_document_number(oocHdrEBean.getChpoi10_document_number());
					cargoDetailEBean.setChpoi10_amendment_number(oocHdrEBean.getChpoi10_amendment_number());
					cargoDetailEBean.setChpoi10_item_srl_no(serialNo);	
					cargoDetailEBean.setMessage_type("F");
					cargoDetailEBean.setCreated_by(oocHdrEBean.getCreated_by());
					cargoDetailEBean.setCreated_on(oocHdrEBean.getCreated_on());
					cargoDetailEBean.setCustom_house_code(oocHdrEBean.getCustom_house_code());
					cargoDetailEBean.setIgm_no(oocHdrEBean.getIgm_no());
					cargoDetailEBean.setIgm_date(oocHdrEBean.getIgm_date());
					cargoDetailEBean.setLine_number(oocHdrEBean.getLine_number());
					cargoDetailEBean.setSub_line_no(oocHdrEBean.getSub_line_no());
					cargoDetailEBean.setBill_of_entry_no(oocHdrEBean.getBill_of_entry_no());
					cargoDetailEBean.setBill_of_entry_date(oocHdrEBean.getBill_of_entry_date());
				}
			}
			
			//Records of Container Detail Tab will be inserted into DB
			if(oocHdrEBean.getOutOfChargeContDtl() != null)
			{
				ArrayList contDetailList = (ArrayList)oocHdrEBean.getOutOfChargeContDtl();
				
				for(int ctr = 0;contDetailList != null && ctr < contDetailList.size();ctr++)
				{
					OutOfChargeContainerDtlEBean contDetailEBean = (OutOfChargeContainerDtlEBean)contDetailList.get(ctr);
					String s = contDetailEBean.getContainer_no();
					String upper = s.toUpperCase();
					contDetailEBean.setContainer_no(upper);
						
					String serialNo = Integer.toString(ctr + 1);
					contDetailEBean.setChpoi10_document_number(oocHdrEBean.getChpoi10_document_number());
					contDetailEBean.setChpoi10_amendment_number(oocHdrEBean.getChpoi10_amendment_number());
					contDetailEBean.setChpoi10_cont_srl_no(serialNo);
					contDetailEBean.setMessage_type("F");
					contDetailEBean.setCreated_by(oocHdrEBean.getCreated_by());
					contDetailEBean.setCreated_on(oocHdrEBean.getCreated_on());
					contDetailEBean.setCustom_house_code(oocHdrEBean.getCustom_house_code());
					contDetailEBean.setIgm_no(oocHdrEBean.getIgm_no());
					contDetailEBean.setIgm_date(oocHdrEBean.getIgm_date());
					contDetailEBean.setLine_number(oocHdrEBean.getLine_number());
					contDetailEBean.setSub_line_no(oocHdrEBean.getSub_line_no());
					contDetailEBean.setBill_of_entry_no(oocHdrEBean.getBill_of_entry_no());
					contDetailEBean.setBill_of_entry_date(oocHdrEBean.getBill_of_entry_date());
				}
			}
			em.persist(oocHdrEBean);
			em.flush();
			return new String[] {"success",oocHdrEBean.getChpoi10_document_number()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] {"err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			getMaxCargoSerialNo
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Serial No. as PK depending on Document No and Amendment No.
	*
	********************************************************************/	
	
    private int getMaxCargoSerialNo(String docNo, String amendNo)
    {
    	Query query = em
		.createQuery("SELECT max(ocargo.chpoi10_item_srl_no) "
					+ " FROM OutOfChargeCargoDtlEBean ocargo "
					+ " where ocargo.chpoi10_document_number LIKE ?1 "
					+ " and ocargo.chpoi10_amendment_number LIKE ?2 ");
    	
		query.setParameter(1, docNo);
		query.setParameter(2, amendNo);
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{
			return Integer.parseInt((String) resultList.get(0));
		}
    }
    
    /*********************************************************************
	*
	* Method Name:			getMaxContSerialNo
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Serial No. as PK depending on Document No and Amendment No.
	*
	********************************************************************/	
	
    private int getMaxContSerialNo(String documentNo, String amendmentNo)
    {
    	Query query = em
		.createQuery("SELECT max(ocnt.chpoi10_cont_srl_no) "
					+ " FROM OutOfChargeContainerDtlEBean ocnt "
					+ " where ocnt.chpoi10_document_number LIKE ?1 "
					+ " and ocnt.chpoi10_amendment_number LIKE ?2 ");
    	
		query.setParameter(1, documentNo);
		query.setParameter(2, amendmentNo);
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{
			return Integer.parseInt((String) resultList.get(0));
		}
    }
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		OutOfChargeHdrEBean oocHdrEBean = (OutOfChargeHdrEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
			String docNumber = oocHdrEBean.getChpoi10_document_number();
			String amendmentNumber = oocHdrEBean.getChpoi10_amendment_number();
			
			if(oocHdrEBean.getMessage_type() == null || oocHdrEBean.getMessage_type() != "F")
			{
				oocHdrEBean.setMessage_type("F");
			}			
			
			//Records of Cargo Detail Tab will be modified into DB
			ArrayList cargoDetailList = (ArrayList)oocHdrEBean.getOutOfChargeCargoDtl();
			if(cargoDetailList != null)
			{
				int maxCargoSerialNo = getMaxCargoSerialNo(docNumber,amendmentNumber);
			
				for(int ctr = 0;cargoDetailList !=null && ctr < cargoDetailList.size();ctr++)
				{					
					OutOfChargeCargoDtlEBean cargoDetailEBean = (OutOfChargeCargoDtlEBean)cargoDetailList.get(ctr);
					
					if((cargoDetailEBean.getChpoi10_document_number() == null || cargoDetailEBean.getChpoi10_document_number().equals(""))
							&& (cargoDetailEBean.getChpoi10_amendment_number() == null || cargoDetailEBean.getChpoi10_amendment_number().equals("")))
					{					
						cargoDetailEBean.setChpoi10_document_number(docNumber);
						cargoDetailEBean.setChpoi10_amendment_number(amendmentNumber);
						cargoDetailEBean.setChpoi10_item_srl_no(Integer.toString((++maxCargoSerialNo)));
					}
						cargoDetailEBean.setMessage_type("F");
						cargoDetailEBean.setCreated_by(oocHdrEBean.getCreated_by());
						cargoDetailEBean.setCreated_on(oocHdrEBean.getCreated_on());
						cargoDetailEBean.setCustom_house_code(oocHdrEBean.getCustom_house_code());
						cargoDetailEBean.setIgm_no(oocHdrEBean.getIgm_no());
						cargoDetailEBean.setIgm_date_s(oocHdrEBean.getIgm_date_s());
						cargoDetailEBean.setLine_number(oocHdrEBean.getLine_number());
						cargoDetailEBean.setSub_line_no(oocHdrEBean.getSub_line_no());
						cargoDetailEBean.setBill_of_entry_no(oocHdrEBean.getBill_of_entry_no());
						cargoDetailEBean.setBill_of_entry_date(oocHdrEBean.getBill_of_entry_date());					
				}// end of for loop.
			}// end of if block.
			
			//Records of Container Detail Tab will be modified into DB
			ArrayList contDetailList = (ArrayList)oocHdrEBean.getOutOfChargeContDtl();
			if(contDetailList != null)
			{
				int maxContSerialNo = getMaxContSerialNo(docNumber,amendmentNumber);
			
				for(int ctr = 0;contDetailList !=null && ctr < contDetailList.size();ctr++)
				{					
					OutOfChargeContainerDtlEBean contDetailEBean = (OutOfChargeContainerDtlEBean)contDetailList.get(ctr);
					String s = contDetailEBean.getContainer_no();
					String upper = s.toUpperCase();
					contDetailEBean.setContainer_no(upper);
					
					if((contDetailEBean.getChpoi10_document_number() == null || contDetailEBean.getChpoi10_document_number().equals(""))
							&& (contDetailEBean.getChpoi10_amendment_number() == null || contDetailEBean.getChpoi10_amendment_number().equals("")))
					{					
						contDetailEBean.setChpoi10_document_number(docNumber);
						contDetailEBean.setChpoi10_amendment_number(amendmentNumber);
						contDetailEBean.setChpoi10_cont_srl_no(Integer.toString((++maxContSerialNo)));
					}
						contDetailEBean.setMessage_type("F");
						contDetailEBean.setCreated_by(oocHdrEBean.getCreated_by());
						contDetailEBean.setCreated_on(oocHdrEBean.getCreated_on());
						contDetailEBean.setCustom_house_code(oocHdrEBean.getCustom_house_code());
						contDetailEBean.setIgm_no(oocHdrEBean.getIgm_no());
						contDetailEBean.setIgm_date(oocHdrEBean.getIgm_date());
						contDetailEBean.setLine_number(oocHdrEBean.getLine_number());
						contDetailEBean.setSub_line_no(oocHdrEBean.getSub_line_no());
						contDetailEBean.setBill_of_entry_no(oocHdrEBean.getBill_of_entry_no());
						contDetailEBean.setBill_of_entry_date(oocHdrEBean.getBill_of_entry_date());
				}// end of for loop.
			}// end of if block.
			
			em.merge(oocHdrEBean);
			em.flush();

			return new String[] { "success", docNumber};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try 
		{
			if(((String[])obj).length == 2)
			{
				OutOfChargeHdrEBean oocHdrEBean = em.find(OutOfChargeHdrEBean.class, new OutOfChargeHdrPK(((String[])obj)[0],((String[])obj)[1]));
				if(oocHdrEBean != null)
				{
				  em.remove(oocHdrEBean);
				}
			}
			else if(((String[])obj).length == 4)
			{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("OutOfChargeCargoDtlEBean"))
				{
					OutOfChargeCargoDtlEBean cargoDetailEBean = em.find(OutOfChargeCargoDtlEBean.class,new OutOfChargeCargoDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
	  				if(cargoDetailEBean != null)
	  				{
	  					em.remove(cargoDetailEBean);
	  				}
				}
				else if (detailBeanName.equals("OutOfChargeContainerDtlEBean"))
				{
					OutOfChargeContainerDtlEBean contDetailEBean = em.find(OutOfChargeContainerDtlEBean.class,new OutOfChargeContainerDtlPK(
		                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
					
					if(contDetailEBean != null)
	  				{
	  					em.remove(contDetailEBean);
	  				}
				}
			}// end of outer most if-else block.
			return new String[] { "success"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		12-MAY-2012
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
	* Method Name:			filteredShow
	* Date of Creation:		19-JUNE-2012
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
		
		String igmNo = (String)ob[0];
		String igmDate = (String)ob[1];
		String lineNo = (String)ob[2];
		String subLineNo = (String)ob[3];
		String billOfEntryNo = (String)ob[4];
		String billOfEntryDate = (String)ob[5];
		String statFlag = (String)ob[6];
		
		if(igmNo.equals(""))		
			igmNo += "%";
		else
			igmNo = "%"+igmNo+"%";
		
		if(igmDate.equals(""))
			igmDate += "%";
		else
			igmDate = "%"+igmDate+"%";
		
		if(lineNo.equals(""))
			lineNo += "%";
		else
			lineNo = "%"+lineNo+"%";
		
		if(subLineNo.equals(""))
			subLineNo += "%";
		else
			subLineNo = "%"+subLineNo+"%";
		
		if(billOfEntryNo.equals(""))
			billOfEntryNo += "%";
		else
			billOfEntryNo = "%"+billOfEntryNo+"%";
		
		if(billOfEntryDate.equals(""))
			billOfEntryDate += "%";
		else
			billOfEntryDate = "%"+billOfEntryDate+"%";
		
		if(statFlag.equals(""))		
			statFlag += "%";
		else
			statFlag = "%"+statFlag+"%";
		
		Query query = em
				.createQuery(" SELECT a "
						+ " FROM OutOfChargeHdrEBean a "						
						+ " WHERE a.status_flag IN ('D','S')"
						+ " AND UPPER(a.igm_no) LIKE ?1 " 
						+ " AND UPPER(to_char(a.igm_date,'dd-MM-yyyy')) LIKE ?2 "
						+ " AND UPPER(a.line_number) LIKE ?3 "
						+ " AND UPPER(a.sub_line_no) LIKE ?4 "
						+ " AND UPPER(a.bill_of_entry_no) LIKE ?5 "
						+ " AND UPPER(to_char(a.bill_of_entry_date,'dd-MM-yyyy')) LIKE ?6"
						+ " AND UPPER(DECODE(a.status_flag,'D','Draft','S','Submit')) LIKE ?7 "
						+ " ORDER BY a.chpoi10_document_number");
		
		query.setParameter(1, igmNo.toUpperCase());
		query.setParameter(2, igmDate.toUpperCase());
		query.setParameter(3, lineNo.toUpperCase());
		query.setParameter(4, subLineNo.toUpperCase());
		query.setParameter(5, billOfEntryNo.toUpperCase());
		query.setParameter(6, billOfEntryDate.toUpperCase());
		query.setParameter(7, statFlag.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		int size = resultList.size();
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		12-MAY-2012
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
		
		OutOfChargeHdrEBean oocHdrEBean = new OutOfChargeHdrEBean();
		oocHdrEBean = em.find(OutOfChargeHdrEBean.class, new OutOfChargeHdrPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(oocHdrEBean.getOutOfChargeCargoDtl());
		ModelUtil.loadData(oocHdrEBean.getOutOfChargeContDtl());
				
		return oocHdrEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkOOCNoForAdd
	* Date of Creation:		12-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkOOCNoForAdd(Object obj) 
	{
		OutOfChargeHdrEBean oocHdrEBean = (OutOfChargeHdrEBean)obj;
		
		String OOCNo = oocHdrEBean.getOut_of_charge_no();
		Date OOCDate = oocHdrEBean.getOut_of_charge_date();
		
		Query query = em
				.createQuery(" SELECT o FROM OutOfChargeHdrEBean o "
						+ " WHERE o.out_of_charge_no=?1 "
						+ " and o.out_of_charge_date=?2");
		
		query.setParameter(1, OOCNo);
		query.setParameter(2, OOCDate);
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
			return true;
		else 
			return false;
	}
	
	/*********************************************************************
	*
	* Method Name:			checkOOCNoForEdit
	* Date of Creation:		14-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To verify whether the BL No and BL Date are already 
	* 						present in DataBase
	*
	********************************************************************/
	@Override
	public Boolean checkOOCNoForEdit(Object obj) 
	{
		OutOfChargeHdrEBean oocHdrEBean = (OutOfChargeHdrEBean)obj;
		
		String OOCNo = oocHdrEBean.getOut_of_charge_no();
		Date OOCDate = oocHdrEBean.getOut_of_charge_date();
		String documentNo = oocHdrEBean.getChpoi10_document_number();
		String ammendNo = oocHdrEBean.getChpoi10_amendment_number();
		
		Query query = em
				.createQuery(" SELECT o.chpoi10_document_number,o.chpoi10_amendment_number "
						+ " FROM OutOfChargeHdrEBean o "
						+ " WHERE o.out_of_charge_no = ?1 "
						+ " AND o.out_of_charge_date = ?2");
		
		query.setParameter(1, OOCNo);
		query.setParameter(2, OOCDate);
		
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
		int sizeOfResult = resultList.size();
		
		if(sizeOfResult > 0)
		{
			Object[] resArr = (Object[])resultList.get(0);
					
			String docNo = resArr[0].toString();
			String ammNo = resArr[1].toString();
			
			if((docNo.equals(documentNo)) && (ammNo.equals(ammendNo)))
				return false;
			return true;
		}
		else 
			return false;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateCHACodeLookup
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCHACodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a "
						+ " FROM AgentRegistrationEBean a where a.del_flag !=?1 "
						+ " ORDER BY a.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateIECodeLookup
	* Date of Creation:		26-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIECodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a "
						+ " FROM AgentRegistrationEBean a where a.del_flag !=?1 "
						+ " ORDER BY a.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateHSSIECodeLookup
	* Date of Creation:		28-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateHSSIECodeLookup(Object obj) {
		Query query = em
				.createQuery("SELECT a "
						+ " FROM AgentRegistrationEBean a where a.del_flag !=?1 "
						+ " ORDER BY a.cmb_srl_no");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		13-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUOMLookup(Object obj) {
		Query query = em
				.createQuery("SELECT u "
						+ " FROM UOMEBean u where u.del_flag !=?1 ");
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			upload
	* Date of Creation:		26-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To upload XML
	*
	********************************************************************/
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		int i=1,j=1;
		try 
		{
			/** deleting value from STEBean if any exists,by Prosenjit on 09.12.2013. **/
			String delCargoQuery="DELETE FROM OutOfChargeCargoDtlSTEBean c";
			Query crgQuery = em.createQuery(delCargoQuery);
			crgQuery.executeUpdate();
			
			String delContQuery="DELETE FROM OutOfChargeContainerDtlSTEBean c";
			Query contQuery = em.createQuery(delContQuery);
			contQuery.executeUpdate();
			
			
			String delInsQuery="DELETE FROM OutOfChargeHdrSTEBean c";
			Query insQuery = em.createQuery(delInsQuery);
			insQuery.executeUpdate();

			/** End **/
			
			
			OutOfChargeHdrEBean header=(OutOfChargeHdrEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());

			if(header.getXmlPathFileName()!=null)
			{
				try 
				{
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
				
				// Added on 03.11.2012 by Prosenjit.
				if( !header.getXmlPath_file().endsWith(".xml") ){
					return new String[] { "err"," Please upload appropriate XML file"};
				}
				
			}
		//To get the last modified date of the given XML file
		File f= ModelUtil.getUploadFile(header.getXmlPathFileName(),key,"proj.server.xmlPath","_");
		Long lastModified = f.lastModified();
		//=====================================================
		String fileName=key+"_"+header.getXmlPathFileName();
		String path = EjbProperties.getProperty("proj.server.xmlPath");

		//String xmlFilePath=path+"CHPOI10.xml";	commented on 03.11.2012,as instructed by Subhabrata da.
		String xmlFilePath=path+fileName;
		
		//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
		//String xsdFilePath=xsdPath+"CHPOI10.xsd";
		
		XmlParser parser = new XmlParser();
		CHPOI10Payload outOfCharge = (CHPOI10Payload) parser.parse(xmlFilePath,CHPOI10Payload.class);
		
		CHPOI10Payload.DocumentHeader docHdr = (CHPOI10Payload.DocumentHeader)outOfCharge.getDocumentHeader();
		CHPOI10Payload.Manifest manifest = (CHPOI10Payload.Manifest)outOfCharge.getManifest();
		Manifest.Ooc ooc = (Manifest.Ooc)manifest.getOoc();
		List<Ooc.Ooccont> oocCont = (ArrayList<Ooc.Ooccont>)ooc.getOoccont();
		List<Ooccont.Oocitems> oocItems = (ArrayList<Ooccont.Oocitems>)oocCont.get(0).getOocitems();
		
		OutOfChargeHdrSTEBean headerSt=new OutOfChargeHdrSTEBean();		
		List<OutOfChargeCargoDtlSTEBean> detailCargoStList = new ArrayList<OutOfChargeCargoDtlSTEBean>();
		List<OutOfChargeContainerDtlSTEBean> detailContStList = new ArrayList<OutOfChargeContainerDtlSTEBean>();
		
		//========XML Parsing For Header Table==============
		
		//For Composite Primary Key Of Header Table In DB
		headerSt.setChpoi10_document_number("PCS");
		headerSt.setChpoi10_amendment_number("0");
		
		//Set data in Header Table from Document Header Portion of XML
		headerSt.setSender_qualifier(docHdr.getSenderIdQualifier());
		headerSt.setSender_id(docHdr.getSenderId());
		headerSt.setReceiver_id_qualifier(docHdr.getReceiverIdQualifier());
		headerSt.setReceiver_id(docHdr.getReceiverId());
		headerSt.setVersion_number(docHdr.getVersionNumber());
		headerSt.setTest_production_flag(docHdr.getTestProductionFlag());
		headerSt.setMessage_id(docHdr.getMessageId());
		headerSt.setControl_number(String.valueOf(docHdr.getControlNumber()));
		
		try{
			headerSt.setSent_date(String.valueOf(docHdr.getSentDate()));
		}catch(Exception e1)
		{
			e1.printStackTrace();
		}
		headerSt.setSent_time(String.valueOf(docHdr.getSentTime()));
		headerSt.setChpoi03_common_ref_number(docHdr.getPCSCommonRefNumber());
		
		//Set data in Header Table from Manifest Portion of XML
		headerSt.setMessage_type(ooc.getMessageType());
		headerSt.setCustom_house_code(ooc.getCustomsHouseCode());
		headerSt.setIgm_no(String.valueOf(ooc.getIGMNo()));
		
		try{
			String igmDateString = String.valueOf(ooc.getIGMDate());
			if(igmDateString.length() == 7)igmDateString = zero.concat(igmDateString);
			headerSt.setIgm_date(ddMMyyyy.parse(igmDateString));
		}catch(Exception e2)
		{
			e2.printStackTrace();
		}
		
		headerSt.setLine_number(String.valueOf(ooc.getLineNumber()));
		headerSt.setSub_line_no(String.valueOf(ooc.getSubLineNo()));
		headerSt.setBill_of_entry_no(String.valueOf(ooc.getBillOfEntryNo()));
		
		try{
			String billEntryDateString = String.valueOf(ooc.getBillOfEntryDate());
			if(billEntryDateString.length() == 7)billEntryDateString = zero.concat(billEntryDateString);
			headerSt.setBill_of_entry_date(ddMMyyyy.parse(billEntryDateString));
		}catch(Exception e3)
		{
			e3.printStackTrace();
		}
		headerSt.setDocument_type(ooc.getDocumentType());
		headerSt.setIe_code(ooc.getIECode());
		headerSt.setImporter_name(ooc.getImporterName());
		headerSt.setImporter_address(ooc.getImporterAddress());
		headerSt.setImporter_city(ooc.getImporterCity());
		headerSt.setPin_code(ooc.getPINCode());
		headerSt.setCha_code(ooc.getCHACode());
		headerSt.setOut_of_charge_no(String.valueOf(ooc.getOutOfChargeNo()));
		
		try{
			String outChargeDtString = (String.valueOf(ooc.getOutOfChargeDate()));
			if(outChargeDtString.length() == 7)outChargeDtString = zero.concat(outChargeDtString);
			headerSt.setOut_of_charge_date(ddMMyyyy.parse(outChargeDtString));
		}catch(Exception e4)
		{
			e4.printStackTrace();
		}
		
		headerSt.setOut_of_charge_type(ooc.getOutOfChargeType());
		headerSt.setNature_of_cargo(ooc.getNatureOfCargo());
		headerSt.setQuantity_out_of_charged(String.valueOf(ooc.getQuantityOutOfCharged()));
		headerSt.setUnit_of_quantity(ooc.getUnitOfQuantity());
		headerSt.setNumber_of_packages(String.valueOf(ooc.getNumberOfPackages()));
		headerSt.setCountry_of_origin(ooc.getCountryOfOrigin());
		headerSt.setAssessable_value(String.valueOf(ooc.getAssessableValueCustomsassessed()));
		headerSt.setCif_value(String.valueOf(ooc.getCIFValueCustomsAssessed()));
		headerSt.setTotal_customs_duty_paid(String.valueOf(ooc.getTotalCustomsDutyPaidAmount()));
		headerSt.setHss_iec(ooc.getHSSIEC());
		headerSt.setHss_importer_name(ooc.getHSSImporterAddress());
		headerSt.setHss_importer_address(ooc.getHSSImporterAddress());
		headerSt.setHss_importer_address_2(ooc.getHSSImporterAddress2());
		headerSt.setHss_importer_city(ooc.getHSSImporterCity());
		headerSt.setHss_importer_pin(ooc.getHSSImporterPIN());
		
		try{
			Date pcsTime = new Date(lastModified);
			headerSt.setPcs_client_time(pcsTime);
		}catch(Exception e5)
		{
			e5.printStackTrace();
		}
		
		try{
			String msgTrailerDateString = String.valueOf(docHdr.getSentDate()) + String.valueOf(docHdr.getSentTime());
			if(msgTrailerDateString.length() == 11)msgTrailerDateString = zero.concat(msgTrailerDateString);
			headerSt.setMsg_trailer_date(formatterHHMMYYYY.parse(msgTrailerDateString));
		}catch(Exception e10)
		{
			e10.printStackTrace();
		}
		headerSt.setStatus_flag("S");
		headerSt.setOoc_closure("N");
		headerSt.setOoc_activity("N");
		
		//For Handling Detail Data
		//Container Detail Portion
		for(Ooc.Ooccont transCont : oocCont)
		{
			OutOfChargeContainerDtlSTEBean detailContSt = new OutOfChargeContainerDtlSTEBean();
			
			detailContSt.setChpoi10_document_number(headerSt.getChpoi10_document_number());
			detailContSt.setChpoi10_amendment_number(headerSt.getChpoi10_amendment_number());
			detailContSt.setChpoi10_cont_srl_no(Integer.toString(i));
			
			detailContSt.setMessage_type(transCont.getMessageType());
			detailContSt.setCustom_house_code(transCont.getCustomsHouseCode());
			detailContSt.setIgm_no(String.valueOf(transCont.getIGMNO()));
			
			try{
				String igmDateString = String.valueOf(transCont.getIGMDate());
				if(igmDateString.length() == 7)igmDateString = zero.concat(igmDateString);
				detailContSt.setIgm_date(ddMMyyyy.parse(igmDateString));
			}catch(Exception e6)
			{
				e6.printStackTrace();
			}
			
			detailContSt.setLine_number(String.valueOf(transCont.getLineNumber()));
			detailContSt.setSub_line_no(String.valueOf(transCont.getSubLineNo()));
			detailContSt.setBill_of_entry_no(String.valueOf(transCont.getBillOfEntryNo()));
			
			try{
				String billEntryDateString = String.valueOf(transCont.getBillOfEntryDate());
				if(billEntryDateString.length() == 7)billEntryDateString = zero.concat(billEntryDateString);
				detailContSt.setBill_of_entry_date(ddMMyyyy.parse(billEntryDateString));
			}catch(Exception e7)
			{
				e7.printStackTrace();
			}
			detailContSt.setContainer_no(transCont.getContainerNo());
			
			detailContSt.setCreated_by(header.getCreated_by());
			detailContSt.setCreated_on(header.getCreated_on());
			//Cargo Detail Portion
			for(Ooccont.Oocitems tranCargo : oocItems)
			{
				OutOfChargeCargoDtlSTEBean detailCargoSt = new OutOfChargeCargoDtlSTEBean();
				
				detailCargoSt.setChpoi10_document_number(headerSt.getChpoi10_document_number());
				detailCargoSt.setChpoi10_amendment_number(headerSt.getChpoi10_amendment_number());
				detailCargoSt.setChpoi10_item_srl_no(Integer.toString(i));
				
				detailCargoSt.setMessage_type(tranCargo.getMessageType());
				detailCargoSt.setCustom_house_code(tranCargo.getCustomsHouseCode());
				detailCargoSt.setIgm_no(String.valueOf(tranCargo.getIGMNO()));
				
				try{
					String igmdateString = String.valueOf(tranCargo.getIGMDate());
					if(igmdateString.length() == 7)igmdateString = zero.concat(igmdateString);
					detailCargoSt.setIgm_date(ddMMyyyy.parse(igmdateString));
				}
				catch(Exception e8)
				{
					e8.printStackTrace();
				}
				detailCargoSt.setLine_number(String.valueOf(tranCargo.getLineNumber()));
				detailCargoSt.setSub_line_no(String.valueOf(tranCargo.getSubLineNumber()));
				detailCargoSt.setBill_of_entry_no(String.valueOf(tranCargo.getBillOfEntryNo()));
				
				try{
					String billEntryDtString = String.valueOf(tranCargo.getBillOfEntryDate());
					if(billEntryDtString.length() == 7)billEntryDtString = zero.concat(billEntryDtString);
					detailCargoSt.setBill_of_entry_date(ddMMyyyy.parse(billEntryDtString));
				}catch(Exception e9)
				{
					e9.printStackTrace();
				}			
				detailCargoSt.setInvoice_number(tranCargo.getInvoiceNumber());
				detailCargoSt.setItem_sr_no_in_invoice(String.valueOf(tranCargo.getItemSrNoininvoice()));
				detailCargoSt.setItem_description_as_declared(tranCargo.getItemdescriptionasdeclared());
				detailCargoSt.setHs_classification(String.valueOf(tranCargo.getHSClassification()));
				detailCargoSt.setCif_value(String.valueOf(tranCargo.getCIFValue()));
				detailCargoSt.setAssessable_value_declared(String.valueOf(tranCargo.getAssessablevaluedeclared()));
				detailCargoSt.setCreated_by(header.getCreated_by());
				detailCargoSt.setCreated_on(header.getCreated_on());
				j++;
				detailCargoStList.add(detailCargoSt);
			}
			i++;
			detailContStList.add(detailContSt);
		}
		headerSt.setOutOfChargeContDtlSt(detailContStList);
		headerSt.setOutOfChargeCargoDtlSt(detailCargoStList);
		
		headerSt.setCreated_by(header.getCreated_by());
		headerSt.setCreated_on(header.getCreated_on());	
		
		em.persist(headerSt);
		em.flush();
		return new String[] {"success", ""};
		}catch(Exception e)
		{
			e.printStackTrace();
			return new String[] {"err", e.getMessage() };
		}
	}	
}
