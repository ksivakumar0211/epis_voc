<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Bill Generation</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
<script src="<%=request.getContextPath()%>/js/jquery-ui-1.10.2.custom.js"></script>
<link href="<%=request.getContextPath()%>/css/smoothness/jquery-ui-1.10.2.custom.css" rel="stylesheet" media="screen" />

<style>
.acSpanHdr
{
	border:1px solid black;display: inline-block;margin-right:2px;background:gray;color:white;padding-bottom:3px
}
.acSpanDtl
{
	border:1px solid;display: inline-block;margin-right:2px;
}
.ui-autocomplete{overflow-y: auto;overflow-x: hidden;max-height: 250px;height: 250px;}
</style>   
   <s:form id="BillGenActionForm" action="BillGenAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="generateEndorsements" />
	<s:hidden name="rights" />
	<div  style="color:#0000FF;border-width: 1px; border-style: solid; border-color: #33CCFF;width:99%">
	 <table width="100%">
	     <tr>
	       <td width="150"><g:Fieldlabel text="Charges Type to Process"
						isRequired="true" />
				</td>
				<td width="250"><s:select name="bean.charges_type"
						label="Charges Type" list="serviceListDesc" listKey="key" onchange="clearAndRetrieve();"
						listValue="value" headerKey="P" /></td>
	     </tr>
	 
	    <tr>
	        <td ><g:Fieldlabel text="Agent" /></td>
	        <td>
	           <s:hidden name="bean.selected_endorsement_no" />
	           <s:hidden name="bean.agent_code" />
	           <s:fielderror fieldName="bean.agent_customer_name" /> 
		       <s:textfield name="bean.agent_customer_name" size="40" onblur="afterLookup('x');"  /> 
		       <s:textfield name="bean.agent_category" size="5"  readonly="true" cssClass="readOnlyTextBox"/>
		       
		       <g:Lookup lookupID="lookUpAgent"
							fieldNames="party_cd,agent_nm,agent_category"
							columnNames="Agent Code,Agent Name,Category"
							textFieldNames="bean.agent_code,bean.agent_customer_name,bean.agent_category"
							actionName="BillGenAction.action" task="lookUpAgent"
							lookupTitle="Agent" 
							height="300" 
							width="500" />
		     </td>
		     </tr>
		     <tr>
		     <td  width="150"><g:Fieldlabel text="Vessel Number" /></td>
	         <td  width="300">
	            <s:fielderror fieldName="bean.vessel_no" /> 
	            <s:textfield name="bean.vessel_no" size="15" onblur="afterLookup('x');" /> 
		        <g:Lookup lookupID="lookUpVessel"
							fieldNames="vessel_no,vessel_name"
							columnNames="Vessel Number,Vessel Name"
							textFieldNames="bean.vessel_no,bean.vessel_name"
							actionName="BillGenAction.action" task="lookUpVessel"
							lookupTitle="Vessel" 
							height="300" 
							width="500" />
		    </td>
		    
		    <td  width="100"><g:Fieldlabel text="Vessel Name" /></td>
	        <td  width="200">
	            <s:fielderror fieldName="bean.vessel_name" /> 
	            <s:textfield name="bean.vessel_name" size="30"  readonly="true" cssClass="readOnlyTextBox"/> 
		     
		    </td>
	    </tr>
	   
<!-- 	    <tr> -->
<%-- 		           <s:hidden name="bean.transaction_no" /> --%>
<%-- 		           <s:hidden name="bean.bill_no" /> --%>
<%-- 		           <s:hidden name="bean.end_no" /> --%>
<%-- 		           <s:hidden name="bean.service_amt" /> --%>
<%-- 		           <s:hidden name="bean.dl_amt" /> --%>
<%-- 		           <s:hidden name="bean.crane_amt" /> --%>
<%-- 		           <s:hidden name="bean.st_amt" /> --%>
<%-- 		           <s:hidden name="bean.edu_cess" /> --%>
<%-- 		           <s:hidden name="bean.h_edu_cess" /> --%>
<%-- 		           <s:hidden name="bean.tot_st_amt" /> --%>
<%-- 		           <s:hidden name="bean.tds" /> --%>
<%-- 		           <s:hidden name="bean.tot_service_amt" /> --%>
<%-- 		           <s:hidden name="bean.foreign_coastal_flag" /> --%>
<%-- 		           <s:hidden name="bean.cancel_flag" /> --%>
<%-- 		           <s:hidden name="bean.cancel_date_s" /> --%>
<%-- 		           <s:hidden name="bean.canceled_by" /> --%>
<%-- 		           <s:hidden name="bean.cancel_remarks" /> --%>
<%-- 		           <s:hidden name="bean.crane_flag" /> --%>
<%-- 		           <s:hidden name="bean.berth_code" /> --%>
<%-- 		           <s:hidden name="bean.d_from_s" /> --%>
<%-- 		           <s:hidden name="bean.d_to_s" /> --%>
<%-- 		           <s:hidden name="bean.no_of_shift" /> --%>
<%-- 		           <s:hidden name="bean.addition_flg" /> --%>
<%-- 		           <s:hidden name="bean.dr_levy" /> --%>
<%-- 		           <s:hidden name="bean.mvt_no" /> --%>
<%-- 				   <s:hidden name="bean.tot_units" /> --%>
<%-- 				   <s:hidden name="bean.craft_code" /> --%>
<%-- 				   <s:hidden name="bean.sl_no" /> --%>
<%-- 				   <s:hidden name="bean.icd_yn" /> --%>
<%-- 				    --%>
<!-- 		</tr> -->
	 </table>
	</div>
	<table width="10%" align="center">
			<tr>
				<td>
					<g:SubmitButton buttonId="finance.transaction.billGenNew.retrieveEndorsements" buttonLabel="Retrieve Endorsements" />
				</td>
				<td>
<%
	model.util.SessionInfo sessInfo = 
	(model.util.SessionInfo)pageContext.getSession().getAttribute("sessionInfo");
	boolean tf = sessInfo.haveAccess("finance.transaction.billGenNew.processBill");
	if(tf)
	{
%>
				<s:submit value="Process" onclick='save();' />
<%
	}else{
%>
				<s:submit value="Save" disabled="true"/>
<%} %>
						

				</td>
			</tr>
		</table>
		
		
		<g:Grid tableLabel="Endorsement Details:"
				fieldNames="selector,ref_endorsement_no,ref_endorsement_date_s,vessel_no,vessel_name,agent_nm,bill_amt,total_refund,status"
				columnNames="<input type=checkbox name=selectall onclick=selectAll(); >,Endorsement No,Endorsement Date,Vessel No,Vessel Name,Agent Name,Bill Amount,Refund Amount,Status"
				columnLengths="2,10,10,10,15,15,10,10,7"
				hyperLinkdField="NA" 
				primaryKeys="NA"
				actionName="NA" 
				task="NA" 
				tableHeightInPx="300"
				gridID="ENDORSEMENT_GRID"
				conditionalFormatting="status:SEE,Paid,,Green@SEE,Not Paid,,Red"
		/>
		<g:PopupMessage height="300" width="80" top="70" left="70"/>
	</s:form>
	  <jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">

	function save()
	{
		try{
		var elems = document.getElementsByName("endr");//document.forms[0].elements['endr'];
		
		var str = "";
		for(var i=0;i<elems.length;i++)
		{
			
			if(elems[i].checked)
			{
				var vals=elems[i].value.split("|");	
				
				if(vals[1]=='Paid')
				{
					if(str=="")
						str=vals[0];
					else
						str+=","+vals[0];
				}
				else
				{
					alert("Can Not Procced With Not Paid Endorsements");
					return;
				}
			}
		}
		if(str!="")
		{
			document.forms[0].elements['rights'].value=str;
			document.forms[0].elements['task'].value='confirm';
			document.getElementById("BillGenActionForm").submit();
		}else{
			alert("Please Select Endorsement No to Procced");
		}
		}catch(e){}
	}

	$(document).ready(function(){

		setAutoComplete('BillGenAction.action','lookUPVessel','bean.vessel_no,bean.vessel_name',1,'Vessel No,150,Vessel Name,150', null);
		setAutoComplete('BillGenAction.action','lookUPAgent','bean.agent_customer_name,bean.agent_code,bean.agent_category',1,'Agent,300,Agent Code,100,Agent Category,150', null);
		
		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {
			      event.preventDefault();
			      return false;
			    }
			  });	
	});
	
	function clearAndRetrieve()
	{
		var chType = document.forms[0].elements['bean.charges_type'].value;
		document.forms[0].elements['bean.agent_customer_name'].value="";
		document.forms[0].elements['bean.agent_category'].value="";
		document.forms[0].elements['bean.vessel_no'].value="";
		document.forms[0].elements['bean.vessel_name'].value="";
		document.forms[0].elements['bean.agent_code'].value="";
		document.forms[0].elements['bean.agent_category'].value="";
		document.forms[0].elements['task'].value='generateEndorsements';
		document.getElementById("BillGenActionForm").submit();
		
	}
	
	function afterLookup(lookupID)
	{    
		document.forms[0].elements['task'].value='generateEndorsements';
		document.getElementById("BillGenActionForm").submit();
	}
	
	function selectAll()
	{
		var selectAll = document.getElementsByName("selectall");
		var elems = document.getElementsByName("endr");
		if(selectAll[0].checked)
		{
			for(var i=0;i<elems.length;i++)
			{
				var vals=elems[i].value.split("|");	
				
				if(vals[1]=='Paid')
				{
					elems[i].checked='true';		
				}
			}
		}
		else
		{
			for(var i=0;i<elems.length;i++)
			{
				elems[i].checked=false;		
			}
		}
		
	}

</script>
</html>