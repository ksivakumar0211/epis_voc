package model.portOperation.agent.application.importExportApplication;

import java.util.ArrayList;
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

import model.portOperation.master.wharfageRateMaster.WharfageRateMasterEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ImportExportApplicationSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class ImportExportApplicationSBean implements ImportExportApplicationSBeanRemote, ImportExportApplicationSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
	
	@Resource private UserTransaction userTransaction;
	
    public ImportExportApplicationSBean() {
        // TODO Auto-generated constructor stub
    }

	@SuppressWarnings({ "rawtypes" })
	@Override
	public Object add(Object obj) 
	{
		ImportExportApplicationHeaderEBean importExport=(ImportExportApplicationHeaderEBean) obj;
		try
		{	
			userTransaction.begin();
			String pk="";
//			if(importExport.getPurpose().equals("I") || importExport.getPurpose().equals("T"))
//				pk = ModelUtil.getMaxValPK("PO_TH_IA_EA","IA_EA_NO",importExport.getVessel_no()+"/I/",20);
//			else
//				pk = ModelUtil.getMaxValPK("PO_TH_IA_EA","IA_EA_NO",importExport.getVessel_no()+"/E/",20);
			
			if(importExport.getPurpose().equals("I") || importExport.getPurpose().equals("T"))
				pk=this.getPrimaryKey(importExport.getVessel_no()+"/I/");
			else
				pk=this.getPrimaryKey(importExport.getVessel_no()+"/E/");
			
			importExport.setIa_ea_no(pk);
			importExport.setIa_ea_amend_srl_no("0");
			importExport.setIa_ea_closure("N");
			importExport.setIa_ea_activity("N");
			importExport.setApplication_date(new Date());
			// Conventional
			if(importExport.getConventional() != null)
			{
				ArrayList conv=(ArrayList)importExport.getConventional();
				for(int i=0;i<conv.size();i++)
				{
					ImportExportApplicationConventionalDetailEBean convBean=
									(ImportExportApplicationConventionalDetailEBean) conv.get(i);
					convBean.setIa_ea_no(importExport.getIa_ea_no());
					convBean.setIa_ea_amend_srl_no(importExport.getIa_ea_amend_srl_no());
					String itemNo=Integer.toString(i+1);
					convBean.setItem_no(itemNo);
					
					if(convBean.getQty_tons().length()==0 || convBean.getQty_tons().equals("") || convBean.getQty_tons()==null)
						convBean.setQty_tons(convBean.getQuantity_weight());
					
					convBean.setCreated_by(importExport.getCreated_by());
					convBean.setCreated_on(importExport.getCreated_on());
				}
			}
			
			//Container
			if(importExport.getContainer()!=null)
			{
				ArrayList cont=(ArrayList)importExport.getContainer();
				for(int i=0;i<cont.size();i++)
				{
					ImportExportApplicationContainerDetailEBean contBean=
								(ImportExportApplicationContainerDetailEBean) cont.get(i);
					contBean.setIa_ea_no(importExport.getIa_ea_no());
					contBean.setIa_ea_amend_srl_no(importExport.getIa_ea_amend_srl_no());
					String contSrlNo=Integer.toString(i+1);
					contBean.setContainer_srl_no(contSrlNo);
					contBean.setCreated_by(importExport.getCreated_by());
					contBean.setCreated_on(importExport.getCreated_on());
					
/************************************************* DOD PART CLOCKED ***************************************************************************
					//Container DOD
					if(contBean.getContainerDOD() != null)
					{
						ArrayList contDOD=(ArrayList) contBean.getContainerDOD();
						for(int j=0;j<contDOD.size();j++)
						{
							ImportExportApplicationDODEBean contDODBean=
										(ImportExportApplicationDODEBean) contDOD.get(j);
							contDODBean.setIa_ea_no(contBean.getIa_ea_no());
							contDODBean.setIa_ea_amend_srl_no(contBean.getIa_ea_amend_srl_no());
							contDODBean.setContainer_srl_no(contSrlNo);
							contDODBean.setItem_no(Integer.toString(j+1));
							contDODBean.setCreated_by(importExport.getCreated_by());
							contDODBean.setCreated_on(importExport.getCreated_on());
						}
					}
***********************************************************************************************************************************************/
				}
			}
			
			em.persist(importExport);
			em.flush();
			
			userTransaction.commit();
			return new String[] {"success", pk};
		}
		catch (Exception e) {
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
			
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object obj) {
		ImportExportApplicationHeaderEBean importExport=(ImportExportApplicationHeaderEBean) obj;
		try
		{	
			userTransaction.begin();
//			String pk="";
//			if(importExport.getPurpose().equals("I"))
//				pk = ModelUtil.getMaxValPK("PO_TH_IA_EA","IA_EA_NO","IA/",10);
//			else
//				pk = ModelUtil.getMaxValPK("PO_TH_IA_EA","IA_EA_NO","EA/",10);
//			importExport.setIa_ea_amend_srl_no("0");
			importExport.setIa_ea_closure("N");
			importExport.setIa_ea_activity("N");
			// Conventional
			if(importExport.getConventional() != null)
			{
				int maxItemNo=this.getMaxConventionalItemNo(importExport.getIa_ea_no(), importExport.getIa_ea_amend_srl_no());
				ArrayList conv=(ArrayList)importExport.getConventional();
				for(int i=0;i<conv.size();i++)
				{
					ImportExportApplicationConventionalDetailEBean convBean=
									(ImportExportApplicationConventionalDetailEBean) conv.get(i);
					
					if(convBean.getIa_ea_no() == null || convBean.getIa_ea_no().length() < 1)
					{
						convBean.setIa_ea_no(importExport.getIa_ea_no());
						convBean.setIa_ea_amend_srl_no(importExport.getIa_ea_amend_srl_no());
						maxItemNo=maxItemNo+1;
						convBean.setItem_no(Integer.toString(maxItemNo));
//						convBean.setCreated_by(importExport.getCreated_by());
//						convBean.setCreated_on(importExport.getCreated_on());
						
					}
					
					if(convBean.getQty_tons()==null){
						if(convBean.getQuantity_weight()!=null)
							convBean.setQty_tons(convBean.getQuantity_weight());
					}
					convBean.setCreated_by(importExport.getCreated_by());
					convBean.setCreated_on(importExport.getCreated_on());
					convBean.setModified_by(importExport.getModified_by());
					convBean.setModified_on(importExport.getModified_on());
				}
			}
			
			//Container
			if(importExport.getContainer()!=null)
			{
				int maxContSrlNo=this.getMaxContainerSerialNumber(importExport.getIa_ea_no(), importExport.getIa_ea_amend_srl_no());
				ArrayList cont=(ArrayList)importExport.getContainer();
				for(int i=0;i<cont.size();i++)
				{
					ImportExportApplicationContainerDetailEBean contBean=
								(ImportExportApplicationContainerDetailEBean) cont.get(i);
					
					if(contBean.getIa_ea_no() == null || contBean.getIa_ea_no().length() < 1)
					{
						contBean.setIa_ea_no(importExport.getIa_ea_no());
						contBean.setIa_ea_amend_srl_no(importExport.getIa_ea_amend_srl_no());
						maxContSrlNo=maxContSrlNo+1;
						contBean.setContainer_srl_no(Integer.toString(maxContSrlNo));
//						contBean.setCreated_by(importExport.getCreated_by());
//						contBean.setCreated_on(importExport.getCreated_on());
					}
					contBean.setCreated_by(importExport.getCreated_by());
					contBean.setCreated_on(importExport.getCreated_on());
					contBean.setModified_by(importExport.getModified_by());
					contBean.setModified_on(importExport.getModified_on());
/***************************************************************** DOD PART BLOCKED ********************************************************************					
					//Container DOD
					if(contBean.getContainerDOD() != null)
					{
						int maxContDODItemNo=this.getMaxContainerDODItemNo(importExport.getIa_ea_no(), importExport.getIa_ea_amend_srl_no(), contBean.getContainer_srl_no());
						ArrayList contDOD=(ArrayList) contBean.getContainerDOD();//ModelUtil.getArrayListFromPersistanceBag(contBean.getContainerDOD(), ImportExportApplicationDODEBean.class.getName());
						for(int j=0;j<contDOD.size();j++)
						{
							ImportExportApplicationDODEBean contDODBean=
										(ImportExportApplicationDODEBean) contDOD.get(j);
							
							if(contDODBean.getIa_ea_no() == null || contDODBean.getIa_ea_no().length() < 1)
							{
								contDODBean.setIa_ea_no(contBean.getIa_ea_no());
								contDODBean.setIa_ea_amend_srl_no(contBean.getIa_ea_amend_srl_no());
								contDODBean.setContainer_srl_no(contBean.getContainer_srl_no());
								maxContDODItemNo=maxContDODItemNo+1;
								contDODBean.setItem_no(Integer.toString(maxContDODItemNo));
								contDODBean.setCreated_by(importExport.getCreated_by());
								contDODBean.setCreated_on(importExport.getCreated_on());
							}
							contDODBean.setCreated_by(importExport.getCreated_by());
							contDODBean.setCreated_on(importExport.getCreated_on());
						}
					}
********************************************************************************************************************************************************/					
				}
			}
			
			em.merge(importExport);
			em.flush();
			
			userTransaction.commit();
			return new String[] {"success", importExport.getIa_ea_no()};
		}
		catch (Exception e) {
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
			
			
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	@SuppressWarnings("unchecked")
	private int getMaxConventionalItemNo(String iaEaNo,String iaEaAmendSrlNo)
	{
		String s="SELECT MAX(conv.item_no) " +
				"FROM ImportExportApplicationConventionalDetailEBean conv " +
				"WHERE conv.ia_ea_no=?1 " +
				"AND conv.ia_ea_amend_srl_no=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, iaEaNo);
		query.setParameter(2, iaEaAmendSrlNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo=0;
	
		if(max.get(0)!=null)
		{
			maxItemNo = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxItemNo;
	}
	
	@SuppressWarnings("unchecked")
	private int getMaxContainerSerialNumber(String iaEaNo,String iaEaAmendSrlNo)
	{
		String s="SELECT MAX(cont.container_srl_no) " +
				"FROM ImportExportApplicationContainerDetailEBean cont " +
				"WHERE cont.ia_ea_no=?1 " +
				"AND cont.ia_ea_amend_srl_no=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, iaEaNo);
		query.setParameter(2, iaEaAmendSrlNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxContSrlNo=0;
		if(max.get(0)!=null)
		{
			maxContSrlNo = Integer.parseInt(max.get(0).toString());
		} 
		
		return maxContSrlNo;
	}
	
	@SuppressWarnings({ "unused", "unchecked" })
	private int getMaxContainerDODItemNo(String iaEaNo,String iaEaAmendSrlNo,String contSrlNo)
	{
		String s="SELECT MAX(contDOD.item_no) " +
				 "FROM ImportExportApplicationDODEBean contDOD " +
				 "WHERE contDOD.ia_ea_no=?1 " +
				 "AND contDOD.ia_ea_amend_srl_no=?2 " +
				 "AND contDOD.container_srl_no=?3 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, iaEaNo);
		query.setParameter(2, iaEaAmendSrlNo);
		query.setParameter(3, contSrlNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		
		int maxItemNo=0;
		
		if(max.get(0)!=null)
		{
			maxItemNo = Integer.parseInt(max.get(0).toString());
		} 
		
		return maxItemNo;
	}
	
	@Override
	public Object delete(Object obj) {
		try{
			userTransaction.begin();
			
		String[] pk=(String[]) obj;
		ImportExportApplicationHeaderEBean importExport=
				(ImportExportApplicationHeaderEBean) em.find(ImportExportApplicationHeaderEBean.class, 
						new ImportExportApplicationHeaderPK(pk[0],pk[1]));
		em.remove(importExport);
		
		userTransaction.commit();
		return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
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
			
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	@Override
	public Object show(Object obj) 
	{
//		String s="SELECT i FROM ImportExportApplicationHeaderEBean i ORDER BY i.created_on DESC";
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query
//				.getResultList();
//
//		return resultList;
		return null;
	}

	@Override
	public Object getByPK(Object obj) 
	{
		try {
			userTransaction.begin();
			
			String[] pk=(String[]) obj;
			ImportExportApplicationHeaderEBean importExport=
					(ImportExportApplicationHeaderEBean) em.find(ImportExportApplicationHeaderEBean.class, 
							new ImportExportApplicationHeaderPK(pk[0],pk[1]));
			ModelUtil.loadData(importExport.getConventional());
			ModelUtil.loadData(importExport.getContainer());

/*************************************************** DOD PART BLOCKED **************************************************************************
			for(int ctr = 0;importExport.getContainer() !=null && ctr < importExport.getContainer().size();ctr++)
			{
				ModelUtil.loadData(((ImportExportApplicationContainerDetailEBean)importExport.getContainer().get(ctr)).getContainerDOD());
			}//End of For loop
************************************************************************************************************************************************/	
			
			userTransaction.commit();
			return importExport;
		} catch (Exception e) {
			// TODO Auto-generated catch block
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
			
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Object deleteConventional(Object ob) {
		try{
			userTransaction.begin();
			
			String[] pk=(String[]) ob;
			ImportExportApplicationConventionalDetailEBean importExportConv=
					(ImportExportApplicationConventionalDetailEBean) em.find(ImportExportApplicationConventionalDetailEBean.class, 
							new ImportExportApplicationConventionalDetailPK(pk[0],pk[1],pk[2]));
			em.remove(importExportConv);
			
			userTransaction.commit();
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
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
				
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	@Override
	public Object deleteContainer(Object ob) {
		try{
			userTransaction.begin();
			
			String[] pk=(String[]) ob;
			ImportExportApplicationContainerDetailEBean importExportCont=
					(ImportExportApplicationContainerDetailEBean) em.find(ImportExportApplicationContainerDetailEBean.class, 
							new ImportExportApplicationContainerDetailPK(pk[0],pk[1],pk[2]));
			em.remove(importExportCont);
			
			userTransaction.commit();
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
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
				
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	@Override
	public Object deleteContainerDOD(Object ob) {
		try{
			userTransaction.begin();
			
			String[] pk=(String[]) ob;
			ImportExportApplicationDODEBean importExportContDOD=
					(ImportExportApplicationDODEBean) em.find(ImportExportApplicationDODEBean.class, 
							new ImportExportApplicationDODPK(pk[0],pk[1],pk[2],pk[3]));
			em.remove(importExportContDOD);
			
			userTransaction.commit();
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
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
				
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpVesselNumber(Object ob) {
		
//		Query query = em.createQuery("SELECT v FROM VesselNoEBean v WHERE v.del_flag='N' ORDER BY v.vessel_no ");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		
//		return holder;
		
		Query query = em.createQuery("SELECT p FROM PortVesselInfoViewEBean p WHERE p.vessel_no IS NOT NULL ORDER BY p.vessel_name ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;

	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpParty(Object ob) {
		//Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' AND a.agent_category='CE' ORDER BY a.cmb_srl_no ");
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY a.agent_nm ");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpExemption(Object ob) {
		
		Query query = em.createQuery("SELECT e FROM ExemptionEBean e WHERE e.active_flag='Y' ORDER BY e.exemp_desc ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpCargo(Object ob) {
		Query query = em.createQuery("SELECT w " +
										"FROM WharfageRateMasterEBean w " +
										"WHERE w.sor_slab_id IN " +
										"(" +
											"SELECT MIN(h.sor_slab_id) " +
											"FROM WharfageRateMasterEBean h " +
											"GROUP BY h.cargo_cd " +
										") " +
										"ORDER BY w.cargo_desc");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpUom(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag='N' AND u.uom_class_cd=?1 ORDER BY u.uom_desc ");
		query.setParameter(1, "UT/2");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpPort(Object ob) {
		ArrayList<Object> holder=new ArrayList<Object>();
		if(ob==null || ob.toString().equals("") ||  ob.toString().equals("null"))
		{
			Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag='N' ORDER BY p.port_nm ");
			holder= (ArrayList<Object>) query.getResultList();
		}
		else
		{
			Query query = em.createQuery("SELECT p " +
										"FROM PortEBean p " +
										"WHERE p.del_flag='N' AND p.port_cd!=?1 " +
										"ORDER BY p.port_cd ");
			query.setParameter(1, ob.toString());
			holder= (ArrayList<Object>) query.getResultList();
		}
		
		
		return holder;
	}

	@Override
	public Object lookUpContainer(Object ob) {
//		Query query = em.createQuery("SELECT e FROM ExemptionEBean e WHERE e.del_flag='N' ORDER BY e.exemp_desc ");
//		
//		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		
//		return holder;
	return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpContainerLoad(Object ob) {
		Query query = em.createQuery("SELECT c FROM ContainerLoadEBean c WHERE c.del_flag='N' ORDER BY c.ctr_load_desc");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object lookUpContainerISOCode(Object ob) {
		Query query = em.createQuery("SELECT c FROM ContainerISOCodeEBean c WHERE c.del_flag='N' ORDER BY c.ctr_desc");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object filteredShow(Object ob) {
		String[] param = (String[])ob;
		
		String iaEaNumber= param[0].toString();
		iaEaNumber="%"+iaEaNumber.toUpperCase()+"%";
		
		String vesselName= param[1].toString();
		vesselName="%"+vesselName.toUpperCase()+"%";
		
		String vesselNo= param[2].toString();
		vesselNo="%"+vesselNo.toUpperCase()+"%";
		
		String cargoType= param[3].toString();
		cargoType="%"+cargoType.toUpperCase()+"%";
		
		String appDateString= param[4].toString();
		appDateString="%"+appDateString.toUpperCase()+"%";
		
		String party= param[5].toString();
		party="%"+party.toUpperCase()+"%";
		
		String status= param[6].toString();
		status="%"+status.toUpperCase()+"%";
		
		Query query = null;
		String q="SELECT i.ia_ea_no,i.ia_ea_amend_srl_no,p.vessel_name,i.vessel_no," +
				"i.manifest_cargo_type," +
				"i.application_date,a.agent_nm," +
				"i.status_flag," +
				"i.status_flag,b.edi_payment " +
				"FROM ImportExportApplicationHeaderEBean i,AgentRegistrationEBean a,AgentBankDetailsEBean b,PortVesselInfoViewEBean p " +
				"WHERE i.party_cd=a.party_cd " +
				"AND a.party_cd=b.party_cd " +
				"AND b.agent_category='CH' " +
				"AND i.vcn=p.calinv_vcn " +
				"AND UPPER(i.ia_ea_no) LIKE ?1 " +
				"AND UPPER(p.vessel_name) LIKE ?2 " +
				"AND UPPER(i.vessel_no) LIKE ?3 " +
				"AND UPPER(DECODE(i.manifest_cargo_type,'CON','Conventional','CNT','Container','COM','Combi')) LIKE ?4 " +
				"AND UPPER(TO_CHAR(i.application_date,'dd-MM-yyyy HH24:mi')) LIKE ?5 " +
				"AND UPPER(a.agent_nm) LIKE ?6 " +
				"AND UPPER(DECODE(i.status_flag,'D','Draft','S','Submit','A','Approved','B','Return','N','Rejected')) LIKE ?7 " +
				"AND NVL(i.ia_ea_closure,'N') !='Y' " +
				"ORDER BY i.vcn,i.vessel_no,i.application_date,i.ia_ea_no DESC";
		
			query = em.createQuery(q);
			query.setParameter("1", iaEaNumber);
			query.setParameter("2", vesselName);
			query.setParameter("3", vesselNo);
			query.setParameter("4", cargoType);
			query.setParameter("5", appDateString);
			query.setParameter("6", party);
			query.setParameter("7", status);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			ImportExportApplicationHeaderEBean imp=new ImportExportApplicationHeaderEBean();
			
			if(result[0] != null)
				imp.setIa_ea_no(result[0].toString());
			if(result[1] != null)
				imp.setIa_ea_amend_srl_no(result[1].toString());
			if(result[2] != null)
				imp.setVessel_name(result[2].toString());
			if(result[3] != null)
				imp.setVessel_no(result[3].toString());
			if(result[4] != null)
				imp.setManifest_cargo_type(result[4].toString());
			if(result[5] != null)
				imp.setApplication_date((Date)result[5]);
			if(result[6] != null)
				imp.setParty_name(result[6].toString());
			if(result[7] != null)
				imp.setStatus_flag_desc(result[7].toString());
			if(result[8] != null)
				imp.setStatus_flag(result[8].toString());
			if(result[9] != null)
				imp.setEdi_enabled(result[9].toString());
			
			newList.add(imp);
		}
		
		return newList;
		
	}
	
	@Override
	public Object lookUpPackage(Object ob) {
		Query query = em.createQuery("SELECT c FROM PCSPackageTypeEBean c WHERE c.del_flag='N' ORDER BY c.package_type_desc");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object calculateAmount(Object obj) {
		String[] pk=(String[]) obj;
		String sql="SELECT PO_PROCESS_PKG.PO_GET_ASSESSMENT_VALUE('"+pk[0]+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
	
	@Override
	public Object validateContainer(Object ob) {
		
		String sql="SELECT PO_PROCESS_PKG.PO_VALIDATE_CONT_NO('"+ob.toString()+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}

	@Override
	public Object lookUpCargoHandlingAgent(Object ob) {
		Query query = em.createQuery("SELECT a " +
										"FROM AgentRegistrationEBean a,AgentBankDetailsEBean b " +
										"WHERE a.del_flag='N' " +
										"and a.party_cd=b.party_cd " +
										"AND b.agent_category='CH' ORDER BY a.agent_nm ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@SuppressWarnings("unchecked")
	private String getPrimaryKey(String prefix)
	{
		String[] vals=(String[]) prefix.split("/");
		String vesselNo=vals[0]+"/"+vals[1];
		String key="";
		String s="SELECT '"+prefix+"'||LPAD((NVL(MAX(TO_NUMBER(SUBSTR(IA_EA_NO,14,7))),0) + 1),7,0) FROM PO_TH_IA_EA WHERE IA_EA_NO LIKE '"+vesselNo+"%'";
		Query q=em.createNativeQuery(s);
		ArrayList<Object> keyList=(ArrayList<Object>) q.getResultList();
		key=keyList.get(0).toString();
		return key;
	}
	
	@Override
	public Object getAdveloramFlagDesc(Object ob) {
		
		Query query = em.createQuery("SELECT w FROM WharfageRateMasterEBean w WHERE w.cargo_cd=?1");
		query.setParameter(1, ob.toString());
		String adveloramFlag=""; 
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder != null && holder.size() > 0)
		{
			WharfageRateMasterEBean wh=(WharfageRateMasterEBean) holder.get(0);
			adveloramFlag=wh.getAdvelorum_flag();
		}
		return adveloramFlag;
		
		
	}
/*********************************************************************************************************************************
 * 	Change of Vessel Methods : Start
 *********************************************************************************************************************************/
	
	@Override
	public Object filteredShowForChangeOfVessel(Object ob) {
		String[] param = (String[])ob;
		
		String iaEaNumber= param[0].toString();
		iaEaNumber="%"+iaEaNumber.toUpperCase()+"%";
		
		String oldVesselNo= param[1].toString();
		oldVesselNo="%"+oldVesselNo.toUpperCase()+"%";
		
		String vesselNo= param[2].toString();
		vesselNo="%"+vesselNo.toUpperCase()+"%";
		
		String cargoType= param[3].toString();
		cargoType="%"+cargoType.toUpperCase()+"%";
		
		String party= param[4].toString();
		party="%"+party.toUpperCase()+"%";
		
		String appDateString= param[6].toString();
		appDateString="%"+appDateString.toUpperCase()+"%";
		
		String vcnDate= param[6].toString();
		vcnDate="%"+vcnDate.toUpperCase()+"%";
		
		Query query = null;
		String q="SELECT i " +
				"FROM ImportExportApplicationHeaderEBean i,AgentRegistrationEBean a " +
				"WHERE i.party_cd=a.party_cd " +
				"AND NVL(UPPER(i.ia_ea_no),' ') LIKE ?1 " +
				"AND NVL(UPPER(i.old_vessel_no),' ') LIKE ?2 " +
				"AND NVL(UPPER(i.vessel_no),' ') LIKE ?3 " +
				"AND NVL(UPPER(DECODE(i.manifest_cargo_type,'CON','Conventional','CNT','Container','COM','Combi')),' ') LIKE ?4 " +
				"AND NVL(UPPER(a.agent_nm),' ') LIKE ?5 " +
				"AND NVL(UPPER(TO_CHAR(i.application_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?6 " +
				"AND NVL(UPPER(TO_CHAR(i.vcn_change_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?7 " +
				"AND NVL(i.ia_ea_closure,'N') !='Y' " +
				"AND NVL(i.status_flag,' ') NOT IN ('D','S') " +
				"ORDER BY i.vcn,i.application_date,i.ia_ea_no ";
		
			query = em.createQuery(q);
			query.setParameter("1", iaEaNumber);
			query.setParameter("2", oldVesselNo);
			query.setParameter("3", vesselNo);
			query.setParameter("4", cargoType);
			query.setParameter("5", party);
			query.setParameter("6", appDateString);
			query.setParameter("7", vcnDate);
			

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

	@Override
	public Object editChangeOfVessel(Object obj) {
		ImportExportApplicationHeaderEBean importExport=(ImportExportApplicationHeaderEBean) obj;
		try
		{	userTransaction.begin();
			importExport.setVcn_change_date(new Date());
			em.merge(importExport);
			em.flush();
			userTransaction.commit();
			return new String[] {"success", importExport.getIa_ea_no()};
		}
		catch (Exception e) {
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
	public Object lookUpCountry(Object ob) 
	{
		Query query = em.createQuery("SELECT c FROM CountryEBean c WHERE c.del_flag='N' ORDER BY c.country_name");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	/***********************************************************************************************************************************
	 * 	Change of Vessel Mentods : End
	 ***********************************************************************************************************************************/

	
	

}
