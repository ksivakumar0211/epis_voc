package model.equipment.transaction.equipmentHireCharges;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentHeaderEBean;
import model.railwayOperation.transaction.counterPayment.CounterPaymentEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class EquipmentHireAssessmentSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class EquipmentHireAssessmentSBean implements EquipmentHireAssessmentSBeanRemote, EquipmentHireAssessmentSBeanLocal {

	
	@PersistenceContext
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public EquipmentHireAssessmentSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
       
   	@SuppressWarnings({ "rawtypes", "unused" })
	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EquipmentHireAssessmentHeaderEBean  hireAssessmentHeaderEBean = (EquipmentHireAssessmentHeaderEBean)obj;
   		
   		try {
			userTransaction.begin();
			try {
//				String hireAssmId = ModelUtil.getMaxValPK("EQ_TH_EQUIP_HIRE_ASS","EQ_HIRE_ASSM_ID","HAI/",10);
				/* Changes done by Rittwika on 18-10-2012 as per instruction by Subhojit Saha */
	    	    String hireAssmId = getMaxPK("EQH");
				int maxHireAssmSrlNo = getSrlNo(hireAssmId);	
					   			
				hireAssessmentHeaderEBean.setEq_hire_assm_id(hireAssmId);
								
				/* Achintya Start - 25-OCT-2012
				 * Reason: EDI Message (Multiple) Generation */
				ArrayList equipmentHireChargesListForEDIMsg = new ArrayList();
				/* Achintya End - 25-OCT-2012 */
				
				// Detail			
				if(hireAssessmentHeaderEBean.getHireAssessmentDetail() != null)
				{
					ArrayList hireAssessmentDetaillList = (ArrayList)hireAssessmentHeaderEBean.getHireAssessmentDetail();
					/* Achintya Start - 25-OCT-2012
					 * Reason: EDI Message Generation */
					equipmentHireChargesListForEDIMsg = hireAssessmentDetaillList;
					/* Achintya Start - 25-OCT-2012 */
					String cfsNo = this.generateCFSNo("CFS");
					for(int srl = 0;hireAssessmentDetaillList != null && srl < hireAssessmentDetaillList.size();srl++)
					{
						EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean)hireAssessmentDetaillList.get(srl);
						
						/* Achintya Start - 25102012 
						 * Reason: Auto generate CFS No Internally.
						 * Task Assigned by Subhajit Da (Subhajit Saha) */
						
						/*Achintya Start - 31102012 */
						String cfsNoArry[] = cfsNo.split("/");
						cfsNoArry[1] = String.format("%05d", Integer.parseInt(cfsNoArry[1]) + srl);
						String cfsNumber = cfsNoArry[0] + "/" + cfsNoArry[1] + "/" + cfsNoArry[2];
						
					//	hireAssessmentDetailEBean.setCfs_no(cfsNumber);   // Off on 24-DEC-2012 Since at a time one equipment charges will take care , so CFS No = Assessment Id
						hireAssessmentDetailEBean.setCfs_no(hireAssmId);
						/*Achintya End - 31102012 */
						
						hireAssessmentDetailEBean.setCfs_date(new Date());
						
						/* Achintya End - 25102012 */
						
						hireAssessmentDetailEBean.setEq_hire_assm_id(hireAssessmentHeaderEBean.getEq_hire_assm_id());	
						hireAssessmentDetailEBean.setHire_assm_srl_no(String.valueOf(++maxHireAssmSrlNo));
						hireAssessmentDetailEBean.setCreated_by(hireAssessmentHeaderEBean.getCreated_by());
						hireAssessmentDetailEBean.setCreated_on(new Date());
					}
				}
				
				em.persist(hireAssessmentHeaderEBean);
				em.flush();
				

				/* Achintya Start - 01-OCT-2012
				 * Reason: EDI Message Generation */
				
				/*  EDI Generation blocked on 24-DEC-2012, Since EDI will generate from common page 
					
				if(hireAssessmentHeaderEBean.getPayment_mode().equals("E"))
				{	
					
					for(int ctr = 0;equipmentHireChargesListForEDIMsg != null && ctr < equipmentHireChargesListForEDIMsg.size();ctr++)
					{
						EquipmentHireAssessmentDetailEBean equipmentHireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean)equipmentHireChargesListForEDIMsg.get(ctr);
						
						
						Object retObj = this.getEDIMsgForEquipmentHireCharges(equipmentHireAssessmentDetailEBean);
						
						String msg = retObj.toString();
	
						String filename = msg.substring(17,25);
						System.out.println("filename ::"+filename);
						System.out.println("THE VALUE IS :"+msg);
						
						String dirName = EjbProperties.getProperty(EjbProperties.PROJ_SERVER_BANKEDIMESSAGE_DIR);  
						
						
						
						
	//					String dirName = "E:\\TC_Project\\inputFTP";  
						String fileName = filename+".dbn"; 
						File dir = new File (dirName);
						if(dir.exists())
						{
							System.out.println("Directory already exists"); 
								
						}else{
							System.out.println("New Directory creation"); 
							dir.mkdirs();
						}
						 
						File actualFile = new File (dir, fileName);
						if(actualFile.createNewFile())
							System.out.println("File is created");
					 						
						try
						{
							BufferedWriter out = new BufferedWriter(new FileWriter(actualFile));
							String outText = msg.toString();
							out.write(outText);
							out.close();
						}
						catch (IOException e)
						{
							e.printStackTrace();
						}
					}//End of for-loop
				}//End of outer if-block.  EDI Generation blocked on 24-DEC-2012, Since EDI will generate from common page  */
				/* Achintya End - 01-OCT-2012
				 * Reason: EDI Message Generation */
						
				userTransaction.commit();
				
				return new String[] { "success",hireAssessmentHeaderEBean.getEq_hire_assm_id()};	
 		} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
 		}//end of try-catch block.
			} catch (IllegalStateException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			} catch (SecurityException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			} catch (NotSupportedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			} catch (SystemException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
   		
   	}

   	
   	  /*********************************************************************
   		*
   		* Method Name:			edit
   		* Date of Creation:		20-JULY-2012
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EquipmentHireAssessmentHeaderEBean  hireAssessmentHeaderEBean = (EquipmentHireAssessmentHeaderEBean) obj;
   		
   		try {
			userTransaction.begin();
			try{			
				String hireAssmId = hireAssessmentHeaderEBean.getEq_hire_assm_id();
				int maxHireAssmSrlNo = getSrlNo(hireAssmId);
			
				//Details
				@SuppressWarnings("rawtypes")
				ArrayList hireAssessmentDetaillList = (ArrayList)hireAssessmentHeaderEBean.getHireAssessmentDetail();
				if(hireAssessmentDetaillList != null)
				{	
					for(int srl = 0;hireAssessmentDetaillList !=null && srl < hireAssessmentDetaillList.size();srl++)
					{					
						EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean)hireAssessmentDetaillList.get(srl);
						
						if(hireAssessmentDetailEBean.getEq_hire_assm_id() == null || hireAssessmentDetailEBean.getEq_hire_assm_id().equals(""))
						{					
							hireAssessmentDetailEBean.setEq_hire_assm_id(hireAssmId);
							hireAssessmentDetailEBean.setHire_assm_srl_no(String.valueOf(++maxHireAssmSrlNo));
							//hireAssessmentDetailEBean.setCreated_by(hireAssessmentHeaderEBean.getCreated_by());
						//	hireAssessmentDetailEBean.setCreated_on(new Date());						
						}
						hireAssessmentDetailEBean.setModified_by(hireAssessmentHeaderEBean.getModified_by());
						hireAssessmentDetailEBean.setModified_on(new Date());
					}// end of for loop.
				}// end of if block.
				
				em.merge(hireAssessmentHeaderEBean);
				em.flush();

				userTransaction.commit();
				return new String[] { "success", hireAssmId};
			} catch (Exception e) {
				e.printStackTrace();
				userTransaction.rollback();
				return new String[] { "err", e.getMessage() };
			}//end of try-catch block.		
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		20-JULY-2012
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
			userTransaction.begin();
			try {
				if(((String[])obj).length == 1)
				{
					EquipmentHireAssessmentHeaderEBean  hireAssessmentHeaderEBean = em.find(EquipmentHireAssessmentHeaderEBean.class, ((String[])obj)[0]);
					
					if(hireAssessmentHeaderEBean != null)
					{
					  em.remove(hireAssessmentHeaderEBean);
					}
				}
				else 
				{
					EquipmentHireAssessmentDetailEBean hireAssessmentDetailEBean = em.find(EquipmentHireAssessmentDetailEBean.class,new EquipmentHireAssessmentDetailPK(
			                    ((String[])obj)[0],((String[])obj)[1]));
					if(hireAssessmentDetailEBean != null)
					{
						em.remove(hireAssessmentDetailEBean);
					}
				}		
				// end of outer most if-else block.
				
				userTransaction.commit();
				return new String[] { "success"};
			} catch (Exception e) {
				e.printStackTrace();
				
				userTransaction.rollback();
				
				return new String[] { "err", e.getMessage() };
			}// end of try-catch block;		
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		
           String ob = (String)obj;	

   		Query query = em.createQuery(" SELECT r FROM EquipmentHireAssessmentHeaderEBean r where r.created_by='" + ob + "' ORDER BY r.created_on DESC ");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}    
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAssmAmount
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAssmAmount(String equip_type_cd,String tonnes_per_hoist,String total_tonnes,String no_of_hoist,String packages,
   			String foreignCostal,String no_of_shift, String no_of_hours, String no_of_equip_req,String rate_cd) {
//   		Query query = em.createQuery(" SELECT e FROM EquipmentUsageRateEBean e WHERE e.ref_type_cd=?1 " +
//   				" and ?2 between e.capacity_from  and e.capacity_to " +
//   				" and e.foreign_coastal =?3" +
//   				" and e.del_flag =?4 " +
//   				" and e.valid_upto IS NULL ");
//   	    query.setParameter(1, equip_type_cd);
//	   	query.setParameter(2, tonnes_per_hoist);
//	   	query.setParameter(3, foreignCostal);
//	   	query.setParameter(4, "N");
//	   	   	
//   	@SuppressWarnings("unchecked")
//   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();   	
//   	
//   	String returnString = "";
//   	if(resultList != null && resultList.size()>0)
//   	{
//   		System.out.println("****************resultList.size()="+resultList.size());
//   		for(int i=0; i<1; i++)
//   		{
//   			EquipmentUsageRateEBean equipmentUsageRateEBean = (EquipmentUsageRateEBean)resultList.get(i);
//   			returnString = equipmentUsageRateEBean.getRate_value();
//   			System.out.println("****************returnString="+returnString);
//   		}
//   	}
   		
   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		float amount = 0;

   		try {
   			cs = conn.prepareCall("{? = call EPISVOC.EQ_ASSESSMENT_CHG_FN(?,?,?,?,?,?,?,?,?,?)}");
   			cs.registerOutParameter(1, Types.INTEGER);
   			cs.setString(2, equip_type_cd);
   			cs.setString(3, rate_cd);
   			cs.setString(4, foreignCostal);
   			cs.setString(5, no_of_equip_req);
   			if(!tonnes_per_hoist.equals(""))
   			{
   			 cs.setString(6, tonnes_per_hoist);
   			 cs.setString(7, total_tonnes);
   			 cs.setString(8, no_of_hoist);
   			 cs.setString(9, packages);
   			}else{
			 cs.setNull(6, Types.INTEGER);
			 cs.setNull(7, Types.INTEGER);
			 cs.setNull(8, Types.INTEGER);
			 cs.setNull(9, Types.INTEGER);
   			}
   			
   			if(!no_of_shift.equals(""))
   			{
   			 cs.setString(10, no_of_shift);
   			}else{
   			 cs.setNull(10, Types.INTEGER);   			
      		}
   			
   			if(!no_of_hours.equals(""))
   			{
   			 cs.setString(11, no_of_hours);
   			}else{
      			 cs.setNull(11, Types.INTEGER);   			
         	}
   			cs.execute();			
   			amount = cs.getFloat(1);
   			return amount;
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
   		try {
   			conn.close();
   		} catch (SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}

   	return amount;
   	}
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		EquipmentHireAssessmentHeaderEBean hireAssessmentHeaderEBean = new EquipmentHireAssessmentHeaderEBean();;
   		
		try {
			userTransaction.begin();
			
			
			hireAssessmentHeaderEBean = em.find(EquipmentHireAssessmentHeaderEBean.class, (String) obj);
			
			ModelUtil.loadData(hireAssessmentHeaderEBean.getHireAssessmentDetail());
  	
			userTransaction.commit();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (RollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicMixedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicRollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
   		return hireAssessmentHeaderEBean;		
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateResourceIndentLookup
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateResourceIndentLookup() {
   		
   		//Query query = em.createNativeQuery(" SELECT e.RESOURCE_INDENT_ID,e.VCN,e. FROM EQ_TH_RESOURCE_INDENT e WHERE e.status = 'A' AND e.resource_indent_id NOT IN (SELECT a.resource_indent_id FROM EQ_TH_EQUIP_HIRE_ASS a) AND NVL(e.chargeble,' ') != 'N' ORDER BY e.resource_indent_id " );
   		Query query = em.createNativeQuery("SELECT e.RESOURCE_INDENT_ID,e.VCN,a.VESSEL_NAME, "+
   								" a.VESSEL_NO,(SELECT a.AGENT_NM FROM PO_MH_AGENT a where a.PARTY_CD=e.STEVEDOR_AGENT) stevedor_agent_name, "+
   								" decode(a.STATUS_FOREIGN_COASTAL,'F','Foreign','C','Coastal') foreignCostalFlagDesc,a.STATUS_FOREIGN_COASTAL,e.IMP_EXP_FLAG, "+
   								" e.STEVEDOR_AGENT,e.AGENT_CATEGORY "+
   								" FROM EQ_TH_RESOURCE_INDENT e,EQ_VCN_INDENT_VW a "+
   								" WHERE a.CALINV_VCN=e.vcn "+
   								" AND e.status = 'A' "+
   								" AND e.resource_indent_id NOT IN (SELECT a.resource_indent_id FROM EQ_TH_EQUIP_HIRE_ASS a) AND NVL(e.chargeble,' ') != 'N' ORDER BY e.resource_indent_id desc");
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   	ArrayList<Object> newList=new ArrayList<Object>();
   	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		
		ResourceIndentHeaderEBean hdr=new ResourceIndentHeaderEBean();
		if(result[0]!=null)
			hdr.setResource_indent_id(result[0].toString());
		if(result[1]!=null)
			hdr.setVcn(result[1].toString());
		if(result[2]!=null)
			hdr.setVessel_name(result[2].toString());
		if(result[3]!=null)
			hdr.setVessel_no(result[3].toString());
		if(result[4]!=null)
			hdr.setStevedor_agent_name(result[4].toString());
		if(result[5]!=null)
			hdr.setForeignCostalFlagDesc(result[5].toString());
		if(result[6]!=null)
			hdr.setForeignCostalFlag(result[6].toString());
		if(result[7]!=null)
			hdr.setImp_exp_flag(result[7].toString());
		if(result[8]!=null)
			hdr.setStevedor_agent(result[8].toString());
		if(result[9]!=null)
			hdr.setAgent_category(result[9].toString());
		
		newList.add(hdr);
	}
	return newList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAgentLookup() {
   		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateEquipmentTypeLookup
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateEquipmentTypeLookup(String resIndId, String selectedEqType, String foreignCoastal) {
   		
   		ResultSet rs = null; 
		Connection con = null;
		ArrayList <ResourceIndentEquipmentDetailEBean> arrayList =new ArrayList <ResourceIndentEquipmentDetailEBean>();
		try {
   		con = ModelUtil.getDSConnection();
		Statement st=null;
		st=con.createStatement();
		Date stTime = null;
		Date endTime = null;
		DecimalFormat df = new DecimalFormat("########0.00");
		//PreparedStatement pstmt = null; 		
	//	String str= "select r.*,a.EQUIP_TYPE_DESC from EQ_TD_RES_INDENT_EQUIP r,EQ_MH_EQUIP_TYPE a where r.resource_indent_id='"+resIndId+"' AND r.equip_type_cd NOT IN ("+selectedEqType+") AND r.EQUIP_TYPE_CD = a.EQUIP_TYPE_CD ";
		
//		String str= "select r.*,a.EQUIP_TYPE_DESC,b.RATE_CD,b.RATE_VALUE,b.RATE_DETAILS,c.UOM_DESC,b.CAPACITY_FROM,b.CAPACITY_TO "
//				+ " from EQ_TD_RES_INDENT_EQUIP r,EQ_MH_EQUIP_TYPE a, EQ_M_RATE b,VS_M_UOM c "
//			//	+ " where r.resource_indent_id='"+resIndId+"' AND r.equip_type_cd NOT IN ("+selectedEqType+") AND r.EQUIP_TYPE_CD = a.EQUIP_TYPE_CD "
//				+ " where r.resource_indent_id='"+resIndId+"' AND r.EQUIP_TYPE_CD = a.EQUIP_TYPE_CD "
//				+ " AND a.EQUIP_TYPE_CD = b.REF_TYPE_CD AND b.UNIT_UOM = c.UOM_CD AND b.FOREIGN_COASTAL = '" + foreignCoastal + "'";
		
		String str= "select r.*,a.EQUIP_TYPE_DESC,b.RATE_CD,b.RATE_VALUE,b.RATE_DETAILS,c.UOM_DESC,b.CAPACITY_FROM,b.CAPACITY_TO "
				+ " from EQ_TD_RES_INDENT_EQUIP r,EQ_MH_EQUIP_TYPE a, EQ_M_RATE b,VS_M_UOM c,EQ_TH_RESOURCE_INDENT d "			
				+ " where r.resource_indent_id='"+resIndId+"' AND r.EQUIP_TYPE_CD = a.EQUIP_TYPE_CD  AND r.RESOURCE_INDENT_ID = d.RESOURCE_INDENT_ID "
				+ " AND a.EQUIP_TYPE_CD = b.REF_TYPE_CD AND b.UNIT_UOM = c.UOM_CD AND b.FOREIGN_COASTAL = '" + foreignCoastal + "' AND d.BASIS_OF_REQRM = c.UOM_CD ";
		
		rs= st.executeQuery(str);
		while(rs.next()){
			ResourceIndentEquipmentDetailEBean resourceIndentEquipmentDetailEBean = new ResourceIndentEquipmentDetailEBean();
			resourceIndentEquipmentDetailEBean.setEquipTypeDesc(rs.getString("EQUIP_TYPE_DESC"));
			resourceIndentEquipmentDetailEBean.setNo_of_equip_req(rs.getString("NO_OF_EQUIP_REQ"));
			stTime = rs.getTimestamp("START_TIME");
			endTime = rs.getTimestamp("END_TIME");
			resourceIndentEquipmentDetailEBean.setStart_time_s(ModelUtil.dateTimeToString(stTime));
			System.out.println("start time get string="+stTime);
			System.out.println("start time resourceIndentEquipmentDetailEBean value="+ModelUtil.dateTimeToString(stTime));
			resourceIndentEquipmentDetailEBean.setEnd_time_s(ModelUtil.dateTimeToString(endTime));
			resourceIndentEquipmentDetailEBean.setEquip_type_cd(rs.getString("EQUIP_TYPE_CD"));
			resourceIndentEquipmentDetailEBean.setResource_indent_id(rs.getString("RESOURCE_INDENT_ID"));
			resourceIndentEquipmentDetailEBean.setEquip_srl_no(rs.getString("EQUIP_SRL_NO"));
			resourceIndentEquipmentDetailEBean.setRateDesc(rs.getString("RATE_DETAILS"));
			resourceIndentEquipmentDetailEBean.setUomDesc(rs.getString("UOM_DESC"));
			resourceIndentEquipmentDetailEBean.setRateCd(rs.getString("RATE_CD"));
			resourceIndentEquipmentDetailEBean.setRateValue(df.format(rs.getDouble("RATE_VALUE")));
			resourceIndentEquipmentDetailEBean.setCapacityFrom(rs.getString("CAPACITY_FROM"));
			resourceIndentEquipmentDetailEBean.setCapacityTo(rs.getString("CAPACITY_TO"));
			arrayList.add(resourceIndentEquipmentDetailEBean);
		}
		rs.close();
		con.close();
		
		}catch (Exception e) {
			e.printStackTrace();
		}
		
   	//	Query query = em.createQuery(" SELECT r FROM ResourceIndentEquipmentDetailEBean r WHERE r.resource_indent_id=?1 AND r.equip_type_cd NOT IN (?2) " );
   	//    query.setParameter(1, resIndId);
   	//    query.setParameter(2, selectedEqType);
   	
  // 	@SuppressWarnings("unchecked")
  // 	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return arrayList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			getSrlNo
   	* Date of Creation:		20-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
   	* Outputs:				java.lang.String
   	* Purpose:				To generate Srl No 
   	*
   	********************************************************************/
   	
   	public int getSrlNo(String colName) {

   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		int srl = 0;

   		try {
   			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_EQ_TD_EQUIP_HIRE_ASS_FN(?)}");
   			cs.registerOutParameter(1, Types.INTEGER);
   			cs.setString(2, colName);
   			cs.execute();			
   			srl = cs.getInt(1);
   			return srl;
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
   		try {
   			conn.close();
   		} catch (SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}
   		return srl;
   	}
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		20-JULY-2012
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
   		Query query = null;
   		
   		String eq_hire_assm_id = "%" + (String)ob[1]+ "%";
   		String resource_indent_id = "%" + (String)ob[0].toUpperCase() + "%";
   		String vesselName = "%" + (String)ob[2].toUpperCase() + "%";
   		String agentName = "%" + (String)ob[3].toUpperCase() + "%";
   		
   		
   		/* Achintya Start - 25102012
		 * Reason: CFS No is not in Show Page Grid, as instructed by Subhajit Da (Subhajit Saha) */
//   		String cfs_no = "%" + (String)ob[4].toUpperCase() + "%";
//   		String grand_amt = "%" + (String)ob[5].toUpperCase() + "%";	
   		/* Achintya End - 25102012 */
   		
   		String grand_amt = "%" + (String)ob[4].toUpperCase() + "%";	
   		String cfsDate_s = "%" + (String)ob[5]+ "%";
   		String vesselNo = "%" + (String)ob[6].toUpperCase() + "%";
   		

   			query = em.createQuery(" SELECT e " 
   							+ " FROM EquipmentHireAssessmentHeaderEBean e,AgentRegistrationEBean a,EquipmentVcnIndentVWEBean b "	
   							+ " WHERE UPPER(e.eq_hire_assm_id) LIKE ?1 " 
   							+ " AND UPPER(e.resource_indent_id) LIKE ?2 "
   							+ " AND UPPER(NVL(b.vessel_name,' ')) LIKE ?3 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
   							
   							/* Achintya Start - 25102012
   				   			 * Reason: CFS No is not in Show Page Grid, as instructed by Subhajit Da (Subhajit Saha) */
//   							+ " AND UPPER(NVL(e.cfs_no,' ')) LIKE ?5 "
   							/* Achintya End - 25102012 */

   							+ " AND NVL(e.grand_amt,0) LIKE ?6 "
   							+ " AND TO_CHAR(e.created_on, 'DD-MM-YYYY') LIKE ?7 "
   							+ " AND UPPER(NVL(b.vessel_no,' ')) LIKE ?8 "
   							+ " AND e.agent_cd = a.party_cd "
   							+ " AND e.vcn = b.calinv_vcn "
   							+ " ORDER BY e.eq_hire_assm_id desc ");	
   			
   			query.setParameter(1, eq_hire_assm_id);
   			query.setParameter(2, resource_indent_id);
   			query.setParameter(3, vesselName);
   			query.setParameter(4, agentName);
   			
   			/* Achintya Start - 25102012
   			 * Reason: CFS No is not in Show Page Grid, as instructed by Subhajit Da (Subhajit Saha) */
//   			query.setParameter(5, cfs_no);
   			/* Achintya End - 25102012 */
   			
   			query.setParameter(6, grand_amt);
   			query.setParameter(7, cfsDate_s);
   			query.setParameter(8, vesselNo);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getEDIMsgForEquipmentHireCharges
   	* Date of Creation:		29-SEP-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve an EDI Message
   	*
   	********************************************************************/	
   	
	private Object getEDIMsgForEquipmentHireCharges(Object obj) {
		// TODO Auto-generated method stub
		EquipmentHireAssessmentDetailEBean equipmentHireAssessmentDetailEBean = (EquipmentHireAssessmentDetailEBean)obj;
		
		Object obArry[] = {
				equipmentHireAssessmentDetailEBean.getEq_hire_assm_id(),					
				equipmentHireAssessmentDetailEBean.getCfs_no()
					};
		
		CounterPaymentEBean counterPaymentEBean= (CounterPaymentEBean)this.getCounterPaymentEBean(obArry);
		
		StringBuffer  finalValueString = new StringBuffer();
		
		// Start of Message No Preparation:
		
		String msgNo = "";

		Query query =
				em.createNativeQuery(" SELECT EPISVOC.GN_EDI_MESSAGE_ID_GEN_FUNC(?1,?2) FROM DUAL ");		
			
		query.setParameter(1, "DBN");
		query.setParameter(2, counterPaymentEBean.getPorts_bank_name().substring(0, 3));
			
		@SuppressWarnings("unchecked")
	   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		msgNo = resultList.get(0).toString();
			
			
		Query insertQuery =
			em.createNativeQuery(" INSERT INTO GN_T_EDI_MSG (MESSAGE_ID,SENT_OUT,REF_NO) " 
							+ " VALUES (?1,?2,?3) ");		
				
		insertQuery.setParameter(1, msgNo);
		insertQuery.setParameter(2, new Date());
		insertQuery.setParameter(3, counterPaymentEBean.getTransaction_no());
					
		insertQuery.executeUpdate();
		
		
		StringBuffer message_number=new StringBuffer();
		
		message_number.append(msgNo);
		
		int message_number_length =message_number.length();
		
		System.out.println("LENGTH :"+message_number_length);
		
		if(message_number.length() > 26)
		{
			message_number.subSequence(0,25);
		}else{
			for(int i = 0;i < (26-message_number_length); i++)
			{
				message_number.append(" ");
			}
		}
		finalValueString.append(message_number);
		/* finalValueString <- message_number 
		 * finalValueString Length = 26 */
		// End of Message No Preparation:
		
		// Start of Agent Code Preparation:	
		
		StringBuffer agent_cd = new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_id()==null){
			agent_cd.append("");
		}else{
			agent_cd.append(counterPaymentEBean.getAgent_customer_id());	
		}
				
		int agent_cd_length = agent_cd.length();
		if(agent_cd.length() > 15)
		{
			agent_cd.subSequence(0,14);
		}else{
			for(int i=0; i < (15-agent_cd_length); i++)
			{
				agent_cd.append(" ");
			}
		}
		finalValueString.append(agent_cd); 
		/* finalValueString <- message_number + agent_cd
		 * finalValueString Length = 26 + 15 = 41 */
		
		// End of Agent Code Preparation:
		
		// Start of Agent Name Preparation:
		StringBuffer agent_name = new StringBuffer();
		if(counterPaymentEBean.getAgent_customer_name() == null){
			agent_name.append("");
		}else{
			agent_name.append(counterPaymentEBean.getAgent_customer_name());	
		}
		
		int agent_name_length = agent_name.length();
		if(agent_name.length()>50)
		{
			agent_name.subSequence(0,49);
		}else{
			for(int i = 0; i < (50-agent_name_length); i++)
			{
				agent_name.append(" ");
			}
		}
		finalValueString.append(agent_name);
		/* finalValueString <- message_number + agent_cd + agent_name
		 * finalValueString Length = 41 + 50 = 91 */
		
		// End of Agent Name Preparation:
		
		// Start of Account Type Preparation:
		StringBuffer account_type=new StringBuffer();

		if(counterPaymentEBean.getBank_account_type() == null){
			account_type.append("");
		}else{
			account_type.append(counterPaymentEBean.getBank_account_type());	
		}

		int account_type_length = account_type.length();
		if(account_type.length() > 3)
		{
			account_type.subSequence(0,2);
		}else{
			for(int i = 0;i  < (3-account_type_length);i++){
				account_type.append(" ");
			}
		}
		finalValueString.append(account_type);
		/* finalValueString <- message_number + agent_cd + agent_name
		 * finalValueString Length = 91 + 3 = 94 */
		
		// End of Account Type Preparation:
		
		// Start of Account Number Preparation:	
		StringBuffer account_no = new StringBuffer();
		if(counterPaymentEBean.getBank_ac_no() == null){
			account_no.append("");
		}else{
			account_no.append(counterPaymentEBean.getBank_ac_no());	
		}
		
		int account_no_length = account_no.length();
		if(account_no.length() > 15)
		{
			account_no.subSequence(0,14);
		}else{
			for(int i = 0; i < (15-account_no_length); i++)
			{
				account_no.append(" ");
			}
		}
		finalValueString.append(account_no);
		/* finalValueString <- message_number + agent_cd + agent_name + account_no
		 * finalValueString Length = 94 + 15 = 109 */
		
		// End of Account Number Preparation:
		
		// Start of Service Type Preparation:
		StringBuffer service_type=new StringBuffer();

		if(counterPaymentEBean.getServiceType() == null){
			service_type.append("");
		}else{
			service_type.append(counterPaymentEBean.getServiceType());	
		}
		
		int service_type_length = service_type.length();
		if(service_type.length() > 5)
		{
			service_type.subSequence(0,4);
		}else{
			for(int i=0;i<(5-service_type_length);i++){
				service_type.append(" ");
			}
		}
		finalValueString.append(service_type);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type
		 * finalValueString Length = 109 + 5 = 114 */
		
		// End of Service Type Preparation:
		
		   
		// Start of Vessel Number Preparation:
		
		StringBuffer vessel_no=new StringBuffer();
		if(counterPaymentEBean.getVessel_no()==null){
			vessel_no.append("");
		}else{
			vessel_no.append(counterPaymentEBean.getVessel_no());	
		}
		
		int vessel_no_length = vessel_no.length();
		if(vessel_no.length() > 15)
		{
			vessel_no.subSequence(0,14);
		}else{
			for(int i = 0; i < (15-vessel_no_length); i++)
			{
				vessel_no.append(" ");
			}
		}
		finalValueString.append(vessel_no);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no
		 * finalValueString Length = 114 + 15 = 129 */
		
		// End of Vessel Number Preparation:
		
		// Start of Vessel Name Preparation:
		StringBuffer vessel_name=new StringBuffer();
		if(counterPaymentEBean.getVessel_name()==null)
		{
			vessel_name.append("");
		}else{
			vessel_name.append(counterPaymentEBean.getVessel_name());	
		}
		
		int vessel_name_length = vessel_name.length();
		if(vessel_name.length() > 50)
		{
			vessel_name.subSequence(0,49);
		}else{
			for(int i=0;i<(50-vessel_name_length);i++){
				vessel_name.append(" ");
			}
		}
		finalValueString.append(vessel_name);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name
		 * finalValueString Length = 129 + 50 = 179 */
		
		// End of Vessel Name Preparation:			
		
		// Start of Voyage Number Preparation:
		StringBuffer voyage_no=new StringBuffer();		
		if(counterPaymentEBean.getVcn()==null){
			voyage_no.append("");
		}else{
			voyage_no.append(counterPaymentEBean.getVcn());	
		}
		int voyage_no_length = voyage_no.length();
		if(voyage_no.length() > 10)
		{
			voyage_no.subSequence(0,9);
		}else{
			for(int i = 0; i < (10-voyage_no_length); i++){
				voyage_no.append(" ");
			}
		}
		finalValueString.append(voyage_no);
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * finalValueString Length = 179 + 10 = 189 */
		
		// End of Voyage Number Preparation:
		
		// Start of Assessment Number Preparation:		
		StringBuffer assesment_number=new StringBuffer();
		
		if(counterPaymentEBean.getRef_assessment_no()==null)
			{
			  assesment_number.append("");
			}
		else {
			assesment_number.append(counterPaymentEBean.getRef_assessment_no());
		}
		int assesment_number_length = assesment_number.length();
		if(assesment_number.length() > 20)
		{
			assesment_number.subSequence(0,19);
		}else{
			for(int i = 0; i < (20-assesment_number_length); i++)
			{
				assesment_number.append(" ");
			}
		}
		finalValueString.append(assesment_number);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number
		 * finalValueString Length = 189 + 20 = 209 */
		
		// End of Assessment Number Preparation:
		
		
		// Start of Assessment Date Preparation:
		SimpleDateFormat s1 = new SimpleDateFormat("ddMMyyyy");
		String assesment_date_s = s1.format(counterPaymentEBean.getRef_assessment_date());
			
		StringBuffer assesment_date=new StringBuffer();
		assesment_date.append(assesment_date_s);
		int assesment_date_length = assesment_date.length();
		if(assesment_date.length() > 8)
		{
			assesment_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-assesment_date_length); i++)
			{
				assesment_date.append(" ");
			}
		}
		finalValueString.append(assesment_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date
		 * finalValueString Length = 209 + 8 = 217 */
		
		// End of Assessment Date Preparation:	
		
		// Start of Amount Preparation:	
		
		StringBuffer amount=new StringBuffer();
		StringBuffer amountBuff =new StringBuffer();
		amount.append(counterPaymentEBean.getRef_assess_tot_amt());
		int amount_length = amount.length();
		
		if(amount.length() > 14)
		{
			amount.subSequence(0,13);
		}else{
			for(int i = 0; i < (14-amount_length); i++)
			{
				amountBuff.append("0");
			}
		}
		amountBuff.append(amount);
		finalValueString.append(amountBuff);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff
		 * finalValueString Length = 217 + 14 = 231 */
		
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
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date
		 * finalValueString Length = 231 + 12 = 243 */
		
		// End of Sent Out Date Preparation:
		
		// Start of status Preparation:	
		
		StringBuffer status=new StringBuffer();
		status.append(" ");					
		finalValueString.append(status);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status
		 * finalValueString Length = 243 + 1 = 244 */
		
		// End of status Preparation:	

		// Start of Receipt Number Preparation:
		
		StringBuffer receipt_no=new StringBuffer();
		receipt_no.append("");
		int receipt_no_length = receipt_no.length();
		if(receipt_no.length() > 10)
		{
			receipt_no.subSequence(0,9);
		}else{
			for(int i = 0; i < (10-receipt_no_length); i++){
				receipt_no.append(" ");
			}
		}
		finalValueString.append(receipt_no);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no
		 * finalValueString Length = 244 + 10 = 254 */
		
		// End of Receipt Number Preparation:	

		// Start of Received Date Preparation:
		
//		SimpleDateFormat s2 = new SimpleDateFormat("ddMMyyyy");
		String received_date_s = "";//s2.format(vaEBean.getBill_asst_dt());
			
		StringBuffer received_date=new StringBuffer();
		received_date.append(received_date_s);
		int received_date_length = received_date.length();
		if(received_date.length() > 8)
		{
			received_date.subSequence(0,7);
		}else{
			for(int i = 0;i < (8-received_date_length); i++)
			{
				received_date.append(" ");
			}
		}
		finalValueString.append(received_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date
		 * finalValueString Length = 254 + 8 = 262 */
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
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date + reason
		 * finalValueString Length = 262 + 10 = 272 */
		
		// End of reason Preparation:	
		
		// Start of Sent Out Date Preparation:	
		SimpleDateFormat s3 = new SimpleDateFormat("ddMMyyyyhhmm");
		String sent_in_date_s = s3.format(new Date()); 
        StringBuffer sent_in_date = new StringBuffer();
        sent_in_date.append(sent_in_date_s);
		
        int sent_in_date_length = sent_in_date.length();
				
		if(sent_in_date_length > 12)
		{
			sent_in_date.subSequence(0,11);
		}
		else
		{
			for(int i = 0;i < (12-sent_in_date_length); i++){
				sent_in_date.append(" ");
			}
		}
		finalValueString.append(sent_in_date);
		
		/* finalValueString <- message_number + agent_cd + agent_name + account_no + service_type + vessel_no + vessel_name + voyage_no
		 * 					+ assesment_number + assesment_date + amountBuff + sent_out_date + status + receipt_no + received_date + reason + sent_in_date
		 * finalValueString Length = 272 + 12 = 284 */
				
		// End of Sent Out Date Preparation:
				
		System.out.println("Total Length Of the Message :"+finalValueString.length());
		
		return finalValueString;
		
	}	
	
	/*********************************************************************
   	*
   	* Method Name:			getCounterPaymentEBean
   	* Date of Creation:		29-SEP-2012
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
						+ " AND cp.ref_assessment_no = ?2 "						
						+ " AND cp.ref_cfs_no = ?3 "
						+ " AND cp.ref_cfs_amend_no = ?4 ");
		
   		query.setParameter(1, "A"); // Assesment Flag
   		query.setParameter(2, ob[0].toString()); // Assesment No
   		query.setParameter(3, ob[1].toString()); // CFS No
   		query.setParameter(4, "0"); // CFS Amend No
   		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		CounterPaymentEBean counterPaymentEBean = (CounterPaymentEBean)resultList.get(0);
		   	
   		return counterPaymentEBean;		
   	}
   	
   	/*********************************************************************
	* @author 	: 			Rittwika 
	* Method Name:			getMaxPK
	* Date of Creation:		18-October-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate PK
	*
	********************************************************************/
	
	public String getMaxPK(String prefix) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		String pk = " ";
		Date sysDate = new Date();

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_EQ_TH_ASSESSMENT_NO_FN(?,?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setDate(2,new java.sql.Date(sysDate.getTime()));
			cs.setString(3, prefix);
			cs.executeUpdate();			
			pk = cs.getString(1);
			return pk;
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
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return pk;
	}
	
	/*********************************************************************
	*
	* Method Name:			generateCFSNo
	* Date of Creation:		25-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate unique CFS No
	*
	********************************************************************/
	
	private String generateCFSNo(Object param)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		
		String cfsNo = null;
		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GEN_EQ_TH_CFS_NO_FN(?)}");
			cs.registerOutParameter(1, Types.VARCHAR);
			cs.setString(2, param.toString());			
			cs.execute();
			cfsNo = cs.getString(1);
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block			
			e.printStackTrace();
		}
		
		return cfsNo;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			getPenaltyPer
   	* Date of Creation:		02-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the period of penalty
   	*
   	********************************************************************/
   	
   	@Override
   	public Object getPenaltyPer(String serviceDate) {
   		
   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		int penPer = 0;

   		try {
   			cs = conn.prepareCall("{? = call EPISVOC.EQ_EQUIP_PENALTY_CHG_FN(?)}");
   			cs.registerOutParameter(1, Types.FLOAT);
   			cs.setDate(2, new java.sql.Date(ModelUtil.stringToDate(serviceDate).getTime()));   			   			
   			cs.execute();			
   			penPer = cs.getInt(1);
   			return penPer;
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
   		try {
   			conn.close();
   		} catch (SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}

   	return penPer;
   	}
   	
   	
	/*********************************************************************
   	*
   	* Method Name:			getGenPenaltyRate
   	* Date of Creation:		02-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the period of penalty
   	*
   	********************************************************************/
   	
   	@Override
   	public Object getGenPenaltyRate(String AssessDate) {
   		
   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		float penPer = 0;

   		try {
   			cs = conn.prepareCall("{? = call EPISVOC.GN_PENALTY_PERCENTAGE_FN(?)}");
   			cs.registerOutParameter(1, Types.FLOAT);
   			cs.setDate(2, new java.sql.Date(ModelUtil.stringToDate(AssessDate).getTime()));   			   			
   			cs.execute();			
   			penPer = cs.getFloat(1);
   			return penPer;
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
   		try {
   			conn.close();
   		} catch (SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}

   	return penPer;
   	}
   	
   	
   	/*********************************************************************
   	*
   	* Method Name:			getAccountCheck
   	* Date of Creation:		02-APR-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the period of penalty
   	*
   	********************************************************************/
   	
   	@Override
   	public String getAccountCheck(String agentCode,String agentCategory) {
   		
   		Connection conn = ModelUtil.getDSConnection();
   		CallableStatement cs = null;
   		String checkStatus = "";

   		try {
   			cs = conn.prepareCall("{? = call EPISVOC.GN_AGENT_ACC_CHECK_FN(?,?)}");
   			cs.registerOutParameter(1, Types.VARCHAR);
   			cs.setString(2, agentCode);
   			cs.setString(3, agentCategory);
   			cs.execute();			
   			checkStatus = cs.getString(1);
   			return checkStatus;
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
   		try {
   			conn.close();
   		} catch (SQLException e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   		}

   	return checkStatus;
   	}
   	
   	public double getPenaltyAmount(Float penaltyAmt,String start_time_s)
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		Statement stmt = null;
		double penaltyAmount = 0.0;
		
		try{
			stmt = con.createStatement();
			String sql = " select "+penaltyAmt+" +( "+
						 " gn_gst_report_pkg.gn_gst_val_retri_fn ('S', "+penaltyAmt+",NVL (to_date('"+start_time_s+"','dd-MM-rrrr'), SYSDATE)) + "+
                         " gn_gst_report_pkg.gn_gst_val_retri_fn ('C', "+penaltyAmt+",NVL (to_date('"+start_time_s+"','dd-MM-rrrr'), SYSDATE)) )"+
						 " from dual ";
			
			rst = stmt.executeQuery(sql);
			
			while(rst != null && rst.next())
			{
				penaltyAmount = rst.getDouble(1);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		finally {
			try {
				rst.close();
				stmt.close();
				con.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

		}
		return penaltyAmount;
	}
}
