/*********************************************************************
*
* File Name:VSBerthVesselSBean.java
* Date of Creation:		    21-MAY-2012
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
*********************************************************************//*

package model.vessel.transaction.berthManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

//import model.portOperation.application.cancellationOfRotationNo.CHSAE04Payload;

import model.portOperation.master.partyFunctionCode.PartyFunctionCodeEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;


@Stateless
public class VSBerthVesselSBean implements VesselBerthManagementSBeanRemote, VesselBerthManagementSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	*//**
     * Default constructor. 
     *//*
    public VSBerthVesselSBean() {
        // TODO Auto-generated constructor stub
    }
    
    *//*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************//*
	@Override
	public Object add(Object obj)
	{
		// TODO Auto-generated method stub
		
		CancellationOfRotationNoEBean berthVessel = (CancellationOfRotationNoEBean) obj;
		
		try
		{			
			return null;
		} 
		
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
    
    *//*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************//*	
	
	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		CancellationOfRotationNoEBean canOfRotationNo = (CancellationOfRotationNoEBean) obj;
		
		try{			
			
			return null;
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	

	*//*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************//*	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try 
		{	
			return null;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
		
}

	*//*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************//*	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		String[] ob = (String[])obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT c "
						+ " FROM CancellationOfRotationNoEBean c where c.created_by = ?1 and c.chsae04_closure !=?2 "
						+ " ORDER BY c.created_on DESC");
		query.setParameter(1,user);
		query.setParameter(2,"Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	*//*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		05-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************//*	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
			
		 VSBerthVesselEBean berthVesselEBean = new VSBerthVesselEBean();
		 berthVesselEBean = em.find(VSBerthVesselEBean.class,(String) obj);
						
			return berthVesselEBean;
		
	}
	
	*//*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************//*
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM PartyFunctionCodeEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Boolean checkUnique(PartyFunctionCodeEBean bean,String pageName)
	{
		ArrayList<Object> resultList= new ArrayList<Object>();
		if(pageName.equals("add"))
		{
			Query query = em
					.createQuery(" SELECT c FROM PartyFunctionCodeEBean c "
							+ " WHERE c.party_func_qualifier_code=?1 ");
			query.setParameter(1, bean.getParty_func_qualifier_code());
			
			 resultList = (ArrayList<Object>) query.getResultList();
			 if(resultList.size()==0)
					return false;
			
		}
		else if(pageName.equals("edit"))
		{
			return false;
		}
		return true;	
	}

	*//*********************************************************************
	*
	* Method Name:			getBerth
	* Date of Creation:		12-JUN-2012
	* Author Name:			Data Core.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				Get Berth Plan
	*
	********************************************************************//*
	@Override
	public Object getBerth(Object obj) 
	{
		// TODO Auto-generated method stub
		
		VSBerthVesselEBean berthVessel = (VSBerthVesselEBean) obj;
		
		String result=null;
		ResultSet rs1 = null; 
		Connection con = null;
		try {
			con = ModelUtil.getDSConnection();
			Statement st;
			PreparedStatement pstmt = null; 
			
			//Berthing Algo Starts Here
						    
			int flag1=0;
			int i=0;
			int k,maxiteration =0 ,delta=0;
			float margin=5,x2;
			ArrayList <Integer> arrayList =new ArrayList <Integer>();
			 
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

	}

}
*/