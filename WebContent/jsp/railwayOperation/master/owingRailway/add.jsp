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
		<s:form action="OwingRailwayAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
		
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>
		
				<!-- R1 Start -->
				<table>
				<tr>				
					<td width="150"><g:Fieldlabel text="Owning&nbsp;Railway&nbsp;Code" isRequired="true" /></td>
					<td width="300px">
					    <!-- s:fielderror fieldName="bean.man_or_cd" /--> 
					    <!-- s:textfield name="bean.man_or_cd" size="10" maxlength="10" /-->
					    <s:fielderror fieldName="bean.or_cd" /> 
					    <s:textfield name="bean.or_cd" size="10" maxlength="10" />
					</td>
					</tr>
			</table>
					<!-- R1 End -->
					
					<!-- R2 Start -->
					<table>
					<tr>	
					<td width="150"><g:Fieldlabel text="Owning&nbsp;Railway&nbsp;Description" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.or_desc" /> 
					    <s:textfield name="bean.or_desc" size="35" maxlength="50" />
					</td>		
				</tr>
				<!-- R2 End -->
			</table>
				</div>
				<table width="90%">
				
				<tr >
					<td align="center">
						<g:SubmitButton buttonId="railwayOperation.master.owingRailwayOperation.add.save" classStyle ="button_example" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Owning Railway Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Owning Railway added by this user after his/her last login"
		    fieldNames="or_cd,or_desc"
			columnNames="Owning Railway Code,Owning Railway Description"
			columnLengths="20,20"
			hyperLinkdField="or_cd" primaryKeys="or_cd"
			actionName="OwingRailwayAction.action" task="edit" 
			
			tableHeightInPx="330"
		/>

		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>