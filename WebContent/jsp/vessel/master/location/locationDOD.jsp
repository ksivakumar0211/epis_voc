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

<s:form action="LocationPositionAction" method="POST">

	<s:hidden name="task" value="done" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	<s:hidden name="locDODBean.loc_cat_cd" />
	<s:hidden name="locDODBean.location_cd" />
	<s:hidden name="locDODBean.position_cd" />
	
	
	<div align="center" style="overflow : auto;" ><div align="left" style="width:100%;" id="tabberidx" class="tabber" >
	
	<div class="tabbertab" id="locationTab" style="height:200px;overflow: auto;"  >
			<H2>Location</H2>
			<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Location Code" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.man_loc_cd" /> 
						<s:textfield name="bean.man_loc_cd" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					
					<td><g:Fieldlabel text="Location Description" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="bean.location_name" /> 
						<s:textfield name="bean.location_name" size="30" maxlength="100" readonly="true" cssClass="readOnlyTextBox" 
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
					</td>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Port Name" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.portNm" /> 
						<s:textfield name="bean.portNm" size="30" maxlength="16" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()" />
					</td>
					<td><g:Fieldlabel text="Anchorage Type" isRequired="true" /></td>
					<td >
						<s:select name="bean.flg_anchorage_op" label="Anchorage Type"
						list="flgAnchorageOpDesc" listKey="key" listValue="value" headerKey="N" disabled="true"/> 
					</td>
				</tr>
			<!-- 2 -->
			<!-- 3 -->
				<tr>
					<td><g:Fieldlabel text="Min. Draught Required" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.min_draft_req" />
						<s:textfield name="bean.min_draft_req" size="8" maxlength="5" readonly="true" cssClass="readOnlyTextBox"/>
					</td>
					<td><g:Fieldlabel text="Maximum Length" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.max_loc_length" />
						<s:textfield name="bean.max_loc_length" size="10" maxlength="8" readonly="true" cssClass="readOnlyTextBox" />
					</td>
				</tr>
			<!-- 3 -->
			<!-- 4 -->
				<tr>
					<td><g:Fieldlabel text="Distance From Anchorage" /></td>
					<td width="300">
						<s:fielderror fieldName="bean.distance_from_anchorage" />
						<s:textfield name="bean.distance_from_anchorage" size="5" maxlength="3" readonly="true" cssClass="readOnlyTextBox" /> 
					</td>
					<td><g:Fieldlabel text="Wharf Crane Available" /></td>
					<td >
						<s:select name="bean.wharf_crane_avl_flag" label="Wharf Crane Available"
						list="wharfCraneAvlFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"/> 
					</td>
				</tr>
			<!-- 5 -->
			<tr>
				<td><g:Fieldlabel text="Active" /></td>
				<td>
					<s:hidden name="bean.del_flag" />
					<s:select name="bean.del_flag" label="Active"
						list="delFlagDesc" listKey="key" listValue="value" headerKey="N" disabled="true"/> 
					
				</td>
				</tr>
			</table>

			
		</div>
	
	
	
	<div class="tabbertab" style="height:360px;overflow: auto;">
	<H2>Location Position</H2>
	<table>
			<!-- 1 -->
				<tr>
					<td><g:Fieldlabel text="Position Description" isRequired="true" /></td>
					<td width="300">
						<s:fielderror fieldName="locDODBean.position_name" /> 
						<s:textfield name="locDODBean.position_name" size="30" maxlength="100" 
						onMouseover="showTextToolTip(this.value, 100)" onMouseout="hideTextToolTip()"  />
					</td>
					
					<td><g:Fieldlabel text="Department Description" isRequired="true" /></td>
					<td>
						<s:fielderror fieldName="locDODBean.deptNm" /> 
						<s:textfield name="locDODBean.deptNm" size="30" maxlength="50" readonly="true" cssClass="readOnlyTextBox"
						onMouseover="showTextToolTip(this.value, 200)" onMouseout="hideTextToolTip()"  />
						<s:hidden name="locDODBean.department_cd" />
						<g:Lookup 
							  lookupID="lookUpDept"
					          fieldNames="department_name,department_id"
							  columnNames="Department Description"
						      textFieldNames="locDODBean.deptNm,locDODBean.department_cd"
						      actionName="LocationAction.action" 
						      task="lookUpDept" 
							  lookupTitle="Department Description"
						      height="200"
						      width="350"
						/>
					</td>
				</tr>
			<!-- 1 -->
			<!-- 2 -->
				<tr>
					<td><g:Fieldlabel text="Active" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="locDODBean.del_flag" /> 
						<s:select name="locDODBean.del_flag" label="Active"
							list="delFlagDesc" listKey="key" listValue="value" headerKey="N" />
					</td>
			<!-- 2 -->
			</table>
	
	<table width="100%">
		<tr>
			<td align="right">
 				<g:MultiEntryButton task="okClickForLocationDOD" 
	 								buttonId="vessel.master.location.tab1.detail.ok" 
	 								buttonLabel="OK" 
	 								gridID="location_position_grid_id"/>
			</td>
		</tr>
	</table>
	
	<g:Grid tableLabel="Position:"
			fieldNames="position_name,deptNm,delFlagDesc"
			columnNames="Position Description,Department,Active"
			columnLengths="20,20,10"
			hyperLinkdField="position_name" 
			primaryKeys="loc_cat_cd,location_cd,position_cd,department_cd"
			actionName="LocationPositionAction.action" 
			task="onGridClickLocationDOD" 
			tableHeightInPx="190"
			gridID="location_position_grid_id"
			conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
	/>
	
	
	</div>

	
	</div></div>
	
	<table width=100% >
	   	<tr align="right">
			<td align=right>
				<g:SubmitButton buttonId="vessel.master.location.tab1.detail.done" 
								buttonLabel="Done"/></td>
		</tr>
	</table>
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Location Show Page" 
						     linkAccessId="vessel.master.location.show"
						     task="show" />	          
			</td>
		</tr>
	</table>
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
</s:form>
 <jsp:include page="/jsp/common/footer.jsp"  />	
 
 <script type="text/javascript">

 <%
 Object isPageDisableModeEnabled = request.getAttribute("_DISABLE_MODE_ENABLED");
 %>
 <% if(isPageDisableModeEnabled != null && ((String)isPageDisableModeEnabled).equals("true")){ %>
 	changeInputsForApproval();
 <%}%>	


function  changeInputsForApproval()
{
	
		var els = document.getElementsByTagName('select');
		for(var i=0;i<els.length;i++ )
		{	
				els[i].disabled=true;
		}
	  	els = document.getElementsByTagName('textarea');
	    els = document.getElementsByTagName('input');
		for(var i=0;i<els.length;i++ )
		{
		    if(els[i].type=='text' || els[i].type=='password')
		    { 
		    	els[i].className='readOnlyTextBox';
		     	els[i].readOnly=true;
		    }
		    if(els[i].type=='button'|| els[i].type=='file')
		    {
		    	els[i].disabled=true;
		    }
		    if(els[i].type=='submit')
		    {
		    	els[i].disabled=false;
		    }
		}
	
}


</script>
</body>
</html>
