package model.railwayOperation.transaction.refund;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;


/**
 * Session Bean implementation class RefundSBean
 */
@Stateless
public class RailRefundSBean implements RailRefundSBeanRemote, RailRefundSBeanLocal {


	    /**
	     * Default constructor. 
	     */
	    public RailRefundSBean() {
	        // TODO Auto-generated constructor stub
	    }
	    @PersistenceContext
		EntityManager em;
	    private final DateFormat yyyyFormat = new SimpleDateFormat("yyyy");
		
	    /*********************************************************************
		*
		* Method Name:			getAutoGenPKForRakeNo
		* Date of Creation:		22-JUN-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To retrieve a max primary key
		*
		********************************************************************/	
		
		private String getAutoGenPKForRefundBillNo()
		{
			// 'Financial Year(11-12)'/A/Auto Generated No //
			Date finYr=new Date();
			String yr = yyyyFormat.format(finYr);
			int currentYear=Integer.parseInt(yr);
			
			String finYearFormat=Integer.toString(currentYear);
			
			Query query = em.createNativeQuery(" SELECT  lpad(MAX(to_number(substr(r.refund_bill_no,6))+1),5,'0') FROM RO_TH_RAIL_REFUND r WHERE SUBSTR(r.refund_bill_no,2,4)='"+finYearFormat+"'");
					
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
					
			String maxPk = "";//finYearFormat+"/00001/RO/RFND"; // Default value; when no data in the Table.
			if(resultList.get(0) != null)
			{
				maxPk = "R"+finYearFormat+resultList.get(0).toString();
			}else{
				maxPk = "R"+finYearFormat+"00001" ; //finYearFormat+"/"+resultList.get(0).toString()+"/RO/RFND";
			}
			
			return maxPk;
			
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
	    @Override
		public Object add(Object obj) {
			// TODO Auto-generated method stub
	    	
	    	RailRefundHdrEBean refundHdrEBean = (RailRefundHdrEBean) obj;

			try {
				
				String refundBillNo = this.getAutoGenPKForRefundBillNo();
				
				refundHdrEBean.setRefund_bill_no(refundBillNo);
				
							
				// Detail Starts
				
				if(refundHdrEBean.getRefundDtl() != null)
				{
					ArrayList dtlList = (ArrayList)refundHdrEBean.getRefundDtl();
						
					for(int srl = 0;dtlList != null && srl < dtlList.size();srl++)
					{
						RailRefundDtlEBean dtlEBean = (RailRefundDtlEBean)dtlList.get(srl);
						dtlEBean.setRefund_bill_no(refundHdrEBean.getRefund_bill_no());
						if(dtlEBean.getRefunded()==null)
						{
						dtlEBean.setRefunded("N");
						}
					}
				}
				em.persist(refundHdrEBean);
				em.flush();
				
				return new String[] { "success",refundHdrEBean.getRefund_bill_no()};	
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

			RailRefundHdrEBean refundHdrEBean = (RailRefundHdrEBean) obj;
			
			try{			
				if(refundHdrEBean.getRefundDtl() != null)
				{
					ArrayList dtlList = (ArrayList)refundHdrEBean.getRefundDtl();
						
					for(int srl = 0;dtlList != null && srl < dtlList.size();srl++)
					{
						RailRefundDtlEBean dtlEBean = (RailRefundDtlEBean)dtlList.get(srl);
						dtlEBean.setRefund_bill_no(refundHdrEBean.getRefund_bill_no());
						if(dtlEBean.getRefunded()==null)
						{
						dtlEBean.setRefunded("N");
						}
					}
				}
				
				em.merge(refundHdrEBean);
				em.flush();

				return new String[] { "success",refundHdrEBean.getRefund_bill_no()};	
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
			
			try{
				RailRefundHdrEBean refundHdrEBean=(RailRefundHdrEBean) em.find(RailRefundHdrEBean.class, obj.toString());
				ModelUtil.loadData(refundHdrEBean.getRefundDtl());
				
					em.remove(refundHdrEBean);
					
					return new String[] {"success", obj.toString()};
				}
	   		catch (Exception e) {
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
		}

		/*********************************************************************
		*
		* Method Name:			deleteDtl
		* Date of Creation:		26-JUL-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To delete a record from DataBase.
		*
		********************************************************************/	
		
		@Override
		public Object deleteDtl(Object ob) {
			try{
				String[] pk=(String[]) ob;
				RailRefundDtlEBean dtlEBean=(RailRefundDtlEBean) em.find(RailRefundDtlEBean.class,new RailRefundDtlPK(pk[0],pk[1]));
				
				em.remove(dtlEBean);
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
		* Method Name:			filteredShow
		* Date of Creation:		04-JUL-2012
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
			
			String refundBillNo = "%" + (String)ob[0].toUpperCase() + "%";
			String refundDt_s = "%" + (String)ob[1].toUpperCase() + "%";
			String totRefundAmt = "%" + (String)ob[2].toUpperCase() + "%";
			
			Query query = null;
		
			String 	q = ("SELECT r from RailRefundHdrEBean r " +
						" WHERE NVL(UPPER(r.refund_bill_no),' ') LIKE ?1 "+
					  	" AND UPPER(NVL(TO_CHAR(r.refund_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "+
					 	" AND NVL(UPPER(r.tot_refund_amt),' ') LIKE ?3 ");
				
				query = em.createQuery(q);
			
			query.setParameter(1, refundBillNo);
			query.setParameter(2, refundDt_s );
			query.setParameter(3, totRefundAmt);
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

			return resultList;	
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

				String[] pk=(String[]) obj;
				RailRefundHdrEBean refundHdrEBean=(RailRefundHdrEBean) em.find(RailRefundHdrEBean.class,pk[0].toString());
				ModelUtil.loadData(refundHdrEBean.getRefundDtl());
				
				return refundHdrEBean;
			}
			
		
		/*********************************************************************
		*
		* Method Name:			lookUpForVslDtl
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup table
		*
		********************************************************************/	
		
		@Override
		public Object lookUpForVslDtl(Object ob) {

//			Query query = em.createQuery("SELECT view FROM VesselInfoViewEBean view ");
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//			return holder;
			return null;
		}
		
		/*********************************************************************
		*
		* Method Name:			lookupEndorsment
		* Date of Creation:		23-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To populate the lookup table
		*
		********************************************************************/	
		
		@Override
		public Object lookupEndorsment(Object ob) {

			Query query = em.createQuery("SELECT e FROM EndorsementHdrEBean e ");
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			return holder;
			
		}

		/*********************************************************************
		*
		* Method Name:			populateEndorsementDtl
		* Date of Creation:		26-JUL-2011
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To add a record in DataBase.
		*
		*********************************************************************/	
	   
	    @Override
	    public Object populateEndorsementDtl(Object ob) {
	    
	    	String[] params=(String[]) ob;
	    	
	    	String s =(" SELECT endr_bill_no, asst_bill_no, vessel_no, e.cargo_cd, cargo_cont_flag, ass_loaded_20, ass_loaded_above_20, " +
	    				" ass_empty_20, ass_empty_above_20, ass_cargo_qty, round(ass_amt,0), round(ass_st_amt,0), ass_tds_amt, act_loaded_20, act_loaded_above_20, " +
	    				" act_empty_20, act_empty_above_20, act_cargo_qty, round(act_amt,0), round(act_st_amt,0), act_tds_amt, round(refund_amt,0), endorsed," +
	    				" round(tot_ass_amt,0), round(tot_act_amt,0), round((refund_amt+(ass_st_amt-act_st_amt)),0) tot_refund_amt,e.created_by, e.created_on,c.cargo_cd_desc " +
	    				" from RO_TD_ENDORSE_RAIL e,VS_M_CARGOMST c " +
	    				" WHERE e.cargo_cd=c.cargo_cd (+) " +
	    				" AND e.endr_bill_no='"+params[0]+"' ");
	    	
	    		
	    	Query query=em.createNativeQuery(s);

	    	@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			ArrayList<Object> newList=new ArrayList<Object>();
			
			for(int i=0;i<resultList.size();i++) {
				
				RailRefundDtlEBean refundDtlEBean = new RailRefundDtlEBean();
				
				Object[] result=(Object[]) resultList.get(i);
				
				if(result[1]!=null)
					refundDtlEBean.setAsst_bill_no(result[1].toString());
				else
					refundDtlEBean.setAsst_bill_no("0");
				
				if(result[2]!=null)
					refundDtlEBean.setVessel_no(result[2].toString());
				else
					refundDtlEBean.setVessel_no("0");
				
				if(result[3]!=null)
					refundDtlEBean.setCargo_cd(result[3].toString());
				else
					refundDtlEBean.setCargo_cd("0");
				
				if(result[4]!=null)
					refundDtlEBean.setCargo_cont_flag(result[4].toString());
				else
					refundDtlEBean.setCargo_cont_flag("0");
				
				if(result[5]!=null)
					refundDtlEBean.setAss_loaded_20(result[5].toString());
				else
					refundDtlEBean.setAss_loaded_20("0");
				
				if(result[6]!=null)
					refundDtlEBean.setAct_loaded_above_20(result[6].toString());
				else
					refundDtlEBean.setAct_loaded_above_20("0");
				
				if(result[7]!=null)
					refundDtlEBean.setAss_empty_20(result[7].toString());
				else
					refundDtlEBean.setAss_empty_20("0");
				
				if(result[8]!=null)
					refundDtlEBean.setAss_empty_above_20(result[8].toString());
				else
					refundDtlEBean.setAss_empty_above_20("0");
				
				if(result[9]!=null)
					refundDtlEBean.setAss_cargo_qty(result[9].toString());
				else
					refundDtlEBean.setAss_cargo_qty("0");
				
				if(result[10]!=null)
					refundDtlEBean.setAss_amt(result[10].toString());
				else
					refundDtlEBean.setAss_amt("0");
				
				if(result[11]!=null)
					refundDtlEBean.setAss_st_amt(result[11].toString());
				else
					refundDtlEBean.setAss_st_amt("0");
				
				if(result[13]!=null)
					refundDtlEBean.setAct_loaded_20(result[13].toString());
				else
					refundDtlEBean.setAct_loaded_20("0");
				
				if(result[14]!=null)
					refundDtlEBean.setAct_loaded_above_20(result[14].toString());
				else
					refundDtlEBean.setAct_loaded_above_20("0");
				
				if(result[15]!=null)
					refundDtlEBean.setAct_empty_20(result[15].toString());
				else
					refundDtlEBean.setAct_empty_20("0");
				
				if(result[16]!=null)
					refundDtlEBean.setAct_empty_above_20(result[16].toString());
				else
					refundDtlEBean.setAct_empty_above_20("0");
				
				if(result[17]!=null)
					refundDtlEBean.setAct_cargo_qty(result[17].toString());
				else
					refundDtlEBean.setAct_cargo_qty("0");
				
				if(result[18]!=null)
					refundDtlEBean.setAct_amt(result[18].toString());
				else
					refundDtlEBean.setAct_amt("0");
				
				if(result[19]!=null)
					refundDtlEBean.setAct_st_amt(result[19].toString());
				else
					refundDtlEBean.setAct_st_amt("0");
				
				if(result[21]!=null)
					refundDtlEBean.setRefund_amt(result[21].toString());
				else
					refundDtlEBean.setRefund_amt("0");
				
				if(result[23]!=null)
					refundDtlEBean.setTot_ass_amt(result[23].toString());
				else
					refundDtlEBean.setTot_ass_amt("0");
				
				if(result[24]!=null)
					refundDtlEBean.setTot_act_amt(result[24].toString());
				else
					refundDtlEBean.setTot_act_amt("0");
				
				if(result[25]!=null)
					refundDtlEBean.setTot_refund_amt(result[25].toString());
				else
					refundDtlEBean.setTot_refund_amt("0");
				
				if(result[26]!=null)
					refundDtlEBean.setCreated_by(result[26].toString());
				
				if(result[27]!=null)
					refundDtlEBean.setCreated_on((Date)result[27]);
				
				if(result[28]!=null)
					refundDtlEBean.setCargoDesc(result[28].toString());
				
				
				newList.add(refundDtlEBean);
			}
	
	return newList;
	
}
	    
		/*********************************************************************
		*
		* Method Name:			getErrorOracle
		* Date of Creation:		28-MAY-2012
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
	}
		
		

