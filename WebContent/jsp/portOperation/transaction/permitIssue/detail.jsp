<%@page import="java.io.File"%>
<%@page import="java.io.FileInputStream"%>
<%@page import="java.io.InputStream"%>
<%@page import="java.io.OutputStream"%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%-- <%@ taglib prefix="img" uri="" %> --%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Permit Issue</title>
</head>
<body>
<% 
/* //String fname = "rpt_" + new java.util.Date().getTime()+".pdf";
//String repPath = "C:\\Documents and Settings\\Amritava\\Desktop";
String repRun = "D:\\ReportServer\\ora_rep\\orant\\BIN\\RWRUN60.EXE userid=episvoc/episvoc@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcp)(HOST=10.12.1.195)(PORT=1521))(CONNECT_DATA=(SID=ORCL)))";
 */%>
<jsp:include page="/jsp/common/header.jsp" />
<!-- <img src="permitIssueImage/PCN-2012-08-07-00001.png" />
 -->
 <%-- Blocked By Achintya on 30-OCT-2012
 <form target="repwindow" action="<%=request.getContextPath()%>/jsp/common/common_report_handler.jsp" method="post">
  <input type=hidden name=report value="PHOTO_PASS1.RDF">
 
 
		
	<table width=100% >
		<%-- <tr>
			<td align=right><g:SubmitButton buttonId="portOperation.transaction.PermitIssue.edit.save" buttonLabel="Print"/></td>
		</tr>	 
		<tr>
				<td align="right">
 				<a href="javascript:openReport();">Print Report</a>
				</td>
		</tr>	
	
	</table>
</form>
	 --%>
	 
	<s:form action="PermitIssueAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="viewBean.reference_doc_number"/>
	
<%--	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	<s:hidden name="viewBean.issue_number"/> 
	<s:hidden name="viewBean.application_number"/> --%>
	<!-- <input type=hidden name=report value="C:\Documents and Settings\Amritava\Desktop\PHOTO_PASS1.RDF"> -->
	
	<!-- issue_number,issue_date,reference_doc_number,application_number,application_date,pass_type,card_number -->
	
	<table width="99%" >
		<tr>
			<td align="right">
 				<a href="javascript:openReport();">Print Report</a>
			</td>
		</tr>	
	</table>
	
	<div align="center" >
	  <div align="left" style="width:99%" id="tabberidx" class="tabber">
		
		<!-- *** Permit Application Tab Starts Here***  -->
		<div class="tabbertab" style="height:380px;overflow:auto">
	
		<H2>Permit Issue </H2>
		
<% 
 /* String serverConfUrl = System.getProperty("jboss.server.config.url");  
 System.out.println("serverConfUrl   "+serverConfUrl); */
 %>
		
<!-- 	<input onload="enableDisable1()">	 -->
	<%-- <input type="hidden" id="etaX" value="<%=serverConfUrl%>" name="etaX" />	 --%>
	
	
	<%
   /*  OutputStream o = response.getOutputStream();
    InputStream is = new FileInputStream(new File("C:/images/PCN-2012-08-16-00002.jpg"));
    byte[] buf = new byte[32 * 1024]; 
    int nRead = 0;
    while( (nRead=is.read(buf)) != -1 ) {
        o.write(buf, 0, nRead);
    }
    o.flush();
    o.close(); */
  
%>
	
		<table>
<!-- 	
issue_number
photo_file
card_number
issue_date
pass_type
permit_category
application_number
applicant_name
organization_name
permit_area
permit_assess_number 
-->
		<!-- 
		APPLICANT_NAME	Application Number	
ORGANIZATION_NAME	Pass Type	
Permit Category	PERMIT_AREA	
VALID_FROM	VALID_TILL	
PERMIT_CARD_NUMBER	Issue date	
APPROVAL_REJECTION_BY	
		 -->
	
<tr>
 <td>
	<img src=""  height="100" width="100" name ="kanchi"  />
	
	</td>
</tr> 
		
		<!-- R1 Starts -->
		<tr>
			<td><g:Fieldlabel text="Applicant Name" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.applicant_name" />
				<s:textfield name="viewBean.applicant_name" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />     
			</td>
			<td><g:Fieldlabel text="Application Number" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.application_number" />
				<s:textfield name="viewBean.application_number" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />     
			</td>
			
		</tr>
		<!-- R1 Ends -->
		<!-- R2 Starts -->
		<tr>
		
		<td><g:Fieldlabel text="ORGANIZATION NAME" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.organization_name" />
				<s:textfield name="viewBean.organization_name" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />        
			</td>
			
			<td><g:Fieldlabel text="Pass Type" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.pass_type" />
				<s:textfield name="viewBean.pass_type" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />        
			</td>
		</tr>
		<!-- R2 Ends -->
		<!-- R3 Starts -->
		<tr>
		<td><g:Fieldlabel text="Permit Category " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.permit_category" />
				<s:textfield name="viewBean.permit_category" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />     
			</td>
		
		<td><g:Fieldlabel text="Pernit Area " isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.permit_area" />
				<s:textfield name="viewBean.permit_area" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />     
			</td>
		</tr>
		<!-- R3 End -->
		
		<!-- R4 Starts -->
		<tr>
			<td><g:Fieldlabel text="Valid From" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.valid_from" />
				<s:textfield name="viewBean.valid_from" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />     
			</td>
			<td><g:Fieldlabel text="Vallid Till" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="bean.valid_till" />
				<s:textfield name="viewBean.valid_till" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />        
			</td>
		</tr>
		<!-- R4 Ends -->
		
		<!-- R5 Starts -->
		<tr>
			<td><g:Fieldlabel text="Permit Card Number" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.card_number" />				
				<s:textfield name="viewBean.card_number" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />        
			</td>
			
			<td><g:Fieldlabel text="Issue Date" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="viewBean.issue_date" />
				<s:textfield name="viewBean.issue_date" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />        
			</td>
			
		</tr>
		<!-- R5 Ends -->
		
		
		<!-- R6 Starts -->
		<tr>
		<%-- 			
           <td><g:Fieldlabel text="APPROVAL REJECTION BY" isRequired="true" /></td>
			<td>
				<s:fielderror fieldName="bean.approval_rejection_by" />
				<s:textfield name="bean.approval_rejection_by" size="25"  readonly="true"
					         cssClass="readOnlyTextBox" />     
			</td>
		 --%>
		<%-- 	<td><g:Fieldlabel text="Picture" isRequired="false" /></td> --%>
			
		
		
			
			<td><g:Fieldlabel id="upt" text="Image Upload file" isRequired="false" /></td>
			<td>
				<s:fielderror fieldName="photoBean.picPath" labelposition="left"
			     requiredposition="right" />
				<s:file id="up" name="photoBean.picPath" size="50"  label="File" onload="enableDisable()" />
			</td>
			
			<td></td>
			<td>
				<%-- <s:fielderror fieldName="viewBean.photo_file" /> --%>
				<s:hidden id="showPhoto" name="viewBean.photo_file"   />     
			    
			</td>
		</tr>
		<!-- R6 Ends -->

  
	
<!-- 	 <tr>
 	<td>
	<img src="viewBean.photo_file" height="10" width="50"  /> 
	 <img:image src="%{"viewBean.photo_file"}" resize="true" height="25" refresh="false"/>
	</td>
	<tr> -->
 
	</table>	
	</div>
	</div>
	</div>	
	<%-- <img src="<s:url value="viewBean.photo_file"/>" /> --%>
	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton  buttonId="portOperation.transaction.PermitIssue.edit.save" buttonLabel="Save"/></td>
		</tr>		
		<tr>
			<td align="right">			     
				<g:QuickLink text="Back to Permit Issue Show" task="photoShow" />	          
			</td>
		</tr>
	</table>
   	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
	
	<!-- Added by Achintya 30102012 - Start -->
	<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
	<!-- Achintya 30102012 - End -->
	
</s:form>

<script language = "javascript" >
//alert("kG");
/* enableDisable1();
function enableDisable1(serverConfUrl)
{ */
var a=document.getElementById("showPhoto").value;
//alert("MCO"+a);

/* var serverConfUrl=document.getElementById("etaX").value;
alert("serverConfUrl"+serverConfUrl); */

//document.getElementById('boldStuff2').innerHTML = a;
//imgElement.setAttribute('src', a);
<%-- document.kanchi.src = "<%=request.getContextPath()%>/image/blue-arrow1.png"; --%>
if(a !=""){
<%-- document.kanchi.src ="<%=request.getContextPath()%>/permitIssueImage/"+a; --%>
/* document.kanchi.src =serverConfUrl+"/permitIssueImage/"+a;
var b=serverConfUrl+"permitIssueImage/"+a; */
document.kanchi.src ="/episvoc/"+a;
var b="/episvoc/"+a;
//alert("b is  "+b);
var c="<%=request.getContextPath()%>";
//alert("c"+c);
}
/* } */
</script>

<script type="text/javascript">

enableDisable();
function enableDisable()
{
	// Achintya Start - 30102012
	/* Commented by Achintya - 30102012 
	var photoPath = document.forms[1].elements['viewBean.photo_file'].value;
	*/
	var photoPath = document.forms[0].elements['viewBean.photo_file'].value;
	// Achintya End - 30102012
	
	//alert("Photo"+photoPath);
	if(photoPath != "" ) {
		/* document.forms[1].elements['photoBean.picPath '].value='';
		document.forms[1].elements['photoBean.picPath'].readOnly=true;
		document.forms[1].elements['photoBean.picPath'].className ='readOnlyTextBox'; */
		//alert(true);
		var elem = document.getElementById("up");
		elem.disabled = true;
		
	/* 	var elem1 = document.getElementById("bid");
		elem1.disabled = true; */
	};
	/* if(consFlg == 'N')
	{
		document.forms[0].elements['bean.concession_pct'].value='';
		document.forms[0].elements['bean.concession_pct'].readOnly=true;
		document.forms[0].elements['bean.concession_pct'].className ='readOnlyTextBox';
	}
	if(consFlg == 'Y')
	{
		document.forms[0].elements['bean.concession_pct'].readOnly='';
		document.forms[0].elements['bean.concession_pct'].className ='';
	} */
}
</script>

<script type="text/javascript">
function openReport()
{ 
	
	var card = document.getElementsByName('viewBean.card_number')[0].value;
		
	alert(card);
    var vwid=900;	
    var vhth=500;
    	
    	
    var v_width=1000;
    var v_height=1000;
    var v_left=20;
    var v_top=50;
    g_widht=vwid;
    g_height=vhth;
    	
    g_lookupID='popupID';
    	 
    popupMessage('popUpDiv_popupID',v_width,v_height,v_left,v_top);
    	 
    if(document.getElementById('lookupfrm')!=null)
    {
    	return;
    } 
    	
    var newdiv = document.getElementById('popUpDiv_popupID');
	
	var ss="";
	
	ss=ss+"<table>";
	ss=ss+"<tr><td class=\"tableTitle\" align='right'>";
	ss=ss+"<div border='0' width='100%' height='5px' style='overflow:none' >";// new add
		
	ss=ss+"<span align='right'>";
	ss=ss+"<img src=\""+contextPath+"/image/Cancel.JPG\" alt=\"Close\" title=\"Close\" onclick=\"popupMessageClose()\" />";
	ss=ss+"</span>";
	ss=ss+"</div>";// new add
	ss=ss+"</td></tr>";
	ss=ss+"<tr><td>";
	    
	ss=ss+"<div style='overflow:auto'>";
	ss=ss+"<iframe src=\""+contextPath+"/jsp/portOperation/transaction/permitIssue/customDocumentReport.jsp?permitNo="+card+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
	ss=ss+"</div>";
	ss=ss+"</td></tr>";
	ss=ss+"</table>";
	    
	newdiv.innerHTML = ss;
		
	document.body.appendChild(newdiv);
}
	

</script>

</body>



</html>

