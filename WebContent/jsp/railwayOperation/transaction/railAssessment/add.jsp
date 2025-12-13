<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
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
	
  <s:form action="RailAssessmentAction" method="POST">
	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
  <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
		<table>
			<tr>
				<td width="180"><g:Fieldlabel text="RRQ No" />
				</td>
				<td width="300"><s:textfield name="bean.cfs_no" size="20"
						maxlength="20" readonly="true" cssClass="readOnlyTextBox" /></td>
				<td width="180"><g:Fieldlabel text="RRQ Date"  /></td>
				<td width="300"><%-- <s:fielderror fieldName="bean.cfs_date_s" /> 
				<s:textfield name="bean.cfs_date_s" size="19" readonly="true" cssClass="readOnlyTextBox" value="%{sysdate}"  /> --%> 
				<s:fielderror fieldName="bean.cfs_date" /> 
				      <s:textfield name="bean.cfs_date_s" size="12" readonly="true" value="%{sysdate}"
							cssClass="readOnlyTextBox" /> <input type=button class=calB
						onclick="g_Calendar.show(event,'bean.cfs_date_s',false,'dd-mm-yyyy')">
				</td>
				
				
			</tr>

			<tr>
				<td width="180"><g:Fieldlabel text="Vessel" isRequired="false" />
				</td>
				<td width="300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_name" size="25" /> 
				<s:textfield name="bean.vessel_no" size="11" readonly="true"
						cssClass="readOnlyTextBox"></s:textfield>
					<g:Lookup lookupID="lookUpVessel"
						fieldNames="vessel_no,vessel_name" 
						columnNames="Vessel No,Vessel Name"
						textFieldNames="bean.vessel_no,bean.vessel_name"
						actionName="RailAssessmentAction.action" 
						task="lookUpVessel"
						lookupTitle="Vessel" 
						height="500" 
						width="450" />
				    </td>

				<td width="180"><g:Fieldlabel text="Agent" isRequired="true" />
				</td>
				<td width="400"><s:fielderror fieldName="bean.agent_cd" />
				  <s:textfield name="bean.agent_category" size="2" readonly="true" cssClass="readOnlyTextBox" />
				  <s:textfield name="bean.agent_cd" size="11" readonly="true" 	cssClass="readOnlyTextBox" />
				  <s:textfield name="bean.agent" size="33"  />
					<g:Lookup lookupID="lookUpAgent" fieldNames="agent_nm,party_cd,agent_category"
						columnNames="Agent,Agent Code,Agent Category" textFieldNames="bean.agent,bean.agent_cd,bean.agent_category"
						actionName="RailAssessmentAction.action" task="lookUpAgent"
						lookupTitle="Agent" height="500" width="400" /></td>
			</tr>

			<tr>
				<td width="180"><g:Fieldlabel text="Operation Type"
						isRequired="true" />
				</td>
				<td width="300"><s:select name="bean.private_flag"
						label="Private Flag" list="privateFlagDesc" listKey="key"
						listValue="value" headerKey="S" onchange="onPivateFlgChng();"/></td>

				<td width="180">
					<div id='magicDiv_privateFlag_div_N1' style='display: none'>
						<g:Fieldlabel text="With/Without Loco" isRequired="true" />
					</div></td>
				<td width="300">
					<div id='magicDiv_privateFlag_div_N2' style='display: none'>
						<s:select name="bean.loco_flag" label="With/Without Loco"
							list="locoFlagDesc" listKey="key" listValue="value" headerKey="Y"
							onchange="onLocoFlgChng();" />
					</div></td>
			</tr>

			<tr>
				<td width="180">
					<div id='magicDiv_privateFlag_div_N5' style='display: none'>
						<g:Fieldlabel text="Cargo/Container" isRequired="true" />
					</div></td>
				<td width="300">
					<div id='magicDiv_privateFlag_div_N6' style='display: none'>
						<s:select name="bean.cargo_cont_flag" label="Cargo/Container"
							list="cargoContFlagDesc" listKey="key" listValue="value"
							headerKey="C" onchange="cargContChang();" />
					</div>
				</td>
				<td width="180">
					<div id='magicDiv_privateFlag_div_N7' style='display: none'>
						<div id='magicDiv_cargoContDivFlag_div_C1' style='display: none'>
							<g:Fieldlabel text="Cargo" isRequired="true" />
						</div>
					</div>
				</td>

				<td width="300">
					<div id='magicDiv_privateFlag_div_N8' style='display: none'>
						<div id='magicDiv_cargoContDivFlag_div_C2' style='display: none'>
							 <s:fielderror fieldName="bean.cargo_cd" />
							 <s:hidden name="bean.cargo_cd"></s:hidden>
							 <s:textfield name="bean.cargo" size="25"  />
							 
							<g:Lookup 
							    lookupID="lookUpCargo"
								fieldNames="cargo_cd_desc,cargo_cd" columnNames="Cargo,Cargo Code"
								textFieldNames="bean.cargo,bean.cargo_cd"
								actionName="RailAssessmentAction.action" task="lookUpCargo"
								lookupTitle="Cargo" height="200" width="350" />
						</div>
					</div>
				</td>
			</tr>
			<tr>
				<td width="180"><g:Fieldlabel text="No Wagons" isRequired="true" /></td>
				<td width="300">
					<s:textfield name="bean.cargo_qty" size="12" maxlength="11" cssClass="rightToLeft" onblur="callAjax(this)" />
				</td>
				<td width="180"><g:Fieldlabel text="Railway Document Upload" /></td>

				<td width="300">
					<s:file size="50" label="File"/>
				</td>
			</tr>

 	</table>
 	</div>
 	<br><br>
	<table width=100%>
		<tr>
			<td align="center"><g:SubmitButton 
					buttonId="railwayOperation.transaction.railAssessment.add.save"
					classStyle ="button_example"
					buttonLabel="Save" />
			</td>
		</tr>
	</table>
		<g:PopupMessage height="100" width="40" top="70" left="140" />

	</s:form>
	<table width="100%">
		<tr>
			<td align="right"><g:QuickLink
					linkAccessId="railwayOperation.transaction.railAssessment.show"
					text="Back to Rail Assesment Show" task="show" /></td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>

<script src="<%=request.getContextPath()%>/js/common.js"></script>
<script type="text/javascript" language="javascript">

	function callAjax(ObjCtrl){
		//To send the data as parameters for the Assessment Calculation in Action class ...
		
		 var privateFlag = document.getElementsByName('bean.private_flag')[0].value;      
	     var locoFlag = document.getElementsByName('bean.loco_flag')[0].value;     
	     var cargoContFlag = document.getElementsByName('bean.cargo_cont_flag')[0].value;     
	     var cargoCd = document.getElementsByName('bean.cargo_cd')[0].value;     
	     var cargoQty = document.getElementsByName('bean.cargo_qty')[0].value;
	     var noLoaded20 = document.getElementsByName('bean.no_loaded_20')[0].value;
	     var noLoadedAbove20 = document.getElementsByName('bean.no_loaded_above_20')[0].value;
	     var noEmpty20 = document.getElementsByName('bean.no_empty_20')[0].value;
	     var noEmptyAbove20 = document.getElementsByName('bean.no_empty_above_20')[0].value;
	     var serviceDateS = document.getElementsByName('bean.service_date_s')[0].value;
	     var cfsDateS = document.getElementsByName('bean.cfs_date_s')[0].value;
	     
	     
	   
	     var agent = document.getElementsByName('bean.agent_cd')[0].value;
	     var penaltyAmount = document.getElementsByName('bean.penalty_amt')[0].value;
	  //   var perPenalty = document.getElementsByName('bean.per_penalty')[0].value;
	     
	    var paramNames = ["private_flag","loco_flag","cargo_cont_flag","cargo_cd","cargo_qty","no_loaded_20","no_loaded_above_20","no_empty_20","no_empty_above_20","agent_cd","penalty_amt","service_date_s","cfs_date_s"];	  
		var paramValues = [privateFlag,locoFlag,cargoContFlag,cargoCd,cargoQty,noLoaded20,noLoadedAbove20,noEmpty20,noEmptyAbove20,agent,penaltyAmount,serviceDateS,cfsDateS];	  
		var returnMethodName="ajaxCallReturn";

		commonAjaxCall("RailAssessmentAction.action","ajaxCall",paramNames,paramValues,returnMethodName);
	}
	
	function ajaxCallReturn(data){
		//To display the data after the assessment calculation ...
		
		var splitData=data.split("|||");
		if(splitData[0] == 0.0)
		 {
			 document.getElementsByName('bean.tot_amt')[0].value = "";
			 document.getElementsByName('bean.service_tax_amt')[0].value = "";
			 document.getElementsByName('bean.less_tds_amt')[0].value = "";
			 document.getElementsByName('bean.penalty_amt')[0].value = "";
			 document.getElementsByName('bean.grand_amt')[0].value = "";
			 document.getElementsByName('bean.grand_amt_with_penalty_amt')[0].value = "";
			 document.getElementsByName('bean.sorRate')[0].value = "";
		 }else{
			 document.getElementsByName('bean.tot_amt')[0].value=splitData[0]; 
			 document.getElementsByName('bean.service_tax_amt')[0].value=splitData[1];
			 document.getElementsByName('bean.less_tds_amt')[0].value=splitData[2];
			 document.getElementsByName('bean.penalty_amt')[0].value=splitData[3];
			 document.getElementsByName('bean.grand_amt')[0].value = splitData[4];
			 document.getElementsByName('bean.grand_amt_with_penalty_amt')[0].value = splitData[5];
			 document.getElementsByName('bean.sorRate')[0].value = splitData[6];
		 }
	//		try{window.parent.location='<%=request.getContextPath()%>/';}catch(e){}
	}
 
	magicDiv("bean.private_flag", false, "N", "privateFlag_div");
	function onPivateFlgChng() {

		document.getElementsByName('bean.tot_amt')[0].value = "";
		document.getElementsByName('bean.service_tax_amt')[0].value = "";
		document.getElementsByName('bean.less_tds_amt')[0].value = "";
		document.getElementsByName('bean.penalty_amt')[0].value = "";
		document.getElementsByName('bean.grand_amt')[0].value = "";
		document.getElementsByName('bean.grand_amt_with_penalty_amt')[0].value = "";
		document.getElementsByName('bean.sorRate')[0].value = "";

		magicDiv("bean.private_flag", false, "Z", "privateFlag_div");

		var elem = document.getElementById("magicDiv_cargoContDivFlag_div_C3");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_cargoContDivFlag_div_C4");
		elem.style.display = "inline-block";

		var elem = document.getElementById("magicDiv_privateFlag_div_N7");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_privateFlag_div_N8");
		elem.style.display = "inline-block";

		var elem = document.getElementById("magicDiv_cargoContDivFlag_div_C1");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_cargoContDivFlag_div_C2");
		elem.style.display = "inline-block";

	//	var elem = document.getElementById("magicDiv_privateFlag_div_N19");
	//	elem.style.display = "inline-block";
	//	var elem = document.getElementById("magicDiv_privateFlag_div_N20");
	//	elem.style.display = "inline-block";

		var elem = document.getElementById("magicDiv_privateFlag_div_N21");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_privateFlag_div_N22");
		elem.style.display = "inline-block";

		var elem = document.getElementById("magicDiv_privateFlag_div_N23");
		elem.style.display = "inline-block";
		var elem = document.getElementById("magicDiv_privateFlag_div_N24");
		elem.style.display = "inline-block";
		
	

	}

	magicDiv("bean.cargo_cont_flag", false, "C", "cargoContDivFlag_div");
	function cargContChang() {
		document.getElementsByName('bean.tot_amt')[0].value = "";
		document.getElementsByName('bean.service_tax_amt')[0].value = "";
		document.getElementsByName('bean.less_tds_amt')[0].value = "";
		document.getElementsByName('bean.penalty_amt')[0].value = "";
		document.getElementsByName('bean.grand_amt')[0].value = "";
		document.getElementsByName('bean.grand_amt_with_penalty_amt')[0].value = "";
		document.getElementsByName('bean.sorRate')[0].value = "";
		magicDiv("bean.cargo_cont_flag", false, "Z", "cargoContDivFlag_div");

	}

	function onLocoFlgChng() {
		var locoFlag = document.getElementsByName('bean.loco_flag')[0].value;
		if (locoFlag == "Y") {
			var elem = document.getElementById("magicDiv_privateFlag_div_N3");
			elem.style.display = "inline-block";
			var elem = document.getElementById("loco");
			elem.style.display = "block";
		} else {

			var elem = document.getElementById("magicDiv_privateFlag_div_N3");
			elem.style.display = "none";
			var elem = document.getElementById("loco");
			elem.style.display = "none";
		}
	}
	
	
	$(document).ready(function(){

		setAutoComplete('RailAssessmentAction.action','lookUPVessel','bean.vessel_name,bean.vessel_no',0,'Vessel Name,150,Vessel No,150', null);
		setAutoComplete('RailAssessmentAction.action','lookUPAgent','bean.agent,bean.agent_cd,bean.agent_category',0,'Agent,300,Agent Code,100,Agent Category,150', null);
		setAutoComplete('AssesmentAction.action','lookUPCargo','bean.cargo,bean.cargo_cd',0,'Cargo Description,300', null);
		
		 $(window).keydown(function(event){
			    if(event.keyCode == 13) {
			      event.preventDefault();
			      return false;
			    }
			  });	
	});
</script>
</html>