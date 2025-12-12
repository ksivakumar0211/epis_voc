package model.containerOperations.transaction.assessment;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;


import model.containerOperations.master.electricityCharges.ElectricityChargesEBean;
import model.containerOperations.master.handlingCharges.HandlingChargesEBean;
import model.containerOperations.master.hazardousCharges.HazardousChargesEBean;
import model.containerOperations.master.rentalCharges.RentalChargesEBean;
import model.containerOperations.master.wharfageCharges.WharfageChargesEBean;
import model.containerOperations.transaction.advancedContainers.AdvancedContainersEBean;
import model.containerOperations.transaction.advancedContainers.AdvancedContainersEBeanPK;
import model.containerOperations.transaction.sorEBean.SorEBean;
import model.containerOperations.util.Container;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.currencyExchangeRate.CurrencyExchangeRateEBean;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class AssessmentSBean implements AssessmentSBeanLocal, AssessmentSBeanRemote{
	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    /**
     * Default constructor. 
     */
    public AssessmentSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		boolean fetchedCFS=false;
   		AssessmentHeaderEBean header = (AssessmentHeaderEBean) obj;
   		String eduArr[]=getEdu().split("#");
   		
   		
   		float serviceTax=Float.parseFloat(header.getService_tax_amt());
   		
   		float edu=(serviceTax*Float.parseFloat(eduArr[0]))/100;
   		float eduHigher=(Float.parseFloat(eduArr[1]))/100;
   		
   		
   		String assessment_no = getAssessmentNumber();
   		header.setAssessment_no(assessment_no);
   		header.setAssessment_date(new Date());
   		header.setEdu_cess_charge(String.valueOf(edu));
   		header.setHigher_edu_cess_charge(String.valueOf(eduHigher));
   		
   		//header.setPayment_mode("E");
   		
   		String currency=null;
   		
   		String cfs_no = null;
   		
   		String yr=null;
   		String sl=null;
   		String code="CT/END";
   		try{
   			userTransaction.begin();
   			ArrayList<AssessmentDetailEBean> detailList = (ArrayList<AssessmentDetailEBean>) header.getAssessmentDetailEBeans();
   			for(AssessmentDetailEBean detail:detailList)
   			{
   				if(!fetchedCFS)
   				{
   					cfs_no = getCFSNo();
   					String cfsArr[]=cfs_no.split("/");
   					yr=cfsArr[0];
   					sl=	cfsArr[1];
   					fetchedCFS=true;
   				}else{
   					sl=getSerialKey(sl);
   					cfs_no=yr+"/"+sl+"/"+code;
   					
   				}
   				
   				
   				detail.setCfs_no(cfs_no);
   				detail.setAssessment_date(header.getAssessment_date());
   				detail.setAssessment_no(header.getAssessment_no());
   				detail.setCfs_date(new Date());
   				detail.setCreated_by(header.getCreated_by());
   				detail.setCreated_on(header.getCreated_on());
   				detail.setModified_by(header.getModified_by());
   				detail.setModified_on(header.getModified_on());
   				detail.setHours_consumed(detail.getHours());
   				currency=detail.getCurrency();
   				
   				detail.setService_consumed("Yes");
   				/*if(detail.getTransaction_type_id().startsWith("RC"))
   				{
   					detail.setService_consumed("Yes");
   					detail.setService_consumed_date(new Date());
   				}*/
   				
   				
   				
   				Thread.sleep(50);
   			}
   			header.setCurrency(currency);
   			em.persist(header);
   			em.flush();
   			
   			// EDI Message Start
   			
   			if (header.getPayment_mode().equals("E")) {
				
				for (int i = 0; i < detailList.size() ; i++)
				{
					AssessmentDetailEBean detail=(AssessmentDetailEBean) detailList.get(i);
					
					Object[] objt = { detail.getCfs_no() };
					CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean) this.getCounterPaymentEBean(objt);
					Object retObj = this.returnEDIMsgForAssessment(counterPaymentEBean);
					String msg = retObj.toString();
					String filename = msg.substring(17, 25);
					String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);
					String fileName = filename + ".dbn";
					File dir = new File(dirName);
					if (dir.exists()) {
						System.out.println("Directory already exists");

					} else {
						System.out.println("New Directory creation");
						dir.mkdirs();
					}
					File actualFile = new File(dir, fileName);
					if (actualFile.createNewFile())
						System.out.println("File is created");
					try {
						BufferedWriter out = new BufferedWriter(new FileWriter(
								actualFile));
						String outText = msg.toString();
						out.write(outText);
						out.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				
				
			}
   			
   			// EDI Message End
   			userTransaction.commit();
   			return new String[] { "success", "..."};
   		}catch(Exception e){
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
   			
   		}
   		
   		
   		
   		
   		
   	}
   	
   	
   	
   	
   	@Override
   	public Object getExchangeRate(String date_s)
   	{ 
//   		CurrencyExchangeRateEBean rate = new CurrencyExchangeRateEBean();
   		Query query = null;
   		String 	q = ("select e from CurrencyExchangeRateEBean e");// where exchange_date in (select max(exchange_date) from CurrencyExchangeRateEBean)");
   		query = em.createQuery(q);
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
  		Object object = resultList.get(1);
   		
   		return object;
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
   		SorEBean sorEBean = (SorEBean) obj;
   		
   		try {
   			userTransaction.begin();
   			
   			em.merge(sorEBean);
   			em.flush();
   			
   			userTransaction.commit();
   			return new String[] { "success", "?"};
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

   	@Override
   	public Object delete(Object obj) {
   		try {
   			userTransaction.begin();
   			String pk = (String)obj;
 			SorEBean sorEBean = em.find(SorEBean.class, pk);
			if(sorEBean != null)
			{
			    em.remove(sorEBean);
				return new String[] { "success"};
			}
			userTransaction.commit();
			return new String[] { "unsuccess"};
		} catch (Exception e) {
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
		}// end of try-catch block;

   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@SuppressWarnings("unchecked")
	@Override
   	public Object getByPK(Object obj) {
		try {
			userTransaction.begin();
			
			String[] pksSp =  (String[]) obj;
			Query query0 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			Query query1 = em.createQuery(" Select a.agent_nm from	AgentRegistrationEBean a where  a.party_cd=?1");
			AssessmentHeaderEBean assHBean = new AssessmentHeaderEBean();
			assHBean = em.find(AssessmentHeaderEBean.class, pksSp[0]);
			query0.setParameter(1, assHBean.getVcn());
			ArrayList<VesselInfoViewEBean> vsslViewList=(ArrayList<VesselInfoViewEBean>) query0.getResultList();
			if(vsslViewList!=null&&vsslViewList.size()>0)
			{
				VesselInfoViewEBean view=vsslViewList.get(0);
				assHBean.setVessel_name(view.getVessel_name());
				assHBean.setVessel_number(view.getVessel_no());
//   			query1.setParameter(1, view.getParty_cd());
				query1.setParameter(1, assHBean.getAgent_cd());
				ArrayList<String> agentNameList=(ArrayList<String>) query1.getResultList();
				if(agentNameList!=null&&agentNameList.size()>0)
				{
					assHBean.setAgent_name(agentNameList.get(0));
				}
				
			}
			
			userTransaction.commit();			
			return assHBean;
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
			return null;
		}
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
  /* 	@Override
   	public Object showForAdd(Object obj) {
   		   		
   		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM SorEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}*/
   	
   	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		24-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	/*public Boolean duplicatePK(Object obj){
		EndorsementEBean bean = (EndorsementEBean)obj;
		
		Query query = em.createQuery("SELECT e FROM EndorsementEBean e WHERE e.cont_log_srlno=?1 AND e.log_sheet_no=?2 AND e.container_no=?3 ");
		query.setParameter(1, bean.getCont_log_srlno());
		query.setParameter(2, bean.getLog_sheet_no());
		query.setParameter(3, bean.getContainer_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList != null&&resultList.size()>0){
			return true;
		}
		return false;
	}*/
	
	/*public Object getAllEms(){
		Query query = em.createQuery("SELECT p FROM SorEBean p order by p.rent_no");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		return resultList;
	}*/
	
/*	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "AdvancedContainersEBean", em);
	}*/

	@Override
	public Object getAgent() {
		
		ArrayList<AdvancedContainersEBean> advancedContainersEBeanList=new ArrayList<AdvancedContainersEBean>();
		Query query = em.createQuery(" select distinct s.agent_cd  from AdvancedContainersEBean s");
		Query query1 = em.createQuery(" Select a.agent_nm from	AgentRegistrationEBean a where  a.party_cd=?1");
		@SuppressWarnings("unchecked")
		ArrayList<String> agentList=(ArrayList<String>) query.getResultList();
		for(String agent_cd:agentList)
		{
			AdvancedContainersEBean advancedContainersEBean=new AdvancedContainersEBean();
			query1.setParameter(1, agent_cd);
			@SuppressWarnings("unchecked")
			ArrayList<String> agentNameList=(ArrayList<String>) query1.getResultList();
			if(agentNameList!=null&&agentNameList.size()>0)
			advancedContainersEBean.setAgent_name(agentNameList.get(0));
			advancedContainersEBean.setAgent_cd(agent_cd);
			advancedContainersEBeanList.add(advancedContainersEBean);
			
		}
		
		
		
		
		
		return advancedContainersEBeanList;
	}
	@SuppressWarnings("unchecked")
	@Override
	public Object getVCN(String agentCode) {
		ArrayList<AdvancedContainersEBean> advancedContainersEBeanList=new ArrayList<AdvancedContainersEBean>();
		Query query0 = em.createQuery("SELECT v.vessel_no FROM VesselNoEBean v where v.calinv_vcn=?1");
		Query query = em.createQuery(" select distinct s.vcn from AdvancedContainersEBean s where s.agent_cd=?1 order by vcn desc");
		
		Query query1=em.createQuery("select v.vessel_name from VesselProfileEBean v  where v.imo_number=(select distinct p.imo_number from CALINVEBean p where p.calinv_vcn=?1)");
		query.setParameter(1, agentCode);
		ArrayList<String> vcnList=(ArrayList<String>) query.getResultList();
		for(String vcn:vcnList)
		{
			AdvancedContainersEBean advancedContainersEBean=new AdvancedContainersEBean();
			advancedContainersEBean.setVcn(vcn);
			query0.setParameter(1, vcn);
			query1.setParameter(1, vcn);
			ArrayList<String> vesselNameList=(ArrayList<String>) query1.getResultList();
			if(vesselNameList!=null&&vesselNameList.size()>0)
			{
				
				advancedContainersEBean.setVessel_name(vesselNameList.get(0))	;
			}
			ArrayList<String> vesselNumberList=(ArrayList<String>) query0.getResultList();
			if(vesselNumberList!=null&&vesselNumberList.size()>0)
			{
				
				advancedContainersEBean.setVessel_number(vesselNumberList.get(0))	;
			}
			
			advancedContainersEBeanList.add(advancedContainersEBean);
		}
		return advancedContainersEBeanList;
	}

	/*********************************************************************
	*
	* Method Name:			getEndorsementNumber
	* Date of Creation:		24-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Endorsement Number
	*
	********************************************************************/
	
	public String getAssessmentNumber() {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String endorsementNo=null;
		try {
			cs = conn.prepareCall("{? = call CT_ENDORSE_NO_GEN_FUNC(?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "CT/END");
			cs.execute();
			endorsementNo=cs.getString(1);
			return endorsementNo;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}
		}
		return endorsementNo;
	}
	
	/*********************************************************************
	*
	* Method Name:			getCFSNo
	* Date of Creation:		24-AUGUST-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Endorsement Number
	*
	********************************************************************/
	
	public String getCFSNo() {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String cfsNo=null;
		try {
			cs = conn.prepareCall("{? = call CT_END_CFS_NO_FN(?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, "CT/END");
//			cs.setDate(3, (java.sql.Date) new Date());
			cs.execute();
			cfsNo=cs.getString(1);
			return cfsNo;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}
		}
		return cfsNo;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getContainer(String agentCode, String vcn) {
		ArrayList<AdvancedContainersEBean> resultList=new ArrayList<AdvancedContainersEBean>();
		Query query = em.createQuery(" select s from AdvancedContainersEBean s where s.agent_cd=?1 and s.vcn=?2");
		query.setParameter(1, agentCode);
		query.setParameter(2, vcn);
		ArrayList<AdvancedContainersEBean> advanceList=(ArrayList<AdvancedContainersEBean>) query.getResultList();
		
		Query query1=em.createQuery("SELECT ade FROM  AssessmentHeaderEBean ade where ade.container_no=?1 AND ade.vcn=?2 AND ade.agent_cd=?3 AND ade.cont_log_srlno=?4 AND ade.log_sheet_no=?5");
		for(AdvancedContainersEBean advBean:advanceList)
		{
			
			query1.setParameter(1, advBean.getContainer_no());
			query1.setParameter(2, vcn);
			query1.setParameter(3, agentCode);
			query1.setParameter(4, advBean.getCont_log_srlno());
			query1.setParameter(5, advBean.getLog_sheet_no());
			ArrayList<AssessmentHeaderEBean> resuleList=((ArrayList<AssessmentHeaderEBean>) query1.getResultList());
			if(resuleList!=null&&resuleList.size()>0)
			advBean.setIs_assest("Yes");
			else
				advBean.setIs_assest("No");
			
			if(advBean.getOut_date_time()==null)
				{
					advBean.setOut_date_time(new Date());
					advBean.setOut_date_time_s(ModelUtil.dateTimeYYYYToString(new Date()));
					
				}
			
			if(advBean.getHazardous().equalsIgnoreCase("yes"))
			{
				ArrayList<HazardousChargesEBean> hazList=(ArrayList<HazardousChargesEBean>) getHazardousCharges();
				HazardousChargesEBean hazz=new HazardousChargesEBean();
				if(hazList!=null&&hazList.size()>0)
				{
					hazz=hazList.get(0);
					advBean.setRental_hazardous_amt(hazz.getCharge_for_rent());
					advBean.setHandling_hazardous_amt(hazz.getCharge_for_handling());
					if(advBean.getMovement().equalsIgnoreCase("T"))
						advBean.setTranshipment_charge(hazz.getHandling_with_transhipment());
					
				}
				
			}
			
			if(advBean.getMovement().equalsIgnoreCase("T"))
			{
				ArrayList<HazardousChargesEBean> hazList=(ArrayList<HazardousChargesEBean>) getHazardousCharges();
				HazardousChargesEBean hazz=new HazardousChargesEBean();
				if(hazList!=null&&hazList.size()>0)
				{
					hazz=hazList.get(0);
					advBean.setTranshipment_charge(hazz.getHandling_with_transhipment());
				}
				
			}
			
			
			
			resultList.add(advBean);
			
		}
		
		
		
		
		return resultList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getRental(String containerLength) {
		Query query = em.createQuery(" select s from RentalChargesEBean s where s.ct_length_in_foot=?1");
		query.setParameter(1, containerLength);
		return (ArrayList<RentalChargesEBean>) query.getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookupHandling(String vcnAndContainerNo) {
		String vcn = vcnAndContainerNo.split(",")[0];
		String containerNo = vcnAndContainerNo.split(",")[1];
		Query query;
		query = em.createQuery(" select s from AdvancedContainersEBean s where s.vcn = '" + vcn+ "' and s.container_no ='" +containerNo + "'");
		AdvancedContainersEBean cBean = (AdvancedContainersEBean) query.getResultList().get(0);
		
		HandlingChargesEBean hBean = new HandlingChargesEBean();
		hBean.setCt_length_in_foot(cBean.getContainer_length_in_foot());
		hBean.setLoading_status(cBean.getLoading_status());
		hBean.setOrigin(cBean.getOrigin());
		hBean.setOperations("");
		hBean.setHandling_id("");
		
		String handlingId = Container.getHandling_id(hBean);
		query = em.createQuery(" select s from HandlingChargesEBean s where s.handling_id like '%" + handlingId + "%'" );
		return (ArrayList<HandlingChargesEBean>) query.getResultList();
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupHandlingForToOrigin(String vcnAndContainerNo) {
		String vcn = vcnAndContainerNo.split(",")[0];
		String containerNo = vcnAndContainerNo.split(",")[1];
		Query query;
		query = em.createQuery(" select s from AdvancedContainersEBean s where s.vcn = '" + vcn+ "' and s.container_no ='" +containerNo + "'");
		AdvancedContainersEBean cBean = (AdvancedContainersEBean) query.getResultList().get(0);
		
		HandlingChargesEBean hBean = new HandlingChargesEBean();
		hBean.setCt_length_in_foot(cBean.getContainer_length_in_foot());
		hBean.setLoading_status(cBean.getLoading_status());
		hBean.setOrigin(cBean.getTo_origin());
		hBean.setOperations("");
		hBean.setHandling_id("");
		
		String handlingId = Container.getHandling_id(hBean);
		query = em.createQuery(" select s from HandlingChargesEBean s where s.handling_id like '%" + handlingId + "%'" );
		return (ArrayList<HandlingChargesEBean>) query.getResultList();
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookupWharfage(String vcnAndContainerNo) {
		String vcn = vcnAndContainerNo.split(",")[0];
		String containerNo = vcnAndContainerNo.split(",")[1];
		Query query;
		query = em.createQuery(" select s from AdvancedContainersEBean s where s.vcn = '" + vcn+ "' and s.container_no ='" +containerNo + "'");
		AdvancedContainersEBean cBean = (AdvancedContainersEBean) query.getResultList().get(0);
		
		WharfageChargesEBean wBean = new WharfageChargesEBean();
		wBean.setCt_length_in_foot(cBean.getContainer_length_in_foot());
		wBean.setLoading_status(cBean.getLoading_status());
		wBean.setOrigin(cBean.getOrigin());
		wBean.setZone(cBean.getZone());
		wBean.setWharfage_id("");
		
		String wharfageId = Container.getWharfage_id(wBean);
		query = em.createQuery(" select s from WharfageChargesEBean s where s.wharfage_id like '%" + wharfageId + "%'" );
		return (ArrayList<WharfageChargesEBean>) query.getResultList();
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupElectricty(String containerLength) {
		Query query = em.createQuery(" select s from ElectricityChargesEBean s where s.ct_length_in_foot=?1");
		query.setParameter(1, containerLength);
		return (ArrayList<ElectricityChargesEBean>) query.getResultList();
	}
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		28-AUGUST-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@Override
	public Object filteredShow(Object obj)
	{
		
	String[] ob = (String[])obj;
	
	
	//-------------------------
	String assessment_no= (String)ob[0];
	String container_no =(String)ob[1];
	String vcn=(String)ob[2];
	String agent_name= (String)ob[3];
	String vessel_number= (String)ob[4];
	String vessel_name= (String)ob[5];
	
	
	Query query = null;

String q=("select ass.assessment_no,ass.container_no,ass.vcn,vn.vessel_no,vp.vessel_name,a.agent_nm  from AssessmentHeaderEBean ass,VesselNoEBean vn,VesselProfileEBean vp ,AgentRegistrationEBean a "+
		"where "+
		"NVL(UPPER(ass.assessment_no),' ') LIKE ?1 "+
		"AND NVL(UPPER(ass.container_no),' ') LIKE  ?2  "+
		"AND NVL(UPPER(ass.vcn),' ') LIKE  ?3  "+
		"AND NVL(UPPER(vn.vessel_no),' ') LIKE  ?4 "+
		"AND NVL(UPPER(vp.vessel_name),' ') LIKE ?5 "+
		"AND NVL(UPPER(a.agent_nm),' ') LIKE  ?6 "+
		"AND vn.calinv_vcn = ass.vcn "+
		"AND ass.agent_cd = a.party_cd "+
		"AND vp.imo_number =( select distinct p.imo_number from CALINVEBean p where p.calinv_vcn=ass.vcn) " +
		"order by ass.assessment_no desc"
		);	
	
	
		
		query = em.createQuery(q);	
		
		query.setParameter(1, assessment_no);
		query.setParameter(2, container_no);
		query.setParameter(3, vcn);
		query.setParameter(4, vessel_number);
		query.setParameter(5, vessel_name);
		query.setParameter(6, agent_name);
		

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<Object> newList=new ArrayList<Object>();
	
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		AssessmentHeaderEBean assHdrEBean=new AssessmentHeaderEBean();
		assHdrEBean.setAssessment_no(result[0].toString());
		assHdrEBean.setContainer_no(result[1].toString());
		assHdrEBean.setVcn(result[2].toString());
		assHdrEBean.setVessel_number(result[3].toString());
		assHdrEBean.setVessel_name(result[4].toString());
		assHdrEBean.setAgent_name(result[5].toString());
		
		newList.add(assHdrEBean);
		
	}
	
	return newList;
	
}

	@SuppressWarnings("unchecked")
	@Override
	public Object getAssessmentDetailByAssessmentNumber(String assessmentNumber) {
		Query query=em.createQuery("SELECT ade FROM  AssessmentDetailEBean ade where ade.assessment_no=?1");
		query.setParameter(1, assessmentNumber);
		ArrayList<Object> resuleList=((ArrayList<Object>) query.getResultList());
		return resuleList;
	}

	@Override
	public Object getAdvancedContainers(Object obj) {
		String pks = (String) obj;
   		String[] pksSp = pks.split(",");
   		AdvancedContainersEBeanPK pk = new AdvancedContainersEBeanPK(pksSp[0], pksSp[1], pksSp[2]);
   		
   		AdvancedContainersEBean advancedContainersEBean = new AdvancedContainersEBean();
   		advancedContainersEBean = em.find(AdvancedContainersEBean.class, pk);
   					
   		return advancedContainersEBean;
	}
	
	
	@Override
	public Object getLocation() {
		
		ArrayList<AdvancedContainersEBean> advancedContainersEBeanList=new ArrayList<AdvancedContainersEBean>();
		Query query = em.createQuery(" select distinct s.location_cd  from AdvancedContainersEBean s");
		Query query1 = em.createQuery(" Select a.location_name from	LocationEBean a where  a.location_cd=?1");
		@SuppressWarnings("unchecked")
		ArrayList<String> locList=(ArrayList<String>) query.getResultList();
		for(String location_cd:locList)
		{
			AdvancedContainersEBean advancedContainersEBean=new AdvancedContainersEBean();
			query1.setParameter(1, location_cd);
			@SuppressWarnings("unchecked")
			ArrayList<String> locNameList=(ArrayList<String>) query1.getResultList();
			if(locNameList!=null&&locNameList.size()>0)
			advancedContainersEBean.setLocation_name(locNameList.get(0));
			advancedContainersEBean.setLocation_cd(location_cd);
			advancedContainersEBeanList.add(advancedContainersEBean);
			
		}
		return advancedContainersEBeanList;
}

	@Override
	public Object getHazardousCharges() {
		 
		Query query = em.createQuery(" Select a from	HazardousChargesEBean a");
		@SuppressWarnings("unchecked")
		ArrayList<Object> hazardous=(ArrayList<Object>) query.getResultList();
		return hazardous;
	}
	
	@Override
	public String  getServiceTax() {
		String serviceTax="0";
		String tds="0";
		 
		Query query1=em.createNativeQuery(" select x.pval from TC_GN_M_SYSTEMPARAMS x where x.pkey=?1 ");
		query1.setParameter(1, "eq.ass.servicetax");
		Query query2=em.createNativeQuery(" select x.pval from TC_GN_M_SYSTEMPARAMS x where x.pkey=?1 ");
		query2.setParameter(1, "eq.tdsVal");
		@SuppressWarnings("unchecked")
		ArrayList<String> serviceTaxList = (ArrayList<String>) query1.getResultList();
		@SuppressWarnings("unchecked")
		ArrayList<String> tdsList = (ArrayList<String>) query2.getResultList();
		if(serviceTaxList!=null && serviceTaxList.size()>0 )
		{
			serviceTax=serviceTaxList.get(0);
		}
		if(tdsList!=null && tdsList.size()>0 )
		{
			tds=tdsList.get(0);
		}
		return serviceTax+"#"+tds;
	}
	
	
		private String  getEdu() {
		String edu="0";
		String higheredu="0";
		 
		Query query1=em.createNativeQuery(" select x.pval from TC_GN_M_SYSTEMPARAMS x where x.pkey=?1 ");
		query1.setParameter(1, "eq.ass.edu_cess_on_st");
		Query query2=em.createNativeQuery(" select x.pval from TC_GN_M_SYSTEMPARAMS x where x.pkey=?1 ");
		query2.setParameter(1, "eq.ass.higher_edu_cess_on_st");
		@SuppressWarnings("unchecked")
		ArrayList<String> eduList = (ArrayList<String>) query1.getResultList();
		@SuppressWarnings("unchecked")
		ArrayList<String> highereduList = (ArrayList<String>) query2.getResultList();
		if(eduList!=null && eduList.size()>0 )
		{
			edu=eduList.get(0);
		}
		if(highereduList!=null && highereduList.size()>0 )
		{
			higheredu=highereduList.get(0);
		}
		return edu+"#"+higheredu;
	}

		@SuppressWarnings("unchecked")
		@Override
		public Object getEndorsement(Object obj) {
			String[] ob = (String[])obj;
			Query query=em.createQuery(" SELECT a FROM AssessmentHeaderEBean a WHERE a.vcn=?1 AND a.agent_cd=?2 AND a.container_no=?3 ORDER BY a.assessment_no DESC ");
			query.setParameter(1, ob[0]);
			query.setParameter(2, ob[1]);
			query.setParameter(3, ob[2]);
			return (ArrayList<Object>) query.getResultList();
		}
		private String getSerialKey(String pk)
		{
			
			String num=pk;
			int slno_sp=Integer.parseInt(num.trim());
			String sno_sp=String.valueOf(++slno_sp);
				int len1=(num.length()-sno_sp.length());
				for(int k=0;k<len1;k++)
				{
					sno_sp="0"+sno_sp;
				}
				return pk=sno_sp;
		}
		
		

		/*********************************************************************
	   	*
	   	* Method Name:			getCounterPaymentEBean
	   	* Date of Creation:		15-NOV-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To retrieve a particular record by primary key
	   	*
	   	********************************************************************/	
	   	   	
	   	private Object getCounterPaymentEBean(Object obj) {
	   		// TODO Auto-generated method stub
	   		
	   		Object ob[] = (Object [])obj;
	   		
	   		Query query = em
					.createQuery(" SELECT cp " 
							+ " FROM CounterPaymentEBean cp " 
							+ " WHERE cp.type_of_transaction = ?1 " 
							+ " AND cp.ref_cfs_no = ?2 "
							+ " AND cp.ref_cfs_amend_no = ?3 ");
			
	   		query.setParameter(1, "E"); // Endorsement Flag
	   		query.setParameter(2, ob[0].toString()); // Ref_CFS_Number
	   		query.setParameter(3, "0"); // CFS Amend No
	   		
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			CounterPaymentEBean counterPaymentEBean=new CounterPaymentEBean();
			if(resultList.size() > 0)
				counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
			   	
	   		return counterPaymentEBean;		
	   	}
	
	   	
	   	/*********************************************************************
	   	*
	   	* Method Name:			returnEDIMsgForRailway
	   	* Date of Creation:		10-OCT-2012
	   	* Author Name:			Data Core India Pvt. Ltd.
	   	* Inputs Params:		Object
	   	* Outputs:				Object
	   	* Purpose:				To generate the XML String
	   	*
	   	********************************************************************/	
	   	
		private Object returnEDIMsgForAssessment(Object obj) {
			// TODO Auto-generated method stub
			CounterPaymentEBean wharfageassEBean = (CounterPaymentEBean)obj;
			StringBuffer  finalValueString = new StringBuffer();
			
			// Start of Message No Preparation:	
			
			    Connection conn = ModelUtil.getDSConnection();
				CallableStatement cs = null;
				PreparedStatement ps = null;
				String srl = "";

				try {
					
					cs = conn.prepareCall("{? = call EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?,?)}");
					cs.registerOutParameter(1,Types.VARCHAR);
					cs.setString(2, "DBN");
					String portBankName=(wharfageassEBean.getPorts_bank_name()).substring(0,3);
					System.out.println("Output :"+portBankName);
					cs.setString(3, (wharfageassEBean.getPorts_bank_name()).substring(0,3));
					cs.execute();			
					srl = cs.getString(1);
					
					ps = conn.prepareStatement("INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT) VALUES (?,?)");
					ps.setString(1,srl);
					ps.setDate(2,new java.sql.Date(new java.util.Date().getTime()));
					ps.execute();
					
					
				
				} catch (Exception ex) {
					ex.printStackTrace();
					
					
					
				}finally {
		   			try {
		   				cs.close();
		   				ps.close();
		   			} catch (Exception ignore) {
		   				ignore.printStackTrace();
		   			}

		   			try {
		   				conn.close();
		   			} catch (Exception ignore) {
		   				ignore.printStackTrace();
		   			}
		   		}
			
			
			
			StringBuffer message_number=new StringBuffer();
			message_number.append(srl);
			int message_number_length =message_number.length();
			System.out.println("LENGTH :"+message_number_length);
			if(message_number.length()>26)
			{
				message_number.subSequence(0,25);
			}else{
				for(int i=0;i<(26-message_number_length);i++){
					message_number.append(" ");
				}
			}
			
			finalValueString.append(message_number);
			// End of Message No Preparation:
			
			// Start of Agent Code Preparation:	
			StringBuffer agent_cd=new StringBuffer();
			if(wharfageassEBean.getAgent_customer_id()==null){
				agent_cd.append("");
			}else{
				agent_cd.append(wharfageassEBean.getAgent_customer_id());	
			}
			
			int agent_cd_length = agent_cd.length();
			if(agent_cd.length()>15)
			{
				agent_cd.subSequence(0,14);
			}else{
				for(int i=0;i<(15-agent_cd_length);i++){
					agent_cd.append(" ");
				}
			}
			finalValueString.append(agent_cd);

			// End of Agent Code Preparation:
			
			// Start of Agent Name Preparation:	
				StringBuffer agent_name=new StringBuffer();
				if(wharfageassEBean.getAgent_customer_name()==null){
					agent_name.append("");
				}else{
					agent_name.append(wharfageassEBean.getAgent_customer_name());	
				}
				
				int agent_name_length = agent_name.length();
				if(agent_name.length()>50)
				{
					agent_name.subSequence(0,49);
				}else{
					for(int i=0;i<(50-agent_name_length);i++){
						agent_name.append(" ");
					}
				}
				finalValueString.append(agent_name);

			// End of Agent Name Preparation:
			
		    // Start of Account Type Preparation:	
						StringBuffer account_type=new StringBuffer();
						if(wharfageassEBean.getBank_account_type()==null){
							account_type.append("");
						}else{
							account_type.append(wharfageassEBean.getBank_account_type());	
						}
						int account_type_length = account_type.length();
						if(account_type.length()>3)
						{
							account_type.subSequence(0,2);
						}else{
							for(int i=0;i<(3-account_type_length);i++){
								account_type.append(" ");
							}
						}
						finalValueString.append(account_type);

			// End of Account Type Preparation:
						
			// Start of Account Number Preparation:	
						StringBuffer account_no=new StringBuffer();
						if(wharfageassEBean.getBank_ac_no()==null){
							account_no.append("");
						}else{
							account_no.append(wharfageassEBean.getBank_ac_no());	
						}
						int account_no_length = account_no.length();
						if(account_no.length()>15)
						{
							account_no.subSequence(0,14);
						}else{
							for(int i=0;i<(15-account_no_length);i++){
								account_no.append(" ");
							}
						}
						finalValueString.append(account_no);

			// End of Account Number Preparation:
			
			// Start of Service Type Preparation:	
						StringBuffer service_type=new StringBuffer();
						service_type.append("WRS");
						int service_type_length = service_type.length();
						if(service_type.length()>5)
						{
							service_type.subSequence(0,4);
						}else{
							for(int i=0;i<(5-service_type_length);i++){
								service_type.append(" ");
							}
						}
						finalValueString.append(service_type);

			// End of Service Type Preparation:
		   
			// Start of Vessel Number Preparation:	
						StringBuffer vessel_no=new StringBuffer();
						if(wharfageassEBean.getVessel_no()==null){
							vessel_no.append("");
						}else{
							vessel_no.append(wharfageassEBean.getVessel_no());	
						}
						
						int vessel_no_length = vessel_no.length();
						if(vessel_no.length()>15)
						{
							vessel_no.subSequence(0,14);
						}else{
							for(int i=0;i<(15-vessel_no_length);i++){
								vessel_no.append(" ");
							}
						}
						finalValueString.append(vessel_no);

			// End of Vessel Number Preparation:
						
			// Start of Vessel Name Preparation:	
						StringBuffer vessel_name=new StringBuffer();
						if(wharfageassEBean.getVessel_name()==null)
						{
							vessel_name.append("");
						}else{
							vessel_name.append(wharfageassEBean.getVessel_name());	
						}
						
						int vessel_name_length = vessel_name.length();
						if(vessel_name.length()>50)
						{
							vessel_name.subSequence(0,49);
						}else{
							for(int i=0;i<(50-vessel_name_length);i++){
								vessel_name.append(" ");
							}
						}
						finalValueString.append(vessel_name);

			// End of Vessel Name Preparation:			
			// Start of Voyage Number Preparation:	
						StringBuffer voyage_no=new StringBuffer();
						if(wharfageassEBean.getVcn()==null){
							vessel_no.append("");
						}else{
							vessel_no.append(wharfageassEBean.getVcn());	
						}
						int voyage_no_length = voyage_no.length();
						if(voyage_no.length()>10)
						{
							voyage_no.subSequence(0,9);
						}else{
							for(int i=0;i<(10-voyage_no_length);i++){
								voyage_no.append(" ");
							}
						}
						finalValueString.append(voyage_no);

			// End of Voyage Number Preparation:		
			
			// Start of Assessment Number Preparation:	
						StringBuffer assesment_number=new StringBuffer();
										
						if(wharfageassEBean.getRef_assessment_no()==null)
							{
							  assesment_number.append("");
							}
						else {
							assesment_number.append(wharfageassEBean.getRef_assessment_no());
						}
						int assesment_number_length = assesment_number.length();
						if(assesment_number.length()>20)
						{
							assesment_number.subSequence(0,19);
						}else{
							for(int i=0;i<(20-assesment_number_length);i++){
								assesment_number.append(" ");
							}
						}
						finalValueString.append(assesment_number);

			// End of Assessment Number Preparation:
			
				
			// Start of Assessment Date Preparation:
				SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
				String assesment_date_s = s1.format(wharfageassEBean.getRef_assessment_date());
					
				StringBuffer assesment_date=new StringBuffer();
				assesment_date.append(assesment_date_s);
				int assesment_date_length = assesment_date.length();
				if(assesment_date.length()>8)
				{
					assesment_date.subSequence(0,7);
				}else{
					for(int i=0;i<(8-assesment_date_length);i++){
						assesment_date.append(" ");
					}
				}
				finalValueString.append(assesment_date);

		  // End of Assessment Date Preparation:	
				
		 // Start of Amount Preparation:	
				StringBuffer amount=new StringBuffer();
				StringBuffer amountBuff =new StringBuffer();
				amount.append(wharfageassEBean.getRef_assess_tot_amt());
				int amount_length = amount.length();
				
				if(amount.length()>14)
				{
					amount.subSequence(0,13);
				}else{
					for(int i=0;i<(14-amount_length);i++){
						amountBuff.append("0");
					}
				}
				amountBuff.append(amount);
				finalValueString.append(amountBuff);

		 // End of Amount Preparation:		
				
		 // Start of Sent Out Date Preparation:	
				SimpleDateFormat s = new SimpleDateFormat("ddMMyyyyhhmm");
				String sent_out_date_s = s.format(new Date()); 
		        StringBuffer sent_out_date = new StringBuffer();
		        sent_out_date.append(sent_out_date_s);
						int sent_out_date_length = sent_out_date.length();
						
						if(sent_out_date_length>12)
						{
							sent_out_date.subSequence(0,11);
						}else{
							for(int i=0;i<(12-sent_out_date_length);i++){
								sent_out_date.append(" ");
							}
						}
						finalValueString.append(sent_out_date);

		  // End of Sent Out Date Preparation:
		 // Start of status Preparation:	
						StringBuffer status=new StringBuffer();
						status.append(" ");					
						finalValueString.append(status);

			// End of status Preparation:	

		  // Start of Receipt Number Preparation:	
						StringBuffer receipt_no=new StringBuffer();
						receipt_no.append("");
						int receipt_no_length = receipt_no.length();
						if(receipt_no.length()>10)
						{
							receipt_no.subSequence(0,9);
						}else{
							for(int i=0;i<(10-receipt_no_length);i++){
								receipt_no.append(" ");
							}
						}
						finalValueString.append(receipt_no);
			// End of Receipt Number Preparation:	

			// Start of Received Date Preparation:
						SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
						String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
							
						StringBuffer received_date=new StringBuffer();
						received_date.append(received_date_s);
						int received_date_length = received_date.length();
						if(received_date.length()>8)
						{
							received_date.subSequence(0,7);
						}else{
							for(int i=0;i<(8-received_date_length);i++){
								received_date.append(" ");
							}
						}
						finalValueString.append(received_date);

		   // End of Received Date Preparation:		
		   // Start of reason Preparation:	
						StringBuffer reason=new StringBuffer();
						reason.append("");
						int reason_length = reason.length();
						if(reason.length()>10)
						{
							reason.subSequence(0,9);
						}else{
							for(int i=0;i<(10-reason_length);i++){
								reason.append(" ");
							}
						}
						finalValueString.append(reason);
			// End of reason Preparation:	
			// Start of Sent Out Date Preparation:	
						SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
						String sent_in_date_s = s3.format(new Date()); 
				        StringBuffer sent_in_date = new StringBuffer();
				        sent_in_date.append(sent_in_date_s);
								int sent_in_date_length = sent_in_date.length();
								
								if(sent_in_date_length>12)
								{
									sent_in_date.subSequence(0,11);
								}else{
									for(int i=0;i<(12-sent_in_date_length);i++){
										sent_in_date.append(" ");
									}
								}
								finalValueString.append(sent_in_date);

			// End of Sent Out Date Preparation:
			
			System.out.println("Total Length Of the Message :"+finalValueString.length());
			
			
			return finalValueString;

		}
		
		// Added by Ayan
		@Override
		public Object lookUpPaymentMode(Object ob) {
			Query query = em.createQuery("SELECT p FROM PortAssessmentPaymentModeViewEBean p");
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
		}
}
