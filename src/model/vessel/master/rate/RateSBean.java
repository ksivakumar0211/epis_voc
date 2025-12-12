package model.vessel.master.rate;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.util.ModelUtil;

import model.vessel.master.levy.LevyEBean;
import model.vessel.master.location.LocationCategoryEBean;
import model.vessel.master.location.LocationEBean;
import model.vessel.master.port.PortEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.master.uom.UOMEBean;
import model.vessel.master.vesselType.VesselTypeEBean;
import model.vessel.transaction.vesselAssessment.VesselAssessmentEBean;


/**
 * Session Bean implementation class CmoApplicationSBean
 */

@Stateless

public class RateSBean implements RateSBeanLocal,RateSBeanRemote {
	@PersistenceContext 	
	EntityManager em;
	
	
	
	ModelUtil modelUtil = new ModelUtil();
    /**
     * Default constructor. 
     */
    public RateSBean() {
        // TODO Auto-generated constructor stub
    }
   

    
    private int getMaxSerial(String ebean,String column,String code,String colmn)
    {
    	int result;
    	Query query = em
    			.createQuery(" SELECT MAX(g."+column+")FROM "+ebean+" g WHERE g."+colmn+"=?1 ");
    			query.setParameter(1, code);
    			//query.setParameter(2, "N");
    					
    			@SuppressWarnings("unchecked")
    			ArrayList<Object> resultList = (ArrayList<Object>) query
    					.getResultList();
    			
    		if(resultList==null||resultList.size()==0||resultList.get(0)==null)	
    		{
    			result=1;
    		}
    		else{
             	 result = Integer.parseInt(resultList.get(0).toString());
             	 result++;
               }
      
        return result;
		 
    }

  
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		RateEBean rateEBean = (RateEBean) obj;
   				
   		try {
   			String rateCode = ModelUtil.getMaxValPK("VS_M_NORMAL_RATE","RATE_CD","RT/",4);
   			String exempCode =ModelUtil.getMaxValPK("VS_M_EXEMPTION_RATE","EXEM_CD","EX/",4);
   			String exemprateIntCut =exempCode.substring(3);
//   			System.out.println(servceIntCut);
  			rateEBean.setRate_cd(rateCode) ;
  			rateEBean.setDel_flag("N");
   			
           @SuppressWarnings("rawtypes")
		   ArrayList exemptionRateDetailList = (ArrayList)rateEBean.getExemptionRateDetailEBean();
			
			if(exemptionRateDetailList != null){
				
				for(int i = 0;exemptionRateDetailList != null && i < exemptionRateDetailList.size();i++)
				{
					ExemptionRateDetailEBean exemptionRateDetailEBean = (ExemptionRateDetailEBean)exemptionRateDetailList.get(i);
					exemptionRateDetailEBean.setRate_cd(rateEBean.getRate_cd());
					exemptionRateDetailEBean.setValid_from(rateEBean.getValid_from());
					exemptionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
					int incr= Integer.parseInt(exemprateIntCut);
					incr =incr+i;
					String incr_tostring =Integer.toString(incr);
					String exempratecd= "EX/"+incr_tostring;
					exemptionRateDetailEBean.setExem_cd(exempratecd);
					int increase=i+1;
					String size =Integer.toString(increase);
					exemptionRateDetailEBean.setExem_sl(size);
					exemptionRateDetailEBean.setDel_flag("N");
					
				}
				
			}
			
				String levyCode =ModelUtil.getMaxValPK("VS_M_LEVY_RATE","LEVY_CD","LV/",4);
	   			String levyIntCut =levyCode.substring(3);

	  				   			
	           @SuppressWarnings("rawtypes")
			   ArrayList levyRateDetailList = (ArrayList)rateEBean.getLevyRateDetailEBean();
				
				if(levyRateDetailList != null){
					
					for(int i = 0;levyRateDetailList != null && i < levyRateDetailList.size();i++)
					{
						LevyRateDetailEBean levyRateDetailEBean = (LevyRateDetailEBean)levyRateDetailList.get(i);
						levyRateDetailEBean.setRate_cd(rateEBean.getRate_cd());
						levyRateDetailEBean.setValid_from(rateEBean.getValid_from());
						levyRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						int incr= Integer.parseInt(levyIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String levyratecd= "LV/"+incr_tostring;
						levyRateDetailEBean.setLevy_cd(levyratecd);
						int increase=i+1;
						String size =Integer.toString(increase);
						levyRateDetailEBean.setLevy_sl(size);
						levyRateDetailEBean.setDel_flag("N");
						
					}
			}
				
				
				String cancellationCode =ModelUtil.getMaxValPK("VS_M_CANCELLATION_RATE","CANCEL_CHRG_CD","CL/",4);
	   			String cancellationIntCut =cancellationCode.substring(3);

	  				   			
	           @SuppressWarnings("rawtypes")
			   ArrayList cancellationRateDetailList = (ArrayList)rateEBean.getCancellationRateDetailEBean();
				
				if(cancellationRateDetailList != null){
					
					for(int i = 0;cancellationRateDetailList != null && i < cancellationRateDetailList.size();i++)
					{
						CancellationRateDetailEBean cancellationRateDetailEBean = (CancellationRateDetailEBean)cancellationRateDetailList.get(i);
						cancellationRateDetailEBean.setRate_cd(rateEBean.getRate_cd());
						cancellationRateDetailEBean.setValid_from(rateEBean.getValid_from());
						cancellationRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						int incr= Integer.parseInt(cancellationIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String cancellationratecd= "CL/"+incr_tostring;
						cancellationRateDetailEBean.setCancel_chrg_cd(cancellationratecd);
						int increase=i+1;
						String size =Integer.toString(increase);
						cancellationRateDetailEBean.setCancel_sl(size);
						cancellationRateDetailEBean.setDel_flag("N");
						
					}
			}
				
				String detentionCode =ModelUtil.getMaxValPK("VS_M_DETENTION_RATE","DETEN_CHRG_CD","DT/",4);
	   			String detentionIntCut =detentionCode.substring(3);
	   			
	   			String detentionDODCode = ModelUtil.getMaxValPK("VS_M_RECUR_DETEN_RATE","RECUR_DETEN_CHRG_CD","RDT/",5);
	   			String detentionrateDODIntCut =detentionDODCode.substring(4);

	  				   			
	           @SuppressWarnings("rawtypes")
			   ArrayList detentionRateDetailList = (ArrayList)rateEBean.getDetentionRateDetailEBean();
				
				if(detentionRateDetailList != null){
					
					for(int i = 0;detentionRateDetailList != null && i < detentionRateDetailList.size();i++)
					{
						DetentionRateDetailEBean detentionRateDetailEBean = (DetentionRateDetailEBean)detentionRateDetailList.get(i);
						detentionRateDetailEBean.setRate_cd(rateEBean.getRate_cd());
						detentionRateDetailEBean.setValid_from(rateEBean.getValid_from());
						detentionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						int incr= Integer.parseInt(detentionIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String detentionratecd= "DT/"+incr_tostring;
						detentionRateDetailEBean.setDeten_chrg_cd(detentionratecd);
						int increase=i+1;
						String size =Integer.toString(increase);
						detentionRateDetailEBean.setDeten_chrg_sl(size);
						detentionRateDetailEBean.setDel_flag("N");
						if(detentionRateDetailEBean.getRecursiveDetentionDODEBean()!=null)
						{
							 @SuppressWarnings("rawtypes")
							 ArrayList detentionDODRateDetailList = (ArrayList)detentionRateDetailEBean.getRecursiveDetentionDODEBean();
							
							for(int j = 0;detentionDODRateDetailList != null && j < detentionDODRateDetailList.size();j++)
							{
								RecursiveDetentionDODEBean recursiveDetentionDODEBean = (RecursiveDetentionDODEBean)detentionDODRateDetailList.get(j);
								recursiveDetentionDODEBean.setDeten_chrg_cd(detentionRateDetailEBean.getDeten_chrg_cd());
								recursiveDetentionDODEBean.setValid_from(rateEBean.getValid_from());
								recursiveDetentionDODEBean.setValid_upto(rateEBean.getValid_upto());
								int incrm= Integer.parseInt(detentionrateDODIntCut);
								incrm =incrm+j;
								String incrm_tostring =Integer.toString(incrm);
								String recur_chrg_cd= "RDT/"+incrm_tostring;
								recursiveDetentionDODEBean.setRecur_deten_chrg_cd(recur_chrg_cd);
								int incrse=j+1;
								String recsize =Integer.toString(incrse);
								recursiveDetentionDODEBean.setRecur_sl(recsize);
								recursiveDetentionDODEBean.setDel_flag("N");
							}
						}
						
						
					}
					
					
			}
   			
   			em.persist(rateEBean);
   			em.flush();
   			return new String[] { "success",rateEBean.getRate_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}
   	
	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		RateEBean rateEBean = (RateEBean) obj;
   		
   		try {
   			
   			String rateCode  = rateEBean.getRate_cd();
   			
   			String exempCode = ModelUtil.getMaxValPK("VS_M_EXEMPTION_RATE","EXEM_CD","EX/",4);
			//String exempSlno = ModelUtil.getMaxValPK("VS_M_EXEMPTION_RATE","EXEM_SL","",1);
   		
   			int exempSlno= getMaxSerial("ExemptionRateDetailEBean","exem_sl",rateCode,"rate_cd");
  			String exemprateIntCut =exempCode.substring(3);
  			
  		 			
  			
  		   @SuppressWarnings("rawtypes")
		   ArrayList exemptionRateDetailList = (ArrayList)rateEBean.getExemptionRateDetailEBean();
  		   
			if(exemptionRateDetailList != null)
			{
				int i=0;	
				for(int ctr = 0;exemptionRateDetailList !=null && ctr < exemptionRateDetailList.size();ctr++)
				{	
					
					
					ExemptionRateDetailEBean exemptionRateDetailEBean = (ExemptionRateDetailEBean)exemptionRateDetailList.get(ctr);
					if(rateEBean.getDel_flag().equals("Y"))
					{
						exemptionRateDetailEBean.setDel_flag("Y");
					}
					
					exemptionRateDetailEBean.setRate_cd(rateCode);
					exemptionRateDetailEBean.setValid_from(rateEBean.getValid_from());
					exemptionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
					
					if(exemptionRateDetailEBean.getExem_cd() == null || exemptionRateDetailEBean.getExem_cd().equals(""))
					{	
						
						
						int incr= Integer.parseInt(exemprateIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String exempratecd= "EX/"+incr_tostring;
						exemptionRateDetailEBean.setExem_cd(exempratecd);
						int increase=exempSlno;
						increase=increase+i;
						String size =Integer.toString(increase);
						exemptionRateDetailEBean.setExem_sl(size);
						exemptionRateDetailEBean.setValid_from(rateEBean.getValid_from());
						exemptionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						i=i+1;
					//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
					}
				}// end of for loop.
			}// end of if block.
			
			
			String levyCode = ModelUtil.getMaxValPK("VS_M_LEVY_RATE","LEVY_CD","LV/",4);
   			//String levySlno = ModelUtil.getMaxValPK("VS_M_LEVY_RATE","LEVY_SL","",1);
   			int levySlno =getMaxSerial("LevyRateDetailEBean","levy_sl",rateCode,"rate_cd");
  			String levyrateIntCut =levyCode.substring(3);
			
			  @SuppressWarnings("rawtypes")
			   ArrayList levyRateDetailList = (ArrayList)rateEBean.getLevyRateDetailEBean();
	  		   
				if(levyRateDetailList != null)
				{
					int i=0;	
					for(int ctr = 0;levyRateDetailList !=null && ctr < levyRateDetailList.size();ctr++)
					{	
						
						
						LevyRateDetailEBean levyRateDetailEBean = (LevyRateDetailEBean)levyRateDetailList.get(ctr);
						if(rateEBean.getDel_flag().equals("Y"))
						{
							levyRateDetailEBean.setDel_flag("Y");
						}
						
						levyRateDetailEBean.setRate_cd(rateCode);
						levyRateDetailEBean.setValid_from(rateEBean.getValid_from());
						levyRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						
						if(levyRateDetailEBean.getLevy_cd() == null || levyRateDetailEBean.getLevy_cd().equals(""))
						{	
							
							
							
							int incr= Integer.parseInt(levyrateIntCut);
							incr =incr+i;
							String incr_tostring =Integer.toString(incr);
							String levyratecd= "LV/"+incr_tostring;
							levyRateDetailEBean.setLevy_cd(levyratecd);
							int increase=levySlno;
							increase=increase+i;
							String size =Integer.toString(increase);
							levyRateDetailEBean.setLevy_sl(size);
							levyRateDetailEBean.setValid_from(rateEBean.getValid_from());
							levyRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
							i=i+1;
						//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
						}
					}// end of for loop.
				}// end of if block.
				
				String cancellationCode = ModelUtil.getMaxValPK("VS_M_CANCELLATION_RATE","CANCEL_CHRG_CD","CL/",4);
	   			//String cancellationSlno = ModelUtil.getMaxValPK("VS_M_CANCELLATION_RATE","CANCEL_SL","",1);
	  			String cancellationrateIntCut =cancellationCode.substring(3);
	  			int cancellationSlno =getMaxSerial("CancellationRateDetailEBean","cancel_sl",rateCode,"rate_cd");
	  			
	  			
				  @SuppressWarnings("rawtypes")
				   ArrayList cancellationRateDetailList = (ArrayList)rateEBean.getCancellationRateDetailEBean();
		  		   
					if(cancellationRateDetailList != null)
					{
						int i=0;	
						for(int ctr = 0;cancellationRateDetailList !=null && ctr < cancellationRateDetailList.size();ctr++)
						{	
							
							
							CancellationRateDetailEBean cancellationRateDetailEBean = (CancellationRateDetailEBean)cancellationRateDetailList.get(ctr);
							if(rateEBean.getDel_flag().equals("Y"))
							{
								cancellationRateDetailEBean.setDel_flag("Y");
							}
							
							cancellationRateDetailEBean.setRate_cd(rateCode);
							cancellationRateDetailEBean.setValid_from(rateEBean.getValid_from());
							cancellationRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
							
							if(cancellationRateDetailEBean.getCancel_chrg_cd() == null || cancellationRateDetailEBean.getCancel_chrg_cd().equals(""))
							{	
								
								
								
								int incr= Integer.parseInt(cancellationrateIntCut);
								incr =incr+i;
								String incr_tostring =Integer.toString(incr);
								String cancel_chrg_cd= "CL/"+incr_tostring;
								cancellationRateDetailEBean.setCancel_chrg_cd(cancel_chrg_cd);
								int increase=cancellationSlno;
								increase=increase+i;
								String size =Integer.toString(increase);
								cancellationRateDetailEBean.setCancel_sl(size);
								cancellationRateDetailEBean.setValid_from(rateEBean.getValid_from());
								cancellationRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
								i=i+1;
							//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
							}
						}// end of for loop.
					}// end of if block.
					
					
		  			
					String detentionCode = ModelUtil.getMaxValPK("VS_M_DETENTION_RATE","DETEN_CHRG_CD","DT/",4);
		   			//String detentionSlno = ModelUtil.getMaxValPK("VS_M_DETENTION_RATE","DETEN_CHRG_SL","",1);
		  			String detentionrateIntCut =detentionCode.substring(3);
		  			int detentionSlno =getMaxSerial("DetentionRateDetailEBean","deten_chrg_sl",rateCode,"rate_cd");
		  			
		  			
		  			
					  @SuppressWarnings("rawtypes")
					   ArrayList detentionRateDetailList = (ArrayList)rateEBean.getDetentionRateDetailEBean();
			  		   
						if(detentionRateDetailList != null)
						{
							int i=0;	
							for(int ctr = 0;detentionRateDetailList !=null && ctr < detentionRateDetailList.size();ctr++)
							{	
								
								
								DetentionRateDetailEBean detentionRateDetailEBean = (DetentionRateDetailEBean)detentionRateDetailList.get(ctr);
								if(rateEBean.getDel_flag().equals("Y"))
								{
									detentionRateDetailEBean.setDel_flag("Y");
								}
								
								detentionRateDetailEBean.setRate_cd(rateCode);
								detentionRateDetailEBean.setValid_from(rateEBean.getValid_from());
								detentionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
								
								
								
								if(detentionRateDetailEBean.getDeten_chrg_cd() == null || detentionRateDetailEBean.getDeten_chrg_cd().equals(""))
								{	
									
									
									int incr= Integer.parseInt(detentionrateIntCut);
									incr =incr+i;
									String incr_tostring =Integer.toString(incr);
									String deten_chrg_cd= "DT/"+incr_tostring;
									detentionRateDetailEBean.setDeten_chrg_cd(deten_chrg_cd);
									int increase=detentionSlno;
									increase=increase+i;
									String size =Integer.toString(increase);
									detentionRateDetailEBean.setDeten_chrg_sl(size);
									detentionRateDetailEBean.setValid_from(rateEBean.getValid_from());
									detentionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
									
								
									i=i+1;
								//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
								}
								
								if(detentionRateDetailEBean.getRecursiveDetentionDODEBean()!= null)
								{
									String detentionDODCode = ModelUtil.getMaxValPK("VS_M_RECUR_DETEN_RATE","RECUR_DETEN_CHRG_CD","RDT/",5);
						   			//String detentionDODSlno = ModelUtil.getMaxValPK("VS_M_RECUR_DETEN_RATE","RECUR_SL","",1);
						  			String detentionrateDODIntCut =detentionDODCode.substring(4);
						  			String detenCode  = detentionRateDetailEBean.getDeten_chrg_cd();
						  			int detentionDODSlno =getMaxSerial("RecursiveDetentionDODEBean","recur_sl",detenCode,"deten_chrg_cd");
						  			
						  			
									@SuppressWarnings("rawtypes")
									 ArrayList detentionDODRateDetailList = (ArrayList)detentionRateDetailEBean.getRecursiveDetentionDODEBean();
									 int sl=0;
									 for(int j = 0;detentionDODRateDetailList !=null && j < detentionDODRateDetailList.size();j++)
										{	
											 RecursiveDetentionDODEBean recursiveDetentionDODEBean = (RecursiveDetentionDODEBean)detentionDODRateDetailList.get(j);
											 if(rateEBean.getDel_flag().equals("Y") ||detentionRateDetailEBean.getDel_flag().equals("Y") )
												{
												 recursiveDetentionDODEBean.setDel_flag("Y");
												}
												
											     recursiveDetentionDODEBean.setDeten_chrg_cd(detentionRateDetailEBean.getDeten_chrg_cd());
											     recursiveDetentionDODEBean.setValid_from(rateEBean.getValid_from());
											     recursiveDetentionDODEBean.setValid_upto(rateEBean.getValid_upto());
												
												if(recursiveDetentionDODEBean.getRecur_deten_chrg_cd() == null || recursiveDetentionDODEBean.getRecur_deten_chrg_cd().equals(""))
												{	
													
													
													int incrm= Integer.parseInt(detentionrateDODIntCut);
													incrm =incrm+sl;
													String incrm_tostring =Integer.toString(incrm);
													String recur_chrg_cd= "RDT/"+incrm_tostring;
													recursiveDetentionDODEBean.setRecur_deten_chrg_cd(recur_chrg_cd);
													int incrse=detentionDODSlno;
													incrse=incrse+sl;
													String recsize =Integer.toString(incrse);
													recursiveDetentionDODEBean.setRecur_sl(recsize);
													recursiveDetentionDODEBean.setValid_from(rateEBean.getValid_from());
												    recursiveDetentionDODEBean.setValid_upto(rateEBean.getValid_upto());
													sl=sl+1;
												}
										}
								}
								
								
								
							}// end of for loop.
						}// end of if block.
						
						
						
			
//						
						   
   			em.merge(rateEBean);
   			em.flush();
   			return new String[] { "success",rateEBean.getRate_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			copyrow
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase from existing record.
   	*
   	********************************************************************/
   	@Override
   	public Object copyrow(Object obj) {
   		// TODO Auto-generated method stub

          RateEBean rateEBean = (RateEBean) obj;
   		
   		try {
   			
   			String rateCode = ModelUtil.getMaxValPK("VS_M_NORMAL_RATE","RATE_CD","RT/",4);
   			
   			rateEBean.setRate_cd(rateCode) ;
  			rateEBean.setDel_flag("N");
   			String exempCode = ModelUtil.getMaxValPK("VS_M_EXEMPTION_RATE","EXEM_CD","EX/",4);
			//String exempSlno = ModelUtil.getMaxValPK("VS_M_EXEMPTION_RATE","EXEM_SL","",1);
   		
   			int exempSlno= getMaxSerial("ExemptionRateDetailEBean","exem_sl",rateCode,"rate_cd");
  			String exemprateIntCut =exempCode.substring(3);
  			
  		 			
  			
  		   @SuppressWarnings("rawtypes")
		   ArrayList exemptionRateDetailList = (ArrayList)rateEBean.getExemptionRateDetailEBean();
  		   
			if(exemptionRateDetailList != null)
			{
				int i=0;	
				for(int ctr = 0;exemptionRateDetailList !=null && ctr < exemptionRateDetailList.size();ctr++)
				{	
					
					
					ExemptionRateDetailEBean exemptionRateDetailEBean = (ExemptionRateDetailEBean)exemptionRateDetailList.get(ctr);
					if(rateEBean.getDel_flag().equals("Y"))
					{
						exemptionRateDetailEBean.setDel_flag("Y");
					}
					
					exemptionRateDetailEBean.setRate_cd(rateCode);
					exemptionRateDetailEBean.setValid_from(rateEBean.getValid_from());
					exemptionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
					int incr= Integer.parseInt(exemprateIntCut);
					incr =incr+i;
					String incr_tostring =Integer.toString(incr);
					String exempratecd= "EX/"+incr_tostring;
					exemptionRateDetailEBean.setExem_cd(exempratecd);
					
					if(exemptionRateDetailEBean.getExem_cd() == null || exemptionRateDetailEBean.getExem_cd().equals(""))
					{	
						
						
						incr= Integer.parseInt(exemprateIntCut);
						incr =incr+i;
						incr_tostring =Integer.toString(incr);
						exempratecd= "EX/"+incr_tostring;
						exemptionRateDetailEBean.setExem_cd(exempratecd);
						int increase=exempSlno;
						increase=increase+i;
						String size =Integer.toString(increase);
						exemptionRateDetailEBean.setExem_sl(size);
						exemptionRateDetailEBean.setValid_from(rateEBean.getValid_from());
						exemptionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						
					//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
					}
					i=i+1;
				}// end of for loop.
			}// end of if block.
			
			
			String levyCode = ModelUtil.getMaxValPK("VS_M_LEVY_RATE","LEVY_CD","LV/",4);
   			//String levySlno = ModelUtil.getMaxValPK("VS_M_LEVY_RATE","LEVY_SL","",1);
   			int levySlno =getMaxSerial("LevyRateDetailEBean","levy_sl",rateCode,"rate_cd");
  			String levyrateIntCut =levyCode.substring(3);
			
			  @SuppressWarnings("rawtypes")
			   ArrayList levyRateDetailList = (ArrayList)rateEBean.getLevyRateDetailEBean();
	  		   
				if(levyRateDetailList != null)
				{
					int i=0;	
					for(int ctr = 0;levyRateDetailList !=null && ctr < levyRateDetailList.size();ctr++)
					{	
						
						
						LevyRateDetailEBean levyRateDetailEBean = (LevyRateDetailEBean)levyRateDetailList.get(ctr);
						if(rateEBean.getDel_flag().equals("Y"))
						{
							levyRateDetailEBean.setDel_flag("Y");
						}
						
						levyRateDetailEBean.setRate_cd(rateCode);
						int incr= Integer.parseInt(levyrateIntCut);
						incr =incr+i;
						String incr_tostring =Integer.toString(incr);
						String levyratecd= "LV/"+incr_tostring;
						levyRateDetailEBean.setLevy_cd(levyratecd);
						levyRateDetailEBean.setValid_from(rateEBean.getValid_from());
						levyRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
						if(levyRateDetailEBean.getLevy_cd() == null || levyRateDetailEBean.getLevy_cd().equals(""))
						{	
							
							
							
							incr= Integer.parseInt(levyrateIntCut);
							incr =incr+i;
							incr_tostring =Integer.toString(incr);
							levyratecd= "LV/"+incr_tostring;
							levyRateDetailEBean.setLevy_cd(levyratecd);
							int increase=levySlno;
							increase=increase+i;
							String size =Integer.toString(increase);
							levyRateDetailEBean.setLevy_sl(size);
							levyRateDetailEBean.setValid_from(rateEBean.getValid_from());
							levyRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
							
						//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
						}
						i=i+1;
					}// end of for loop.
				}// end of if block.
				
				String cancellationCode = ModelUtil.getMaxValPK("VS_M_CANCELLATION_RATE","CANCEL_CHRG_CD","CL/",4);
	   			//String cancellationSlno = ModelUtil.getMaxValPK("VS_M_CANCELLATION_RATE","CANCEL_SL","",1);
	  			String cancellationrateIntCut =cancellationCode.substring(3);
	  			int cancellationSlno =getMaxSerial("CancellationRateDetailEBean","cancel_sl",rateCode,"rate_cd");
	  			
	  			
				  @SuppressWarnings("rawtypes")
				   ArrayList cancellationRateDetailList = (ArrayList)rateEBean.getCancellationRateDetailEBean();
		  		   
					if(cancellationRateDetailList != null)
					{
						int i=0;	
						for(int ctr = 0;cancellationRateDetailList !=null && ctr < cancellationRateDetailList.size();ctr++)
						{	
							
							
							CancellationRateDetailEBean cancellationRateDetailEBean = (CancellationRateDetailEBean)cancellationRateDetailList.get(ctr);
							if(rateEBean.getDel_flag().equals("Y"))
							{
								cancellationRateDetailEBean.setDel_flag("Y");
							}
							
							cancellationRateDetailEBean.setRate_cd(rateCode);
							cancellationRateDetailEBean.setValid_from(rateEBean.getValid_from());
							cancellationRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
							int incr= Integer.parseInt(cancellationrateIntCut);
							incr =incr+i;
							String incr_tostring =Integer.toString(incr);
							String cancel_chrg_cd= "CL/"+incr_tostring;
							cancellationRateDetailEBean.setCancel_chrg_cd(cancel_chrg_cd);
							if(cancellationRateDetailEBean.getCancel_chrg_cd() == null || cancellationRateDetailEBean.getCancel_chrg_cd().equals(""))
							{	
								
								
								
							    incr= Integer.parseInt(cancellationrateIntCut);
								incr =incr+i;
								incr_tostring =Integer.toString(incr);
								cancel_chrg_cd= "CL/"+incr_tostring;
								cancellationRateDetailEBean.setCancel_chrg_cd(cancel_chrg_cd);
								cancellationRateDetailEBean.setValid_from(rateEBean.getValid_from());
								cancellationRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
								int increase=cancellationSlno;
								increase=increase+i;
								String size =Integer.toString(increase);
								cancellationRateDetailEBean.setCancel_sl(size);
								
							//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
							}
							i=i+1;
						}// end of for loop.
					}// end of if block.
					
					
		  			
					String detentionCode = ModelUtil.getMaxValPK("VS_M_DETENTION_RATE","DETEN_CHRG_CD","DT/",4);
		   			//String detentionSlno = ModelUtil.getMaxValPK("VS_M_DETENTION_RATE","DETEN_CHRG_SL","",1);
		  			String detentionrateIntCut =detentionCode.substring(3);
		  			int detentionSlno =getMaxSerial("DetentionRateDetailEBean","deten_chrg_sl",rateCode,"rate_cd");
		  			
		  			
		  			
					  @SuppressWarnings("rawtypes")
					   ArrayList detentionRateDetailList = (ArrayList)rateEBean.getDetentionRateDetailEBean();
			  		   
						if(detentionRateDetailList != null)
						{
							int i=0;	
							for(int ctr = 0;detentionRateDetailList !=null && ctr < detentionRateDetailList.size();ctr++)
							{	
								
								
								DetentionRateDetailEBean detentionRateDetailEBean = (DetentionRateDetailEBean)detentionRateDetailList.get(ctr);
								if(rateEBean.getDel_flag().equals("Y"))
								{
									detentionRateDetailEBean.setDel_flag("Y");
								}
								
								detentionRateDetailEBean.setRate_cd(rateCode);
								detentionRateDetailEBean.setValid_from(rateEBean.getValid_from());
								detentionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
								int incr= Integer.parseInt(detentionrateIntCut);
								incr =incr+i;
								String incr_tostring =Integer.toString(incr);
								String deten_chrg_cd= "DT/"+incr_tostring;
								detentionRateDetailEBean.setDeten_chrg_cd(deten_chrg_cd);
								
								
								if(detentionRateDetailEBean.getDeten_chrg_cd() == null || detentionRateDetailEBean.getDeten_chrg_cd().equals(""))
								{	
									
									
									incr= Integer.parseInt(detentionrateIntCut);
									incr =incr+i;
									incr_tostring =Integer.toString(incr);
									deten_chrg_cd= "DT/"+incr_tostring;
									detentionRateDetailEBean.setDeten_chrg_cd(deten_chrg_cd);
									int increase=detentionSlno;
									increase=increase+i;
									String size =Integer.toString(increase);
									detentionRateDetailEBean.setDeten_chrg_sl(size);
									detentionRateDetailEBean.setValid_from(rateEBean.getValid_from());
									detentionRateDetailEBean.setValid_upto(rateEBean.getValid_upto());
									
								
									
								//	serviceEBean.setCreated_by(serviceTypeEBean.getCreated_by());
								}
								i=i+1;
								if(detentionRateDetailEBean.getRecursiveDetentionDODEBean()!= null)
								{
									String detentionDODCode = ModelUtil.getMaxValPK("VS_M_RECUR_DETEN_RATE","RECUR_DETEN_CHRG_CD","RDT/",5);
						   			//String detentionDODSlno = ModelUtil.getMaxValPK("VS_M_RECUR_DETEN_RATE","RECUR_SL","",1);
						  			String detentionrateDODIntCut =detentionDODCode.substring(4);
						  			String detenCode  = detentionRateDetailEBean.getDeten_chrg_cd();
						  			
						  			int detentionDODSlno =getMaxSerial("RecursiveDetentionDODEBean","recur_sl",detenCode,"deten_chrg_cd");
						  			
						  			
									@SuppressWarnings("rawtypes")
									 ArrayList detentionDODRateDetailList = (ArrayList)detentionRateDetailEBean.getRecursiveDetentionDODEBean();
									 int sl=0;
									 for(int j = 0;detentionDODRateDetailList !=null && j < detentionDODRateDetailList.size();j++)
										{	
											 RecursiveDetentionDODEBean recursiveDetentionDODEBean = (RecursiveDetentionDODEBean)detentionDODRateDetailList.get(j);
											 if(rateEBean.getDel_flag().equals("Y") ||detentionRateDetailEBean.getDel_flag().equals("Y") )
												{
												 recursiveDetentionDODEBean.setDel_flag("Y");
												}
												
											     recursiveDetentionDODEBean.setDeten_chrg_cd(detentionRateDetailEBean.getDeten_chrg_cd());
											     int incrm= Integer.parseInt(detentionrateDODIntCut);
													incrm =incrm+sl;
													String incrm_tostring =Integer.toString(incrm);
													String recur_chrg_cd= "RDT/"+incrm_tostring;
													recursiveDetentionDODEBean.setRecur_deten_chrg_cd(recur_chrg_cd);
													recursiveDetentionDODEBean.setValid_from(rateEBean.getValid_from());
													recursiveDetentionDODEBean.setValid_upto(rateEBean.getValid_upto());
													
												if(recursiveDetentionDODEBean.getRecur_deten_chrg_cd() == null || recursiveDetentionDODEBean.getRecur_deten_chrg_cd().equals(""))
												{	
													
													
													incrm= Integer.parseInt(detentionrateDODIntCut);
													incrm =incrm+sl;
													incrm_tostring =Integer.toString(incrm);
													recur_chrg_cd= "RDT/"+incrm_tostring;
													recursiveDetentionDODEBean.setRecur_deten_chrg_cd(recur_chrg_cd);
													int incrse=detentionDODSlno;
													incrse=incrse+sl;
													String recsize =Integer.toString(incrse);
													recursiveDetentionDODEBean.setRecur_sl(recsize);
													recursiveDetentionDODEBean.setValid_from(rateEBean.getValid_from());
													recursiveDetentionDODEBean.setValid_upto(rateEBean.getValid_upto());
													
												}
												sl=sl+1;
										}
								}
								
								
								
							}// end of for loop.
						}// end of if block.
						
						
						
			
//						
						   
   			em.persist(rateEBean);
   			em.flush();
   			return new String[] { "success",rateEBean.getRate_cd()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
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
	
//	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String sql =" SELECT r.RATE_CD,st.SERVICE_TYPE_DESC,s.SERVICE_DESC,r.RATE_DETAILS,to_char(r.VALID_FROM,'dd-mm-yyyy'),to_char(r.VALID_UPTO,'dd-mm-yyyy'),decode(r.DEL_FLAG,'N','Yes','Y','No') "+ 
					" FROM VS_M_NORMAL_RATE r ,VS_M_SERVICES s ,VS_M_SERVICETYPE st "+
					" where r.SERVICE_CD=s.SERVICE_CD "+
					" and s.SERVICE_TYPE_CD = st.SERVICE_TYPE_CD "+
					" order by st.SERVICE_TYPE_DESC,r.VALID_FROM desc";
	
		Query query = em.createNativeQuery(sql);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
       ArrayList<RateEBean> list = new ArrayList<RateEBean>();
		
		for(int i=0;i<resultList.size();i++){
			
			RateEBean rateEBean = new RateEBean();
			rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"rate_cd","service_type_desc","service_desc","rate_details","valid_from_s","valid_upto_s","delFlagDesc"},RateEBean.class.getName());
	
		    list.add(rateEBean);
		}
   		
   		

   		return list;
	}

	/*********************************************************************
	*
	* Method Name:			populateServiceLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object populateServiceLookUp(Object obj) {
		
		Object pkey ="";
		
	Query query = em
		.createQuery("SELECT st.service_type_desc,s.service_desc,s.service_cd,s.service_type_cd " +
				     "FROM ServiceEBean s,ServiceTypeEBean st " +
				     "WHERE s.del_flag= ?1 AND s.service_type_cd =st.service_type_cd order by st.service_type_desc, s.service_desc asc");
	     query.setParameter(1, "N");	
			
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		ArrayList<Object> finalresultList = new ArrayList<Object>();
		ArrayList<RateEBean> list = new ArrayList<RateEBean>();
		
		
		for(int i=0;i<resultList.size();i++){	
			
			Object[] obj1 =(Object[])resultList.get(i);
			Object pval = obj1[3];
			obj1[3]="";
			Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+pval+"'");
			ArrayList<Object> newResultList = (ArrayList<Object>) query1
					.getResultList();
			if(newResultList==null ||newResultList.size()==0 )
			{
			    pkey ="";
			}
			else{
				pkey = newResultList.get(0);
			}
			obj1[3]=pkey;
			finalresultList.add(obj1);
		}
		for(int i=0;i<finalresultList.size();i++){
				
			RateEBean rateEBean = new RateEBean();
			rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])finalresultList.get(i),new String[]{"service_type_desc","service_desc","service_cd","service_type_key"},RateEBean.class.getName());
	
		    list.add(rateEBean);
		}
		
		
	return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateLocationLookUp
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object populateLocationLookUp(Object obj) {
		String flag= (String)obj;
		
		ArrayList<Object> resultList =new ArrayList<Object>();
		ArrayList<Object> resultList1 =new ArrayList<Object>();
		if(flag.equals("LF")||flag.equals("LT" )|| flag.equals("LTL")||flag.equals("LFL")){
		Query query = em
		.createQuery("SELECT l.location_name,l.location_cd FROM LocationEBean l WHERE l.del_flag= ?1 order by l.location_name asc");
		query.setParameter(1, "N");
		//query.setParameter(2, "N");
				
		 resultList1 = (ArrayList<Object>) query
				.getResultList();
		}
		else if(flag.equals("LCF")||flag.equals("LCT")|| flag.equals("LCFL")||flag.equals("LCTL") ){
		Query query1 = em
				.createQuery("SELECT l.loc_cat_desc,l.loc_cat_cd FROM LocationCategoryEBean l WHERE l.del_flag= ?1 order by l.loc_cat_desc asc");
				query1.setParameter(1, "N");
				//query.setParameter(2, "N");
						
				 resultList= (ArrayList<Object>) query1
						.getResultList();
		}
		
       ArrayList<RateEBean> list = new ArrayList<RateEBean>();
       ArrayList<LevyRateDetailEBean> listLevy = new ArrayList<LevyRateDetailEBean>();
		
		
		
		if(flag.equals("LCF"))
		{
			for(int i=0;i<resultList.size();i++){	
				RateEBean rateEBean = new RateEBean();
				rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"loc_catName_from","loc_cat_from"},RateEBean.class.getName());
		
			 list.add(rateEBean);
			}
		}
		else if(flag.equals("LCT"))
		{
			for(int i=0;i<resultList.size();i++){	
				RateEBean rateEBean = new RateEBean();
				rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"loc_catName_to","loc_cat_to"},RateEBean.class.getName());
		
			 list.add(rateEBean);
			}
		}
		else if(flag.equals("LF"))
		{
			for(int i=0;i<resultList1.size();i++){	
				RateEBean rateEBean = new RateEBean();
				rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList1.get(i),new String[]{"loc_name_from","loc_cd_from"},RateEBean.class.getName());
		
			 list.add(rateEBean);
			}
		}
		else if(flag.equals("LT"))
		{
			for(int i=0;i<resultList1.size();i++){	
				RateEBean rateEBean = new RateEBean();
				rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList1.get(i),new String[]{"loc_name_to","loc_cd_to"},RateEBean.class.getName());
		
			 list.add(rateEBean);
			}
			
		}
		if(flag.equals("LCFL"))
		{
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyRateDetailEBean = new LevyRateDetailEBean();
				levyRateDetailEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"loc_catName_from","loc_cat_from"},LevyRateDetailEBean.class.getName());
		
				listLevy.add(levyRateDetailEBean);
			}
			return listLevy;
		}
		else if(flag.equals("LCTL"))
		{
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyRateDetailEBean = new LevyRateDetailEBean();
				levyRateDetailEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"loc_catName_to","loc_cat_to"},LevyRateDetailEBean.class.getName());
		
				listLevy.add(levyRateDetailEBean);
			}
			return listLevy;
		}
		else if(flag.equals("LFL"))
		{
			for(int i=0;i<resultList1.size();i++){	
				LevyRateDetailEBean levyRateDetailEBean = new LevyRateDetailEBean();
				levyRateDetailEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList1.get(i),new String[]{"loc_name_from","loc_cd_from"},LevyRateDetailEBean.class.getName());
		
				listLevy.add(levyRateDetailEBean);
			}
			return listLevy;
		}
		else if(flag.equals("LTL"))
		{
			for(int i=0;i<resultList1.size();i++){	
				LevyRateDetailEBean levyRateDetailEBean = new LevyRateDetailEBean();
				levyRateDetailEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList1.get(i),new String[]{"loc_name_to","loc_cd_to"},LevyRateDetailEBean.class.getName());
		
				listLevy.add(levyRateDetailEBean);
			}
			return listLevy;
		}
		
		
		return list;
	}   

	
	

	/*********************************************************************
	*
	* Method Name:			populateUomLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateUomLookUp(Object obj) {
		
		String flag= (String)obj;
		Query query = em.createQuery("SELECT u.uom_desc,u.uom_cd FROM UOMEBean u WHERE u.del_flag= ?1 " +
				                     "AND u.uom_cd IN (SELECT s.uom_cd FROM ServiceUomMapEBean s) order by u.uom_desc");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
          ArrayList<RateEBean> list = new ArrayList<RateEBean>();
          ArrayList<ExemptionRateDetailEBean> listExemp = new ArrayList<ExemptionRateDetailEBean>();
          ArrayList<LevyRateDetailEBean> listLevy = new ArrayList<LevyRateDetailEBean>();
          ArrayList<CancellationRateDetailEBean> listCancel = new ArrayList<CancellationRateDetailEBean>();
          ArrayList<DetentionRateDetailEBean> listDet = new ArrayList<DetentionRateDetailEBean>();
          ArrayList<RecursiveDetentionDODEBean> listDetDOD = new ArrayList<RecursiveDetentionDODEBean>();
		
		if(flag.equals("UOM")){
			for(int i=0;i<resultList.size();i++){	
				RateEBean rateEBean = new RateEBean();
				rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_desc","uom_cd"},RateEBean.class.getName());
		
			 list.add(rateEBean);
			}
		}
		else if(flag.equals("UOMFree")){
			for(int i=0;i<resultList.size();i++){	
				RateEBean rateEBean = new RateEBean();
				rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"free_uom_desc","free_period_uom_cd"},RateEBean.class.getName());
		
			 list.add(rateEBean);
			}
			
		}
		if(flag.equals("UOMExemp")){
			for(int i=0;i<resultList.size();i++){	
				ExemptionRateDetailEBean exempEBean = new ExemptionRateDetailEBean();
				exempEBean=(ExemptionRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_desc","uom_cd"},ExemptionRateDetailEBean.class.getName());
		
				listExemp.add(exempEBean);
				
			}
			return listExemp;
		}
		else if(flag.equals("UOMFreeExemp")){
			for(int i=0;i<resultList.size();i++){	
				ExemptionRateDetailEBean exempEBean = new ExemptionRateDetailEBean();
				exempEBean=(ExemptionRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"free_uom_desc","free_period_uom_cd"},ExemptionRateDetailEBean.class.getName());
		
				listExemp.add(exempEBean);
				
			}
			return listExemp;
		}
		if(flag.equals("UOMLevy")){
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
				levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_desc","uom_cd"},LevyRateDetailEBean.class.getName());
		
				listLevy.add(levyEBean);
				
			}
			return listLevy;
		}
		else if(flag.equals("UOMFreeLevy")){
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
				levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"free_uom_desc","free_period_uom_cd"},LevyRateDetailEBean.class.getName());
		
				listLevy.add(levyEBean);
				
			}
			return listLevy;
		}
		if(flag.equals("UOMCancellation")){
			for(int i=0;i<resultList.size();i++){	
				CancellationRateDetailEBean cancellationEBean = new CancellationRateDetailEBean();
				cancellationEBean=(CancellationRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_desc","uom_cd"},CancellationRateDetailEBean.class.getName());
		
				listCancel.add(cancellationEBean);
				
			}
			return listCancel;
		}
		else if(flag.equals("UOMMAX")){
			for(int i=0;i<resultList.size();i++){	
				CancellationRateDetailEBean cancellationEBean = new CancellationRateDetailEBean();
				cancellationEBean=(CancellationRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"period_uom_desc","max_perd_limit_uom_cd"},CancellationRateDetailEBean.class.getName());
		
				listCancel.add(cancellationEBean);
				
			}
			return listCancel;
		}
		else if(flag.equals("UOMDetention")){
			for(int i=0;i<resultList.size();i++){	
				DetentionRateDetailEBean detentionEBean = new DetentionRateDetailEBean();
				detentionEBean=(DetentionRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_desc","uom_cd"},DetentionRateDetailEBean.class.getName());
		
				listDet.add(detentionEBean);
				
			}
			return listDet;
		}
		else if(flag.equals("UOMDetentionDOD")){
			for(int i=0;i<resultList.size();i++){	
				RecursiveDetentionDODEBean detentionDODEBean = new RecursiveDetentionDODEBean();
				detentionDODEBean=(RecursiveDetentionDODEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"uom_desc","uom_cd"},RecursiveDetentionDODEBean.class.getName());
		
				listDetDOD.add(detentionDODEBean);
				
			}
			return listDetDOD;
		}
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVesselTypeLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVesselTypeLookUp(Object obj) {
		
		String param =(String)obj;
		Query query = em.createQuery("SELECT v.vsl_type_name,v.vsl_type_cd FROM VesselTypeEBean v WHERE v.del_flag= ?1");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		
         ArrayList<RateEBean> list = new ArrayList<RateEBean>();
         ArrayList<LevyRateDetailEBean> levylist = new ArrayList<LevyRateDetailEBean>();
         
         if(param.equals("VTR")){
         
		         for(int i=0;i<resultList.size();i++){	
		 			RateEBean rateEBean = new RateEBean();
		 			rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vesseltype","vsl_type_cd"},RateEBean.class.getName());
		 	
		 		 list.add(rateEBean);
		 		}
            }
         else if(param.equals("VTL"))
         {
        	  for(int i=0;i<resultList.size();i++){	
        		  LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
        		  levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vesseltype","vessel_type_cd"},LevyRateDetailEBean.class.getName());
		 	
		 			levylist.add(levyEBean);
		 		}
        	  return levylist;
         }
         
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateApplicationRateLookUp
	* Date of Creation:		01-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateApplicationRateLookUp(Object obj) {
		
		String param =(String)obj;
		if(param.equals("Rate"))
		{
				Query query = em.createQuery("SELECT r.rate_cd,r.rate_details FROM RateEBean r WHERE r.del_flag= ?1 order by r.rate_cd asc");
				query.setParameter(1, "N");
				@SuppressWarnings("unchecked")
				ArrayList<Object> resultList = (ArrayList<Object>) query
						.getResultList();
				
		         ArrayList<RateEBean> list = new ArrayList<RateEBean>();
				
				
				for(int i=0;i<resultList.size();i++){	
					RateEBean rateEBean = new RateEBean();
					rateEBean=(RateEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"applicable_rate_cd","application_rate_detail"},RateEBean.class.getName());
			
				 list.add(rateEBean);
				}
				
				
				return list;
		}else if(param.equals("Levy"))
		{
			Query query = em.createQuery("SELECT r.rate_cd,r.rate_details FROM RateEBean r WHERE r.del_flag= ?1 order by r.rate_cd asc");
			query.setParameter(1, "N");
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			
	         ArrayList<LevyRateDetailEBean> list = new ArrayList<LevyRateDetailEBean>();
			
			
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
				levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"applicable_rate_cd","application_rate_detail"},LevyRateDetailEBean.class.getName());
		
			 list.add(levyEBean);
			}
			return list;
		}
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLookUp(Object obj) {

		String param=(String)obj;
		Query query = em
		.createQuery(" SELECT p.port_nm,p.port_cd FROM PortEBean p WHERE p.del_flag=?1 ORDER BY P.port_nm ASC ");
		query.setParameter(1, "N");
		//query.setParameter(2, "N");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		
        ArrayList<ExemptionRateDetailEBean> list = new ArrayList<ExemptionRateDetailEBean>();
        ArrayList<LevyRateDetailEBean> levylist = new ArrayList<LevyRateDetailEBean>();
		
		if(param.equals("PE"))
		{
		for(int i=0;i<resultList.size();i++){	
			ExemptionRateDetailEBean erEBean = new ExemptionRateDetailEBean();
			erEBean=(ExemptionRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"next_last_port_call_Desc","next_last_port_call"},ExemptionRateDetailEBean.class.getName());
	
		 list.add(erEBean);
		}
		
		}
		else if(param.equals("CTL"))
		{
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
				levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"callingto","port_call_to"},LevyRateDetailEBean.class.getName());
		
				levylist.add(levyEBean);
			}
			return levylist;
		}
		else if(param.equals("CFL"))
		{
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
				levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"callingfrom","port_call_from"},LevyRateDetailEBean.class.getName());
		
				levylist.add(levyEBean);
			}
			return levylist;
		}
		return list;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateLevyClassLookUp
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateLevyClassLookUp(Object obj) {
      String param = (String)obj;
		if(param.equals("OL"))
      {  
	    	Query query = em
			.createQuery(" SELECT l.levy_details,l.levy_cd FROM LevyRateDetailEBean l WHERE l.del_flag=?1 order by l.levy_details asc");
			query.setParameter(1, "N");
			//query.setParameter(2, "N");
					
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
	
			
	        ArrayList<LevyRateDetailEBean> list = new ArrayList<LevyRateDetailEBean>();
			
			
			for(int i=0;i<resultList.size();i++){	
				LevyRateDetailEBean levyrateEBean = new LevyRateDetailEBean();
				levyrateEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"levy_applied_detail","applied_levy_cd"},LevyRateDetailEBean.class.getName());
		
			 list.add(levyrateEBean);
			}
			return list;
      }
      else if(param.equals("LC"))
      {
    	  
    	  Query query = em
    				.createQuery(" SELECT l.levy_class_details,l.levy_class_cd FROM LevyEBean l WHERE l.del_flag=?1 order by l.levy_class_details asc");
    				query.setParameter(1, "N");
    				//query.setParameter(2, "N");
    						
    				@SuppressWarnings("unchecked")
    				ArrayList<Object> resultList = (ArrayList<Object>) query
    						.getResultList();
    		
    				
    		        ArrayList<LevyRateDetailEBean> list = new ArrayList<LevyRateDetailEBean>();
    				
    				
    				for(int i=0;i<resultList.size();i++){	
    					LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
    					levyEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"levy_class_details","lavy_class_cd"},LevyRateDetailEBean.class.getName());
    			
    				 list.add(levyEBean);
    				}
    				return list;
    	  
      }
		return null;
	
	}


	
//	 /*********************************************************************
//	*
//	* Method Name:			getMaxPortCallSrlNo
//	* Date of Creation:		12-AUG-2011
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		String
//	* Outputs:				String
//	* Purpose:				To generate Port Call Srl. No. as PK depending on Voyage Code.
//	*
//	********************************************************************/	
//	
//    private int getMaxCmoSrlNo(String cmo_no)
//    {
//    	Query query = em
//		.createQuery("SELECT max(c.srl_no) "
//				+ " FROM CmoApplicationDetailEBean c where c.cmo_no LIKE ?1 ");
//		query.setParameter(1, cmo_no);
//		
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//				
//		if(resultList.get(0) == null)
//		{
//			return (0);
//		}
//		else
//		{
//			return Integer.parseInt((String) resultList.get(0));
//		}
//    }
//    
//	/*********************************************************************
//	*
//	* Method Name:			populateCargoLookUp
//	* Date of Creation:		01-NOV-2011
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To populate the lookup
//	*
//	********************************************************************/
//	@Override
//	public Object populateCargoLookUp(Object obj) {
//
//		Query query = em
//		.createQuery("SELECT c.cargo_type_desc,c.cargo_type_cd FROM POScargoTypeEBean c WHERE c.del_flag=?1 ");
//		query.setParameter(1, "N");
//		
//				
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		
//        ArrayList<LevyRateDetailEBean> list = new ArrayList<LevyRateDetailEBean>();
//		
//		
//		for(int i=0;i<resultList.size();i++){	
//			LevyRateDetailEBean cargoEBean = new LevyRateDetailEBean();
//			cargoEBean=(LevyRateDetailEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"cargo_type_name","cargo_type"},LevyRateDetailEBean.class.getName());
//	
//		 list.add(cargoEBean);
//		}
//		return list;
//	}
	
	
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
	
	//@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
		}



	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
   		RateEBean rateEBean = new RateEBean();
   		rateEBean = em.find(RateEBean.class,(String) obj);
   		ModelUtil.loadData(rateEBean.getExemptionRateDetailEBean());
   		ModelUtil.loadData(rateEBean.getLevyRateDetailEBean());
   		ModelUtil.loadData(rateEBean.getCancellationRateDetailEBean());
   		ModelUtil.loadData(rateEBean.getDetentionRateDetailEBean());
   		ModelUtil.loadData(rateEBean.getDetentionRateDetailEBean());
   		
   		for(int ctr = 0;rateEBean.getDetentionRateDetailEBean() !=null && ctr < rateEBean.getDetentionRateDetailEBean().size();ctr++)
		{
			ModelUtil.loadData(((DetentionRateDetailEBean)rateEBean.getDetentionRateDetailEBean().get(ctr)).getRecursiveDetentionDODEBean());
		}//End of For loop
   					
   		return rateEBean;
		
	}	

	/*
	 ***************** look up get tranisent varible :starts*********************************************
	 ******************************************************************************************** 
	 */
	
	/*********************************************************************
	*
	* Method Name:			getLocname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getLocCatname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		LocationCategoryEBean locationCatEBean = new LocationCategoryEBean();
		locationCatEBean = em.find(LocationCategoryEBean.class,str);
		String locCatName = locationCatEBean.getLoc_cat_desc();
		
		return locCatName;
	}
//	/*********************************************************************
//	*
//	* Method Name:			getCargotypenow
//	* Date of Creation:		01-NOV-2011
//	* Author Name:			Data Core India Pvt. Ltd.
//	* Inputs Params:		Object
//	* Outputs:				Object
//	* Purpose:				To populate the lookup
//	*
//	********************************************************************/
//	@Override
//	public Object getCargotypenow(Object obj) {
//		// TODO Auto-generated method stub	
//		 
//		String str = (String)obj;
//	
//		POScargoTypeEBean catgoEBean = new POScargoTypeEBean();
//		catgoEBean = em.find(POScargoTypeEBean.class,str);
//		String cargoName = catgoEBean.getCargo_type_desc();
//		return cargoName;
//	}
	
	/*********************************************************************
	*
	* Method Name:			getLocname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getLocname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		LocationEBean locationEBean = new LocationEBean();
		locationEBean = em.find(LocationEBean.class,str);
		String locName = locationEBean.getLocation_name();
		return locName;
	}
	
	/*********************************************************************
	*
	* Method Name:			getUOMname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getUOMname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		UOMEBean uomEBean = new UOMEBean();
		uomEBean = em.find(UOMEBean.class,str);
		String uom = uomEBean.getUom_desc();
		return uom;
	}
	
	/*********************************************************************
	*
	* Method Name:			getPortname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getPortname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		PortEBean portEBean = new PortEBean();
		portEBean = em.find(PortEBean.class,str);
		String portName = portEBean.getPort_nm();
		return portName;
	}
	
	/*********************************************************************
	*
	* Method Name:			getRatename
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getRatename(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		RateEBean rateEBean = new RateEBean();
		rateEBean = em.find(RateEBean.class,str);
		String ratedetail = rateEBean.getRate_details();
		return ratedetail;
	}
	/*********************************************************************
	*
	* Method Name:			getVesselname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getVesselname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		VesselTypeEBean vesselTypeEBean = new VesselTypeEBean();
		vesselTypeEBean = em.find(VesselTypeEBean.class,str);
		String vesslName = vesselTypeEBean.getVsl_type_name();
		return vesslName;
	}
	/*********************************************************************
	*
	* Method Name:			getServicename
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getServicename(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		ServiceEBean serviceEBean = new ServiceEBean();
		serviceEBean = em.find(ServiceEBean.class,str);
		String serviceName = serviceEBean.getService_desc();
		return  serviceName;
	}
	
	/*********************************************************************
	*
	* Method Name:			getServicekey
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object getServicekey(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	    String pkey ="";
		ServiceEBean serviceEBean = new ServiceEBean();
		serviceEBean = em.find(ServiceEBean.class,str);
		String servicetypecd = serviceEBean.getService_type_cd();
		Query query1=em.createNativeQuery(" select x.PKEY from TC_GN_M_SYSTEMPARAMS x where x.PVAL = '"+servicetypecd+"'");
		ArrayList<Object> newResultList = (ArrayList<Object>) query1
				.getResultList();
		if(newResultList==null ||newResultList.size()==0 )
		{
		    pkey ="";
		}
		else{
			pkey = newResultList.get(0).toString();
		}
		
		return  pkey;
	}
	/*********************************************************************
	*
	* Method Name:			getLevyname
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getLevyname(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		LevyEBean levyEBean = new LevyEBean();
		levyEBean = em.find(LevyEBean.class,str);
		String levyDetail = levyEBean.getLevy_class_details();
		return levyDetail;
	}
	
	/*********************************************************************
	*
	* Method Name:			getLevyratename
	* Date of Creation:		01-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object getLevyratename(Object obj) {
		// TODO Auto-generated method stub	
		 
		String str = (String)obj;
	
		LevyRateDetailEBean levyEBean = new LevyRateDetailEBean();
		levyEBean = em.find(LevyRateDetailEBean.class,str);
		String levyDetail = levyEBean.getLevy_applied_detail();
		return levyDetail;
	}
	
	
	/*
	 ***************** look up get tranisent varible ends*********************************************
	 ******************************************************************************************** 
	 */
}
