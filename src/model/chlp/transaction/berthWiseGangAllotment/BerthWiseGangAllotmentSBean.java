package model.chlp.transaction.berthWiseGangAllotment;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.view.CHLPNonAllocatedEmployeeViewEBean;


/**
 * Session Bean implementation class BerthWiseGangAllotmentSBean
 */
@Stateless
public class BerthWiseGangAllotmentSBean implements BerthWiseGangAllotmentSBeanRemote, BerthWiseGangAllotmentSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
	
    public BerthWiseGangAllotmentSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		BerthWiseGangAllotmentHeaderEBean header=(BerthWiseGangAllotmentHeaderEBean) obj;
		try {
			Date d=header.getRun_date();
			java.sql.Date allotDate=new java.sql.Date(header.getRun_date().getTime());
			
			cs = conn.prepareCall("{call CHLP_Gang_Creation_Incent_PG.Gang_Allocation(?,?,?)}");
			cs.setString(1, header.getShift_id());
			cs.setDate(2, allotDate);
			cs.setString(3, header.getCreated_by());
			cs.execute();
			cs.close();
			conn.close();
			return new String[] { "success", "" };
		} catch (SQLException ex) {
			try {
				cs.close();
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ex.printStackTrace();
			
			String eMsg=getErrorOracle(ex);
			if(eMsg==null)
				eMsg=ex.getMessage();
			return new String[] { "err", eMsg };
		} 
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		BerthWiseGangAllotmentHeaderEBean header=(BerthWiseGangAllotmentHeaderEBean) obj;
		if(header.getType_of_indent().equals("STEVEDORE"))
			header.setType_of_indent("N");
		else if(header.getType_of_indent().equals("SHORE"))
			header.setType_of_indent("S");
		else
			header.setType_of_indent("L");
			
		
		try 
		{
			// Detail
			if (header.getGangRole() != null) 
			{
				@SuppressWarnings("rawtypes")
				ArrayList gangDetailList = (ArrayList) header.getGangRole();
				for (int i = 0; i < gangDetailList.size(); i++) 
				{
					BerthWiseGangAllotmetRoleEBean gangAllot = (BerthWiseGangAllotmetRoleEBean) gangDetailList.get(i);
					if(gangAllot.getBerth_gang_allot_id()==null || gangAllot.getBerth_gang_allot_id().length() < 1)
					{
						
						gangAllot.setBerth_gang_allot_id(header.getBerth_gang_allot_id());
						gangAllot.setCreated_by(header.getCreated_by());
						gangAllot.setCreated_on(header.getCreated_on());
					}
					
					gangAllot.setModified_by(header.getModified_by());
					gangAllot.setModified_on(header.getModified_on());
				}
			}
			em.merge(header);
			em.flush();
			return new String[] {"success", header.getIndent_code()};
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}
	

	@Override
	public Object delete(Object obj) {
		try{
			
			String pk=obj.toString();
			BerthWiseGangAllotmentHeaderEBean header=
					(BerthWiseGangAllotmentHeaderEBean) em.find(BerthWiseGangAllotmentHeaderEBean.class, obj.toString());
			em.remove(header);
			
			return new String[] {"success", pk};
			}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@SuppressWarnings("null")
	@Override
	public Object show(Object obj) {
		String s="SELECT b FROM BerthWiseGangAllotmentHeaderEBean b ORDER BY b.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		for(int i=0;i<resultList.size();i++)
		{
			BerthWiseGangAllotmentHeaderEBean header=(BerthWiseGangAllotmentHeaderEBean) resultList.get(i);
			String posQuery="SELECT l.position_name FROM LocationPositionEBean l WHERE l.position_cd=?1";
			Query pquery = em.createQuery(posQuery);
			pquery.setParameter(1, header.getBerth_code());
			@SuppressWarnings("unchecked")
			ArrayList<Object> posList = (ArrayList<Object>) pquery.getResultList();
			if(posList != null || !posList.isEmpty())
			{
				String positionName=posList.get(0).toString();
				header.setBerth_name(positionName);
			}
		}
		
		
		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		
		String[] ob=(String[]) obj;
				
		BerthWiseGangAllotmentHeaderEBean header=(BerthWiseGangAllotmentHeaderEBean) em.find(BerthWiseGangAllotmentHeaderEBean.class, ob[0].toString().trim());
		ModelUtil.loadData(header.getGangRole());
		//ModelUtil.loadData(header.getRelRole());
		
		String posQuery="SELECT l.position_name FROM LocationPositionEBean l WHERE l.position_cd=?1";
		Query query = em.createQuery(posQuery);
		query.setParameter(1, header.getBerth_code());
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if( resultList.size() > 0)
		{
			String positionName=resultList.get(0).toString();
			header.setBerth_name(positionName);
		}
		else
			header.setBerth_name("ZONE-B");
		
//		String detailQuery="SELECT b FROM BerthWiseGangAllotmetRoleEBean b " +
//				"WHERE b.berth_gang_allot_id=?1 " +
//				"AND NVL(b.is_reliever,'N')!=?2 " +
//				"OR (NVL(b.work_level,'N')=?3 " +
//				"AND b.desig_id_actual=?4)" +
//				"ORDER BY b.created_on DESC";
//		Query detQuery = em.createQuery(detailQuery);
//		detQuery.setParameter(1, header.getBerth_gang_allot_id());
//		detQuery.setParameter(2, "Y");
//		detQuery.setParameter(3, "V");
//		detQuery.setParameter(4, "00000001");
//		@SuppressWarnings("unchecked")
//		ArrayList<BerthWiseGangAllotmetRoleEBean> detailResultList = (ArrayList<BerthWiseGangAllotmetRoleEBean>) detQuery.getResultList();
//		header.setGangRole(detailResultList);
		
		
		return header;
	}

	@Override
	public Object filteredShow(Object ob) {
	
		String shift="SELECT VALUE FROM SYSTEM_PARAMETERS WHERE DESCRIPTION = 'LAST SHIFT FOR GANG ALLOCATION'";
		Query shiftQuery=em.createNativeQuery(shift);
		@SuppressWarnings("unchecked")
		ArrayList<Object> shiftList = (ArrayList<Object>) shiftQuery.getResultList();
		String shiftNumber=shiftList.get(0).toString();
		
		
		String[] obj = (String[])ob;
		
		String gangNumber = "%" + (String)obj[0].toUpperCase() + "%";
		String indentCd = "%" + (String)obj[1] + "%" ;		
		String typeOfIndent = "%" + (String)obj[2].toUpperCase() + "%";
		String modeOfOp = "%" + (String)obj[3].toUpperCase() + "%";
		String berthNm = "%" + (String)obj[4].toUpperCase() + "%";
		String dtOfAllot = "%" + (String)obj[5].toUpperCase() + "%";
		shiftNumber =  "%" + shiftNumber + "%";
		Query query = null;

// Commented by Ayan
//		String 	q = "SELECT b.berth_gang_allot_id,b.indent_code,b.type_of_indent,b.mode_of_operation,nvl(l.position_name,'ZONE-B')position_name,b.date_of_allotment,b.gang_number " +
//					"FROM CHLP_TH_BRTH_WISE_GNG_ALTMNT b,VS_MD_LOC_POSITION l " +
//					"WHERE NVL(UPPER(b.gang_number),' ') LIKE ?1 "+
//					"AND UPPER(b.indent_code) LIKE ?2 " +
//					"AND UPPER(b.type_of_indent) LIKE ?1 "+
//					"AND UPPER(NVL(b.mode_of_operation,' ')) LIKE ?4 "+
//					"AND nvl(UPPER(l.position_name),'ZONE-B') LIKE ?5 "+
//					"AND UPPER(NVL(TO_CHAR(b.date_of_allotment,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?6 "+
//					"AND b.berth_code=l.position_cd(+) " +
//					"AND UPPER(NVL(b.shift_id,' ')) LIKE ?7 " +
////					"AND to_char(b.date_of_allotment,'dd-MM-yyyy') LIKE ?8 "+  // Ayan
//					"ORDER BY b.gang_number ";
// Commented by Ayan
		
		String q="  SELECT B.BERTH_GANG_ALLOT_ID,B.INDENT_CODE,B.TYPE_OF_INDENT, "+
				 "	(SELECT MODE_OF_OPERATION FROM CHLP_M_MODE_OF_OPERATION M WHERE M.MODE_OF_OPERATION_ID=B.MODE_OF_OPERATION) MODE_OF_OPERATION,"+
				 "	NVL(L.POSITION_NAME,'ZONE-B')POSITION_NAME,B.DATE_OF_ALLOTMENT,B.GANG_NUMBER "+
				 "	FROM CHLP_TH_BRTH_WISE_GNG_ALTMNT B,VS_MD_LOC_POSITION L"+
				 "	WHERE NVL(UPPER(B.GANG_NUMBER),' ') LIKE ?1"+
				 "	AND UPPER(B.INDENT_CODE) LIKE ?2"+
				 "	AND UPPER(B.TYPE_OF_INDENT) LIKE ?3"+
				 "	AND UPPER(NVL((SELECT MODE_OF_OPERATION FROM CHLP_M_MODE_OF_OPERATION M WHERE M.MODE_OF_OPERATION_ID=B.MODE_OF_OPERATION),' ')) LIKE ?4"+
				 "	AND NVL(UPPER(L.POSITION_NAME),'ZONE-B') LIKE ?5"+
				 "	AND UPPER(NVL(TO_CHAR(B.DATE_OF_ALLOTMENT,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?6"+
				 "	AND B.BERTH_CODE=L.POSITION_CD(+) "+
				 "	AND UPPER(NVL(B.SHIFT_ID,' ')) LIKE ?7"+
				 "	AND TO_CHAR(B.DATE_OF_ALLOTMENT,'DD-MM-YYYY') LIKE ?8"+
				 "	ORDER BY B.INDENT_CODE,B.GANG_NUMBER ";
		
		query = em.createNativeQuery(q);
		
		DateFormat currentDateFormat = new SimpleDateFormat("dd-MM-yyyy");
		Date CurrentDate=new Date();
		
		query.setParameter(1, gangNumber);
		query.setParameter(2, indentCd);
		query.setParameter(3, typeOfIndent);
		query.setParameter(4, modeOfOp);
		query.setParameter(5, berthNm);
		query.setParameter(6, dtOfAllot);
		query.setParameter(7, shiftNumber);	
		query.setParameter(8, currentDateFormat.format(CurrentDate)); // Ayan
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			BerthWiseGangAllotmentHeaderEBean header=new BerthWiseGangAllotmentHeaderEBean();
			if(result[0] != null)
				header.setBerth_gang_allot_id(result[0].toString());
			if(result[1] != null)
				header.setIndent_code(result[1].toString());
			if(result[2] != null)
				header.setType_of_indent(result[2].toString());
			if(result[3] != null)
				header.setMode_of_operation_name(result[3].toString());
			if(result[4] != null)
				header.setBerth_name(result[4].toString());
			if(result[5] != null)
				header.setDate_of_allotment((Date)result[5]);
			if(result[6] != null)
				header.setGang_number(result[6].toString());
			
			newList.add(header);
		}
		
		return newList;
	}	
		
	

	@Override
	public Object deleteGangAllotment(Object ob) {
try{
			
			String[] pk=(String[])ob;
			BerthWiseGangAllotmetRoleEBean detail=
					(BerthWiseGangAllotmetRoleEBean) em.find(BerthWiseGangAllotmetRoleEBean.class, new BerthWiseGangAllotmetRolePK(pk[0],pk[1]) );
			em.remove(detail);
			
			return new String[] {"success", pk[0]};
			}
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object deleteRel(Object ob) {
		// TODO Auto-generated method stub
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpShift(Object ob) {
		Query query = em.createQuery("SELECT c FROM CHLPShiftEBean c");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpDesignation(Object ob) {
//		Query query = em.createQuery("SELECT c FROM CHLPDesignationEBean c");
		Query query = em
				.createQuery(" SELECT desig FROM CHLPDesignationVWEBean desig ");		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpEmployee(Object ob) {
		Query query = em.createQuery("SELECT c FROM CHLPEmployeeEBean c");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpAgentIndentDetail(Object ob) {
		String[] params=(String[])ob.toString().split(",");
		//String manScaleId=ob.toString();
		String s="SELECT b FROM CHLPAgentInfoDetailEBean b " +
				"WHERE b.indent_code=?1 " +
				"AND b.gang_number=?2 ";
		Query query = em.createQuery(s);
		query.setParameter(1, params[0]);
		query.setParameter(2, params[1]);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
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

	@Override
	public Object lookUpIndentCode(Object ob) {
		Query query = em.createQuery("SELECT c FROM CHLPNotAssignedGangViewEBean c");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpEmployeeRollActualDesignation(Object ob) {
		String params=ob.toString();
		if(params.length()>0){
			Query query = em.createNativeQuery("SELECT EMPLOYEE_ROLL, ROLL_NO, EMPLOYEE_NAME, PRIORITY_SRL, DESIGNATION_ID, DESIGNATION_NAME  FROM CHLP_NON_ALLOCATED_EMP_VW c WHERE instr(?1,c.employee_roll) = 0"); 
					//em.createQuery("SELECT c FROM CHLPNonAllocatedEmployeeViewEBean c WHERE c.employee_roll NOT IN (?1)");
			query.setParameter(1, params);
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<holder.size();i++)
			{
				CHLPNonAllocatedEmployeeViewEBean c=new CHLPNonAllocatedEmployeeViewEBean();
				Object[] res=(Object[]) holder.get(i);
				c.setEmployee_roll(res[0].toString());
				c.setRoll_no(res[1].toString());
				c.setEmployee_name(res[2].toString());
				c.setPriority_srl(res[3].toString());
				c.setDesignation_id(res[4].toString());
				c.setDesignation_name(res[5].toString());			
				
				newList.add(c);
			}
			
			
			return newList;
		}
		else
		{
			Query query = em.createQuery("SELECT c FROM CHLPNonAllocatedEmployeeViewEBean c ");
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			return holder;
		}
	}

	@Override
	public Object manualAdd(Object ob) {
		BerthWiseGangAllotmentHeaderEBean header=(BerthWiseGangAllotmentHeaderEBean) ob;
		String pk = ModelUtil.getMaxValPK("CHLP_TH_BRTH_WISE_GNG_ALTMNT","berth_gang_allot_id","GAN/",10);
		header.setBerth_gang_allot_id(pk);
		if(header.getType_of_indent().equals("STEVEDORE"))
			header.setType_of_indent("N");
		else if(header.getType_of_indent().equals("SHORE"))
			header.setType_of_indent("S");
		else
			header.setType_of_indent("L");
		
		header.setAct_deact_flag("N");
		
		try 
		{
			// Detail
			if (header.getGangRole() != null) 
			{
				@SuppressWarnings("rawtypes")
				ArrayList gangDetailList = (ArrayList) header.getGangRole();
				for (int i = 0; i < gangDetailList.size(); i++) 
				{
					BerthWiseGangAllotmetRoleEBean gangAllot = (BerthWiseGangAllotmetRoleEBean) gangDetailList.get(i);
					if(gangAllot.getBerth_gang_allot_id()==null || gangAllot.getBerth_gang_allot_id().length() < 1)
					{
						
						gangAllot.setBerth_gang_allot_id(header.getBerth_gang_allot_id());
						gangAllot.setIs_reliever("N");
						gangAllot.setCreated_by(header.getCreated_by());
						gangAllot.setCreated_on(header.getCreated_on());
					}
					
					
				}
			}
			em.persist(header);
			em.flush();
			return new String[] {"success", header.getIndent_code()};
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object manualRelAdd(Object ob) {
		//BerthWiseGangAllotmentHeaderEBean header=(BerthWiseGangAllotmentHeaderEBean) ob;
		
		try 
		{
			// Detail
			if (ob != null) 
			{
				@SuppressWarnings("rawtypes")
				ArrayList gangDetailList = (ArrayList) ob;//header.getGangRole();
				for (int i = 0; i < gangDetailList.size(); i++) 
				{
					BerthWiseGangAllotmetRoleEBean gangAllot = (BerthWiseGangAllotmetRoleEBean) gangDetailList.get(i);
					gangAllot.setIs_reliever("Y");
					gangAllot.setWork_level("V");
					gangAllot.setCreated_by("A00001");
					gangAllot.setCreated_on(new Date());
					em.persist(gangAllot);
					em.flush();
				}
			}
			return new String[] {"success", "XX"};
			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object lookUpVcnForReliver(Object ob) {
		Query query = em.createQuery("SELECT c FROM CHLPNonAllocatedReliverViewEBean c");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object showNonAllocatedEmployeeList(Object ob) {
		// TODO Auto-generated method stub
		Object[] obj = (Object[])ob;
		
		String employeeRoll = "%" + (String)obj[0].toString().toUpperCase() + "%";
		String prioritySrl = "%" + (String)obj[1].toString().toUpperCase() + "%" ;	
		String designationName = "%" + (String)obj[2].toString().toUpperCase() + "%";
		
		String employeeQuery="SELECT c " +
							"FROM CHLPNonAllocatedEmployeeViewEBean c " +
							"WHERE UPPER(c.roll_no) LIKE ?1 " +
							"AND UPPER(c.priority_srl) LIKE ?2 " +
							"AND UPPER(c.designation_name) LIKE ?3 " ;
		
		Query query = em.createQuery(employeeQuery);
		query.setParameter(1, employeeRoll);
		query.setParameter(2, prioritySrl);
		query.setParameter(3, designationName);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object showBerthWiseGangAllotmentList(Object ob) {
		Object[] obj = (Object[])ob;
		
		String employeeRoll = "%" + (String)obj[0].toString().toUpperCase() + "%";
		String designationName = "%" + (String)obj[1].toString().toUpperCase() + "%";
		
//		String employeeQuery="SELECT c " +
//							"FROM BerthWiseGangAllotmetRoleEBean c,CHLPDesignationEBean d " +
//							"WHERE UPPER(c.employee_roll) LIKE ?1 " +
//							"AND UPPER(d.designation_name) LIKE ?2 " +
//							"AND c.desig_id_actual=d.designation_id " +
//							"ORDER BY c.employee_roll";
//		
//		Query query = em.createQuery(employeeQuery);
//		query.setParameter(1, employeeRoll);
//		query.setParameter(2, designationName);
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		String employeeQuery="SELECT E.ROLL_NO,C.DESIGNATION_NAME "+
							"FROM CHLP_TH_BRTH_WISE_GNG_ALTMNT A, "+
							"CHLP_TD_BRTHWSE_GNG_ALTMNT_ROL B,CHLP_M_DESIGNATION C,CHLP_M_EMPLOYEE E,(SELECT VALUE FROM "+
							"SYSTEM_PARAMETERS WHERE DESCRIPTION = 'LAST SHIFT FOR GANG ALLOCATION') D "+
							"WHERE B.DESIG_ID_ACTUAL=C.DESIGNATION_ID "+
							"AND A.BERTH_GANG_ALLOT_ID = B.BERTH_GANG_ALLOT_ID "+
							"AND B.EMPLOYEE_ROLL = E.EMPLOYEE_ROLL "+
							"AND TRUNC(A.DATE_OF_ALLOTMENT) = TRUNC(SYSDATE) "+
							"AND D.VALUE = A.SHIFT_ID " +
							"AND NVL(UPPER(E.ROLL_NO),' ') LIKE ?1 " +
							"AND NVL(UPPER(C.DESIGNATION_NAME),' ') LIKE ?2 "+
							"ORDER BY decode(C.short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7)";
		
		Query query = em.createNativeQuery(employeeQuery);
		query.setParameter(1, employeeRoll);
		query.setParameter(2, designationName);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		
		for(int i=0;i<holder.size();i++)
		{
			BerthWiseGangAllotmetRoleEBean b=new BerthWiseGangAllotmetRoleEBean();
			Object[] data=(Object[]) holder.get(i);
			
			b.setRoll_no(data[0].toString());
			b.setDesig_id_actual_name(data[1].toString());
			
			newList.add(b);
		}
		
		return newList;
	}

	@Override
	public Object lookUpVcnForReliverSt(Object ob) {
		Query query = em.createQuery("SELECT c FROM CHLPNonAllocatedReliverStageViewEBean c WHERE c.vcn=?1 ");
		query.setParameter(1, ob.toString());
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	
	
	

}
