<%@page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DateFormat" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<!-- commented by priyanka as per mail @ 21.06.2013 for resolving a bug  : starts -->
<%-- <% --%>
<!-- Date sysdate= new Date(); -->
<!-- DateFormat formatter = new java.text.SimpleDateFormat("dd-mm-yyyy HH:mm"); -->
<!-- String sysdt=formatter.format(sysdate); -->
<!-- %> -->
<!--  commented by priyanka as per mail @ 21.06.2013 for resolving a bug  : ends -->
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
	<s:form action="VesselConversionAction" enctype="multipart/form-data"
		method="POST">

		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="page" value="edit" />
		<!-- Priyanka added as per instruction of suvashish da @ 03.04.2013 -->
		<s:hidden name="bean.zone_id" />

					<table>
						<tr>
							<td width="180"><g:Fieldlabel text="Vessel Number" isRequired="true" /></td>
							<td width="210"><s:fielderror fieldName="bean.vessel_number" /> 
							<s:textfield	name="bean.vessel_number" readonly="true"
									cssClass="readOnlyTextBox" /> <%-- <s:hidden name="bean.calinv_vcn" /> --%>
							<%-- 	<g:Lookup lookupID="lookup_VCN"	fieldNames="vessel_number,vslName,calinv_vcn,imo_number,vessel_type,purpose_of_visit,agentName,agent_code,vessel_type_name,descript,grt_mt,status_foreign_coastal"
									columnNames="Vessel Number,Vessel Name"
									textFieldNames="bean.vessel_number,bean.vslName,bean.calinv_vcn,bean.imo_number,bean.vessel_type,bean.purpose_of_visit,bean.agentName,bean.agent_code,bean.vessel_type_name,bean.descript,bean.grt_mt,bean.status_foreign_coastal"
									actionName="VesselConversionAction.action" task="getAllActiveVesselNumber"
									lookupTitle="Vessel Number" height="300" width="400" /> --%>
							</td>
							<td width="180"><g:Fieldlabel text="Vessel Name"
									isRequired="false" /></td>
							<td width="210"><s:fielderror fieldName="bean.vslName" />
								<s:textfield name="bean.vslName"  size="25" maxlength="100" />
								<s:hidden name="bean.calinv_vcn"  />
								<s:hidden name="bean.imo_number" />
								<s:hidden name="bean.vessel_type" />
								<s:hidden name="bean.descript"  />
								<s:hidden name="bean.purpose_of_visit"/>
								<s:hidden name="bean.grt_mt"/>
								<s:hidden name="bean.agentName"/>
								<s:hidden name="bean.agent_code"/>
								<s:hidden name="bean.vessel_type_name"/>
							</td>
							
						</tr>
										
						<tr>
						<td><g:Fieldlabel text="Registered Voyage" /></td>
						<td><s:select name="bean.status_foreign_coastal_reg"
									label="Voyage Status" list="voyageStatusDesc1"  listKey="key"
									listValue="value" headerKey=" "  disabled="true"/>
							</td>
						<td><g:Fieldlabel text="Converted Status"
									isRequired="false" /></td>
							<td><s:select name="bean.status_foreign_coastal"
									label="Voyage Status" list="voyageStatusDesc"  listKey="key"
									listValue="value" headerKey="F"  />
							</td>
						
						</tr>
						
						<tr>
								
									<td width="190"><g:Fieldlabel
									text="Converted Date" isRequired="true" />
							</td>
							<td><s:fielderror fieldName="bean.conv_date_s" />
<!-- 							commented by priyanka as per mail @ 21.06.2013 for resolving a bug  : starts -->
<%-- 							<s:set var="sysdate"><%=sysdt%></s:set> --%>
<%-- 								<s:textfield name="bean.conv_date_s" --%>
<!-- 									readonly="true" cssClass="readOnlyTextBox" value="%{#sysdate}"  size="25"/>  -->
<!-- 							commented by priyanka as per mail @ 21.06.2013 for resolving a bug  : ends -->
<!-- 							added by priyanka as per mail @ 21.06.2013 for resolving a bug  : starts -->
								<s:textfield name="bean.conv_date_s"
									readonly="true" cssClass="readOnlyTextBox" size="17"/> 
<!-- 							added by priyanka as per mail @ 21.06.2013 for resolving a bug  : ends -->
									<input type=button class=calB onclick="g_Calendar.show(event,'bean.conv_date_s',true,'dd-mm-yyyy')">
							</td>
							
							<td><g:Fieldlabel text="Remarks"
									isRequired="false" /></td>
							<td><s:textarea name="bean.remarks"
									rows="3" cols="20" />
							</td>
							
						</tr>
			
				

					</table>
				


		<!-- Save Button -->
		<table width=100%>
			<tr>
				<td colspan="4" align="right"><g:SubmitButton
						buttonId="vessel.transaction.vesselConversion.add.save"
						buttonLabel="Save" />
				</td>
			</tr>
			<tr>
				<td align="right"><g:QuickLink text="Back to Voyage Conversion Show"
						task="show" />
				</td>
			</tr>
		</table>

		<br>
	</s:form>

	
	
	<g:Grid tableLabel="Vessel Conversion:"
		detailLinkAccessID="vessel.transaction.agentConversion.show.grid.hyperlink"
	  	fieldNames="vessel_number,calinv_vcn,vessel_name,convAgentName,vessel_type_name,imo_number,conv_date_s" 
		columnNames="Vessel Number,VCN,Vessel  Name,Agent Name,Type of Vessel,IMO Number,Converted Date"
		columnLengths="10,10,10,10,10,10,15"
		hyperLinkdField="vessel_number" primaryKeys="calinv_vcn,calinv_amendment_number"
		actionName="VesselConversionAction.action" task="showGrid" 
		tableHeightInPx="150" 						
			searchPageResultName="show"
			conditionalFormatting="approvalStatus:SEE,Yes,,Green@SEE,No,,Red"
		
		 />
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	 <table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Voyage Conversion Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	<jsp:include page="/jsp/common/footer.jsp"  />
	
	<script>
	
	coastalFoeignFlg();

	function coastalFoeignFlg()
	{   
		flg=document.forms[0].elements['bean.status_foreign_coastal_reg'].value;
		if(flg=="C")
			{
				document.forms[0].elements['bean.status_foreign_coastal_reg'].value='Coastal';
			}
		else if(flg=="F")
			{
				document.forms[0].elements['bean.status_foreign_coastal_reg'].value='Foreign';
			}
	}
	
	function coastalFoeignFlgConverted()
	{   
		flg=document.forms[0].elements['bean.status_foreign_coastal'].value;
		if(flg=="C")
			{
				document.forms[0].elements['bean.status_foreign_coastal'].value='Coastal';
			}
		else if(flg=="F")
			{
				document.forms[0].elements['bean.status_foreign_coastal'].value='Foreign';
			}
	}
	
 </script>
 
</body>
</html>