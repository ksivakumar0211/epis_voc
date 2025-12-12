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

<s:form action="TugAction" enctype="multipart/form-data" method="POST">

	<s:hidden name="task" value="addSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />	

	<table>
		<tr>
			<td width="150px"><g:Fieldlabel text="Reference Tug Code" isRequired="false" /></td>
			<td width="200">
				<s:fielderror fieldName="bean.man_code" /> 
				<s:textfield name="bean.man_code"  readonly="false" maxlength="10" size="15" />
				
				<%-- <s:hidden name="bean.country_cd" />
				<g:Lookup 
						  lookupID="lookup_country"
				          fieldNames="country_name,country_cd"
						  columnNames="Country Name"
					      textFieldNames="bean.country_name,bean.country_cd"
					      actionName="PortAction.action" task="lookupCountry" 
					      lookupTitle="Country"
					      height="200"
					      width="200"
					      /> --%>
 						 <!--  
 						 paramLists="bean.emp_id,bean.gender,bean.name" 
						  paramFieldNames="Emp Id,Gender,Emp Name"	
 						  highlightedColumnName="dept_name"
					      highlightedColumnValue="Hardware" -->

			</td>
			
			<td width="200px"><g:Fieldlabel text="Tug Category" isRequired="true" /></td>
				<td width="200">
					<s:fielderror fieldName="bean.tug_type" /> 
					<s:select name="bean.tug_type" label="Tug Category"
						list="tugTypeDesc" listKey="key" listValue="value" headerKey="MT"
					/>
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Tug Name" isRequired="true" /></td>
			<td>
			    <s:fielderror><s:param>bean.tug_nm</s:param></s:fielderror> 
			    <s:textfield name="bean.tug_nm" maxlength="30" size="20"/>
			</td>
			
			<td><g:Fieldlabel text="Year Of Commissioning" isRequired="false" /></td>
			<td>
			   <s:fielderror fieldName="bean.year_of_commission_s" /> 
			    <s:textfield name="bean.year_of_commission_s" size="15" onblur='check_date(this,10)' /><FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy)</FONT>
			</td>
			
			<td><g:Fieldlabel text="GRT" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.tug_grt" /> 
			    <s:textfield name="bean.tug_grt" maxlength="5" size="10"/>
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Length" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.tug_length" /> 
			    <s:textfield name="bean.tug_length" maxlength="5" size="10"/>
			</td>
			
			<td><g:Fieldlabel text="Breadth" isRequired="false" /></td>
			<td>
			   <s:fielderror fieldName="bean.tug_breadth" /> 
			    <s:textfield name="bean.tug_breadth" maxlength="6" size="10"/>
			</td>
			
			<td><g:Fieldlabel text="Draugth" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.tug_draught" /> 
			    <s:textfield name="bean.tug_draught" maxlength="6" size="10"/>
			</td>
		</tr>
		
		<tr>
			<td><g:Fieldlabel text="Details of main Engine" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.details_of_main_engine" /> 
			    <s:textfield name="bean.details_of_main_engine" maxlength="5" size="10"/>
			</td>
			
			<td><g:Fieldlabel text="Propulsion System" isRequired="false" /></td>
			<td>
			   <s:fielderror fieldName="bean.propulsion_system" /> 
			    <s:textfield name="bean.propulsion_system" maxlength="6" size="10"/>
			</td>
			
			<td><g:Fieldlabel text="Capacity&nbsp;(Bollard Pull)" isRequired="false" /></td>
			<td>
			    <s:fielderror fieldName="bean.tug_capacity" /> 
			    <s:textfield name="bean.tug_capacity" maxlength="6" size="10"/>
			</td>
		</tr>
		<tr>
			<td><g:Fieldlabel text="Tug Detail" isRequired="false" /></td>
				<td>
						<s:fielderror fieldName="bean.tug_remarks" labelposition="left" requiredposition="right" />
						<s:textarea name="bean.tug_remarks" cols="25" rows="3" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											id="tugDetail" /> 
				</td>
		</tr>
		
		<tr>
			<td colspan="4" align="right">
				<g:SubmitButton buttonId="vessel.master.tug.add.save" buttonLabel="Save" />
			</td>
		</tr>		
	</table>
   <br>
</s:form>
<table width="100%">
 <tr>
	<td align="right">	          
		<g:QuickLink text="Back to Tug Show" 
	                 task="show" />	          
	</td>
</tr>
</table>
	<g:Grid tableLabel="Tug(s) added by this user after his/her last login :"
	    fieldNames="tug_type,man_code,tug_nm,delFlagDesc"
		columnNames="Tug Type,Reference Tug Code,Tug Name,Active"
		columnLengths="20,20,20,10"
		hyperLinkdField="tug_type" primaryKeys="tug_cd"
		actionName="TugAction.action" task="edit" 
		
		conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
		/>
		
 <g:PopupMessage height="100" width="40" top="70" left="140"/>
 
 <jsp:include page="/jsp/common/footer.jsp"  />		
</body>


</html>
