<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%@ page import="java.sql.*,java.util.*,model.util.ModelUtil"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<link rel="stylesheet" href="/css/themes/base/jquery.ui.all.css">
<script src="js/jquery-1.7.2.js"></script>
<script src="js/ui/jquery.ui.core.js"></script>
<script src="js/ui/jquery.ui.widget.js"></script>
<script src="js/ui/jquery.ui.mouse.js"></script>
<script src="js/ui/jquery.ui.draggable.js"></script>
<script src="js/ui/jquery.ui.droppable.js"></script>
<link rel="stylesheet" href="demos.css">

<%String p ="";%>
<style>
#draggable,#draggable2 {
	width: 100px;
	height: 100px;
	padding: 0.5em;
	float: left;
	margin: 10px 10px 10px 0;
}

#droppable {
	vertical-align: middle;
	width: 150px;
	height: 150px;
	border-width: thin;
	border-style: dashed;
}

#notDroppable {
	vertical-align: middle;
	width: 150px;
	height: 150px;
}

#notDroppableDiv {
	width: 150px;
	height: 150px;
	float: left;
	margin: 10px;
	background-color: brown;
}
</style>

<script type="text/javascript">
        
        function setValues(dragLeft,draggableEndx,berthNoX){
            //$('startxX').css('startxX', dragLeft);
           
            //alert('New \nOccu Start: '+dragLeft+'  : Occu End: '+draggableEndx);
            var start = document.getElementById('startxX');
            start.value=dragLeft;
            
            var end = document.getElementById('endxX');
            end.value=draggableEndx;
            
            var berth = document.getElementById('berthX');
            berth.value=berthNoX;
       //  document.getElementById('loc_cd_from').value=document.getElementById('berthN').value;
            
            
           // $('startxX').val(dragLeft);
           // $('endxX').val(draggableEndx);
        }
        
    </script>
    
    
    
    
    	<style type="text/css">
		.tooltip {
			border-bottom: 1px dotted #000000; color: #000000; outline: none;
			cursor: help; text-decoration: none;
			position: relative;
			transition-delay:2s;
		}
		.tooltip span {
			margin-left: -999em;
			position: absolute;
		}
		.tooltip:hover span {
			border-radius: 5px 5px; -moz-border-radius: 5px; -webkit-border-radius: 5px; 
			box-shadow: 5px 5px 5px rgba(0, 0, 0, 0.1); -webkit-box-shadow: 5px 5px rgba(0, 0, 0, 0.1); -moz-box-shadow: 5px 5px rgba(0, 0, 0, 0.1);
			font-family: Calibri, Tahoma, Geneva, sans-serif;
			position: absolute; left: 1em; top: 2em; z-index: 99;
			margin-left: 0; width: 250px;
		}
		.tooltip:hover img {
			border: 0; margin: -10px 0 0 -55px;
			float: left; position: absolute;
		}
		.tooltip:hover em {
			font-family: Candara, Tahoma, Geneva, sans-serif; font-size: 1.2em; font-weight: bold;
			display: block; padding: 0.2em 0 0.6em 0;
		}
		.classic { padding: 0.8em 1em; }
		.custom { padding: 0.5em 0.8em 0.8em 2em; }
		* html a:hover { background: transparent; }
		.classic {background: #FFFFAA; border: 1px solid #FFAD33; }
		.critical { background: #FFCCAA; border: 1px solid #FF3334;	}
		.help { background: #9FDAEE; border: 1px solid #2BB0D7;	}
		.info { background: #9FDAEE; border: 1px solid #2BB0D7;	}
		.warning { background: #FFFFAA; border: 1px solid #FFAD33; }
		</style>
   
<STYLE TYPE="text/css">
<!--
#dek {POSITION:absolute;VISIBILITY:hidden;Z-INDEX:200;}
//-->
</STYLE>

<STYLE TYPE="text/css">
a:link { color: red; }
a:visited { color: red; } 
a:hover { color: blue; } 
</STYLE>

<script type="text/javascript">
function copyText()
{
document.getElementById("berthNo").value=document.getElementById("berthX").value;
}
</script>
 
<script type="text/javascript">
function copyText1()
{
	//alert(document.getElementById("berthNo").value);
	//var b =document.getElementById("berthNo").value;
document.getElementById("berthX").value=document.getElementById("berthNo").value;
}
</script>

<script type="text/javascript">
function copyText2()
{
	//alert(document.getElementById("berthNo").value);
	//var b =document.getElementById("berthNo").value;
//document.getElementById("berthX").value=document.getElementById("berthNo").value;
alert('hii');
}
</script>

<script language="javascript" type="text/javascript">
<!--
/****************************************************
     Author: Eric King
     Url: http://redrival.com/eak/index.shtml
     This script is free to use as long as this info is left in
     Featured on Dynamic Drive script library (http://www.dynamicdrive.com)
****************************************************/
var win=null;
function NewWindow(mypage,myname,w,h,scroll,pos){
if(pos=="random"){LeftPosition=(screen.width)?Math.floor(Math.random()*(screen.width-w)):100;TopPosition=(screen.height)?Math.floor(Math.random()*((screen.height-h)-75)):100;}
if(pos=="center"){LeftPosition=(screen.width)?(screen.width-w)/2:100;TopPosition=(screen.height)?(screen.height-h)/2:100;}
else if((pos!="center" && pos!="random") || pos==null){LeftPosition=0;TopPosition=20;}
settings='width='+w+',height='+h+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',location=no,directories=no,status=no,menubar=no,toolbar=no,resizable=no';
win=window.open(mypage,myname,settings);}
// -->
</script>


<script type="text/javascript">
function loadXMLDoc(berthno,vesselNo,startxView,endx,inTime,outTime,status)
{
//	alert('hello');

var xmlhttp;
if (window.XMLHttpRequest)
  {// code for IE7+, Firefox, Chrome, Opera, Safari
  xmlhttp=new XMLHttpRequest();
 // alert('hi');
  }
else
  {// code for IE6, IE5
  xmlhttp=new ActiveXObject("Microsoft.XMLHTTP");
 // alert('hiii');
  }
xmlhttp.onreadystatechange=function()
  {
  if (xmlhttp.readyState==4 && xmlhttp.status==200)
    {
	  //alert('me');
	  var showdata = xmlHttp.responseText; 
	    alert(showdata);
    document.getElementById("notDrop").innerHTML=xmlhttp.responseText;
  
    if(showdata==null)
    	{alert('hellooo');}
    }
  };
/* var myWindow=window.open('','','width=200,height=100');
myWindow.document.write("<p>This is 'myWindow'</p>");
myWindow.blur(); */
 // alert('Location ' + ''+berthno+'Vessel No'+vesselNo+'Start Point'+startxView+'End Point'+endx+'Time In'+inTime+'Time Out'+outTime+'Status'+status);
//alert('hi hi');
xmlhttp.open("POST","<%=request.getContextPath()%>/jsp/vessel/transaction/berthManagement/inform.jsp?vcn="+vesselNo+"&berthX="+berthno+"&startxX="+startxView+"&endxX="+endx+"&etaX="+inTime+"&etdX="+outTime+"&status="+status,false);
xmlhttp.send(null);
}
</script>


    
<%-- <style type="text/css">
.classname {
	-moz-box-shadow:inset -7px 1px 0px -10px #bbdaf7;
	-webkit-box-shadow:inset -7px 1px 0px -10px #bbdaf7;
	box-shadow:inset -7px 1px 0px -10px #bbdaf7;
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #79bbff), color-stop(1, #378de5) );
	background:-moz-linear-gradient( center top, #79bbff 5%, #378de5 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr='#79bbff', endColorstr='#378de5');
	background-color:#79bbff;
	-moz-border-radius:13px;
	-webkit-border-radius:13px;
	border-radius:13px;
	border:1px solid #84bbf3;
	display:inline-block;
	color:#ffffff;
	font-family:Verdana;
	font-size:15px;
	font-weight:bold;
	padding:5px 12px;
	text-decoration:none;
	text-shadow:-1px 3px 0px #528ecc;
}.classname:hover {
	background:-webkit-gradient( linear, left top, left bottom, color-stop(0.05, #378de5), color-stop(1, #79bbff) );
	background:-moz-linear-gradient( center top, #378de5 5%, #79bbff 100% );
	filter:progid:DXImageTransform.Microsoft.gradient(startColorstr='#378de5', endColorstr='#79bbff');
	background-color:#378de5;
}.classname:active {
	position:relative;
	top:1px;
}
/* This imageless css button was generated by CSSButtonGenerator.com */
</style>
 --%>

<style type="text/css">
.classname {
	-moz-box-shadow:inset 0px 1px 0px 0px #bbdaf7;
	-webkit-box-shadow:inset 0px 1px 0px 0px #bbdaf7;
	box-shadow:inset 0px 1px 0px 0px #bbdaf7;
	background-color:#79bbff;
	-moz-border-radius:14px;
	-webkit-border-radius:14px;
	border-radius:14px;
	border:1px solid #84bbf3;
	display:inline-block;
	color:#ffffff;
	font-family:arial;
	font-size:9px;
	font-weight:bold;
	padding:4px 7px;
	text-decoration:none;
	text-shadow:1px 1px 0px #528ecc;
}.classname:hover {
	background-color:#378de5;
}.classname:active {
	position:relative;
	top:1px;
}
/* This imageless css button was generated by CSSButtonGenerator.com */
</style>


    <!-- CSS for table -->
<style type="text/css">
table.hovertable {
	font-family: verdana,arial,sans-serif;
	font-size:11px;
	color:#333333;
	border-width: 1px;
	border-color: #999999;
	border-collapse: collapse;
}
table.hovertable th {
	background-color:#c3dde0;
	border-width: 1px;
	padding: 8px;
	border-style: solid;
	border-color: #a9c6c9;
}
table.hovertable tr {
	background-color:#d4e3e5;
}
table.hovertable td {
	border-width: 1px;
	padding: 8px;
	border-style: solid;
	border-color: #a9c6c9;
}
</style>
    

</head>

<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<h1></h1>


	<%
		///////
		int tr_noX = 0;
		double startxX = 0, endxX = 0;
		String berthN = null, berthX = "";
		String etaX = "", etdX = "", vType = "",initialBerthName="";
		String party_cd="",loc_cd_from="";
		Double draft_fwd_meter=0.0,draft_aft_meter=0.0,air_draft=0.0;
		double draggableWidth = 0;
		double startx = 0, endx = 0;
		int tr_no=0;
		ArrayList<String> arrayList1 = new ArrayList<String>();
		ArrayList<String> arrayList2 = new ArrayList<String>();
	//	HashMap<String, Double>hm = new HashMap<String, Double>();
		///////////////////
		ResultSet rs1 = null, res = null;
		Connection con = null;
		String eta = "", etd = "", vcn = "", calinv_vcn = "", berthno = "";
		String tr_nos = request.getParameter("tr_no");
		if(tr_nos !=null)
		tr_no = Integer.parseInt(tr_nos);
		try {
			con = ModelUtil.getDSConnection();
			Statement st = null;
			st = con.createStatement();
			ResultSet occupiedlist,resultSet;
			
if(tr_nos!=null){
	
	//out.println("<h1>One</h1>");
			 occupiedlist = st
					.executeQuery("select * from VS_T_BERTH_PLAN_ST");
			st = con.createStatement();
			 resultSet = st
					.executeQuery("select * from VS_T_BERTH_PLAN_ST where TRANSACTION_ID="
							+ tr_no + "");
			//out.println(tr_no);
			while (resultSet.next()) {
				eta = resultSet.getString("PLAN_TIME_IN");
				etd = resultSet.getString("PLAN_TIME_OUT");
				berthno = resultSet.getString("LOC_CD_TO");
				startx = resultSet.getDouble("BOLLARD_FROM");
				endx = resultSet.getDouble("BOLLARD_TO");
				calinv_vcn = resultSet.getString("CALINV_VCN");
				vcn = resultSet.getString("VESSEL_NO");
				vType = resultSet.getString("VSL_TYPE_CD");
				tr_noX = resultSet.getInt("TRANSACTION_ID");
				draggableWidth = resultSet.getDouble("BOLLARD_TO")
						- resultSet.getDouble("BOLLARD_FROM");
				party_cd=resultSet.getString("PARTY_CD");
				draft_fwd_meter=resultSet.getDouble("DRAFT_FWD_METER");
				draft_aft_meter=resultSet.getDouble("DRAFT_AFT_METER");
				air_draft=resultSet.getDouble("AIR_DRAFT");
				loc_cd_from=resultSet.getString("LOC_CD_FROM");
				berthN = berthno;//Indra
				etaX = eta;
				etdX = etd;
				startxX = startx;//Indra
				berthX = berthno;
				endxX = endx;
				//out.println(berthN);

			}

			String dd, mm, yyyy, time;
			String substr = eta.substring(0, 19);
			dd = substr.substring(8, 10);
			mm = substr.substring(5, 7);
			yyyy = substr.substring(0, 4);
			time = substr.substring(11, 19);
			eta = dd + "-" + mm + "-" + yyyy + " " + time;
			//System.out.println("eta" + eta);

			substr = etd.substring(0, 19);
			dd = substr.substring(8, 10);
			mm = substr.substring(5, 7);
			yyyy = substr.substring(0, 4);
			time = substr.substring(11, 19);
			etd = dd + "-" + mm + "-" + yyyy + " " + time;
			//System.out.println("eta" + eta);
			
			String deltd="delete  from VS_TD_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
			String delth="delete from VS_TH_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
			String sqls="insert into VS_TD_BERTH_PLAN (VESSEL_NO,PLAN_TIME_IN,PLAN_TIME_OUT,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO,PLAN_SL_NO,CREATED_BY,CREATED_ON,PLAN_SL_AMD_NO,LOC_CD_FROM) values('"+vcn+"',to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),'"+berthno+"',"+startx+","+endx+",1,'Admin',to_date ('11-06-2012 09:58:00','dd/mm/rrrr HH24:MI:SS'),1,'"+loc_cd_from+"')";  
			String sqls0001="insert into VS_TH_BERTH_PLAN (VESSEL_NO,CALINV_VCN,CREATED_BY,CREATED_ON,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT) values ('"+vcn+"','"+calinv_vcn+"','ranjan',to_date ('21-06-2012 11:36:00','dd/mm/rrrr HH24:MI:SS'),'"+vType+"','"+party_cd+"',"+draft_fwd_meter+","+draft_aft_meter+","+air_draft+") ";
			//System.out.println(" sqls"+ sqls);
			//System.out.println("sqls0001"+sqls0001);
			
			
			st.executeUpdate(deltd);	// delete  transaction from 
			st.executeUpdate(delth); 
			st.executeUpdate(sqls0001);	// insert into data base of transaction
			st.executeUpdate(sqls);
	}
else {
	//out.println("<h1>Two</h1>");
    tr_nos=request.getParameter("tr_noX");
	tr_no=Integer.parseInt(tr_nos); 

	 berthno=request.getParameter("berthX");
	//int berth_no=Integer.parseInt(berth_noX);

	String endxs=request.getParameter("endxX");
	endx=Double.parseDouble(endxs);

	String startxs=request.getParameter("startxX");
	startx=Double.parseDouble(startxs);

	 eta=request.getParameter("etaX");
	 etd=request.getParameter("etdX");

	 party_cd=request.getParameter("party_cd");
	String	draft_fwd_meters=request.getParameter("draft_fwd_meter");
	draft_fwd_meter=Double.parseDouble(draft_fwd_meters);
	String	draft_aft_meters=request.getParameter("draft_aft_meter");
	draft_aft_meter=Double.parseDouble(draft_aft_meters);
	String	air_drafts=request.getParameter("air_draft");
	air_draft=Double.parseDouble(air_drafts);
	loc_cd_from=request.getParameter("loc_cd_from");
	 
	 
	 
	/* String dd,mm,yyyy,time;
	 String substr= eta.substring(0, 19);
	 dd=substr.substring(8,10);
	 mm=substr.substring(5,7);
	 yyyy=substr.substring(0,4);
	 time=substr.substring(11,19);
	 eta=dd+"-"+mm+"-"+yyyy+" "+time;
	 
	 substr= etd.substring(0, 19);
	 dd=substr.substring(8,10);
	 mm=substr.substring(5,7);
	 yyyy=substr.substring(0,4);
	 time=substr.substring(11,19);
	 etd=dd+"-"+mm+"-"+yyyy+" "+time;
	 System.out.println("etd"+etd); */

	 
	calinv_vcn=request.getParameter("calinv_vcn");
	 vcn=request.getParameter("vcn");
	 vType=request.getParameter("vType");

	//out.println("Berth No:"+berthno+" :: StartX:"+startx+" :: EndX:"+endx+" :: ETAX:"+eta+" :: ETDX:"+etd+" calinv_vcn:"+calinv_vcn+" :: vcn:"+vcn+" :: vessel Type:"+vType);

	draggableWidth = endx - startx;
	berthN = berthno;//Indra
	etaX = eta;
	etdX = etd;
	startxX = startx;//Indra
	berthX = berthno;
	endxX = endx;
	
	String sq="select * from ((SELECT ha.VESSEL_NO,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"+berthno+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT h.VESSEL_NO,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berthno+"' and (( to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"+eta+" ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"+etd+" ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) ))) where ((BOLLARD_FROM >=  "+startx+"  and BOLLARD_FROM<"+endx+") OR (BOLLARD_TO> "+startx+" and BOLLARD_TO <="+endx+")OR (BOLLARD_FROM <=  "+startx+" and BOLLARD_TO>"+endx+"))";
	System.out.println("sql"+sq);
	resultSet=st.executeQuery(sq);
	if(resultSet.next()&& !(vcn.equals(resultSet.getString("VESSEL_NO")))){
	System.out.println("The Place chosen by you is already filled up"+resultSet.getString("VESSEL_NO"));
	System.out.println();
	%>
	<script type="text/javascript">
	
	alert('The Position chosen by you is already filled up');

	</script>
	<%}
	else{
		
	String deltd="delete  from VS_TD_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
	String delth="delete from VS_TH_BERTH_PLAN where VESSEL_NO='"+vcn+"'";
	//String sqls="insert into VS_TD_BERTH_PLAN (VESSEL_NO,PLAN_TIME_IN,PLAN_TIME_OUT,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO,PLAN_SL_NO,CREATED_BY,CREATED_ON,PLAN_SL_AMD_NO) values('"+vcn+"',to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),'"+berthno+"',"+startx+","+endx+",1,'Admin',to_date ('11-06-2012 09:58:00','dd/mm/rrrr HH24:MI:SS'),1)";  
	//String sqls0001="insert into VS_TH_BERTH_PLAN (VESSEL_NO,CALINV_VCN,CREATED_BY,CREATED_ON,VSL_TYPE_CD) values ('"+vcn+"','"+calinv_vcn+"','ranjan',to_date ('21-06-2012 11:36:00','dd/mm/rrrr HH24:MI:SS'),'"+vType+"') ";
  	String sqls="insert into VS_TD_BERTH_PLAN (VESSEL_NO,PLAN_TIME_IN,PLAN_TIME_OUT,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO,PLAN_SL_NO,CREATED_BY,CREATED_ON,PLAN_SL_AMD_NO,LOC_CD_FROM) values('"+vcn+"',to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),'"+berthno+"',"+startx+","+endx+",1,'Admin',to_date ('11-06-2012 09:58:00','dd/mm/rrrr HH24:MI:SS'),1,'"+loc_cd_from+"')";  
	String sqls0001="insert into VS_TH_BERTH_PLAN (VESSEL_NO,CALINV_VCN,CREATED_BY,CREATED_ON,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT) values ('"+vcn+"','"+calinv_vcn+"','ranjan',to_date ('21-06-2012 11:36:00','dd/mm/rrrr HH24:MI:SS'),'"+vType+"','"+party_cd+"',"+draft_fwd_meter+","+draft_aft_meter+","+air_draft+") ";
			
	//System.out.println("sqls0001"+sqls0001);
	st.executeUpdate(deltd);	// delete  transaction from 
	st.executeUpdate(delth); 
	st.executeUpdate(sqls0001);	// insert into data base of transaction
	st.executeUpdate(sqls);
	String sql006="delete from VS_T_BERTH_PLAN_ST ";
	st.executeUpdate(sql006);
	String sql9="insert into VS_T_BERTH_PLAN_ST  (TRANSACTION_ID,CALINV_VCN,VESSEL_NO,LOC_CD_TO,PLAN_TIME_OUT,PLAN_TIME_IN,BOLLARD_FROM,BOLLARD_TO,VSL_TYPE_CD,PARTY_CD,DRAFT_FWD_METER,DRAFT_AFT_METER,AIR_DRAFT,LOC_CD_FROM) values(0,'"+calinv_vcn+"','"+vcn+"','"+berthno+"',to_date ('"+etd+"','dd/mm/rrrr HH24:MI:SS'),to_date ('"+eta+"','dd/mm/rrrr HH24:MI:SS'),"+startx+","+endx+",'"+vType+"','"+party_cd+"',"+draft_fwd_meter+","+draft_aft_meter+","+air_draft+",'"+loc_cd_from+"')";
	//System.out.println("Update"+sql9);
	st.executeUpdate(sql9);
	}

}	





   //insert into VS_TD_BERTH_PLAN (VESSEL_NO,LOC_CD_TO,PLAN_TIME_IN,PLAN_TIME_OUT,BOLLARD_FROM,BOLLARD_TO) values('VSNO/00001','LOC/5',to_date ('22-05-2012 08:12:00','dd/mm/rrrr HH24:MI:SS'),to_date ('12-05-2012 08:12:00','dd/mm/rrrr HH24:MI:SS'),0,33)
			/* String sqls = "insert into VS_TD_BERTH_PLAN (VESSEL_NO,PLAN_TIME_IN,PLAN_TIME_OUT,LOC_CD_TO,BOLLARD_FROM,BOLLARD_TO,PLAN_SL_NO,CREATED_BY,CREATED_ON,PLAN_SL_AMD_NO) values('"
					+ vcn
					+ "',to_date ('"
					+ eta
					+ "','dd/mm/rrrr HH24:MI:SS'),to_date ('"
					+ etd
					+ "','dd/mm/rrrr HH24:MI:SS'),'"
					+ berthno
					+ "',"
					+ startx
					+ ","
					+ endx
					+ ",1,'ranjan',to_date ('11-06-2012 09:58:00','dd/mm/rrrr HH24:MI:SS'),1)"; */
			// out.println("<br/>");
			//out.println(sqls);

			/* String sqls0001 = "insert into VS_TH_BERTH_PLAN (VESSEL_NO,CALINV_VCN,CREATED_BY,CREATED_ON,VSL_TYPE_CD) values ('"
					+ vcn
					+ "','"
					+ calinv_vcn
					+ "','ranjan',to_date ('21-06-2012 11:36:00','dd/mm/rrrr HH24:MI:SS'),'"
					+ vType + "') "; */
			/* out.println("<br/>");
			out.println(sqls0001) ;*/
			/* st.executeUpdate(sqls0001);	// insert into data base of transaction
			st.executeUpdate(sqls); */
			// resultSet.close();
			//=======================
			int i;
			
			resultSet = st
					.executeQuery("select  to_number(substr(LOCATION_CD,5,6) ) a,LOCATION_CD,LOCATION_NAME  from VS_MH_LOCMASTER where BERTH_FLAG = 'Y' order by a");

			while (resultSet.next()) {
				arrayList1.add(resultSet.getString("LOCATION_CD"));
				if(berthno.equals(resultSet.getString("LOCATION_CD")))
						initialBerthName=resultSet.getString("LOCATION_NAME");
				arrayList2.add(resultSet.getString("LOCATION_NAME"));
			//	hm.put(resultSet.getString("LOCATION_NAME"),resultSet.getDouble("MAX_LOC_LENGTH"));
			}
			resultSet.close();
			// totalBerth=resultSet.getInt(1);
			//out.println(totalBerth);
		/*	out.println("<h1><U>Berth Wise Status</U></h1>");
			for (int k = 0; k < arrayList1.size(); k++) {
				String berth = (String) (arrayList1.get(k));
				out.println("<br/>");
				out.println("<br/>");
				occupiedlist = st
						.executeQuery("SELECT * FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"
								+ berth + "'");
				//  out.println("SELECT * FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"'");

				if (occupiedlist.next()) {
					out.println("<h3><U>Berth Number " + berth
							+ "</U></h3>");
					out.println("<table border='1'>");
					out.println("<tr><th>BERTH NO</th><th>VESSEL NO</th><th>VESSEL TYPE</th><th>PLAN TIME IN</th><th>PLAN TIME OUT</th><th>BOLLARD_FROM</th><th>BOLLARD_TO</th></tr>");

					String etatmp = occupiedlist.getString("PLAN_TIME_IN");
					if (etatmp != null) {
						substr = etatmp.substring(0, 19);
						dd = substr.substring(8, 10);
						mm = substr.substring(5, 7);
						yyyy = substr.substring(0, 4);
						time = substr.substring(11, 19);
						etatmp = dd + "-" + mm + "-" + yyyy + " " + time;
						System.out.println("etatmp" + etatmp);
					}

					String etdtmp = occupiedlist.getString("PLAN_TIME_OUT");
					if (etdtmp != null) {
						substr = etdtmp.substring(0, 19);
						dd = substr.substring(8, 10);
						mm = substr.substring(5, 7);
						yyyy = substr.substring(0, 4);
						time = substr.substring(11, 19);
						etdtmp = dd + "-" + mm + "-" + yyyy + " " + time;
						System.out.println("etdtmp" + etdtmp);
					}
					//	  occupiedlist =st.executeQuery("SELECT * FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"+berth+"'");
					do {

						if ((eta.equals(etatmp))
								&& (etd.equals(etdtmp))
								&& (berthno.equals((occupiedlist
										.getString("LOC_CD_TO"))))
								&& (startx == (occupiedlist
										.getDouble("BOLLARD_FROM")))
								&& (endx == (occupiedlist
										.getDouble("BOLLARD_TO")))
								&& (calinv_vcn.equals(occupiedlist
										.getString("CALINV_VCN")))
								&& (vcn.equals(occupiedlist
										.getString("VESSEL_NO")) && vType
										.equals(occupiedlist
												.getString("VSL_TYPE_CD")))) {
							//out.println("hello"); 
							out.println("<tr style='background-color:red;color:white;'>");
							/*  berthN=berth;//Indra
							 etaX=eta;
							 etdX=etd;
							 startxX = (int)(occupiedlist.getDouble("BOLLARD_FROM"));//Indra
							 berthX=occupiedlist.getString("LOC_CD_TO");
							 endxX=(int)(occupiedlist.getDouble("BOLLARD_TO")); */
/*
						}

						else
							out.println("<tr>");

						out.println("<td>");
						out.println(occupiedlist.getString("LOC_CD_TO"));
						out.println("</td>");
						out.println("<td>");
						out.println(occupiedlist.getString("VESSEL_NO"));
						out.println("</td>");
						out.println("<td>");
						out.println(occupiedlist.getString("VSL_TYPE_CD"));
						out.println("</td>");
						out.println("<td>");
						out.println(occupiedlist.getString("PLAN_TIME_IN"));
						out.println("</td>");
						out.println("<td>");
						out.println(occupiedlist.getString("PLAN_TIME_OUT"));
						out.println("</td>");
						out.println("<td>");
						out.println(occupiedlist.getString("BOLLARD_FROM"));
						out.println("</td>");
						out.println("<td>");
						out.println(occupiedlist.getString("BOLLARD_TO"));
						out.println("</td>");

						out.println("</tr>");
					} while (occupiedlist.next());
					out.println("</table >");
				} else
					out.println("<h3><U>Berth " + berth
							+ " is empty </U></h3>");
			}

			//=========================
			occupiedlist.close();*/
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
  %>


	<!-- <form name="update" action="updateTransaction.jsp"> -->
	<s:form action="VesselBerthViewAction" method="POST">
		<s:hidden name="task" value="update" />
       <input type="hidden" id="tr_noX" value="<%=tr_noX%>" name="tr_noX" />

		<input type="hidden" id="startxX" value="<%=startxX%>" name="startxX" />

		<input type="hidden" id="endxX" value="<%=endxX%>" name="endxX" />

		<input type="hidden" id="etaX" value="<%=etaX%>" name="etaX" />
		<input type="hidden" id="etdX" value="<%=etdX%>" name="etdX" />
		<input type="hidden" id="berthX" value="<%=berthX%>" name="berthX" />
		<input type="hidden" id="calinv_vcn" value="<%=calinv_vcn%>"
			name="calinv_vcn" />
		<input type="hidden" id="vcn" value="<%=vcn%>" name="vcn" />
		<input type="hidden" id="vType" value="<%=vType%>" name="vType" />
		
		
		<%-- <input type="hidden" id="berthN" value="<%=berthN%>" name="berthN" /> --%>
		<input type="hidden" id="party_cd" value="<%=party_cd%>" name="party_cd" />
		<input type="hidden" id="loc_cd_from" value="<%=loc_cd_from%>" name="loc_cd_from" />
		<input type="hidden" id="draft_fwd_meter" value="<%=draft_fwd_meter%>" name="draft_fwd_meter" />
		<input type="hidden" id="draft_aft_meter" value="<%=draft_aft_meter%>" name="draft_aft_meter" />
		<input type="hidden" id="air_draft" value="<%=air_draft%>" name="air_draft" />
		
		
		<!-- <input type="submit" name="change" id="change" value="Submit Change" /> -->
		<!-- 	< a href="javascript:window.opener='x';window.close();">Close< /a> -->
  <!-- <table>			
	 <tr>
	    <th>UPDATE CHANGES</th>  
	   </tr>
	   <tr onmouseover="this.style.backgroundColor='#56A5EC';" onmouseout="this.style.backgroundColor='#d4e3e5';" align="center">	
		
		 <td> <input type="submit" name="change" id="change" value="Update" class="classname"/>  </td>
	
	    </tr>
  </table>	
	 -->
		<!-- UPDATE CHANGES -->
	<!-- 	<div align="center"> -->
	<!-- <legend></legend> -->
	<!-- <div align="left">
	<fieldset style="text-align:left;width:320px;padding: 0em;border:2px solid green;  ">
	<table align="left">
	<tr>
	<td> -->
	<div id="draggable"	style="left:<%=startxX%> ;background : url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat ; background-size: <%=draggableWidth%>px 15px; z-index: 1; width: <%=draggableWidth%>px; margin-left: 0px; position:absolute; height:15px;">
	</div>
	<%-- </td>
	<td>
	<img src="<%=request.getContextPath()%>/image/blue-arrow1.png" height="15" width="100"  /><strong><font color=#157DEC>ACTUAL BERTHING</font></strong>
	</td> 
	</tr>
	</table>
	</fieldset>
	</div> --%>
	
	<div align="center">
	<!-- <fieldset style="text-align:left;width:320px;padding: 0em;border:2px solid green;  " > -->
   <fieldset style="text-align:left;width:480px;padding: 0em;border:2px solid green;  " >
	<table align="left" cellpadding="5">
	<tr>
	<td>
	<div style='width:15px; height:15px; background-color:brown;margin-left: 30px;margin-right: 15px;'>
	</div>
	</td>
	<td>
	<img src="<%=request.getContextPath()%>/image/blue-arrow1.png" height="10" width="50"  /><strong><font color=#157DEC size=-2>PLANNED VESSELS</font></strong>
	</td>
	<td>
	<div style='width:15px; height:15px; background-color:yellow;margin-left: 30px;margin-right: 15px;'>
	</div>
	</td>
	<td>
	<img src="<%=request.getContextPath()%>/image/blue-arrow1.png" height="10" width="50"  /> <strong><font color=#157DEC size=-2>PLANNING VESSELS</font></strong>
	</td>
	</tr>
	<tr>
	<td>
	<%--  <div  style=" background : url(<%=request.getContextPath()%>/image/ship_icon.png);   margin-left: 2px; position: absolute;">
	</div> --%>
	<img src="<%=request.getContextPath()%>/image/ship_icon.png" height="15" width="50" align="right"/>
	</td>
	<td>
	<img src="<%=request.getContextPath()%>/image/blue-arrow1.png" height="10" width="50" /><strong><font color=#157DEC size=-2>ACTUAL BERTHING</font></strong>
	</td>
	<td>
	<img src="<%=request.getContextPath()%>/image/ship.jpg" height="15" width="50"  align="right"/>
	</td>
	<td>
	<img src="<%=request.getContextPath()%>/image/blue-arrow1.png" height="10" width="50" /><strong><font color=#157DEC size=-2>MAGIC SHIP</font></strong>
	</td>
	</tr>
	</table>
	</fieldset>
</div>


		<input type="submit" name="change" id="change" value="Update" class="classname" />
		<h3><U><font color=#357EC7>Berth Wise Status</font></U></h3>
		
<!-- 		</div> -->
		
		<!--  calinv_vcn=resultSet.getString("CALINV_VCN");
        vcn=resultSet.getString("VESSEL_NO");
        vType=resultSet.getString("VSL_TYPE_CD"); -->
        
        
        
		<%
			Statement stView, st001;
				float newStartX = 0, newEndX = 0;
				// conView=CreateConnection.getCon();
				// String eta=null ,etd=null;
				int berthnoView = 0;
				double startxView = 0, endxView = 0, startPos = 0, endPos = 0, divWidth = 0, berthLength = 0, greenLength = 0, greenStart = 0, greenEnd = 0;
		%>


	<!-- 	<p>&nbsp;</p> -->
		<%
			int totalBerthView, iView, flag = 0, j;
				double preEndx = 0;

				try {
					con = ModelUtil.getDSConnection();
					Statement st = null,st1=null;
					st = con.createStatement();
					st1 = con.createStatement();
					ResultSet resultSet;
					ArrayList<String> arrayList = new ArrayList<String>();
					resultSet = st
							.executeQuery("select LOCATION_CD from VS_MH_LOCMASTER  where BERTH_FLAG = 'Y' ");
					//out.println("s1"+"select LOCATION_CD from VS_MH_LOCMASTER");
					while (resultSet.next()) {
						arrayList.add(resultSet.getString(1));
						//out.println(/* "LOCATION_CD" +*/resultSet.getString(1));
					}
					// resultSet.close();
						for (int k = 0, i = 1; k < arrayList.size(); k++, i++, flag = 0) {
						String berth = (String) (arrayList.get(k));
						//System.out.println("arrayList.get("+k+")"+berth);
						}
					/* out.println("<br/><h3><U>Berth Wise Status</U></h3> "); */
					
					//out.print("<div style=' overflow-x:scroll; overflow-y:scroll; position:relative;'>"); //width:90%;
					out.print("<table>");
					for (int k = 0, i = 1; k < arrayList.size(); k++, i++, flag = 0) {
						String berth = (String) (arrayList.get(k));
						ResultSet rsBerthLength = null;
						ResultSet resultSetView = null;
						ResultSet resultSetBname= null;
						String berthName="";
						double length = 0.0;
						
						String bName=" select LOCATION_NAME from VS_MH_LOCMASTER where LOCATION_CD ='"+berth+"'";
						
						resultSetBname=st.executeQuery(bName);
						if(resultSetBname.next()){
							berthName=resultSetBname.getString("LOCATION_NAME");
						}
						//System.out.print("Berth Name"+bName+"   "+berthName);
						resultSetBname.close();
						
						rsBerthLength = st
								.executeQuery("SELECT MAX_LOC_LENGTH FROM VS_MH_LOCMASTER  where LOCATION_CD='"
										+ berth + "'");
						if (rsBerthLength.next())
							berthLength = rsBerthLength
									.getDouble("MAX_LOC_LENGTH");
						rsBerthLength.close();
						String sq = "(SELECT da.VESSEL_NO as VESSEL_NO,LOC_CD_TO,ACTUAL_TIME_IN as PLAN_TIME_IN,ACTUAL_TIME_OUT as PLAN_TIME_OUT,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_ACTUAL  ha,VS_TD_BERTH_ACTUAL  da where ha.VESSEL_NO = da.VESSEL_NO and da.LOC_CD_TO ='"
								+ berth
								+ "' and (( to_date ('"
								+ eta
								+ "','dd/mm/rrrr HH24:MI:SS')  between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or (to_date ('"
								+ etd
								+ "','dd/mm/rrrr HH24:MI:SS')between da.ACTUAL_TIME_IN  and da.ACTUAL_TIME_OUT) or(to_date ('"
								+ eta
								+ "','dd/mm/rrrr HH24:MI:SS') <= da.ACTUAL_TIME_IN  and to_date ('"
								+ etd
								+ "','dd/mm/rrrr HH24:MI:SS')>=da.ACTUAL_TIME_OUT) )) union (SELECT d.VESSEL_NO as VESSEL_NO,LOC_CD_TO,PLAN_TIME_IN,PLAN_TIME_OUT,BOLLARD_FROM,BOLLARD_TO FROM VS_TH_BERTH_PLAN  h,VS_TD_BERTH_PLAN  d where h.VESSEL_NO = d.VESSEL_NO and d.LOC_CD_TO ='"
								+ berth
								+ "' and (( to_date ('"
								+ eta
								+ "','dd/mm/rrrr HH24:MI:SS')  between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or (to_date ('"
								+ etd
								+ "','dd/mm/rrrr HH24:MI:SS')between d.PLAN_TIME_IN  and d.PLAN_TIME_OUT) or(to_date ('"
								+ eta
								+ " ','dd/mm/rrrr HH24:MI:SS') <= d.PLAN_TIME_IN  and to_date ('"
								+ etd
								+ " ','dd/mm/rrrr HH24:MI:SS')>=d.PLAN_TIME_OUT) )) order by BOLLARD_FROM";
						System.out.print("sq"+sq);
						st001 = con.createStatement();
						resultSetView = st001.executeQuery(sq);
						out.print("<tr>");		
						out.print("<td>");
						out.print("<strong><font color=#157DEC>"+berthName+"</font></strong>");
						out.print("</td>");
						out.print("<td>");
						out.println("<div style='width:" + berthLength+ "px; height:15px; background-color:yellow;'>");
					
						j = 0;
						int rowcount = 0;
						if (resultSetView.next()) {
							rowcount++;
						}
						if (rowcount == 0) {
							out.println("<div id='droppable"
									+ i
									+ ""
									+ j
									+ "' style='width:"
									+ berthLength
									+ "px; height:15px;  margin-left: 0px; background-color:#56A5EC; position:absolute;'></div>");
							
						}
		%>

		<script>
	$(function() {
		$( "#draggable" ).draggable({ revert: "invalid" });

                $( "#droppable<%=i%><%=j%>" ).droppable({
			activeClass: "ui-state-hover",
			hoverClass: "ui-state-active",
                        tolerance: "intersect",
			drop: function( event, ui ) {
			//	$( this ) // indra 
				$(ui.draggable).appendTo($(this))
				.css({position:'static',  top:'-10px'})
				.draggable('option', 'disabled', false)
				.css({position:'relative'}); 
				var pos = $( "#droppable<%=i%><%=j%>" ).position();
				
				var topPos = pos.top;
				var leftPos = pos.left;
				// leftPos = leftPos-5;
var dragTop = $( "#draggable" ).position().top;
var dragLeft = $( "#draggable" ).position().left + <%=length%>;
var dragLeft1 = $( "#draggable" ).position().left ;
var draggableWidth = $( "#draggable" ).width();
var draggableEndx = dragLeft+draggableWidth;
var berthNoX='<%=berth%>';
if(dragLeft<5 || (dragLeft + draggableWidth)> <%= berthLength%>){
	alert('You cant drop here'+dragLeft1);
	}
else {  
$(setValues(dragLeft, draggableEndx, berthNoX));
}
<%-- alert('POS 2  Berth No :  '+'<%=berth%>'+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx);  --%>
alert('Berth Name :  '+'<%=berthName%>'+ '  Bollard From: '+dragLeft+'  : Bollard To: '+draggableEndx);
			}
		});        
	});
        
	</script>

		<%
			if (berthN.equals(berth)) {
							//System.out.println("berthN" + berthN);
							//System.out.println("startxView" + startxView);
							//System.out.println("startxX" + startxX);
		%>
		<%-- <div id="draggable"
			style="left:<%=startxX%> ;background : url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat ; background-size: <%=draggableWidth%>px 15px; z-index: 1; width: <%=draggableWidth%>px; position: absolute; height:15px;">
		</div>  --%><!-- url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat -->
		<%
			}
					//	resultSetView.close();
						resultSetView = st001.executeQuery(sq);
						//System.out.println("berth " + berth);
						 length = 0.0;
						startxView=0;preEndx=0;
						String status=""; 
						while (resultSetView.next()) {
							j++;
							berthno = resultSetView.getString("LOC_CD_TO");
							startxView = resultSetView
									.getDouble("BOLLARD_FROM");
							endx = resultSetView.getDouble("BOLLARD_TO");
							String vesselNo=resultSetView.getString("VESSEL_NO");
							divWidth = endx - startxView;
							String inTime=resultSetView.getString("PLAN_TIME_IN");
							String substr= inTime.substring(0, 19);
							String  dd=substr.substring(8,10);
							String  mm=substr.substring(5,7);
							String  yyyy=substr.substring(0,4);
							String  time=substr.substring(11,19);
							inTime=dd+"-"+mm+"-"+yyyy+" "+time;
							//System.out.println("inTime"+inTime);
							
						    String outTime=resultSetView.getString("PLAN_TIME_OUT");
						    substr= outTime.substring(0, 19);
							dd=substr.substring(8,10);
							mm=substr.substring(5,7);
							yyyy=substr.substring(0,4);
							time=substr.substring(11,19);
							outTime=dd+"-"+mm+"-"+yyyy+" "+time;
							////
						 String vname="select VESSEL_NAME from  VS_VSINFO_VW  where  VESSEL_NO = '"+vesselNo+"'";
						// System.out.println("vname"+vname);
						 ResultSet vresult=st.executeQuery(vname);
						 String vesselName="";
						 if(vresult.next()){
						  vesselName=vresult.getString("VESSEL_NAME");	
						 }
						 /* vresult.close(); */
						// System.out.println("vname"+ vesselName);
						 String fq ="select * from VS_TD_BERTH_PLAN  where VESSEL_NO='"+vesselNo+"'and PLAN_TIME_IN= to_date ('"	+ inTime+ "','dd/mm/rrrr HH24:MI:SS') and PLAN_TIME_OUT=to_date ('"	+ outTime+ "','dd/mm/rrrr HH24:MI:SS') and LOC_CD_TO='"+berth+"' and BOLLARD_FROM="+startxView+" and BOLLARD_TO="+endx+"";
						//  System.out.println(fq);
						 // String fbq ="select * from VS_TD_BERTH_ACTUAL  where VESSEL_NO='"+vcn+"' and ACTUAL_TIME_IN= to_date ('"	+ eta+ "','dd/mm/rrrr HH24:MI:SS') and ACTUAL_TIME_OUT=to_date ('"	+ eta+ "','dd/mm/rrrr HH24:MI:SS') and LOC_CD_TO='"+berthno+"' and BOLLARD_FROM='"+startxX+"'and BOLLARD_TO='"+endxX+"'";
						  String fbq ="select * from VS_TD_BERTH_ACTUAL where VESSEL_NO='"+vesselNo+"' and ACTUAL_TIME_IN= to_date ('"	+ inTime+ "','dd/mm/rrrr HH24:MI:SS') and ACTUAL_TIME_OUT=to_date ('"	+ outTime+ "','dd/mm/rrrr HH24:MI:SS') and LOC_CD_TO='"+berth+"' and BOLLARD_FROM="+startxView+" and BOLLARD_TO="+endx+""; 
						// System.out.println(fbq);
						 ResultSet resultSetActual = st.executeQuery(fbq);
						 ResultSet resultSetPlan = st1.executeQuery(fq);
						 
							if( resultSetActual.next() )
							{
								status="Occupied";
							//System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ACTUAL @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
							}
					
								if( resultSetPlan.next() )
								{
									status="Planned";
									//System.out.println("###############################################PLAN######################################################");
								}
								
								resultSetActual.close();
								resultSetPlan.close();
												//////
							//System.out.println(" startxView=" + startxView+ " endx=" + endx + " divWidth="	+ divWidth);
							if (flag == 0 && startxView > 0) {
								greenLength = startxView;
								greenStart = 0;
							//	System.out.println("Green 0 to " + startxView);
								//System.out.println("length" + length);
								out.println("<div id='droppable"
										+ i
										+ ""
										+ j
										+ "' style='width:"
										+ startxView
										+ "px; height:15px; margin-left: 0px; background-color:#56A5EC; position:absolute;'>");
								out.println("</div>");
								
								/* ============================================ */
								%>		
												<script>
						                function gallerySnap(droppedOn, droppedElement) {     $(droppedOn).html('<div class="drop_styles">'+$(droppedElement).html()+'</div>' );     $(droppedElement).remove(); }              
							$(function() {
								$( "#draggable" ).draggable({ revert: "invalid" });

						                $( "#droppable<%=i%><%=j%>" ).droppable({
									activeClass: "ui-state-hover",
									hoverClass: "ui-state-active",
						                        tolerance: "intersect",
									drop: function( event, ui ) {
										$(ui.draggable).appendTo($(this))
										.css({position:'static',  top:'-10px'})
										.draggable('option', 'disabled', false)
										.css({position:'relative'}); 
										var pos = $( "#droppable<%=i%><%=j%>" ).position();
										var topPos = pos.top;
										var leftPos = pos.left;
										 leftPos = leftPos-5;
										
						var dragTop = $( "#draggable" ).position().top;
						<%-- var dragLeft = $( "#draggable" ).position().left+<%=startxX%>;
						//var dragLeft = $( "#draggable" ).position().left + <%=preEndx%> ;
						//var dragLeft = $( "#draggable" ).position().left ; --%>
						var dragLeft = $( "#draggable" ).position().left + <%=preEndx%> ;
						var draggableWidth = $( "#draggable" ).width();
						var draggableEndx = dragLeft+draggableWidth;
					     var dragLeft1 = $( "#draggable" ).position().left;
						     var berthNoX='<%=berth%>';
						     
						     /* if(dragLeft1<0){
						    	 alert('2 you cant drop here ');
						     }
						     else {  */
						     if(dragLeft<5 || (dragLeft + draggableWidth)> <%=berthLength%>){
						    		alert('You cant drop here');
						    		}
						    	else {  
						    	$(setValues(dragLeft, draggableEndx, berthNoX));
						    	}
						    // }
						   <%--  alert('POS 2  length :  '+'<%=length%>'+ '  green start : '+'<%=preEndx%>'+'  :dragLeft: '+dragLeft1);
						alert('POS 2  Berth No :  '+'<%=berth%>'+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx); --%>
						     alert('2 Berth Name :  '+'<%=berthName%>'+ '  Bollard From: '+dragLeft+'  : Bollard To: '+draggableEndx);
									}
							});        
							});
						        
							</script>

										
										<!-- ============================================= -->
								<%
								
								length = +startxView;
							//	System.out.println("length" + length);
								// greenEnd=startx;
								preEndx = endx;
								flag = 1;
							} else if ((startxView - preEndx) > 0 ) {
								//System.out.println("Green mid" + preEndx + " to"+ startxView);

								greenStart = preEndx;
								greenEnd = startxView;
								greenLength = (startxView - preEndx);
								out.println("<div id='droppable"
										+ i
										+ ""
										+ j
										+ "' style='width:"
										+ (startxView - preEndx)
										+ "px; height:15px; margin-left: "
										+ length
										+ "px; background-color:#56A5EC; position:absolute;'>");
								out.println("</div>");
								/* ============================================ */
						%>		
										<script>
				                function gallerySnap(droppedOn, droppedElement) {     $(droppedOn).html('<div class="drop_styles">'+$(droppedElement).html()+'</div>' );     $(droppedElement).remove(); }              
					$(function() {
						$( "#draggable" ).draggable({ revert: "invalid" });

				                $( "#droppable<%=i%><%=j%>" ).droppable({
							activeClass: "ui-state-hover",
							hoverClass: "ui-state-active",
				                        tolerance: "intersect",
							drop: function( event, ui ) {
								$(ui.draggable).appendTo($(this))
								.css({position:'static',  top:'-10px'})
								.draggable('option', 'disabled', false)
								.css({position:'relative'}); 
								var pos = $( "#droppable<%=i%><%=j%>" ).position();
								var topPos = pos.top;
								var leftPos = pos.left;
								 leftPos = leftPos-5;
								
				var dragTop = $( "#draggable" ).position().top;
				<%-- var dragLeft = $( "#draggable" ).position().left+<%=startxX%>;
				//var dragLeft = $( "#draggable" ).position().left + <%=preEndx%> ;
				//var dragLeft = $( "#draggable" ).position().left ; --%>
				var dragLeft = $( "#draggable" ).position().left + <%=preEndx%> ;
				var draggableWidth = $( "#draggable" ).width();
				var draggableEndx = dragLeft+draggableWidth;
				     var berthNoX='<%=berth%>';
				     if(dragLeft<5 || (dragLeft + draggableWidth)> <%= berthLength%>){
				    		alert('You cant drop here'+ <%= berthLength%>);
				    		}
				    	else {  
				    	$(setValues(dragLeft, draggableEndx, berthNoX));
				    	}
				     var dragLeft1 = $( "#draggable" ).position().left;
				alert('Berth Name :  '+<%="'"+berthName+"'"%>+ '  Bollard From: '+dragLeft+'  : Bollard To: '+draggableEndx);
							}
						});        
					});
				        
					</script>

								
								<!-- ============================================= -->
						<%		//System.out.println("length" + length+ "width"+(startxView - preEndx));
								//System.out.println("length" + length);
								length = length + (startxView - preEndx);
								//System.out.println("length" + length);
								preEndx = endx;
							}

							//System.out.println("red " + startxView + " to"									+ endx);
		if(status.equals("Occupied")){
		%>
	<%-- 	<s:form name="hello" action="VesselBerthManagementAction" method="POST">
        <s:hidden name="task1" value="" />      
        <input type="hidden" id="vcn1" value="<%=vcn%>" name="vcn1" /> --%>
		<%-- <div id="notDrop" style="width: <%=divWidth%>px; height:30px; background-color:Green; margin-left: <%=length%>px; position: absolute;" onmouseover="javascript:loadXMLDoc('<%=berthno%>','<%=vesselNo%>','<%=startxView%>','<%=endx%>','<%=inTime%>','<%=outTime%>','<%=status%>')">
			<%=status%>
		</div>  --%>
<%-- <div id="notDrop" style="width: <%=divWidth%>px; height:30px; background-color:Green; margin-left: <%=length%>px; position: absolute;" onmouseover="timer1=setTimeout(function(){javascript:loadXMLDoc('<%=berthno%>','<%=vesselNo%>','<%=startxView%>','<%=endx%>','<%=inTime%>','<%=outTime%>','<%=status%>');}, 800);"onmouseout="clearTimeout(timer1);" 	" <a class="tooltip" href="#"><span class="classic">
			</span></a>">
    </div> --%> 
    
   <%--  <div class="tooltip" id="notDrop" style="width: <%=divWidth%>px; height:15px; background-color:Green; margin-left: <%=length%>px; position: absolute;"> <span class="classic"> --%>
   <div class="tooltip" id="notDrop" style="width: <%=divWidth%>px; background : url(<%=request.getContextPath()%>/image/ship_icon.png);  background-color:white; background-size: <%=divWidth%>px 15px;  width: <%=divWidth%>px; margin-left: <%=length%>px; position: absolute; height:15px;"> <span class="classic">
    <PRE>
    Berth Name : <%=berthName%> 
    Vessel No : <%=vesselNo%>
    Vessel Name : <%=vesselName%>
    Bollard From : <%=startxView%>
    Bollard To : <%=endx%> 
    Time In : <%=inTime.substring(0, 16)%>
    Time Out: <%=outTime.substring(0, 16)%>
    Status : <%=status%>
    Total Breth Length : <%=berthLength %>
    </PRE></span></div> 
    
   <!--  </div> -->
    
    
    
		  <%--   </s:form> --%>
		<%}
		else {
		if(vcn.equals(vesselNo)){
			%>
<%-- <div class="tooltip" id="notDrop" style="width: <%=divWidth%>px; background : url(<%=request.getContextPath()%>/image/images.jpg)no-repeat; background-color:white;  background-size: <%=divWidth%>px 15px;  width: <%=divWidth%>px; margin-left: <%=length%>px; position: absolute; height:15px;"> <span class="classic"> --%>
<%--  <div  id="draggable"	style="left:<%=startxX%> ;background : url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat ; background-size: <%=draggableWidth%>px 15px; z-index: 1; width: <%=draggableWidth%>px; margin-left: 10px; position:absolute; height:15px;"> <span class="classic">
 </div> --%>
 
 <%--   --%>
 <%-- <div  id="draggable" style="left:<%=divWidth%> ;background : url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat ; background-size: <%=draggableWidth%>px 15px; z-index: 1;width: <%=divWidth%>px; height:15px; background-color:#56A5EC; margin-left: <%=length%>px; position: absolute;"> </div> --%>
 <div class="tooltip" id="notDrop" style="width: <%=divWidth%>px; height:15px; background-color:; margin-left: <%=length%>px; position: absolute;"> <span class="classic">
 <PRE>
 Berth Name : <%=berthName%> 
 Vessel No : <%=vesselNo%>
 Vessel Name : <%=vesselName%>
 Bollard From : <%=startxView%>
 Bollard To : <%=endx%> 
 Time In : <%=inTime.substring(0, 16)%>
 Time Out: <%=outTime.substring(0, 16)%>
 Status : Planning
 Total Breth Length : <%=berthLength %>
</PRE></span></div> 
	<%	} else{
		%>
	  <%-- <div id="notDrop" style="width: <%=divWidth%>px; height:30px; background-color:brown; margin-left: <%=length%>px; position: absolute;"onmouseover="javascript:loadXMLDoc('<%=berthno%>','<%=vesselNo%>','<%=startxView%>','<%=endx%>','<%=inTime%>','<%=outTime%>','<%=status%>')">
			<%=status%>
		</div>  --%>
		
  <%--  <div id="notDrop" style="width: <%=divWidth%>px; height:15px; background-color:brown; margin-left: <%=length%>px; position: absolute;" <a class="tooltip" href="#"><span class="classic">
    <PRE>
    Berth No <%=berthno%>
    Berth Name : <%=berthName%> 
    Vessel No : <%=vesselNo%>
    Vessel Name : <%=vesselName%>
    Bollard From : <%=startxView%>
    Bollard To : <%=endx%> 
    Time In : <%=inTime%>
    Time Out : <%=outTime%>
    Status : <%=status%>
    Total Breth Length : <%=berthLength %>
    </PRE></span></a> 
    >
    </div> --%>
	<%-- background : url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat ; background-size: <%=draggableWidth%>px 15px; z-index: 1; width: <%=draggableWidth%>px; position: absolute; height:15px;"> --%>
		<!-- #56A5EC -->
	<div class="tooltip" id="notDrop" style="width: <%=divWidth%>px; height:15px; background-color:brown; margin-left: <%=length%>px; position: absolute;"> <span class="classic">
  <%--  <div class="tooltip" id="notDrop" style="width: <%=divWidth%>px; background : url(<%=request.getContextPath()%>/image/ship_icon.png);  background-color:white; background-size: <%=divWidth%>px 15px;  width: <%=divWidth%>px; margin-left: <%=length%>px; position: absolute; height:15px;"> <span class="classic"> --%>
    <PRE>
    Berth Name : <%=berthName%> 
    Vessel No : <%=vesselNo%>
    Vessel Name : <%=vesselName%>
    Bollard From : <%=startxView%>
    Bollard To : <%=endx%> 
    Time In : <%=inTime.substring(0, 16)%>
    Time Out: <%=outTime.substring(0, 16)%>
    Status : <%=status%>
    Total Breth Length : <%=berthLength %>
    </PRE></span></div> 
		<%}
		}
		/* System.out.println("length" + length);
		length = length + divWidth;
		System.out.println("length" + length); */
		%>
		<%-- <script>
                function gallerySnap(droppedOn, droppedElement) {     $(droppedOn).html('<div class="drop_styles">'+$(droppedElement).html()+'</div>' );     $(droppedElement).remove(); }              
	$(function() {
		$( "#draggable" ).draggable({ revert: "invalid" });

                $( "#droppable<%=i%><%=j%>" ).droppable({
			activeClass: "ui-state-hover",
			hoverClass: "ui-state-active",
                        tolerance: "intersect",
			drop: function( event, ui ) {
				$(ui.draggable).appendTo($(this))
				.css({position:'static',  top:'-10px'})
				.draggable('option', 'disabled', false)
				.css({position:'relative'}); 
				var pos = $( "#droppable<%=i%><%=j%>" ).position();
				var topPos = pos.top;
				var leftPos = pos.left;
				 leftPos = leftPos-5;
				
var dragTop = $( "#draggable" ).position().top;
var dragLeft = $( "#draggable" ).position().left+<%=startxX%>;
//var dragLeft = $( "#draggable" ).position().left + <%=preEndx%> ;
//var dragLeft = $( "#draggable" ).position().left ;
var dragLeft = $( "#draggable" ).position().left + <%=preEndx%> ;
var draggableWidth = $( "#draggable" ).width();
var draggableEndx = dragLeft+draggableWidth;
     var berthNoX='<%=berth%>';
     if(dragLeft<5 || (dragLeft + draggableWidth)> <%= berthLength%>){
    		alert('You cant drop here');
    		}
    	else {  
    	$(setValues(dragLeft, draggableEndx, berthNoX));
    	}
     var dragLeft1 = $( "#draggable" ).position().left;
     alert('POS 2  length :  '+'<%=length%>'+ '  green start : '+'<%=preEndx%>'+'  :dragLeft: '+dragLeft1);
alert('POS 2  Berth No :  '+'<%=berth%>'+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx);
			}
		});        
	});
        
	</script>
 --%>
 <%-- <div id="notDrop"
			style="width: <%=divWidth%>px; height:30px; background-color:brown; margin-left: <%=length%>px; position: absolute;">
			<%=length%>
		</div> --%>
		 
		<%
		 //System.out.println("length" + length);
		length = length + divWidth;
		//System.out.println("length" + length);
		 
						} // end of while
					//	resultSetView.close();		
							
//Last portion of the berth							
					//	System.out.println("berthLength" + berthLength);
						//System.out.println("length" + length);
 if (berthLength > length && rowcount != 0) {
							//System.out.println("hello sweet heart !");
							j = j + 1;
		%>
		<script>
    function gallerySnap(droppedOn, droppedElement) {     $(droppedOn).html('<div class="drop_styles">'+$(droppedElement).html()+'</div>' );     $(droppedElement).remove(); } 
	$(function() {
		$( "#draggable" ).draggable({ revert: "invalid" });

                $( "#droppable<%=i%><%=j%>" ).droppable({
			activeClass: "ui-state-hover",
			hoverClass: "ui-state-active",
                       // greedy: "true",
                        tolerance: "intersect",
			drop: function( event, ui ) {
				$(ui.draggable).appendTo($(this))
				.css({position:'static',  top:'-10px'})
				.draggable('option', 'disabled', false)
				.css({position:'relative'}); 
	     	var pos = $( "#droppable<%=i%><%=j%>" ).position();
				var topPos = pos.top;
				var leftPos = pos.left;
				 leftPos = leftPos-5;
var dragTop = $( "#draggable" ).position().top;
<%-- //var dragLeft = $( "#draggable" ).position().left+<%=startxX%>; --%>
var dragLeft = $( "#draggable" ).position().left +<%=length%> ;


var draggableWidth = $( "#draggable" ).width();
var draggableEndx = dragLeft+draggableWidth;
  var berthNoX='<%=berth%>';
  if(dragLeft<5 || (dragLeft + draggableWidth)> <%= berthLength%>){
		alert('You cant drop here');
		}
	else {  
	$(setValues(dragLeft, draggableEndx, berthNoX));
	}
<%-- alert('POS 3 Berth No :  '+'<%=berth%>'+ ' Div No :  '+<%=j%>+ '   : Occu Start: '+dragLeft+'  : Occu End: '+draggableEndx); --%>
alert('Berth Name :  '+'<%=berthName%>'+ '  Bollard From: '+dragLeft+'  : Bollard To: '+draggableEndx);
	}
		});        
	});
        
</script>

		<%
			greenStart = endx;
							greenLength = berthLength - greenStart;
							out.println("<div id='droppable"
									+ i
									+ ""
									+ j
									+ "' style='width:"
									+ (berthLength - length)
									+ "px; height:15px; margin-left: "
									+ length
									+ "px; background-color:#56A5EC; position:absolute;'></div>"); //indra
						}
 
					
					
						out.println("</div>");
						out.print("</td>");
				/* 	out.print("<td>");
	       if (berthN.equals(berth)) {
							 */
							%>
							<%-- <div id="draggable" style="left:<%=startxX%> ;background : url(<%=request.getContextPath()%>/image/ship.jpg) no-repeat ; background-size: <%=draggableWidth%>px 15px;margin-top:-8px; z-index: 1; width: <%=draggableWidth%>px; margin-left:0px; position:absolute; height:15px;">	</div> --%> 
							
						<%
			/*   }
				out.print("</td>");  */
					
					
					
						out.print("</tr>");
					}
					out.print("</table>");
					con.close();
				} catch (Exception e) {
					e.printStackTrace();
				}
		%>






		<%-- <g:SubmitButton buttonId="vessel.transaction.berthManagement.add.save"
			buttonLabel="Show" /> --%> <!--  indra -->
	</s:form>
	
<%-- 	<jsp:include page="/jsp/common/footer.jsp" /> --%>
</body>

</html>
