<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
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
	
	<s:form action="TransDemandNtGenAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" /> <!-- For Architectural Change -->
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" >
			<div class="tabbertab" style="height:320px;overflow: auto;">
			<H2>Header</H2>
		<table>
			<tr>
				<td width="150"><g:Fieldlabel text="Generation Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.created_on_s" /> 
					<s:textfield name="bean.created_on_s" tabindex="1" size="15" readonly="true" cssClass="readOnlyTextBox"/>
					
				</td>
			</tr>
			<!-- R1 Start -->
			<tr>
				<td width="150"><g:Fieldlabel text="Upto Date" isRequired="true" /></td>
				<td width="350">
					<s:fielderror fieldName="bean.assess_date_s" /> 
					<s:textfield name="bean.assess_date_s" tabindex="1" size="15" onblur="check_date(this);"/>
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'bean.assess_date_s',false,'dd-mm-yyyy')">					
				</td>
			</tr>
			
			<tr>
				<td width="90"><g:Fieldlabel text="IA/EA No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.ia_ea_no" /> 
					<s:hidden name="bean.agent_nm"></s:hidden>
					<s:textfield name="bean.ia_ea_no" size="20" maxlength="20" tabindex="2"/>
					<s:hidden name="bean.cargo_desc"></s:hidden>
					<s:hidden name="bean.filed_quantity"></s:hidden>
					<s:hidden name="bean.quantity_uom"></s:hidden>
					<s:hidden name="bean.free_period"></s:hidden>
					<s:hidden name="bean.party_code"></s:hidden>
					<s:hidden name="a"></s:hidden>
					<s:hidden name="b"></s:hidden>		
					<g:Lookup 
						 	lookupID="lookup_party"
					     	fieldNames="ia_ea_no,party,vessel_name,application_date_s,cargo_desc,filed_quantity,quantity_uom,free_period,party_cd"
						 	columnNames="IA/EA No.,Party,Vessel,Application Date"
						 	textFieldNames="bean.ia_ea_no,bean.agent_nm,a,b,bean.cargo_desc,bean.filed_quantity,bean.quantity_uom,bean.free_period,bean.party_code"
						 	actionName="TransDemandNtGenAction.action" task="lookUpParty" 
						 	lookupTitle="Party"
						 	height="300"
						 	width="650"
					/>
				</td>
		 	</tr>
		 	</table>
			<!-- R2 End -->
			<table>
			<tr>
			</tr>
			<tr>
					<td>
						<a href="javascript:printReport();"><b>Transit Admission Delivery Report</b></a>
					</td>
			</tr>
		</table>
		</div>
		</div>
		</div>	
			<g:PopupMessage height="100" width="40" top="70" left="140"/>
			
			<!-- Added by Soumita on 26.09.2013 to display report in pop-up window as instructed by Subhabrata Da -->
		<div class="blanket" id="blanket_popupID"  style="display:none;overflow:none"></div>
		<div class="popUpDiv" id="popUpDiv_popupID" style="display:none;overflow:none"></div>
			<!-- Save Button -->
			<table width=100% >
				<tr>
					<td colspan="4" align="center">
						<g:SubmitButton buttonId="cargoOperation.transaction.transDemandNtGen.add.save" buttonLabel="Generate" tabindex="3" classStyle = "button_example"/>
					</td>
				</tr>
				<tr>
					<td align="left">	          
						<g:QuickLink text="Back to Transit Demand Note Generation Show" 
					                 task="show" />	          
					</td>
				</tr>
			</table>
		
		<br>
	</s:form>
		
		
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
<script type="text/javascript">

//Added by Soumita on 26.09.2013 for Transit Admission Delivery Report //	
function printReport(){			
	var appl_no = document.getElementsByName("bean.ia_ea_no")[0].value;

	var reportFile ='';
	if(appl_no!='')
		{
			reportFile="reports\\portOperation\\transitAdmissionDelivery\\RPT_Transit_Admission_Delivery.rptdesign";
			var vwid=950;	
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
 			ss=ss+"<iframe src=\""+contextPath+"/jsp/cargoOperation/transaction/transDemandNtGen/addReport.jsp?appl_no="+appl_no+"&reportFile="+reportFile+"\" style='border:1px solid gray;background:white' name=lookupfrm id=lookupfrm width="+(vwid+5)+" height="+(vhth)+"/>";
 			ss=ss+"</div>";
 			ss=ss+"</td></tr>";
 		    ss=ss+"</table>";
 		    
 			newdiv.innerHTML = ss;
 		    document.body.appendChild(newdiv);
		}
	else
		{
			alert("Application No. is required");
		}
	
}

$(document).ready(function(){

	setAutoComplete('TransDemandNtGenAction.action','lookUpAutoParty','bean.ia_ea_no,bean.agent_nm,a,b,bean.cargo_desc,bean.filed_quantity,bean.quantity_uom,bean.free_period,bean.party_code',1, 'IA/EA No,200,Party,300', null);
	//document.forms[0].elements['bean.assess_date_s'].focus();
});
</script>
</html>