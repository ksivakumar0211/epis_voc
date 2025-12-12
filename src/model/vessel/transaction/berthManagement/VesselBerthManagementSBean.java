package model.vessel.transaction.berthManagement;


import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.systemAdministration.master.user.UserEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingHdrEBean;
import model.vessel.transaction.berthMeeting.BerthMeetingVoyageListDtlEBean;
import model.vessel.transaction.berthPlanning.BerthPlanningDtlEBean;


/**
 * Session Bean implementation class VesselBerthManagementSBean
 */
@Stateless
public class VesselBerthManagementSBean implements VesselBerthManagementSBeanRemote, VesselBerthManagementSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
   
	public VesselBerthManagementSBean() {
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
    @SuppressWarnings("rawtypes")
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	VesselBerthManagementHdrEBean vesselBerthMngmtHdrEBean = (VesselBerthManagementHdrEBean) obj;
    	vesselBerthMngmtHdrEBean.setDel_flag("N");

		try {
			
			// Detail Starts
			
			if(vesselBerthMngmtHdrEBean.getVesselBerthMngmtDtl() != null)
			{
				ArrayList berthMngmntDtlList = (ArrayList)vesselBerthMngmtHdrEBean.getVesselBerthMngmtDtl();
				
				for(int srl = 0;berthMngmntDtlList != null && srl < berthMngmntDtlList.size();srl++)
				{
					VesselBerthManagementDtlEBean vesselBerthMngmntDtlEBean = (VesselBerthManagementDtlEBean)berthMngmntDtlList.get(srl);

					String planSrlNo = Integer.toString(srl + 1);
					vesselBerthMngmntDtlEBean.setVessel_no(vesselBerthMngmtHdrEBean.getVessel_no());
					vesselBerthMngmntDtlEBean.setPlan_sl_no(planSrlNo);
					vesselBerthMngmntDtlEBean.setDel_flag(vesselBerthMngmtHdrEBean.getDel_flag());
					vesselBerthMngmntDtlEBean.setMovement_type("I");
				}
			em.persist(vesselBerthMngmtHdrEBean);
			em.flush();
			}
			return new String[] { "success",vesselBerthMngmtHdrEBean.getVessel_no()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.    		
	}
    
    /*********************************************************************
	*
	* Method Name:			getMaxBerthPlanningSrlNo
	* Date of Creation:		12-AUG-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Srl. No. as PK depending on Voyage Code.
	*
	********************************************************************/	
	
    @SuppressWarnings("unchecked")
	private int getMaxBerthPlanningSrlNo(String vesselNo)
    {
    	Query query = em
		.createQuery("SELECT max(bp.plan_sl_no)+1 FROM VesselBerthManagementDtlEBean bp WHERE bp.vessel_no=?1");
		query.setParameter(1, vesselNo);
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{			
			return Integer.parseInt(resultList.get(0).toString());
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
	
	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		VesselBerthManagementHdrEBean vesselBerthMngmtHdrEBean = (VesselBerthManagementHdrEBean) obj;
		
		try{			
			String vesselNo = vesselBerthMngmtHdrEBean.getVessel_no();
			
			vesselBerthMngmtHdrEBean.setDel_flag("N");
			
			//Details Starts
			
			ArrayList berthMngmntDtlList = (ArrayList)vesselBerthMngmtHdrEBean.getVesselBerthMngmtDtl();
			
			if(berthMngmntDtlList != null)
			{
				int maxberthPlanningDtlSrlNo = getMaxBerthPlanningSrlNo(vesselNo);
			
				for(int srl = 0;berthMngmntDtlList !=null && srl < berthMngmntDtlList.size();srl++)
				{					
					VesselBerthManagementDtlEBean VesselBerthManagementDtlEBean = (VesselBerthManagementDtlEBean)berthMngmntDtlList.get(srl);
					
					if(VesselBerthManagementDtlEBean.getVessel_no() == null || VesselBerthManagementDtlEBean.getVessel_no().equals(""))
					{					
						VesselBerthManagementDtlEBean.setVessel_no(vesselNo);
						VesselBerthManagementDtlEBean.setPlan_sl_no(Integer.toString((++maxberthPlanningDtlSrlNo)));
						VesselBerthManagementDtlEBean.setDel_flag(vesselBerthMngmtHdrEBean.getDel_flag());
						VesselBerthManagementDtlEBean.setMovement_type("I");
					}
				}// end of for loop.
			}// end of if block.
			
			em.merge(vesselBerthMngmtHdrEBean);
			em.flush();

			return new String[] { "success", vesselNo};
		} catch (Exception e) {
			e.printStackTrace();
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
		//String[] pks=(String[])obj;
		try {
			if(((String[])obj).length == 1)
			{
				VesselBerthManagementHdrEBean vesselBerthMngmtHdrEBean = em.find(VesselBerthManagementHdrEBean.class, ((String[])obj)[0]);
				if(vesselBerthMngmtHdrEBean != null)
				{
				  em.remove(vesselBerthMngmtHdrEBean);
				}
			 }
			else if(((String[])obj).length == 3)
			{
				String berthPlanningDtlBeanName = ((String[])obj)[2];
								
				if(berthPlanningDtlBeanName.equals("VesselBerthManagementDtlEBean"))
				{
					VesselBerthManagementDtlEBean VesselBerthManagementDtlEBean = em.find(VesselBerthManagementDtlEBean.class,new VesselBerthManagementDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1])
		                                            );
	  				if(VesselBerthManagementDtlEBean != null)
	  				{
	  					em.remove(VesselBerthManagementDtlEBean);
	  				}
				}
			}// end of outer most if-else block
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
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
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object show(Object obj) {
		String 	q="Select v from VesselBerthManagementHdrEBean v ";
			
			Query query = em.createQuery(q);
			
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			
			for(int i=0;i<resultList.size();i++)
			{
				VesselBerthManagementHdrEBean vesselBerthMngmntHdrEBean=(VesselBerthManagementHdrEBean) resultList.get(i);
				
				vesselBerthMngmntHdrEBean.setVesselNm(vesselBerthMngmntHdrEBean.getVslInfoViewEBean().getVessel_name());
				
				String agentQuery = "SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
				Query agQuery = em.createQuery(agentQuery);
				agQuery.setParameter(1, vesselBerthMngmntHdrEBean.getParty_cd());
				ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery
						.getResultList();
				if (agentResultList != null || !agentResultList.isEmpty()) {
					String agentName = agentResultList.get(0).toString();
					vesselBerthMngmntHdrEBean.setAgentNm(agentName);
				}
				String vslNmQuery = "SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
				Query vslNameQuery = em.createQuery(vslNmQuery);
				vslNameQuery.setParameter(1,
						vesselBerthMngmntHdrEBean.getVsl_type_cd());
				ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery
						.getResultList();
				if (vslNmResultList != null || !vslNmResultList.isEmpty()) {
					String vesselTypeName = vslNmResultList.get(0).toString();
					vesselBerthMngmntHdrEBean.setVesselTypeNm(vesselTypeName);
				}
			}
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
	
	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object getByPK(Object obj) {
		{
			VesselBerthManagementHdrEBean vesselBerthMngmntHdrEBean=
					(VesselBerthManagementHdrEBean) em.find(VesselBerthManagementHdrEBean.class,obj.toString());
			ModelUtil.loadData(vesselBerthMngmntHdrEBean.getVesselBerthMngmtDtl());
			
			String agentQuery="SELECT a.agent_nm FROM AgentRegistrationEBean a WHERE a.party_cd=?1";
			Query agQuery = em.createQuery(agentQuery);
			agQuery.setParameter(1, vesselBerthMngmntHdrEBean.getParty_cd());
			ArrayList<Object> agentResultList = (ArrayList<Object>) agQuery.getResultList();
			if(agentResultList != null || !agentResultList.isEmpty())
			{
				String agentName=agentResultList.get(0).toString();
				vesselBerthMngmntHdrEBean.setAgentNm(agentName);
			}
			
			String vslNmQuery="SELECT v.vsl_type_name FROM VesselTypeEBean v WHERE v.vsl_type_cd=?1";
			Query vslNameQuery = em.createQuery(vslNmQuery);
			vslNameQuery.setParameter(1, vesselBerthMngmntHdrEBean.getVsl_type_cd());
			ArrayList<Object> vslNmResultList = (ArrayList<Object>) vslNameQuery.getResultList();
			if(vslNmResultList != null || !vslNmResultList.isEmpty())
			{
				String vesselTypeName=vslNmResultList.get(0).toString();
				vesselBerthMngmntHdrEBean.setVesselTypeNm(vesselTypeName);
			}
			
			String viewQuery="SELECT view FROM VesselInfoViewEBean view WHERE view.calinv_vcn=?1";
			Query viewQuery1 = em.createQuery(viewQuery);
			viewQuery1.setParameter(1, vesselBerthMngmntHdrEBean.getCalinv_vcn());
			ArrayList<Object> viewResultList = (ArrayList<Object>) viewQuery1.getResultList();
			if(viewResultList != null || !viewResultList.isEmpty())
			{
				VesselInfoViewEBean vslInfoViewEBean  = (VesselInfoViewEBean)viewResultList.get(0);
				String vesselName=vslInfoViewEBean.getVessel_name();
				String imoNo=vslInfoViewEBean.getImo_number();
				vesselBerthMngmntHdrEBean.setVesselNm(vesselName);
				vesselBerthMngmntHdrEBean.setImoNo(imoNo);
				
			}
			
			
			return vesselBerthMngmntHdrEBean;
		}
	}
		
	
	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/
	
	//@SuppressWarnings({ "unchecked", "null" })
	@Override
	public Object lookUpVesselNo(Object obj)
	{
		
		Query query = em.createQuery("SELECT v FROM VSBerthVesselEBean v");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}

//@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
//		String[] ob = (String[])obj;
//		
//		String vslNo = (String)ob[0];
//		String agCd = (String)ob[1];
//		String totalDtnTime = (String)ob[2];
//
//		vslNo += "%";
//		agCd += "%";
//		totalDtnTime += "%";
//		
//		Query query = em
//				.createQuery(" SELECT d "		
//						+ " FROM DetentionDetailsHdrEBean d "
//						+ " WHERE d.vslNo LIKE ?1 "
//						+ " AND d.agCd LIKE ?2 "
//						+ " AND d.totalDtnTime LIKE ?2 "
//						+ " ORDER BY d.vslNo ");
//		
//		query.setParameter(1, vslNo);
//		query.setParameter(2, agCd);
//		query.setParameter(3, totalDtnTime);
//		
//
//		
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		
		return null;
	}

////////////////////////////Delete For Detail : Starts ///////////////////////
	
/*	@Override
	public Object deleteBerthPlanningDtl(Object obj) {
		try{
			String[] pk=(String[]) obj;
			VesselBerthManagementDtlEBean vesselBerthMngmntDtl=(VesselBerthManagementDtlEBean) em.find(VesselBerthManagementDtlEBean.class,new BerthPlanningDtlPK(pk[0],pk[1]));
			em.remove(berthPlanningDetail);
			return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}*/

////////////////////////////Delete For Detail : Ends ///////////////////////
	
	/*********************************************************************
	*
	* Method Name:			fromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	/*@Override
	public Object fromLocation(Object obj) {
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N'";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}*/
	
	/*********************************************************************
	*
	* Method Name:			toLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	/*@Override
	public Object toLocation(Object obj) {
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N'";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}*/
	
	/*********************************************************************
	*
	* Method Name:			getBerth
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Get Berth Plan
	*
	*********************************************************************/
	
	@Override
	public Object getBerth(Object obj) 
	{
		// TODO Auto-generated method stub
		
		//VSBerthVesselEBean berthVessel = (VSBerthVesselEBean) obj;
		
		/*String result=null;
		ResultSet rs1 = null; 
		Connection con = null;
		try {
			con = ModelUtil.getDSConnection();
			Statement st=null;
			PreparedStatement pstmt = null; 
			
			//Berthing Algo Starts Here
						    
			int flag1=0;
			int i=0;
			int k,maxiteration =0 ,delta=0;
			float margin=5,x2;
			ArrayList <String> arrayList =new ArrayList <String>();
			 
			st=con.createStatement();
		
			st.executeUpdate("delete from mynewdatabase.berthtransaction1");
			}
			catch(Exception ex) {
		
			}

			//if(draft<=12.8) {
			  String sql1="select LOCATION_CD from VS_MH_LOCMASTER";
			  try {
		
			  st=con.createStatement();
			  res=st.executeQuery(sql1);
			  while(res.next()){
			  arrayList.add(res.getInt(1));
			  			  }
			  String sql2="SELECT value FROM mynewdatabase.sysprops s where name='delta'";
			  res=st.executeQuery(sql2);
			  while(res.next()){
			  delta = res.getInt(1);
			  out.println("<br/> delta");
			  out.println(delta);
			  }
			  String sql3="SELECT value FROM mynewdatabase.sysprops s where name='maxiteration'";
			  res=st.executeQuery(sql3);
			  while(res.next()){
			  maxiteration = res.getInt(1);
			  out.println("<br/> max iteration");
			  out.println(maxiteration);
			  }
			 con.close();
			   }
			 catch(Exception ex) {
			 out.println(ex);
			 }
			//}  
			out.println("All possible location for vessel are");
			 for(k=0;k<arrayList.size() ;k++)
			    out.println(arrayList.get(k)) ;
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss"); 
			Date etas = sdf.parse(eta);  
			Date x=sdf.parse(eta);
			out.println("x");
			out.println(x);
			int berth,flag =0;
			Calendar cl = Calendar. getInstance();
			for(int it=1;it <= maxiteration ;it++){
			for(k=0;k<arrayList.size() ;k++,flag=0){
			berth=(int)(arrayList.get(k));
			x2=0;
			float  startxtmp,endxtmp;
			String sql4= "SELECT * FROM mynewdatabase.berthtransaction b where berthno='"+berth+"' and (('"+eta+"' between b.eta and b.etd)or('"+etd+"'between b.eta and b.etd)or('"+eta+"' <= b.eta and '"+etd+"'>=b.etd )) order by b.startx";
			out.println("<br/>");
			//out.println(sql4);
			out.println("<br/>");
			try {
			  Class.forName(driver);
			  con=DriverManager.getConnection(url, user, password);
			  st=con.createStatement();
			  // out.println("startx <br/>");
			  ResultSet occupiedlist ;
			  occupiedlist =st.executeQuery(sql4);
			  if(occupiedlist.first()== false){
			  out.println("insert me");
			  startxtmp=0;
			  endxtmp=startxtmp+length;
			  float blength;
			  ResultSet rl= st.executeQuery("SELECT length FROM berthmaster b where berth_id="+berth);
			  rl.first();
			  blength= rl.getInt(1);
			  String sql9="insert into mynewdatabase.berthtransaction1  (eta,etd,berthno,startx,endx,avlstartx,avlendx) values('"+eta+"','"+etd+"',"+berth+","+startxtmp+","+endxtmp+",0,"+blength+")";
			  out.println("<br/>"); 
			  out.println(sql9);
			  out.println("<br/>");
			  st.executeUpdate(sql9);
			 
			  }
			  out.println("<br/>");
			  out.println("<table border='1'>");
			  out.println("<th>tr_no</th><th>eta</th><th>etd</th><th>berthno</th><th>startx</th><th>endx</th>");
			  while(occupiedlist.next()){
			  out.println("</tr>");
			  out.println("<td>");
			  out.println(occupiedlist.getString(1));
			  out.println("</td>");
			  out.println("<td>");
			  out.println(occupiedlist.getString(2));
			  out.println("</td>");
			  out.println("<td>");
			  out.println(occupiedlist.getString(3));
			  out.println("</td>");
			  out.println("<td>");
			  out.println(occupiedlist.getString(4));
			  out.println("</td>");
			  out.println("<td>");
			  out.println(occupiedlist.getString(5));
			  out.println("</td>");
			  out.println("<td>");
			  out.println(occupiedlist.getString(6));
			  out.println("</td>");
			  out.println("</tr>");
			   }
			  out.println( "</Table>"); 
			occupiedlist=null;
			Statement st1=con.createStatement(); 
			occupiedlist=st1.executeQuery(sql4)   ;
			                occupiedlist.first();
			              do{
			                //arrayList.add(res.getInt(5));
			                out.println("<br/>startx");
			                out.println(occupiedlist.getFloat(6));
			                out.println("<br/>");
			                float x1=occupiedlist.getFloat(6);
			                out.println("<br/>x1=");
			                out.println(x1);
			                startxtmp =x1+ margin ;
			                endxtmp =startxtmp+ length;
			                ResultSet listvessel=null;
			                Statement bds=con.createStatement();
			                ResultSet bdrs=bds.executeQuery("select length from mynewdatabase.berthmaster where berth_id="+berth);
			                bdrs.first();
			                if(endxtmp<bdrs.getFloat(1)-5.0)
			                {
			                                                String sql5="select * from mynewdatabase.berthtransaction b where berthno='"+berth+"' and (((b.eta <= '"+eta+"' and b.etd >= '"+etd+"') OR (b.eta >= '"+eta+"' and b.eta <='"+etd+"') or (b.etd>= '"+eta+"' and b.etd<= '"+etd+"' ))	and ((b.startx >= '"+x1+"' and b.startx <'"+(endxtmp+margin)+"') OR (b.endx > '"+x1+"' and b.endx <='"+(endxtmp+margin)+"')))";
			                                                out.println(sql5);
			                                                out.println("<br/>");
			                                                listvessel=st.executeQuery(sql5);
			                                                int test=0;
			                                                while(listvessel.next()){
			                                                test=1;
			                                                }
			                                                test=test;
			                                                if(test==1) {
			                                                    out.println("<br/>FAILED<br/>");

			                                                }
			                                                else 
			                                                {

			                                                    flag=1;
			                                                    String sql6="insert into mynewdatabase.berthtransaction1  (eta,etd,berthno,startx,endx) values('"+eta+"','"+etd+"',"+berth+","+startxtmp+","+endxtmp+")";
			                                                    String sql006="delete from mynewdatabase.berthtransaction1";
			                                                    out.println("<br/>"); 
			                                                    out.println(sql6);
			                                                    out.println("<br/>");
			                                                    //st.executeUpdate(sql006);
			                                                    st.executeUpdate(sql6);
			                                                    // System.exit(0) ;
			                                                   // break; 
			                                                    }

			                }
			                bdrs.close();
			                bds.close();
			                

			          }    while(occupiedlist.next());//end while of vessel list
			       
			     
			                
			//if(flag ==0 )
			{
			            out.println("<br/> back<br/>");
			        occupiedlist.first();  
			        x2=(int) occupiedlist.getFloat(5);
			        endxtmp = x2 -margin;
			        startxtmp=endxtmp-length;
			        //berth=arrayList.get(0);
			        if(startxtmp >0){
			                                String sql8="select * from mynewdatabase.berthtransaction b where berthno='"+berth+"' and (((b.eta < '"+eta+"' and b.etd > '"+etd+"') OR (b.eta > '"+eta+"' and b.eta <'"+etd+"') or (b.etd>= '"+eta+"' and b.etd<= '"+etd+"' ))	and ((b.startx > '"+x2+"' and b.startx <'"+(endxtmp+margin)+"') OR (b.endx > '"+x2+"' and b.endx <'"+(endxtmp+margin)+"')))";
			                                out.println("sql8");
			                                out.println(sql8);
			                                out.println("<br/>");
			                                ResultSet set=st.executeQuery(sql8);
			                                int testb=0;
			                                while(set.next()){
			                                testb=1;
			                                }
			                                if(testb==1) {
			                                    out.println("<br/>hello<br/>");
			                //                continue;
			                                }
			                                else 
			                                {
			                                    flag=1;
			                                    String sql009="delete from mynewdatabase.berthtransaction1";
			                                    String sql9="insert into mynewdatabase.berthtransaction1  (eta,etd,berthno,startx,endx) values('"+eta+"','"+etd+"',"+berth+","+startxtmp+","+endxtmp+")";
			                                    out.println("<br/>"); 
			                                    out.println(sql9);
			                                    out.println("<br/>");
			                                    //st.executeUpdate(sql009);

			                                    st.executeUpdate(sql9);
			        //                         break;
			                                    }
			                                }
			                        } 
			                  
			             con.close();
			             } //for try
			           catch(Exception ex){ex.printStackTrace();}

			if(flag==1)
//			      break;
			flag1=1;
			}
			if(flag1 == 1) {
			  break;
			}
			long d=it*delta/60;
			long min=(it*delta)%60;
			cl.setTimeInMillis(d);
			try {
			  Class.forName(driver);
			 con=DriverManager.getConnection(url, user, password);
			  st=con.createStatement();

			String sql7="select  addtime(b.eta ,'"+d+":"+min+":00') FROM mynewdatabase.berman b where  b.bid=(select max(bid) from mynewdatabase.berman)";
			ResultSet resultSet= st.executeQuery(sql7);
			resultSet.first();
			eta= resultSet.getString(1);
			out.println("++++++++++++++++++++++++++++++++New delta in time+++++++++++++++++++++++++++++++++++<br></br>");
			out.println("++++++++++++++++++++++++++++++++New delta in time+++++++++++++++++++++++++++++++++++<br></br>");
			out.println("++++++++++++++++++++++++++++++++New delta in time+++++++++++++++++++++++++++++++++++<br></br>");
			out.println("new eta ="+eta);

			String sql77="select  addtime(b.etd ,'"+d+":"+min+":00') FROM mynewdatabase.berman b where  b.bid=(select max(bid) from mynewdatabase.berman)";
			ResultSet resultSet11= st.executeQuery(sql77);
			resultSet11.first();
			etd= resultSet11.getString(1);
			out.println("new etd ="+etd);
			}

			catch(Exception x11 ){x11.printStackTrace();}

			}

			out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++<br></br>");

			out.println("                       FINAL     RESULTS                                                              <br></br>");


			out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++<br></br>");
			float avlstartx,avlendx;
			ResultSet occupiedlist=null;
			 Class.forName(driver);
			 con=DriverManager.getConnection(url, user, password);
			  st=con.createStatement();
			  occupiedlist =st.executeQuery("select * from mynewdatabase.berthtransaction1");
			  out.println("<br/>"); 
			  out.println("<form name='submitToGetPassForm' action='next.jsp' method='get'>");  
			  out.println("<table border='1'>");
			  out.println("<tr><th>tr_no</th><th>eta</th><th>etd</th><th>berthno</th><th>startx</th><th>endx</th><th>Available startx</th><th>Available endx</th> <th>Select</th></tr>");
			  while(occupiedlist.next()){
			        out.println("<tr>");
			        out.println("<td>");
			        out.println(occupiedlist.getString(1));
			        out.println("</td>");
			        out.println("<td>");
			        out.println(occupiedlist.getString(2));
			        out.println("</td>");
			        out.println("<td>");
			        out.println(occupiedlist.getString(3));
			        out.println("</td>");
			        out.println("<td>");
			        out.println(occupiedlist.getString(4));
			        out.println("</td>");
			        out.println("<td>");
			        out.println(occupiedlist.getString(5));
			        out.println("</td>");
			        out.println("<td>");
			        out.println(occupiedlist.getString(6));
			        out.println("</td>");
			        
			        //ResultSet rs;
			        Class.forName(driver);
			        con=DriverManager.getConnection(url, user, password);
			        st=con.createStatement();
			        ResultSet rs;
			        Statement st2=con.createStatement();
			       // rs=st.executeQuery("SELECT b.startx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.startx > (SELECT max(endx) FROM berthtransaction d where d.berthno="+occupiedlist.getInt(4) +") ");
			         rs=st.executeQuery("SELECT b.startx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.startx > (SELECT min(endx) FROM berthtransaction c where berthno="+occupiedlist.getInt(4) +" and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
			        out.println("SELECT b.startx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.startx > (SELECT min(endx) FROM berthtransaction c where berthno= and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
			        out.println("<br/>");
			        out.println("SELECT b.endx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.endx < (SELECT min(startx) FROM berthtransaction c where berthno="+occupiedlist.getInt(4) +" and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
			        out.println("<br/>");
			        ResultSet rs2;
			        rs2=st2.executeQuery("SELECT b.endx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.endx < (SELECT min(startx) FROM berthtransaction c where berthno="+occupiedlist.getInt(4) +" and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))"); 
			        //out.println(rs.first());
			        if(rs.first() == true){
			                out.println("<td>");
			                out.println(rs.getFloat(1));
			                out.println("</td>");
			                avlstartx=rs.getFloat(1);
			                ResultSet rs1 = st.executeQuery("SELECT length FROM berthmaster  where berth_id="+occupiedlist.getFloat(4));
			                rs1.first();
			                out.println("<td>");
			                out.println(rs1.getFloat(1));
			                out.println("</td>");
			                avlendx=rs1.getFloat(1);
			                }
			              else if(rs2.first() == true)  {
			               
			               // rs2=st.executeQuery("SELECT b.endx FROM berthtransaction1 b where b.tr_no="+occupiedlist.getInt(1) +" and b.endx < (SELECT min(startx) FROM berthtransaction c where berthno=1 and ((b.eta between c.eta and c.etd)or(b.etd between c.eta and c.etd)or(b.eta <= c.eta and b.etd>=c.etd )))");
			                out.println("<td>");
			                out.println("0");
			                avlstartx=0;
			                out.println("</td>");
			                out.println("<td>");
			                //while(rs2.next()){
			                          out.println(rs2.getFloat(1));
			                          avlendx=rs2.getFloat(1);
			                 //       }
			                 out.println("</td>");
			               }
			              else{
			                    if(occupiedlist.getFloat(7)>=0 && occupiedlist.getFloat(8)>=0){
			                        avlstartx = occupiedlist.getFloat(7); 
			                        avlendx=occupiedlist.getFloat(8);
			                        out.println("<td>");
			                        out.println(avlstartx);
			                        out.println("</td>");
			                        out.println("<td>");
			                        out.println(avlendx);
			                        out.println("</td>");
			                    } 
			                    else { 
			                    out.println("<td>");
			                    out.println(occupiedlist.getString(5));
			                    avlstartx = occupiedlist.getFloat(5);
			                    out.println("</td>");
			                    out.println("<td>");
			                    out.println(occupiedlist.getString(6));
			                    avlendx=occupiedlist.getFloat(6);
			                    out.println("</td>");
			                    }
			             }
			                   
			        out.println("<td>");
			        out.println("<input type='radio' name='tr_no' value='"+occupiedlist.getString(1)+"' /><br />");
			        out.println("</td>");
			        out.println("</tr>");
			  Statement sd;
			  sd=con.createStatement();
			  st.executeUpdate("Update berthtransaction1 SET avlstartx="+avlstartx+", avlendx="+avlendx+" WHERE tr_no="+occupiedlist.getInt(1));
			   }

			  out.println( "</Table>"); 
			  out.println("<br/>"); 
			  out.println(" <input onClick='doGetpass()'  type='submit' value='Submit'  />");
			  out.println("</form>");

			
	     	//Berthing Algo Ends Here

			return "";
			//return new String[] { "success", berthVessel.getChsae04_document_number()};
	*/
	return null;
	}

	
	@SuppressWarnings("unchecked")
	public ArrayList<?> getLocations(){
		String sql = "SELECT LOCATION_NAME,MAN_LOC_CD,B.MAX_LOC_LENGTH,B.LOCATION_CD,B.BOLLARD_DISTANCES, A.MIN_DRAFT_REQ, A.WHARF_CRANE_AVL_FLAG FROM VS_MH_LOCMASTER A,VS_MH_BERTH_BOLLARDS B WHERE A.LOCATION_CD=B.LOCATION_CD";
		ArrayList<Object> resultList = (ArrayList<Object>)em.createNativeQuery(sql).getResultList();
		return resultList;
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<?> getBerthPositions(String fromDate, String toDate){
		String sql = 
		"SELECT D.MAN_LOC_CD,A.VESSEL_NO,C.VESSEL_NAME,A.CALINV_VCN,decode(a.GRT,null,'-',a.GRT) GRT,D.LOCATION_NAME,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,A.VESSEL_NO,BOLLARD_FROM,'FROM') BOLLARD_FROM,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,A.VESSEL_NO,BOLLARD_FROM,'TO') BOLLARD_TO,\n"+
		"TO_CHAR(B.PLAN_TIME_IN,'DD-MM-RRRR HH24:MI'),TO_CHAR(B.PLAN_TIME_OUT,'DD-MM-RRRR HH24:MI'),\n"+
		"'0' STATUS,LOC_CD_FROM,LOC_CD_TO \n"+
		"FROM VS_TH_BERTH_PLAN A, VS_TD_BERTH_PLAN B,VS_VSINFO_VW C,VS_MH_LOCMASTER D\n"+
		"WHERE A.VESSEL_NO = B.VESSEL_NO\n"+
		"AND A.VESSEL_NO = C.VESSEL_NO\n"+
		"AND B.LOC_CD_TO = D.LOCATION_CD\n"+
		"AND B.PLAN_SL_AMD_NO = (SELECT MAX(IT.PLAN_SL_AMD_NO) FROM  VS_TD_BERTH_PLAN IT WHERE IT.VESSEL_NO=B.VESSEL_NO AND IT.PLAN_SL_NO=B.PLAN_SL_NO )\n"+
		//"AND D.MAN_LOC_CD IN ('FJ','SB1','BNO1','BNO2','BNO3','BNO4','BNO5','BNO6','BNO7A','BNO8','BNO9','CJ1','OJ','CJ2','OTP')\n"+ 
		"AND\n"+
		"(\n"+
		"(B.PLAN_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+
		"OR (B.PLAN_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n"+
		"OR (B.PLAN_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+
		") \n"+	
		"AND A.VESSEL_NO NOT IN\n"+
		"(\n"+
		"  SELECT A.VESSEL_NO\n"+
		"  FROM VS_TH_BERTH_ACTUAL  A,VS_TD_BERTH_ACTUAL  B\n"+
		"  WHERE A.VESSEL_NO = B.VESSEL_NO \n"+
		"  AND \n"+
		"  ( \n"+
		"1=2"+
//		"    (B.ACTUAL_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) \n"+
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) \n"+
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) \n"+
		"  ) \n"+	
		") \n"+	

		"AND (A.VESSEL_NO,B.PLAN_TIME_IN) in (SELECT A.VESSEL_NO,max(B.PLAN_TIME_IN)\n" +
		"FROM VS_TH_BERTH_PLAN A, VS_TD_BERTH_PLAN B,VS_VSINFO_VW C,VS_MH_LOCMASTER D\n" + 
		"WHERE A.VESSEL_NO = B.VESSEL_NO\n" + 
		"AND A.VESSEL_NO = C.VESSEL_NO\n" + 
		"AND B.LOC_CD_TO = D.LOCATION_CD\n" + 
		"AND B.PLAN_SL_AMD_NO = (SELECT MAX(IT.PLAN_SL_AMD_NO) FROM  VS_TD_BERTH_PLAN IT WHERE IT.VESSEL_NO=B.VESSEL_NO AND IT.PLAN_SL_NO=B.PLAN_SL_NO )\n" + 
		//"AND D.MAN_LOC_CD IN ('FJ','SB1','BNO1','BNO2','BNO3','BNO4','BNO5','BNO6','BNO7A','BNO8','BNO9','CJ1','OJ','CJ2','OTP')\n" + 
		"AND\n" + 
		"(\n" + 
		"(B.PLAN_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		"OR (B.PLAN_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		"OR (B.PLAN_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		")\n" + 
		"AND A.VESSEL_NO NOT IN\n" + 
		"(\n" + 
		"  SELECT A.VESSEL_NO\n" + 
		"  FROM VS_TH_BERTH_ACTUAL  A,VS_TD_BERTH_ACTUAL  B\n" + 
		"  WHERE A.VESSEL_NO = B.VESSEL_NO\n" + 
		"  AND\n" + 
		"  (\n" + 
		"1=2"+
//		"    (B.ACTUAL_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n" + 
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		"  )\n" + 
		")\n" + 
		"group by A.VESSEL_NO\n" + 
		")\n"+
				

		"UNION \n"+
		"SELECT D.MAN_LOC_CD,A.VESSEL_NO,C.VESSEL_NAME,A.CALINV_VCN,decode(a.GRT,null,'-',a.GRT) GRT,D.LOCATION_NAME,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,A.VESSEL_NO,BOLLARD_FROM,'FROM') BOLLARD_FROM,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,A.VESSEL_NO,BOLLARD_FROM,'TO') BOLLARD_TO,\n"+
		"TO_CHAR(B.PLAN_TIME_IN,'DD-MM-RRRR HH24:MI'),TO_CHAR(B.PLAN_TIME_OUT,'DD-MM-RRRR HH24:MI'),\n"+
		"'1' STATUS,LOC_CD_FROM,LOC_CD_TO \n"+
		"FROM VS_TH_BERTH_PLAN A, VS_TD_BERTH_PLAN B,VS_VSINFO_VW C,VS_MH_LOCMASTER D\n"+
		"WHERE A.VESSEL_NO = B.VESSEL_NO\n"+
		"AND A.VESSEL_NO = C.VESSEL_NO\n"+
		"AND B.LOC_CD_TO = D.LOCATION_CD\n"+
		"AND B.PLAN_SL_AMD_NO = (SELECT MAX(IT.PLAN_SL_AMD_NO) FROM  VS_TD_BERTH_PLAN IT WHERE IT.VESSEL_NO=B.VESSEL_NO AND IT.PLAN_SL_NO=B.PLAN_SL_NO )\n"+
		//"AND D.MAN_LOC_CD IN ('FJ','SB1','BNO1','BNO2','BNO3','BNO4','BNO5','BNO6','BNO7A','BNO8','BNO9','CJ1','OJ','CJ2','OTP')\n"+ 
		"AND\n"+
		"(\n"+
		"(B.PLAN_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+
		"OR (B.PLAN_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n"+
		"OR (B.PLAN_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n"+
		") \n"+	
		"AND A.VESSEL_NO NOT IN\n"+
		"(\n"+
		"  SELECT A.VESSEL_NO\n"+
		"  FROM VS_TH_BERTH_ACTUAL  A,VS_TD_BERTH_ACTUAL  B\n"+
		"  WHERE A.VESSEL_NO = B.VESSEL_NO \n"+
		"  AND \n"+
		"  ( \n"+
		"1=2"+
//		"    (B.ACTUAL_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) \n"+
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) \n"+
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) \n"+
		"  ) \n"+	
		") \n"+	

		"AND (A.VESSEL_NO,B.PLAN_TIME_IN) not in (SELECT A.VESSEL_NO,max(B.PLAN_TIME_IN)\n" +
		"FROM VS_TH_BERTH_PLAN A, VS_TD_BERTH_PLAN B,VS_VSINFO_VW C,VS_MH_LOCMASTER D\n" + 
		"WHERE A.VESSEL_NO = B.VESSEL_NO\n" + 
		"AND A.VESSEL_NO = C.VESSEL_NO\n" + 
		"AND B.LOC_CD_TO = D.LOCATION_CD\n" + 
		"AND B.PLAN_SL_AMD_NO = (SELECT MAX(IT.PLAN_SL_AMD_NO) FROM  VS_TD_BERTH_PLAN IT WHERE IT.VESSEL_NO=B.VESSEL_NO AND IT.PLAN_SL_NO=B.PLAN_SL_NO )\n" + 
		//"AND D.MAN_LOC_CD IN ('FJ','SB1','BNO1','BNO2','BNO3','BNO4','BNO5','BNO6','BNO7A','BNO8','BNO9','CJ1','OJ','CJ2','OTP')\n" + 
		"AND\n" + 
		"(\n" + 
		"(B.PLAN_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		"OR (B.PLAN_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		"OR (B.PLAN_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND B.PLAN_TIME_OUT > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		")\n" + 
		"AND A.VESSEL_NO NOT IN\n" + 
		"(\n" + 
		"  SELECT A.VESSEL_NO\n" + 
		"  FROM VS_TH_BERTH_ACTUAL  A,VS_TD_BERTH_ACTUAL  B\n" + 
		"  WHERE A.VESSEL_NO = B.VESSEL_NO\n" + 
		"  AND\n" + 
		"  (\n" +
		"1=2"+
//		"    (B.ACTUAL_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI'))\n" + 
//		"    OR (B.ACTUAL_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI'))\n" + 
		"  )\n" + 
		")\n" + 
		"group by A.VESSEL_NO\n" + 
		")\n"+
		
		"UNION \n"+
		"SELECT	D.MAN_LOC_CD,A.VESSEL_NO,C.VESSEL_NAME,A.CALINV_VCN,DECODE(A.GRT,NULL,'-',A.GRT) GRT, D.LOCATION_NAME,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,A.VESSEL_NO,BOLLARD_FROM,'FROM') BOLLARD_FROM,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,A.VESSEL_NO,BOLLARD_FROM,'TO') BOLLARD_TO,\n"+
		"TO_CHAR(B.ACTUAL_TIME_IN,'DD-MM-RRRR HH24:MI') TIME_IN,TO_CHAR(B.ACTUAL_TIME_OUT,'DD-MM-RRRR HH24:MI') TIME_OUT, \n"+
		"'2' STATUS,LOC_CD_FROM,LOC_CD_TO \n"+
		"FROM VS_TH_BERTH_ACTUAL  A,VS_TD_BERTH_ACTUAL  B,  VS_VSINFO_VW C,VS_MH_LOCMASTER D \n"+
		"WHERE A.VESSEL_NO = B.VESSEL_NO \n"+
		"AND A.VESSEL_NO = C.VESSEL_NO \n"+
		"AND B.LOC_CD_TO = D.LOCATION_CD \n"+
		//"AND D.MAN_LOC_CD IN ('FJ','SB1','BNO1','BNO2','BNO3','BNO4','BNO5','BNO6','BNO7A','BNO8','BNO9','CJ1','OJ','CJ2','OTP') \n"+
		"AND \n"+
		"( \n"+
		"(B.ACTUAL_TIME_IN >= TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) <= TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) \n"+
		"OR (B.ACTUAL_TIME_IN < TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+fromDate+"','DD-MM-RRRR HH24:MI')) \n"+
		"OR (B.ACTUAL_TIME_IN < TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI') AND NVL(B.ACTUAL_TIME_OUT,TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) > TO_DATE('"+toDate+"','DD-MM-RRRR HH24:MI')) \n"+
		")  \n"+
		
		"ORDER BY STATUS DESC ";
		
		System.out.println(sql);
		ArrayList<Object> resultList = (ArrayList<Object>)em.createNativeQuery(sql).getResultList();
		return resultList;
	}
	
     
	@SuppressWarnings("unchecked")
	public ArrayList<?> getShipPositionsForPlanning(String trans_no, UserEBean user){
		
		
		String sqlQ = 
		"SELECT VESSEL_NO,TO_CHAR(PLAN_TIME_IN,'DD-MM-RRRR HH24:MI:SS') TIME_IN,TO_CHAR(PLAN_TIME_OUT,'DD-MM-RRRR HH24:MI:SS') TIME_OUT,\n"+
		"CALINV_VCN,  LOC_CD_TO, LOC_CD_FROM, BOLLARD_FROM, BOLLARD_TO, AVAILABLE_START, AVAILABLE_END, VSL_TYPE_CD, PARTY_CD,\n"+
		"DRAFT_AFT_METER, DRAFT_FWD_METER, AIR_DRAFT \n"+
		"FROM VS_T_BERTH_PLAN_ST WHERE TRANSACTION_ID=" + trans_no;
				
		System.out.println(sqlQ);		
		Object[] trans = (Object[])em.createNativeQuery(sqlQ).getResultList().get(0);
		
		String vsl_no = trans[0].toString();
		String fromDate = trans[1].toString(); 
		String toDate = trans[2].toString(); 

		String deltm="delete from VS_T_BERTH_PLAN_ST where VESSEL_NO='"+vsl_no+"'";
		String sqlth="insert into VS_TH_BERTH_PLAN (VESSEL_NO,CALINV_VCN,CREATED_BY,CREATED_ON,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT) values ('"+vsl_no+"','"+trans[3]+"','"+user.getCreated_by()+"',SYSDATE,'"+trans[10]+"','"+trans[11]+"',"+trans[12]+","+trans[13]+","+trans[14]+") ";
		String sqltd="insert into VS_TD_BERTH_PLAN (VESSEL_NO,PLAN_TIME_IN,PLAN_TIME_OUT,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO,PLAN_SL_NO,CREATED_BY,CREATED_ON,PLAN_SL_AMD_NO,LOC_CD_FROM,MOVEMENT_TYPE) values('"+vsl_no+"',to_date ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS'),to_date ('"+toDate+"','DD-MM-RRRR HH24:MI:SS'),'"+trans[4]+"',"+trans[6]+","+trans[7]+",1,'"+user.getCreated_by()+"',SYSDATE,0,'"+trans[5]+"','I')";  

		em.createNativeQuery(deltm).executeUpdate();
		em.createNativeQuery(sqlth).executeUpdate();
		em.createNativeQuery(sqltd).executeUpdate();
		
		String sql = 
		"SELECT\n"+ 
		"LA.MAN_LOC_CD,HA.VESSEL_NO,VA.VESSEL_NAME,VA.CALINV_VCN,DECODE(HA.GRT,NULL,'-',HA.GRT) GRT, LA.LOCATION_NAME,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,HA.VESSEL_NO,BOLLARD_FROM,'FROM') BOLLARD_FROM,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,HA.VESSEL_NO,BOLLARD_FROM,'TO') BOLLARD_TO,\n"+
		"TO_CHAR(DA.ACTUAL_TIME_IN,'DD-MM-RRRR HH24:MI') TIME_IN,TO_CHAR(DA.ACTUAL_TIME_OUT,'DD-MM-RRRR HH24:MI') TIME_OUT,\n"+
		"'2' STATUS \n"+
		"FROM VS_TH_BERTH_ACTUAL  HA,VS_TD_BERTH_ACTUAL  DA, VS_MH_LOCMASTER LA, VS_VSINFO_VW VA\n"+
		"WHERE HA.VESSEL_NO = DA.VESSEL_NO AND DA.LOC_CD_TO = LA.LOCATION_CD AND DA.VESSEL_NO = VA.VESSEL_NO\n"+ 
		"AND (( TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS')\n"+
		"BETWEEN DA.ACTUAL_TIME_IN  AND nvl(DA.ACTUAL_TIME_OUT,TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS'))) OR (TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS')\n"+
		"BETWEEN DA.ACTUAL_TIME_IN  AND nvl(DA.ACTUAL_TIME_OUT,TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS'))) OR(TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS') <= DA.ACTUAL_TIME_IN\n"+  
		"AND TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS')>= nvl(DA.ACTUAL_TIME_OUT,TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS'))) )\n"+
		"UNION\n"+
		"SELECT\n"+
		"L.MAN_LOC_CD,H.VESSEL_NO,V.VESSEL_NAME,V.CALINV_VCN,DECODE(H.GRT,NULL,'-',H.GRT) GRT, L.LOCATION_NAME,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,H.VESSEL_NO,BOLLARD_FROM,'FROM') BOLLARD_FROM,\n"+
		"VS_SHIP_POS_FROM_BOLLARD_FN(LOC_CD_TO,H.VESSEL_NO,BOLLARD_FROM,'TO') BOLLARD_TO,\n"+
		"TO_CHAR(D.PLAN_TIME_IN,'DD-MM-RRRR HH24:MI') TIME_IN,TO_CHAR(D.PLAN_TIME_OUT,'DD-MM-RRRR HH24:MI') TIME_OUT,\n"+
		"DECODE(D.VESSEL_NO,'"+vsl_no+"','0','1') \n"+ 
		"FROM VS_TH_BERTH_PLAN  H,VS_TD_BERTH_PLAN  D, VS_MH_LOCMASTER L, VS_VSINFO_VW V\n"+
		"WHERE H.VESSEL_NO = D.VESSEL_NO  AND D.LOC_CD_TO = L.LOCATION_CD AND D.VESSEL_NO = V.VESSEL_NO\n"+ 
		"AND (( TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS')\n"+
		"BETWEEN D.PLAN_TIME_IN  AND D.PLAN_TIME_OUT) OR (TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS')\n"+
		"BETWEEN D.PLAN_TIME_IN  AND D.PLAN_TIME_OUT) OR(TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS') <= D.PLAN_TIME_IN\n"+  
		"AND TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS')>=D.PLAN_TIME_OUT) )\n"+
		"AND H.VESSEL_NO NOT IN\n"+
		"(\n"+
		"  SELECT HA.VESSEL_NO\n"+
		"  FROM VS_TH_BERTH_ACTUAL  HA,VS_TD_BERTH_ACTUAL  DA\n"+
		"  WHERE HA.VESSEL_NO = DA.VESSEL_NO\n"+ 
		"  AND (( TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS')\n"+
		"  BETWEEN DA.ACTUAL_TIME_IN  AND nvl(DA.ACTUAL_TIME_OUT,TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS'))) OR (TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS')\n"+
		"  BETWEEN DA.ACTUAL_TIME_IN  AND nvl(DA.ACTUAL_TIME_OUT,TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS'))) OR(TO_DATE ('"+fromDate+"','DD-MM-RRRR HH24:MI:SS') <= DA.ACTUAL_TIME_IN\n"+  
		"  AND TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS')>=nvl(DA.ACTUAL_TIME_OUT,TO_DATE ('"+toDate+"','DD-MM-RRRR HH24:MI:SS'))) )\n"+
		") \n";
		System.out.println(sql);
		ArrayList<Object> resultList = (ArrayList<Object>)em.createNativeQuery(sql).getResultList();
		return resultList;
	}
	
	public String updateShipPositionStagePlan(String vessel_no,String berth_code,String mark_from, String mark_to){
		
		String updatePD="UPDATE VS_TD_BERTH_PLAN SET LOC_CD_TO = '"+berth_code+"', BOLLARD_FROM = "+mark_from+", BOLLARD_TO = "+mark_to + " WHERE VESSEL_NO='"+vessel_no+"'";
		em.createNativeQuery(updatePD).executeUpdate();
		return "Position Updated";
	}
	
	public String updateShipPositionPlan(String data){
		
		String[] dataAry = data.split("#");
		for(String rec:dataAry){
			String[] recAry = rec.split(":");
			
			String sqlI = 
					"INSERT INTO VS_TD_BERTH_PLAN\n"+
					"(VESSEL_NO, PLAN_SL_NO, MOVEMENT_TYPE, LOC_CD_FROM, LOC_CD_TO, PLAN_TIME_OUT, PLAN_TIME_IN, BOLLARD_FROM, BOLLARD_TO, MOVEMENT_PURPOSE_FLAG, BERTH_TYPE_FLAG, CREATED_BY, CREATED_ON, MODIFIED_BY, MODIFIED_ON, DEL_FLAG, EXPECTED_DATE_OF_ARRIVAL, EXPECTED_DATE_OF_DEPARTURE, PLAN_SL_AMD_NO, PLAN_TIME_STAY_UPTO, STATUS_FLAG, BERTH_MEETING_REF, MOVEMENT_TYPE_FLAG, REMARKS, REF_VESSEL_NO)\n"+
					"SELECT\n"+ 
					"VESSEL_NO, PLAN_SL_NO, MOVEMENT_TYPE, LOC_CD_FROM, '"+recAry[1]+"' LOC_CD_TO, PLAN_TIME_OUT, PLAN_TIME_IN, "+recAry[2]+" BOLLARD_FROM, "+recAry[3]+" BOLLARD_TO, 'A', 'N', CREATED_BY, SYSDATE, MODIFIED_BY, SYSDATE, 'N', EXPECTED_DATE_OF_ARRIVAL, EXPECTED_DATE_OF_DEPARTURE, PLAN_SL_AMD_NO+1, PLAN_TIME_STAY_UPTO, STATUS_FLAG, BERTH_MEETING_REF, 'H', REMARKS, REF_VESSEL_NO\n"+
					"FROM VS_TD_BERTH_PLAN T\n"+ 
					"WHERE VESSEL_NO = '"+recAry[0]+"'\n"+
					"AND (LOC_CD_TO!='"+recAry[1]+"' OR BOLLARD_FROM!="+recAry[2]+" OR BOLLARD_TO!="+recAry[3]+")\n"+
					"AND T.PLAN_SL_NO=1 AND T.PLAN_SL_AMD_NO = (SELECT MAX(IT.PLAN_SL_AMD_NO) FROM  VS_TD_BERTH_PLAN IT WHERE IT.VESSEL_NO=T.VESSEL_NO AND T.PLAN_SL_NO=IT.PLAN_SL_NO )";
			em.createNativeQuery(sqlI).executeUpdate();
		}
		return "Positions Updated";
	}
	
	
	public String updateShiftingPlan(String fromDate, String toDate, String data, UserEBean userInfo){
		
		String vessel_no,plan_srl_no,amnd_srl_no,time_in,time_out,loc_from,loc_to,bol_from,bol_to,created_by; 
		String berth_type,movement_purpose,movement_type_flag,movement_type,status_flag;
		boolean bmFlag = false;
		
		String sqlPD =
				"SELECT T.PLAN_SL_NO,T.PLAN_SL_AMD_NO, TO_CHAR(T.PLAN_TIME_IN,'DD-MM-RRRR HH24:MI') TIME_IN, TO_CHAR(T.PLAN_TIME_OUT,'DD-MM-RRRR HH24:MI') TIME_OUT, T.CREATED_BY FROM VS_TD_BERTH_PLAN T WHERE T.VESSEL_NO=?1 AND T.PLAN_SL_NO = \n"+
				"(SELECT MAX(TI.PLAN_SL_NO) FROM VS_TD_BERTH_PLAN TI WHERE TI.VESSEL_NO=T.VESSEL_NO) \n"+
				"AND T.PLAN_SL_AMD_NO = \n"+
				"(SELECT MAX(TI.PLAN_SL_AMD_NO) FROM VS_TD_BERTH_PLAN TI WHERE TI.VESSEL_NO=T.VESSEL_NO AND TI.PLAN_SL_NO=T.PLAN_SL_NO)";				

		String berth_meeting_no = ModelUtil.getMaxValPK("VS_TH_BERTH_MEETING","BERTH_MEETING_NO","BMT/",10);
		
		
		
		
		Query queryPD = em.createNativeQuery(sqlPD);
		
		String[] ary = data.split("[|]");
		for(int i=0;i<ary.length;i++){
			System.out.println("Data: "+ary[i]);
			String[] subary = ary[i].split("#");
			vessel_no = subary[0];
			time_in = subary[5];
			time_out = subary[6];
			loc_to = subary[2];
			bol_from = subary[3];
			bol_to = subary[4];
			berth_type = "N";
			movement_purpose = "A";
			movement_type_flag = "H";
			status_flag = "S";
			
			queryPD.setParameter(1, subary[0]);
			Object[] rdata = (Object[])queryPD.getResultList().get(0);
			
			if(subary[7].equals("SHIFT")){
				loc_from = subary[1];
				plan_srl_no = ""+(Integer.parseInt(rdata[0].toString())+1);
				amnd_srl_no = "0";
			}
			else{
				loc_from = subary[9];
				plan_srl_no = rdata[0].toString();
				amnd_srl_no = ""+(Integer.parseInt(rdata[1].toString())+1);
				if(time_in==null || time_in.length()==0)time_in =  rdata[2].toString();
				if(time_out==null || time_out.length()==0)time_out =  rdata[3].toString();
			}
			//created_by = rdata[4].toString();
			created_by = userInfo.getCreated_by();
			
			movement_type="S";
			if(loc_from.equals("LOC/65"))movement_type="I";
			if(loc_to.equals("LOC/65"))movement_type="O";
			
			
			BerthPlanningDtlEBean planDtl = new BerthPlanningDtlEBean();
			planDtl.setVessel_no(vessel_no);
			planDtl.setPlan_sl_no(plan_srl_no);
			planDtl.setPlan_sl_amd_no(amnd_srl_no);
			planDtl.setLoc_cd_from(loc_from);
			planDtl.setLoc_cd_to(loc_to);
			planDtl.setBollard_from(bol_from);
			planDtl.setBollard_to(bol_to);
			planDtl.setPlan_time_in_s(time_in);
			planDtl.setPlan_time_out_s(time_out);
			planDtl.setBerth_type_flag(berth_type);
			planDtl.setMovement_purpose_flag(movement_purpose);
			planDtl.setMovement_type_flag(movement_type_flag);
			planDtl.setMovement_type(movement_type);
			planDtl.setStatus_flag(status_flag);
			
			planDtl.setCreated_by(created_by);
			planDtl.setCreated_on(new java.util.Date());
			planDtl.setModified_by(created_by);
			planDtl.setModified_on(new java.util.Date());
			
			if(subary[8].equals("BM")){
				if(!bmFlag){
					BerthMeetingHdrEBean bmHdr = new BerthMeetingHdrEBean();
					bmHdr.setBerth_meeting_no(berth_meeting_no);
					bmHdr.setBerth_meeting_amd_no("0");
					
					Calendar cal = Calendar.getInstance();
					cal.set(Calendar.HOUR_OF_DAY, 0);
					cal.set(Calendar.MINUTE, 0);
					cal.set(Calendar.SECOND, 0);
					cal.set(Calendar.MILLISECOND, 0);
					bmHdr.setBerth_meeting_date(cal.getTime());
					
					bmHdr.setSchedule_date_from_s(fromDate);
					bmHdr.setSchedule_date_to_s(toDate);
					bmHdr.setCreated_by(created_by);
					bmHdr.setCreated_on(new java.util.Date());
					bmHdr.setModified_by(created_by);
					bmHdr.setModified_on(new java.util.Date());
					bmHdr.setDel_flag("N");
					bmHdr.setZone_id(userInfo.getSelectedZoneID());
					
					bmFlag = true;
					em.persist(bmHdr);em.flush();
				}
				BerthMeetingVoyageListDtlEBean bmDtl = new BerthMeetingVoyageListDtlEBean();
				bmDtl.setBerth_meeting_no(berth_meeting_no);
				bmDtl.setBerth_meeting_amd_no("0");
				bmDtl.setVessel_no(vessel_no);
				bmDtl.setPlan_sl_no(plan_srl_no);
				bmDtl.setPlan_sl_amd_no(amnd_srl_no);
				bmDtl.setLoc_cd_from(loc_from);
				bmDtl.setLoc_cd_to(loc_to);
				bmDtl.setBollard_from(bol_from);
				bmDtl.setBollard_to(bol_to);
				bmDtl.setPlan_time_in_s(time_in);
				bmDtl.setPlan_time_out_s(time_out);
				bmDtl.setBerth_type_flag(berth_type);
				bmDtl.setMovement_purpose_flag(movement_purpose);
				bmDtl.setMovement_type_flag(movement_type_flag);
				bmDtl.setMovement_type(movement_type);
				bmDtl.setCreated_by(created_by);
				bmDtl.setCreated_on(new java.util.Date());
				bmDtl.setModified_by(created_by);
				bmDtl.setModified_on(new java.util.Date());
				em.persist(bmDtl);em.flush();
				planDtl.setBerth_meeting_ref(berth_meeting_no);
			}
			em.persist(planDtl);em.flush();
		}
		
		return "Updated Positions";
	}
	
	
	
	@Override
	public String getLOV(String lovName, String param){
		
		StringBuffer rtn = new StringBuffer();
		String[] lovNames = lovName.split(",");
		String[] params = null;
		String sqlBPL = null;
		
		if(param.contains("I"))
			sqlBPL = 
			/* Commented by Soumita for Berthing Program issues */
			/*"SELECT\n" +
			"MOVEMENT_TYPE,\n" + 
			"MOVEMENT_TYPE_DESC, LOC_CD_FROM, MOVEMENT_PURPOSE_FLAG, MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
			"BERTH_TYPE_FLAG, BERTH_TYPE_FLAG_DESC, MOVEMENT_TYPE_FLAG, MOVEMENT_TYPE_FLAG_DESC,\n" + 
			"AIR_FWD_DRAFT_FLAG, STAR_BOARD_PORTSIDE_FLAG, STAR_BOARD_PORTSIDE_FLAG_DESC, PLAN_TIMETEE,\n" + 
			"PLAN_TIME_DESC, LOCATION_CD, VESSEL_NAME, VSL_NO,\n" + 
			"CALL_SIGN, VOYAGE_NUMBER, ASSESSED, REALISED,\n" + 
			"LOA_METER, FROM_BERTH, BERTH_CODE, F,\n" + 
			"T, R, V\n" + 
			"FROM VS_BERTHING_PROGRAM_TR_IWD_VW";*//* Commenting Ends : Soumita */
			
			/* Added by Soumita for Berthing Program issues */
			"SELECT\n" + 
			"MOVEMENT_TYPE,\n" + 
			"cast(trim(MOVEMENT_TYPE_DESC) as varchar2(20)) MOVEMENT_TYPE_DESC, cast(trim(LOC_CD_FROM) as varchar2(20)) LOC_CD_FROM,\n" +  
			"MOVEMENT_PURPOSE_FLAG, cast(trim(MOVEMENT_PURPOSE_FLAG_DESC) as varchar2(20)) MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
			"BERTH_TYPE_FLAG, cast(trim(BERTH_TYPE_FLAG_DESC) as varchar2(20)) BERTH_TYPE_FLAG_DESC,\n" +  
			"MOVEMENT_TYPE_FLAG, cast(trim(MOVEMENT_TYPE_FLAG_DESC) as varchar2(20)) MOVEMENT_TYPE_FLAG_DESC,\n" + 
			"cast(trim(AIR_FWD_DRAFT_FLAG) as varchar2(10)) AIR_FWD_DRAFT_FLAG, STAR_BOARD_PORTSIDE_FLAG,\n" +  
			"cast(trim(STAR_BOARD_PORTSIDE_FLAG_DESC) as varchar2(20)) STAR_BOARD_PORTSIDE_FLAG_DESC,\n" +  
			"PLAN_TIMETEE,cast(trim(PLAN_TIME_DESC) as varchar2(20)) PLAN_TIME_DESC, LOCATION_CD, VESSEL_NAME, VSL_NO,\n" + 
			"CALL_SIGN, VOYAGE_NUMBER, ASSESSED, REALISED,\n" + 
			"LOA_METER, FROM_BERTH, BERTH_CODE, F,\n" + 
			"T, R, V\n" + 
			"FROM VS_BERTHING_PROGRAM_TR_IWD_VW";
		/* Adding Ends : Soumita */
		
		else if(param.contains("S"))
			sqlBPL = 
			/* Commented by Soumita for Berthing Program issues */
			/*"SELECT\n" +
			"MOVEMENT_TYPE,\n" + 
			"MOVEMENT_TYPE_DESC, LOC_CD_FROM, MOVEMENT_PURPOSE_FLAG, MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
			"BERTH_TYPE_FLAG, BERTH_TYPE_FLAG_DESC, MOVEMENT_TYPE_FLAG, MOVEMENT_TYPE_FLAG_DESC,\n" + 
			"AIR_FWD_DRAFT_FLAG, STAR_BOARD_PORTSIDE_FLAG, STAR_BOARD_PORTSIDE_FLAG_DESC, PLAN_TIMETEE,\n" + 
			"PLAN_TIME_DESC, LOCATION_CD, VESSEL_NAME, VSL_NO,\n" + 
			"CALL_SIGN, VOYAGE_NUMBER, ASSESSED, REALISED,\n" + 
			"LOA_METER, FROM_BERTH, BERTH_CODE, F,\n" + 
			"T, R, V\n" + 
			"FROM VS_BERTHING_PROGRAM_TR_SFT_VW";*//* Commenting Ends : Soumita */
			
			/* Added by Soumita for Berthing Program issues */
			"SELECT MOVEMENT_TYPE,\n" + 
			"MOVEMENT_TYPE_DESC, LOC_CD_FROM, MOVEMENT_PURPOSE_FLAG, MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
			"BERTH_TYPE_FLAG, BERTH_TYPE_FLAG_DESC, MOVEMENT_TYPE_FLAG, MOVEMENT_TYPE_FLAG_DESC,\n" + 
			"cast(trim(AIR_FWD_DRAFT_FLAG) as varchar2(10)) AIR_FWD_DRAFT_FLAG, STAR_BOARD_PORTSIDE_FLAG, STAR_BOARD_PORTSIDE_FLAG_DESC,\n" +  
			"cast(trim(PLAN_TIMETEE) as varchar2(10)) PLAN_TIMETEE,PLAN_TIME_DESC,\n" +  
			"cast(trim(LOCATION_CD) as varchar2(20)) LOCATION_CD, VESSEL_NAME, VSL_NO,\n" + 
			"CALL_SIGN, VOYAGE_NUMBER, ASSESSED, REALISED,LOA_METER, FROM_BERTH,\n" +  
			"cast(trim(BERTH_CODE) as varchar2(20)) BERTH_CODE, F,T, R, V\n" + 
			"FROM VS_BERTHING_PROGRAM_TR_SFT_VW";
		/* Adding Ends : Soumita */
		
		else
			/* Commented by Soumita for Berthing Program issues */
			/*sqlBPL = 
				"SELECT\n" +
				"MOVEMENT_TYPE,\n" + 
				"MOVEMENT_TYPE_DESC, LOC_CD_FROM, MOVEMENT_PURPOSE_FLAG, MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
				"BERTH_TYPE_FLAG, BERTH_TYPE_FLAG_DESC, MOVEMENT_TYPE_FLAG, MOVEMENT_TYPE_FLAG_DESC,\n" + 
				"AIR_FWD_DRAFT_FLAG, STAR_BOARD_PORTSIDE_FLAG, STAR_BOARD_PORTSIDE_FLAG_DESC, PLAN_TIMETEE,\n" + 
				"PLAN_TIME_DESC, LOCATION_CD, VESSEL_NAME, VSL_NO,\n" + 
				"CALL_SIGN, VOYAGE_NUMBER, ASSESSED, REALISED,\n" + 
				"LOA_METER, FROM_BERTH, BERTH_CODE, F,\n" + 
				"T, R, V\n" + 
				" FROM VS_BERTHING_PROGRAM_TR_OWD_VW";*/ /* Commenting Ends : Soumita */
			
			/* Added by Soumita for Berthing Program issues */
			sqlBPL = 
			"SELECT\n" +
			"MOVEMENT_TYPE,\n" + 
			"cast(trim(MOVEMENT_TYPE_DESC) as varchar2(20)) MOVEMENT_TYPE_DESC,\n"+
			"LOC_CD_FROM, MOVEMENT_PURPOSE_FLAG,\n"+
			"cast(trim(MOVEMENT_PURPOSE_FLAG_DESC) as varchar2(20)) MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
			"BERTH_TYPE_FLAG, cast(trim(BERTH_TYPE_FLAG_DESC) as varchar2(20)) BERTH_TYPE_FLAG_DESC, MOVEMENT_TYPE_FLAG,\n"+
			"cast(trim(MOVEMENT_TYPE_FLAG_DESC) as varchar2(20)) MOVEMENT_TYPE_FLAG_DESC,\n"+
			"cast(trim(AIR_FWD_DRAFT_FLAG) as varchar2(10)) AIR_FWD_DRAFT_FLAG,\n"+
			"STAR_BOARD_PORTSIDE_FLAG, cast(trim(STAR_BOARD_PORTSIDE_FLAG_DESC) as varchar2(20)) STAR_BOARD_PORTSIDE_FLAG_DESC,\n"+
			"PLAN_TIMETEE, cast(trim(PLAN_TIME_DESC) as varchar2(20)) PLAN_TIME_DESC,\n"+
			"cast(trim(LOCATION_CD) as varchar2(20)) LOCATION_CD, VESSEL_NAME, VSL_NO,\n" + 
			"CALL_SIGN, VOYAGE_NUMBER, ASSESSED, REALISED,\n" + 
			"LOA_METER, FROM_BERTH, cast(trim(BERTH_CODE) as varchar2(20)) BERTH_CODE, F,\n" + 
			"T, R, V\n" + 
			" FROM VS_BERTHING_PROGRAM_TR_OWD_VW";
		/* Adding Ends : Soumita */

		if(param!=null)params = param.split(",");
		 
		
		for(int i=0;i<lovNames.length;i++){
			
			if(lovNames[i].equals("LOCATIONS")){
				rtn.append( getLOVString(em, "SELECT T.LOCATION_CD,T.MAN_LOC_CD,T.LOCATION_NAME FROM VS_MH_LOCMASTER T WHERE T.BERTH_FLAG='Y' and DEL_FLAG = 'N' order by BERTH_ORDER","loc_cd_to,loc_cd_to_desc,location_name",null) );
			}
			if(lovNames[i].equals("VESSEL_NO")){
				rtn.append( getLOVString(em, "SELECT DISTINCT VSL_NO,VESSEL_NAME FROM (\n" + sqlBPL + "\n) order by  VSL_NO desc","vessel_no,vessel_name",params) );
			}
			if(lovNames[i].equals("BERTH_PROGRAM_HDR")){
				rtn.append( getLOVString(em, "SELECT T.MEETING_DATE,MAX(T.MEETING_AMD_NO) FROM VS_TH_BERTH_PROGRAM T WHERE T.MEETING_DATE = TO_DATE(:m_date,'DD-MM-RRRR') GROUP BY MEETING_DATE","bean.schedule_date_from_s,bean.amd_no",params) );
			}
			if(lovNames[i].equals("BERTH_PROGRAM_DTL")){
				
				String cols = 
				"movement_type,movement_type_desc,loc_cd_from,"+
				"movement_purpose_flag,movement_purpose_flag_desc,"+
				"berth_type_flag,berth_type_flag_desc,"+
				"movement_type_flag,movement_type_flag_desc,"+
				"air_fwd_draft_flag,star_board_portside_flag,star_board_portside_flag_desc,"+
				"plan_time,plan_time_desc,loc_cd_to,"+
				"vessel_name,vessel_no,call_sign,voyage_no,assessed,realised,loa_meter,loc_cd_from_desc,loc_cd_to_desc,"+
				"bollard_from,bollard_to,remarks,ref_vessel_no,act_shift";
				
				String sql = 
				"SELECT\n" +
				"D.MOVEMENT_TYPE, DECODE(D.MOVEMENT_TYPE,'I','Inward','S','Shifting','O','Outward') MOVEMENT_TYPE_DESC, D.LOC_CD_FROM,\n" + 
				"D.MOVEMENT_PURPOSE_FLAG, DECODE(D.MOVEMENT_PURPOSE_FLAG,'A','Agent','P','Port') MOVEMENT_PURPOSE_FLAG_DESC,\n" + 
				"D.BERTH_TYPE_FLAG, DECODE(D.BERTH_TYPE_FLAG,'N','Normal','P','Priority','O','Ousting Priority','C','Cancellation') BERTH_TYPE_FLAG_DESC,\n" + 
				"D.MOVEMENT_TYPE_FLAG, DECODE(D.MOVEMENT_TYPE_FLAG,'N','Normal','C','Cold') MOVEMENT_TYPE_FLAG_DESC,\n" + 
				"DECODE(D.AIR_FWD_DRAFT_FLAG,'A','AFT','F','FWD') AIR_FWD_DRAFT_FLAG,\n" + 
				"D.STAR_BOARD_PORTSIDE_FLAG, DECODE(D.STAR_BOARD_PORTSIDE_FLAG,'P','Port side','S','Star board') STAR_BOARD_PORTSIDE_FLAG_DESC,\n" + 
				"TO_CHAR(DECODE(D.MOVEMENT_TYPE,'O',D.PLAN_TIME_OUT,D.PLAN_TIME_IN),'DD-MM-RRRR HH24:MI') PLAN_TIME,\n" + 
				"DECODE(D.MOVEMENT_TYPE,'I','Berthing','S','Secure','O','Vacation') PLAN_TIME_DESC,\n" + 
				"D.LOC_CD_TO,\n" + 
				"V.VESSEL_NAME,V.VESSEL_NO,V.CALL_SIGN,V.VOYAGE_NUMBER,V.ASSESSED,V.REALISED,V.LOA_METER,\n" + 
				"(SELECT E.MAN_LOC_CD  FROM  VS_MH_LOCMASTER E WHERE E.LOCATION_CD = D.LOC_CD_FROM) FROM_BERTH,\n" + 
				"(SELECT E.MAN_LOC_CD  FROM  VS_MH_LOCMASTER E WHERE E.LOCATION_CD = D.LOC_CD_TO)  BERTH_CODE,\n" + 
				"D.BOLLARD_FROM,D.BOLLARD_TO,D.Remarks,D.Ref_Vessel_No, DECODE(A.SHIFTING_SL_NO,NULL,'N','Y') ACT_SHIFT\n" + 
				"FROM VS_TD_BERTH_PROGRAM D, VS_VSINFO_VW V, VS_TD_BERTH_ACTUAL A\n" + 
				"WHERE D.MEETING_DATE = TO_DATE(:m_date,'DD-MM-RRRR')\n" + 
				"AND D.VESSEL_NO=V.VESSEL_NO\n" + 
				"AND D.MEETING_AMD_NO = (SELECT MAX(MEETING_AMD_NO) FROM VS_TD_BERTH_PROGRAM ID WHERE D.MEETING_DATE=ID.MEETING_DATE)\n" + 
				"AND D.VESSEL_NO=A.VESSEL_NO(+) AND D.PLAN_SL_NO=A.SHIFTING_SL_NO(+)\n" + 
				"ORDER BY D.VESSEL_NO,D.PLAN_SL_NO";
				
				
				String rtns = getLOVString(em, sql, cols, params);
				
				if(rtns.length()>20)rtn.append( getLOVString(em, sql, cols, params) );
				else{
					sql = "SELECT * FROM (\n" + sqlBPL + "\n)\n WHERE MOVEMENT_TYPE = :m_type";
					rtn.append( getLOVString(em, sql, cols, params) );
				}
			}
			if(lovNames[i].equals("BERTH_PROGRAM_LIST")){
				String sql = "SELECT * FROM (\n" + sqlBPL + "\n)\n WHERE MOVEMENT_TYPE = :m_type";
				String cols = 
				"movement_type,movement_type_desc,loc_cd_from,"+
				"movement_purpose_flag,movement_purpose_flag_desc,"+
				"berth_type_flag,berth_type_flag_desc,"+
				"movement_type_flag,movement_type_flag_desc,"+
				"air_fwd_draft_flag,star_board_portside_flag,star_board_portside_flag_desc,"+
				"plan_time,plan_time_desc,loc_cd_to,"+
				"vessel_name,vessel_no,call_sign,voyage_no,assessed,realised,loa_meter,loc_cd_from_desc,loc_cd_to_desc,"+
				"bollard_from,bollard_to,remarks,ref_vessel_no";
				rtn.append( getLOVString(em, sql, cols, params) );
			}
			if(i<lovNames.length-1)rtn.append("####");
		}
		return rtn.toString();
	}
	

	
	@SuppressWarnings("unchecked")
	@Override
	public String saveBerthProgram(String json, UserEBean user){
		
		System.out.println(json);
		
		Gson gson = new GsonBuilder().serializeNulls().create();
		Type mapT = new TypeToken<Map<String, Object>>(){}.getType();
		Map<String,Object> map = gson.fromJson(json, mapT);
		List<Map<String,String>> list = (List<Map<String,String>>)map.get("records");
		
		String updSqlD = "UPDATE VS_TD_BERTH_PROGRAM SET DEL_FLAG='Y' WHERE MEETING_DATE=TO_DATE(:meeting_date,'DD-MM-RRRR') AND  MEETING_AMD_NO=(SELECT COUNT(*)-1 FROM VS_TH_BERTH_PROGRAM WHERE MEETING_DATE=TO_DATE(:meeting_date,'DD-MM-RRRR'))";
		Query queryU = em.createNativeQuery(updSqlD);
		queryU.setParameter("meeting_date", map.get("meeting_date"));
		queryU.executeUpdate();
		
		String sqlPlanSlNo = "SELECT NVL((SELECT MAX(PLAN_SL_NO) FROM VS_TD_BERTH_PROGRAM WHERE DEL_FLAG='N' AND VESSEL_NO=:VESSEL_NO AND LOC_CD_TO = :LOC_CD_FROM),0)+1 FROM DUAL";
		Query queryPlanSlNo = em.createNativeQuery(sqlPlanSlNo);
		

		
		String insSqlH = 
		"INSERT INTO VS_TH_BERTH_PROGRAM(MEETING_DATE, MEETING_AMD_NO, CREATED_BY, CREATED_ON, ZONE_ID)\n"+
		"VALUES (TO_DATE(:meeting_date,'DD-MM-RRRR'), (SELECT COUNT(*) FROM VS_TH_BERTH_PROGRAM WHERE MEETING_DATE=TO_DATE(:meeting_date,'DD-MM-RRRR')),:UID,SYSDATE,:ZID)";				
		Query queryH = em.createNativeQuery(insSqlH);
		queryH.setParameter("meeting_date", map.get("meeting_date"));
		queryH.setParameter("UID", user.getUser_id());
		queryH.setParameter("ZID", user.getSelectedZoneID());
		queryH.executeUpdate();
		
		
		String insSqlD =
		"INSERT INTO VS_TD_BERTH_PROGRAM(MEETING_DATE, MEETING_AMD_NO, VESSEL_NO, PLAN_SL_NO, LOA_METER,MOVEMENT_TYPE, LOC_CD_FROM, LOC_CD_TO, AIR_FWD_DRAFT_FLAG,BOLLARD_FROM, BOLLARD_TO, MOVEMENT_PURPOSE_FLAG,BERTH_TYPE_FLAG, MOVEMENT_TYPE_FLAG, REMARKS,PLAN_TIME_IN,PLAN_TIME_OUT," +
		"REF_VESSEL_NO, STAR_BOARD_PORTSIDE_FLAG," +
		"CREATED_BY, CREATED_ON,DEL_FLAG)\n" +
		"VALUES(\n" + 
		"TO_DATE(:meeting_date,'DD-MM-RRRR'),\n" + 
		"(SELECT COUNT(*)-1 FROM VS_TH_BERTH_PROGRAM WHERE MEETING_DATE=TO_DATE(:meeting_date,'DD-MM-RRRR')),\n" + 
		":VESSEL_NO, :PLAN_SL_NO, :LOA_METER,:MOVEMENT_TYPE, :LOC_CD_FROM, :LOC_CD_TO, :AIR_FWD_DRAFT_FLAG,:BOLLARD_FROM, :BOLLARD_TO, :MOVEMENT_PURPOSE_FLAG,:BERTH_TYPE_FLAG, :MOVEMENT_TYPE_FLAG, :REMARKS,TO_DATE(:PLAN_TIME_IN,'DD-MM-RRRR HH24:MI'),TO_DATE(:PLAN_TIME_OUT,'DD-MM-RRRR HH24:MI')," +
		":REF_VESSEL_NO, :STAR_BOARD_PORTSIDE_FLAG, " +
		":CREATED_BY, SYSDATE, 'N'\n" + 
		")";

		Query queryD = em.createNativeQuery(insSqlD);
		
		for(int i=0;i<list.size();i++){
			Map<String,String> rec = list.get(i);
			
			if(rec.get("bollard_from")==null)rec.put("bollard_from","");
			if(rec.get("bollard_to")==null)rec.put("bollard_to","");
			if(rec.get("remarks")==null)rec.put("remarks","");
			if(rec.get("ref_vessel_no")==null)rec.put("ref_vessel_no","");
			if(rec.get("plan_time")==null)rec.put("plan_time","");
			
			String planSlno = "1"; // For Inward Vessel Plan Srl No Always 1 - Mantis Issue 0000028
			if(rec.get("berth_type_flag").equals("C"))planSlno = "0";
			else if(!rec.get("movement_type").equals("I")){
				queryPlanSlNo.setParameter("VESSEL_NO", rec.get("vessel_no"));
				queryPlanSlNo.setParameter("LOC_CD_FROM", rec.get("loc_cd_from"));
				planSlno =  queryPlanSlNo.getResultList().get(0).toString() ;
			}
			
			System.out.println("Plan Srl no: " + planSlno);
			
			queryD.setParameter("meeting_date", map.get("meeting_date"));
			queryD.setParameter("VESSEL_NO", rec.get("vessel_no"));
			queryD.setParameter("PLAN_SL_NO", planSlno);
			
			
			queryD.setParameter("LOA_METER", rec.get("loa_meter"));
			queryD.setParameter("MOVEMENT_TYPE", rec.get("movement_type"));
			queryD.setParameter("LOC_CD_FROM", rec.get("loc_cd_from"));
			queryD.setParameter("LOC_CD_TO", rec.get("loc_cd_to"));
			//queryD.setParameter("AIR_FWD_DRAFT_FLAG", rec.get("air_fwd_draft_flag").charAt(0));
			queryD.setParameter("AIR_FWD_DRAFT_FLAG", "A");

			if(rec.get("movement_type").equals("O")){queryD.setParameter("PLAN_TIME_OUT", rec.get("plan_time"));queryD.setParameter("PLAN_TIME_IN", null);}
			else{queryD.setParameter("PLAN_TIME_OUT", null);queryD.setParameter("PLAN_TIME_IN", rec.get("plan_time"));}
			
			queryD.setParameter("BOLLARD_FROM", rec.get("bollard_from"));
			queryD.setParameter("BOLLARD_TO", rec.get("bollard_to"));

			queryD.setParameter("MOVEMENT_PURPOSE_FLAG", rec.get("movement_purpose_flag"));
			queryD.setParameter("BERTH_TYPE_FLAG", rec.get("berth_type_flag"));
			queryD.setParameter("MOVEMENT_TYPE_FLAG", rec.get("movement_type_flag"));
			queryD.setParameter("REMARKS", rec.get("remarks"));
			queryD.setParameter("REF_VESSEL_NO", rec.get("ref_vessel_no"));
			queryD.setParameter("STAR_BOARD_PORTSIDE_FLAG", rec.get("star_board_portside_flag"));
			
			queryD.setParameter("CREATED_BY",user.getUser_id());
			queryD.executeUpdate();
				
			
			
			
		}
		
		return "Berthing Program Generated Sucessfully";
	}
	
	
	
	
	
	@SuppressWarnings("unchecked")
	private String getLOVString(EntityManager em, String sql, String columns, String[] params){
		
		System.out.println("getLOVString......................Called");
		System.out.println("SQL: \n" + sql + "\n");
		ArrayList<LinkedHashMap<String,Object>> dataList = new ArrayList<LinkedHashMap<String,Object>>();
		String[] cols = columns.split(",");
		Query query = em.createNativeQuery(sql);
		if(params!=null){
			for(int i=0;i<params.length;i+=2){
				if(sql.indexOf(":"+params[i])>0){
					System.out.println("Param: " + params[i] + ", Value: " + params[i+1]);
					query.setParameter(params[i], params[i+1]);
				}
			}
		}
		//ArrayList<Object[]> list = (ArrayList<Object[]>)query.getResultList();
		ArrayList<Object[]> list = (ArrayList<Object[]>) query.getResultList();
		for(int i=0;i<list.size();i++){
			LinkedHashMap<String,Object> map = new LinkedHashMap<String,Object>();
			for(int j=0;j<list.get(i).length;j++){
				map.put(cols[j], list.get(i)[j]);
			}
			dataList.add(map);
		}
		Gson gson = new GsonBuilder().serializeNulls().create();
		return gson.toJson(dataList);
	}
	
	
	
}



