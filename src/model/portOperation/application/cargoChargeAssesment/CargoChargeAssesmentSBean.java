package model.portOperation.application.cargoChargeAssesment;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.vesselProfile.VesselProfileEBean;
import model.portOperation.transaction.calinf.VoyageRegistration;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class CargoChargeAssesmentSBean
 */
@Stateless
public class CargoChargeAssesmentSBean implements CargoChargeAssesmentSBeanRemote, CargoChargeAssesmentSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CargoChargeAssesmentSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object add(Object obj) 
	{
		CargoChargeAssesmentEBean cargoChargeAssesment =(CargoChargeAssesmentEBean) obj;
		try
		{	
			String pk="";
			
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
			/*pk = ModelUtil.getMaxValPK("PO_TH_REQCOC_PCS","REQCOC_DOCUMENT_NUMBER","RAC/",10);*/
			pk = ModelUtil.getKeyGenXML("REQCOC","10","0");
			
			cargoChargeAssesment.setReqcoc_document_number(pk);
			cargoChargeAssesment.setReqcoc_amendment_number("0");
			cargoChargeAssesment.setRecord_type("F");
			cargoChargeAssesment.setReqcoc_closure("N");
			cargoChargeAssesment.setReqcoc_activity("N");
			
			// Detail Part Starts
			if(cargoChargeAssesment.getDetail() != null)
			{
				ArrayList detail=(ArrayList)cargoChargeAssesment.getDetail();
				for(int i=0;i<detail.size();i++)
				{
					CargoChargeAssesmentDetailEBean detailBean=
									(CargoChargeAssesmentDetailEBean)detail.get(i);
					detailBean.setReqcoc_document_number(cargoChargeAssesment.getReqcoc_document_number());
					detailBean.setReqcoc_amendment_number(cargoChargeAssesment.getReqcoc_amendment_number());
					String itemNo=Integer.toString(i+1);
					detailBean.setReqcoc_cargo_number(itemNo);
					detailBean.setRecord_type("F");
					detailBean.setCreated_by(cargoChargeAssesment.getCreated_by());
					detailBean.setCreated_on(cargoChargeAssesment.getCreated_on());
					
					//For Container DOD starts
					if(detailBean.getContDOD() != null){
						ArrayList containerList = (ArrayList) detailBean.getContDOD();
						
						for(int j = 0;j<containerList.size();j++){
							CargoChargeAssesmentContDODEBean cont = (CargoChargeAssesmentContDODEBean) containerList.get(j);
							cont.setReqcoc_document_number(detailBean.getReqcoc_document_number());
							cont.setReqcoc_amendment_number(detailBean.getReqcoc_amendment_number());
							/// Modified by PROSENJIT on 24.08.2012.
							cont.setReqcoc_cargo_number(detailBean.getReqcoc_cargo_number());
							/// End.
							cont.setReqcoc_cont_no(Integer.toString(j+1));
							cont.setRecord_type("F");
							cont.setCreated_by(detailBean.getCreated_by());
							cont.setCreated_on(detailBean.getCreated_on());
						}
					}
					//For Container DOD ends
					
					//For Commodity DOD starts
					if(detailBean.getCommDOD() != null){
						ArrayList commodityList = (ArrayList) detailBean.getCommDOD();
						
						for(int j = 0;j<commodityList.size();j++){
							CargoChargeAssesmentCommDODEBean comm = (CargoChargeAssesmentCommDODEBean) commodityList.get(j);
							comm.setReqcoc_document_number(detailBean.getReqcoc_document_number());
							comm.setReqcoc_amendment_number(detailBean.getReqcoc_amendment_number());
							/// Modified by PROSENJIT on 24.08.2012.
							comm.setReqcoc_cargo_number(detailBean.getReqcoc_cargo_number());
							/// End.
							comm.setReqcoc_comm_no(Integer.toString(j+1));
							comm.setRecord_type("F");
							comm.setCreated_by(detailBean.getCreated_by());
							comm.setCreated_on(detailBean.getCreated_on());
						}
					}
					//For Commodity DOD ends
				}
			}
			// Detail Part Ends
			
			em.persist(cargoChargeAssesment);
			em.flush();
			return new String[] {"success", pk};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	@Override
	public Object show(Object obj) 
	{
		String s="SELECT i FROM CargoChargeAssesmentEBean i WHERE i.reqcoc_closure =? ORDER BY i.created_on DESC";
		Query query = em.createQuery(s);
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		for(int ctr = 0; ctr < resultList.size(); ctr++)
		{
			CargoChargeAssesmentEBean cargoChargeAssesmentEBean = (CargoChargeAssesmentEBean)resultList.get(ctr);
			
			Query subQuery = em.createQuery(" SELECT v "
					+ " FROM VesselProfileEBean v,CALINVEBean c"
					+ " WHERE v.imo_number = c.imo_number " +
					" AND c.calinv_vcn = ?1 ");
			subQuery.setParameter(1, cargoChargeAssesmentEBean.getVcn());
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> subQryResultList = (ArrayList<Object>) subQuery.getResultList();
			
			if(subQryResultList.size() != 0){
				cargoChargeAssesmentEBean.setVessel_name(((VesselProfileEBean)subQryResultList.get(0)).getVessel_name());
			}
		}
		
		return resultList;
	}

	@Override
	public Object getByPK(Object obj) 
	{
		String[] pk=(String[]) obj;
		CargoChargeAssesmentEBean cargoChargeAssesment=
				(CargoChargeAssesmentEBean) em.find(CargoChargeAssesmentEBean.class, new CargoChargeAssesmentPK(pk[0],pk[1]));
		ModelUtil.loadData(cargoChargeAssesment.getDetail());
		
		for(int ctr = 0;cargoChargeAssesment.getDetail() !=null && ctr < cargoChargeAssesment.getDetail().size();ctr++)
		{
			CargoChargeAssesmentDetailEBean detailObj = cargoChargeAssesment.getDetail().get(ctr);
			List<CargoChargeAssesmentContDODEBean> contDODList = detailObj.getContDOD();
			List<CargoChargeAssesmentCommDODEBean> commDODList = detailObj.getCommDOD();
			
			ModelUtil.loadData(contDODList);
			ModelUtil.loadData(commDODList);
			
		}//End of For loop
		
		//***To set Header
				Query subQuery = em.createQuery(" SELECT v "
								+ " FROM VesselProfileEBean v,CALINVEBean c"
								+ " WHERE v.imo_number = c.imo_number " +
								" AND c.calinv_vcn = ?1 ");
				subQuery.setParameter(1, cargoChargeAssesment.getVcn());
						
				@SuppressWarnings("unchecked")
				ArrayList<Object> subQryResultList = (ArrayList<Object>) subQuery.getResultList();
				if(subQryResultList.size()>0)
					cargoChargeAssesment.setVessel_name(((VesselProfileEBean)subQryResultList.get(0)).getVessel_name());	
		//***To set Header
				
		return cargoChargeAssesment;
	}

	
	@Override
	public Object edit(Object obj) {
		CargoChargeAssesmentEBean header=(CargoChargeAssesmentEBean) obj;
		
		
		
		header.setRecord_type("F");
		header.setReqcoc_closure("N");
		header.setReqcoc_activity("N");
		try
		{	
			if(header.getDetail() != null)
			{
				int maxCargoNo=this.getMaxDetailCargoNo(header.getReqcoc_document_number(), header.getReqcoc_amendment_number());
				@SuppressWarnings("rawtypes")
				ArrayList detail=(ArrayList)header.getDetail();
				for(int i=0;i<detail.size();i++)
				{
					CargoChargeAssesmentDetailEBean detailBean=
									(CargoChargeAssesmentDetailEBean) detail.get(i);
					
					if(detailBean.getReqcoc_document_number() == null || detailBean.getReqcoc_amendment_number().length() < 1)
					{
						detailBean.setReqcoc_document_number(header.getReqcoc_document_number());
						detailBean.setReqcoc_amendment_number(header.getReqcoc_amendment_number());
						maxCargoNo=maxCargoNo+1;
						detailBean.setReqcoc_cargo_number(Integer.toString(maxCargoNo));
						detailBean.setCreated_by(header.getCreated_by());
						detailBean.setCreated_on(header.getCreated_on());
						detailBean.setModified_by(header.getModified_by());
						detailBean.setModified_on(header.getModified_on());
						detailBean.setRecord_type("F");
						
					}
					detailBean.setModified_by(header.getModified_by());
					detailBean.setModified_on(header.getModified_on());
					detailBean.setCreated_by(header.getCreated_by());
					detailBean.setCreated_on(header.getCreated_on());
					detailBean.setRecord_type("F");
					
					//Detail container DOD starts
					if(detailBean.getContDOD() != null)
					{
						int maxContDODItemNo=this.getMaxContainerDODItemNo(header.getReqcoc_document_number(), header.getReqcoc_amendment_number(), detailBean.getReqcoc_cargo_number());
						@SuppressWarnings("rawtypes")
						ArrayList contDOD=(ArrayList) detailBean.getContDOD();//ModelUtil.getArrayListFromPersistanceBag(contBean.getContainerDOD(), ImportExportApplicationDODEBean.class.getName());
						for(int j=0;j<contDOD.size();j++)
						{
							CargoChargeAssesmentContDODEBean contDODBean=
										(CargoChargeAssesmentContDODEBean) contDOD.get(j);
							
							if(contDODBean.getReqcoc_document_number() == null || contDODBean.getReqcoc_amendment_number().length() < 1)
							{
								contDODBean.setReqcoc_document_number(detailBean.getReqcoc_document_number());
								contDODBean.setReqcoc_amendment_number(detailBean.getReqcoc_amendment_number());
								contDODBean.setReqcoc_cargo_number(detailBean.getReqcoc_cargo_number());
								maxContDODItemNo=maxContDODItemNo+1;
								contDODBean.setReqcoc_cont_no(Integer.toString(maxContDODItemNo));
								contDODBean.setCreated_by(detailBean.getCreated_by());
								contDODBean.setCreated_on(detailBean.getCreated_on());
								contDODBean.setModified_by(header.getModified_by());
								contDODBean.setModified_on(header.getModified_on());
								contDODBean.setRecord_type("F");
							}
							contDODBean.setModified_by(header.getModified_by());
							contDODBean.setModified_on(header.getModified_on());
							contDODBean.setCreated_by(detailBean.getCreated_by());
							contDODBean.setCreated_on(detailBean.getCreated_on());
							contDODBean.setRecord_type("F");
						}
					}
					//Detail container DOD ends
					
					//Detail cargo DOD starts
					if(detailBean.getCommDOD() != null)
					{
						int maxCommDODItemNo=this.getMaxCommodityDODItemNo(header.getReqcoc_document_number(), header.getReqcoc_amendment_number(), detailBean.getReqcoc_cargo_number());
						@SuppressWarnings("rawtypes")
						ArrayList commDOD=(ArrayList) detailBean.getCommDOD();//ModelUtil.getArrayListFromPersistanceBag(contBean.getContainerDOD(), ImportExportApplicationDODEBean.class.getName());
						for(int j=0;j<commDOD.size();j++)
						{
							CargoChargeAssesmentCommDODEBean commDODBean=
										(CargoChargeAssesmentCommDODEBean) commDOD.get(j);
							
							if(commDODBean.getReqcoc_document_number() == null || commDODBean.getReqcoc_amendment_number().length() < 1)
							{
								commDODBean.setReqcoc_document_number(detailBean.getReqcoc_document_number());
								commDODBean.setReqcoc_amendment_number(detailBean.getReqcoc_amendment_number());
								commDODBean.setReqcoc_cargo_number(detailBean.getReqcoc_cargo_number());
								maxCommDODItemNo=maxCommDODItemNo+1;
								commDODBean.setReqcoc_comm_no(Integer.toString(maxCommDODItemNo));
								commDODBean.setCreated_by(detailBean.getCreated_by());
								commDODBean.setCreated_on(detailBean.getCreated_on());
								commDODBean.setModified_by(header.getModified_by());
								commDODBean.setModified_on(header.getModified_on());
								commDODBean.setRecord_type("F");
								
							}
							commDODBean.setModified_by(header.getModified_by());
							commDODBean.setModified_on(header.getModified_on());
							commDODBean.setRecord_type("F");
							commDODBean.setCreated_by(detailBean.getCreated_by());
							commDODBean.setCreated_on(detailBean.getCreated_on());
						}
					}
					//Detail cargo DOD ends
				}
			}
			em.merge(header);
			em.flush();
			return new String[] {"success", header.getReqcoc_document_number()};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}
	
	
	private int getMaxDetailCargoNo(String docNo,String amendNo)
	{
		String s="SELECT MAX(detail.reqcoc_cargo_number) " +
				"FROM CargoChargeAssesmentDetailEBean detail " +
				"WHERE detail.reqcoc_document_number=?1 " +
				"AND detail.reqcoc_amendment_number=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNo);
		query.setParameter(2, amendNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxcargoNumber=0;
	
		if(max.get(0)!=null)
		{
			maxcargoNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxcargoNumber;
	}
	
	private int getMaxContainerDODItemNo(String docNo,String amendNo,String cargoNo)
	{
		String s="SELECT MAX(contDOD.reqcoc_cont_no) " +
				 "FROM CargoChargeAssesmentContDODEBean contDOD " +
				 "WHERE contDOD.reqcoc_document_number=?1 " +
				 "AND contDOD.reqcoc_amendment_number=?2 " +
				 "AND contDOD.reqcoc_cargo_number=?3 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNo);
		query.setParameter(2, amendNo);
		query.setParameter(3, cargoNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		
		int maxItemNo=0;
		
		if(max.get(0)!=null)
		{
			maxItemNo = Integer.parseInt(max.get(0).toString());
		} 
		
		return maxItemNo;
	}
	
	private int getMaxCommodityDODItemNo(String docNo,String amendNo,String cargoNo)
	{
		String s="SELECT MAX(commDOD.reqcoc_comm_no) " +
				 "FROM CargoChargeAssesmentCommDODEBean commDOD " +
				 "WHERE commDOD.reqcoc_document_number=?1 " +
				 "AND commDOD.reqcoc_amendment_number=?2 " +
				 "AND commDOD.reqcoc_cargo_number=?3 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNo);
		query.setParameter(2, amendNo);
		query.setParameter(3, cargoNo);
		
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		
		int maxItemNo=0;
		
		if(max.get(0)!=null)
		{
			maxItemNo = Integer.parseInt(max.get(0).toString());
		} 
		
		return maxItemNo;
	}

	@Override
	public Object deleteContainerDOD(Object ob) {
		try{
			String[] pk=(String[]) ob;
			CargoChargeAssesmentContDODEBean contDOD=
					(CargoChargeAssesmentContDODEBean) em.find(CargoChargeAssesmentContDODEBean.class, 
							new CargoChargeAssesmentContDODPK(pk[0],pk[1],pk[2],pk[3]));
			em.remove(contDOD);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	@Override
	public Object deleteCommodityDOD(Object ob) {
		try{
			String[] pk=(String[]) ob;
			CargoChargeAssesmentCommDODEBean commDOD=
					(CargoChargeAssesmentCommDODEBean) em.find(CargoChargeAssesmentCommDODEBean.class, 
							new CargoChargeAssesmentCommDODPK(pk[0],pk[1],pk[2],pk[3]));
			em.remove(commDOD);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	@Override
	public Object deleteDetail(Object ob) {
		try{
			String[] pk=(String[]) ob;
			CargoChargeAssesmentDetailEBean detail=
					(CargoChargeAssesmentDetailEBean) em.find(CargoChargeAssesmentDetailEBean.class, 
							new CargoChargeAssesmentDetailPK(pk[0],pk[1],pk[2]));
			em.remove(detail);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	@Override
	public Object delete(Object obj) {
		try{
		String[] pk=(String[]) obj;
		CargoChargeAssesmentEBean header=
				(CargoChargeAssesmentEBean) em.find(CargoChargeAssesmentEBean.class, 
						new CargoChargeAssesmentPK(pk[0],pk[1]));
		em.remove(header);
		return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object lookUpVCN(Object ob) {
		Query query = em.createQuery("SELECT DISTINCT c.calinv_vcn,v.vessel_name FROM CALINVEBean c,VesselProfileEBean v WHERE c.calinf_closure!='Y' AND c.imo_number = v.imo_number");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		
		ArrayList<CargoChargeAssesmentEBean> newList = new ArrayList<CargoChargeAssesmentEBean>();
		for(int i = 0;i<resultList.size();i++){
			CargoChargeAssesmentEBean cargoChargeAssesment = new CargoChargeAssesmentEBean();	
			cargoChargeAssesment=(CargoChargeAssesmentEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vcn","vessel_name"},CargoChargeAssesmentEBean.class.getName());
			newList.add(cargoChargeAssesment);
		}
		return newList;
	}
	
	@Override
	public Object lookUpAgencyTypeQualifier(Object ob) {
		Query query = em.createQuery("SELECT p FROM PartyFunctionCodeEBean p WHERE p.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpAgency(Object ob) {
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag!='Y' ORDER BY a.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpBillPartyCode(Object ob) {
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag!='Y' ORDER BY a.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargoType(Object ob) {
		Query query = em.createQuery("SELECT c FROM POScargoTypeEBean c WHERE c.del_flag!='Y' ORDER BY c.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOM1(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' ORDER BY u.uom_desc DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOM2(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' ORDER BY u.uom_desc DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOMVol(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' ORDER BY u.uom_desc DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpTypeOfPackage(Object ob) {
		Query query = em.createQuery("SELECT u FROM PCSPackageTypeEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOMDem(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' ORDER BY u.uom_desc DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpContainerStatus(Object ob) {
		Query query = em.createQuery("SELECT u FROM ContainerLoadEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpCommodityCode(Object ob) {
		Query query = em.createQuery("SELECT u FROM CargoEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpService(Object ob) {
		Query query = em.createQuery("SELECT u FROM ServiceTypeEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpSubService(Object ob) {
		Query query = em.createQuery("SELECT u FROM ServiceEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	/*********************************************************************
	*
	* Method Name:			populateZoneLookup
	* Date of Creation:		27-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	// Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
	@Override
	public Object populateZoneLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT z FROM ZoneEBean z " +
				   						" WHERE z.active_flag LIKE ?1");
		
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	// End of LOV Addition by PROSENJIT.

	
	@Override
	public Object upload(Object ob) {
		try{
			
			/** deleting value from STEBean if any exists,by Prosenjit on 17.12.2012. **/
			/** checked on 18.02.2013 by Prosenjit due to unmatching field 'COMM_CODE' in commdity Dod. **/
			/*String delQuery="SELECT b FROM CargoChargeAssesmentSTEBean b";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				CargoChargeAssesmentSTEBean header=(CargoChargeAssesmentSTEBean)resultList.get(i);
				String docNumber = header.getReqcoc_document_number();
				String amendNumber=header.getReqcoc_amendment_number();
				
				CargoChargeAssesmentSTEBean reqcocST=(CargoChargeAssesmentSTEBean) 
						em.find(CargoChargeAssesmentSTEBean.class,new CargoChargeAssesmentPK(docNumber,amendNumber));
				
				em.remove(reqcocST);
				em.flush();
			}	*/
			/** commented on 18.02.2013 by Prosenjit due to unable of deleting fiels. **/
			/** added on 18.02.2013 by Prosenjit. **/
			String delCommQuery="DELETE FROM CargoChargeAssesmentCommDODSTEBean c";
			Query comQuery = em.createQuery(delCommQuery);
			comQuery.executeUpdate();
			em.flush();
			
			String delContQuery="DELETE FROM CargoChargeAssesmentContDODSTEBean c";
			Query conQuery = em.createQuery(delContQuery);
			conQuery.executeUpdate();
			em.flush();
			
			String delDtlQuery="DELETE FROM CargoChargeAssesmentDetailSTEBean c";
			Query dtlQuery = em.createQuery(delDtlQuery);
			dtlQuery.executeUpdate();
			em.flush();
			
			String delHdrQuery="DELETE FROM CargoChargeAssesmentSTEBean c";
			Query hdrQuery = em.createQuery(delHdrQuery);
			hdrQuery.executeUpdate();
			em.flush();
			/** End **/
			
			CargoChargeAssesmentEBean header = (CargoChargeAssesmentEBean) ob;
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			if(header.getXmlPathFileName() != null){
				try{
				ModelUtil.storeUploadedFile(header.getXmlPathFileName(), header.getXmlPath(), key, "proj.server.xmlPath", "_");
				}catch(Exception e){
					e.printStackTrace();
					//throw e;
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			
			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"REQCAC-ReqForAssessment.xsd";
			
			/** below code commented on 18.02.2013 **/
			XMLParsingUtility xml = new XMLParsingUtility();
			Object obj = xml.parse(xmlFilePath,xsdFilePath,ReqAsstOfCargoCharges.class);
			/*XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath,ReqAsstOfCargoCharges.class);*/
			
			ReqAsstOfCargoCharges  reqcoc= (ReqAsstOfCargoCharges)obj;
			
			DocHdr docHeader=(DocHdr) reqcoc.getDocumentHeader();
			DocDtl docDetail = (DocDtl)reqcoc.getDocumentDetails();
			DocSummary docSummary = (DocSummary)reqcoc.getDocumentSummary();
			
			DocRef docRef = docHeader.getDocumentReference();
			DocExDet docExDet = docHeader.getDocumentExchangeDetails();
			
			AssOfCargoChargesHdr assOfChargeHdr = docDetail.getAssessmentOfChargesHeader();
			CargoServDet cargoServiceDet = docDetail.getCargoServiceDetails();
			
			CargoChargeAssesmentSTEBean headerSt=new CargoChargeAssesmentSTEBean();
			
			headerSt.setReqcoc_document_number("PCS");
			headerSt.setReqcoc_amendment_number("0");
			headerSt.setStatus_flag("S");
			/** TWO fields added on 14.01.2013 by Prosenjit. **/
			headerSt.setReqcoc_closure("N");
			headerSt.setCommon_ref_number(docRef.getCommonRefNumber());
			/** End of addition **/
			headerSt.setRecord_type(assOfChargeHdr.getRecordType());
			headerSt.setVcn(assOfChargeHdr.getVCN());
			headerSt.setIgm_no(assOfChargeHdr.getIGMNumber());
			//if(assOfChargeHdr.getIGMDate()!=null)
				headerSt.setIgm_date_s(assOfChargeHdr.getIGMDate());
			headerSt.setRotation_number(assOfChargeHdr.getRotationNumber());
			//if(assOfChargeHdr.getRotationDate()!=null)
				headerSt.setRotation_date_s(assOfChargeHdr.getRotationDate());
			headerSt.setAppl_type_flag(assOfChargeHdr.getImportExportTranshipment());
			headerSt.setLine_no(assOfChargeHdr.getIGMLineNumber());
			headerSt.setSub_line_no(assOfChargeHdr.getIGMSubLineNumber());
			headerSt.setBl_no(assOfChargeHdr.getBLNumber());
			headerSt.setSub_line_no(assOfChargeHdr.getIGMSubLineNumber());
			if(assOfChargeHdr.getSBDate()!=null)
				headerSt.setSb_date_s(assOfChargeHdr.getSBDate());
			headerSt.setService_category(assOfChargeHdr.getServiceCategory());
			headerSt.setCurrency_code(assOfChargeHdr.getCurrencyCode());
			headerSt.setAgency_qualifier_code(assOfChargeHdr.getAgencyTypeQualifierCode());
			headerSt.setAgency_code(assOfChargeHdr.getAgencyCode());
			headerSt.setPd_account_no(assOfChargeHdr.getPDAccountNumber());
			headerSt.setBill_party_code(assOfChargeHdr.getBillToPartyCode());
			headerSt.setCargo_trade(assOfChargeHdr.getCargoTrade());
			headerSt.setTds_to_deducted(assOfChargeHdr.getTDSDeduction());
			headerSt.setTonnage_deck(assOfChargeHdr.getDeckTonnage());
			headerSt.setStampduty_recovery(assOfChargeHdr.getStampDutyRecovery());
			headerSt.setOctroi(assOfChargeHdr.getOctroi());
			headerSt.setBank_micr_code(assOfChargeHdr.getBankMICRCode());
			headerSt.setBank_ifsc(assOfChargeHdr.getBankIFSC());
			headerSt.setBank_account_no(assOfChargeHdr.getBankAccountNumber());
			headerSt.setPayment_mode(assOfChargeHdr.getPaymentMode());
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			headerSt.setZone_id(header.getZone_id());
			
			ArrayList<CargoChargeAssesmentDetailSTEBean> detailList = new ArrayList<CargoChargeAssesmentDetailSTEBean>();
			ServicePojo[] serviceList = cargoServiceDet.getService();
			
			//For Detail STarts
			for(int i = 0;i<serviceList.length;i++){
				ServicePojo service = serviceList[i];
				
				CargoChargeAssesmentDetailSTEBean detailEBean = new CargoChargeAssesmentDetailSTEBean();
				int srlNo = i+1;
				
				//pk
				detailEBean.setReqcoc_document_number(headerSt.getReqcoc_document_number());
				detailEBean.setReqcoc_amendment_number(headerSt.getReqcoc_amendment_number());
				detailEBean.setReqcoc_cargo_number(String.valueOf(srlNo));
				//pk
				
				detailEBean.setRecord_type(service.getRecordType());
				detailEBean.setRecord_number(service.getRecordNumber());
				detailEBean.setService_type(service.getServiceType());
				detailEBean.setSub_service_type(service.getSubServiceType());
				detailEBean.setCargo_type(service.getCargoType());
				detailEBean.setHandling_type(service.getHandlingTypes());
				detailEBean.setQuantity_weight1(service.getQuantity1());
				detailEBean.setQuantity_weight2(service.getQuantity2());
				detailEBean.setUom1(service.getUnitOfMeasurement1());
				detailEBean.setUom2(service.getUnitOfMeasurement2());
				detailEBean.setVolume(service.getVolume());
				detailEBean.setUnit_of_volume(service.getUnitOfVolume());
				detailEBean.setCargo_value_cif(service.getCargoValueCIF());
				detailEBean.setCargo_value_fob(service.getCargoValueFOB());
				detailEBean.setNo_of_package(service.getNumberOfPackage());
				detailEBean.setType_of_package(service.getPackageType());
				detailEBean.setWeight_demurrage(service.getDemurrageWeight());
				detailEBean.setUom_demurrage(service.getDemurrageUOM());
				detailEBean.setDate_demurrage_paid_s(service.getDemurrageDate());
				detailEBean.setLanding_date_s(service.getGeneralLandingDate());
				detailEBean.setNo_of_do(service.getNoDO());
				detailEBean.setBack_to_town(service.getBackToTown());
				detailEBean.setDisposal_mode(service.getDisposalMode());
				detailEBean.setArea_occupied(service.getAreaOccupied());
				detailEBean.setIs_charitable(service.getCharitableParties());
				detailEBean.setIcd_code(service.getICDCode());
				detailEBean.setDestination(service.getDestination());
				detailEBean.setMode_of_operation(service.getModeOfOperation());
				
				detailEBean.setCreated_by(header.getCreated_by());
				detailEBean.setCreated_on(header.getCreated_on());
				
				ComDet commodityDetail = service.getCommodityDetails();
				ContDet containetDetail = service.getContainerDetails();
				
				CommodityDetailsPojo[] commodityList = commodityDetail.getCommodity();
				//ContainerDetailsPojo[] containerList = containetDetail.getContainer();
				
				//For Commodity DOD starts
				ArrayList<CargoChargeAssesmentCommDODSTEBean> commList = new ArrayList<CargoChargeAssesmentCommDODSTEBean>();
				for(int a=0 ; a<commodityList.length; a++){
					CommodityDetailsPojo commodityPojo = commodityList[a];
					CargoChargeAssesmentCommDODSTEBean commObj = new CargoChargeAssesmentCommDODSTEBean();
					
					int srlNoComm = a+1;
					
					//pk
					commObj.setReqcoc_document_number(headerSt.getReqcoc_document_number());
					commObj.setReqcoc_amendment_number(headerSt.getReqcoc_amendment_number());
					commObj.setReqcoc_cargo_number(detailEBean.getReqcoc_cargo_number());
					commObj.setReqcoc_comm_no(String.valueOf(srlNoComm));
					//pk
					commObj.setRecord_type(detailEBean.getRecord_type());
					commObj.setRecord_number(commodityPojo.getRecordNumber());
					commObj.setComm_code(commodityPojo.getCommodityCode());
					commObj.setComm_desc(commodityPojo.getCommodityDesc());
					
					commObj.setCreated_by(header.getCreated_by());
					commObj.setCreated_on(header.getCreated_on());
					
					commList.add(commObj);
					
					detailEBean.setCommDOD(commList);
				}
				//For Commodity DOD ends
				
				//For Container DOD STARTS		/** following if clause added on 22.11.2012,by Prosenjit for optional DOD list **/
				if(containetDetail != null){
					ContainerDetailsPojo[] containerList = containetDetail.getContainer();
				
				ArrayList<CargoChargeAssesmentContDODSTEBean> contList = new ArrayList<CargoChargeAssesmentContDODSTEBean>();
				for(int b=0 ; b<containerList.length; b++){
					ContainerDetailsPojo containerPojo = containerList[b];
					CargoChargeAssesmentContDODSTEBean contObj = new CargoChargeAssesmentContDODSTEBean();
					
					int srlNoCont = b+1;
					
					//pk
					contObj.setReqcoc_document_number(headerSt.getReqcoc_document_number());
					contObj.setReqcoc_amendment_number(headerSt.getReqcoc_amendment_number());
					contObj.setReqcoc_cargo_number(detailEBean.getReqcoc_cargo_number());
					contObj.setReqcoc_cont_no(String.valueOf(srlNoCont));
					//pk
					contObj.setRecord_type(detailEBean.getRecord_type());
					contObj.setRecord_number(containerPojo.getRecordNumber());
					contObj.setContainer_number(containerPojo.getContainerNumber());
					contObj.setContainer_status(containerPojo.getContainerStatus());
					
					contObj.setCreated_by(header.getCreated_by());
					contObj.setCreated_on(header.getCreated_on());
					
					contList.add(contObj);
					}	
					detailEBean.setContDOD(contList);
				}
				
				//For Container DOD ENDS
				detailList.add(detailEBean);
				
				if(detailList.size() > 0)
				headerSt.setDetail(detailList);
				em.persist(headerSt);
				em.flush();
				//return new String[] {"success", pk};
				return new String[] {"success", null};
			}
			//For Detail Ends
		}catch(Exception e){
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		return ob;
		
	}
	
}
