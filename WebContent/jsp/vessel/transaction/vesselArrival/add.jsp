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
	<s:form action="VesselArrivalAction" method="POST">
		<s:hidden name="task" value="addSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
	<div style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:70%;background-color: #F5FBFB;'>		
	<table>
		<!-- 1 -->
		<tr>
			<td><g:Fieldlabel text="Vessel No." isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.vessel_no" /> 
				<s:textfield name="bean.vessel_no" size="12" maxlength="10" readonly="true" cssClass="readOnlyTextBox"/> 
				<s:hidden name="bean.calinv_vcn" />
<%-- 				<s:hidden name="bean.mvMt" /> --%>
<%-- 				<s:hidden name="bean.vessel_name" /> --%>
								
<%-- 				<g:Lookup  --%>
<!-- 							  lookupID="lookUpVesselNumber" -->
<!-- 					          fieldNames="vessel_no,calinv_vcn,vessel_name,agent,party_cd,max_calinv_amd_number" -->
<!-- 							  columnNames="Vessel No,VCN,Vessel,Agent" -->
<!-- 						      textFieldNames="bean.vessel_no,bean.calinv_vcn,bean.vessel_name,bean.agent_name,bean.agent_cd,bean.calinv_amendment_number" -->
<!-- 						      actionName="VesselArrivalAction.action"  -->
<!-- 						      task="lookUpVesselNumber"  -->
<!-- 							  lookupTitle="Vessel No" -->
<!-- 						      height="200" -->
<!-- 						      width="700" -->
<!-- 						/> -->
<!-- Priyanka Added as per instruction of suvashis da -->
					<g:Lookup 
							  lookupID="lookUpVesselNumber"
					          fieldNames="vessel_no,mt_mv,vessel_name,agent,party_cd,max_calinv_amd_number,calinv_vcn"
							  columnNames="Vessel No,MV/MT,Vessel,Agent"
						      textFieldNames="bean.vessel_no,bean.mvMt,bean.vessel_name,bean.agent_name,bean.agent_cd,bean.calinv_amendment_number,bean.calinv_vcn"
						      actionName="VesselArrivalAction.action" 
						      task="lookUpVesselNumber" 
							  lookupTitle="Vessel No"
						      height="200"
						      width="700"
						/>
			
			</td>
			<td><g:Fieldlabel text="Vessel Name" isRequired="false" /></td>
				<td>
					<s:fielderror fieldName="bean.vessel_name" /> 
					<s:textfield name="bean.mvMt" size="5" readonly="true" cssClass="readOnlyTextBox"/> 
					<s:textfield name="bean.vessel_name" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
			</td>
			</tr>
		<!-- 1 -->
		<!-- 2 -->
		<tr>
			<td><g:Fieldlabel text="Agent" isRequired="true" /></td>
			<td>
			
			    <s:fielderror fieldName="bean.agent_name" /> 
			    <s:textfield name="bean.agent_name" size="25" readonly="true" cssClass="readOnlyTextBox"/> 
			    <s:hidden name="bean.agent_cd" />
			    <s:hidden name="bean.calinv_amendment_number" />
			</td>	
		
			<td><g:Fieldlabel text="Anchorage Date & Time" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.anchorage_dt_s" />
				<s:textfield name="bean.anchorage_dt_s" size="17" onblur='check_date(this,16)' />
				<FONT style="font-size:11px;font-family:Verdana" COLOR=red> (dd-mm-yyyy hh:mm)</FONT>
<!-- 				size="20" readonly="true"  -->
<!-- 					         cssClass="readOnlyTextBox" />					  -->
<!-- 				<input type=button class=calB  -->
<!-- 				onclick="g_Calendar.show(event,'bean.anchorage_dt_s',true,'dd-mm-yyyy')"> -->
			</td>	
			</tr>
		<!-- 2 -->
		<!-- 3 -->
		<tr>
			<td><g:Fieldlabel text="Vessel Speed" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.vessel_speed" />
				<s:textfield name="bean.vessel_speed" maxlength="6" size="7" cssClass="rightToLeft"/> 					 
			</td>	
			
			<td><g:Fieldlabel text="Wind Speed" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.wind_speed" />
				<s:textfield name="bean.wind_speed" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
		
		</tr>
		<!-- 3 -->
		<!-- 4 -->
		<tr>
		
			<td><g:Fieldlabel text="Latitude" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.lattitude" />
				<s:textfield name="bean.lattitude" maxlength="20" size="20" /> 				 
			</td>	
			
			<td><g:Fieldlabel text="Longitude" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.longitude" />
				<s:textfield name="bean.longitude" maxlength="20" size="20" /> 				 
			</td>	
		
		</tr>
		<!-- 4 -->
		<!-- 4.5 -->
		<tr>
			<td><g:Fieldlabel text="Bearing from Lighthouse" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.bearing_from_lthouse" />
				<s:textfield name="bean.bearing_from_lthouse" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
			
			<td><g:Fieldlabel text="Distance from Lighthouse" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.dist_from_lthouse" />
				<s:textfield name="bean.dist_from_lthouse" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
		
			</tr>
		<!-- 4.5 -->
		<!-- 4.6 -->
		<tr>
			<td><g:Fieldlabel text="Bearing from North Break Water" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.bearing_from_lthouse_nb" />
				<s:textfield name="bean.bearing_from_lthouse_nb" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
			
			<td><g:Fieldlabel text="Distance from North Break Water" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.dist_from_lthouse_nb" />
				<s:textfield name="bean.dist_from_lthouse_nb" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
	
		</tr>
		<tr>
			<td><g:Fieldlabel text="Depth of the water" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.depth_water" />
				<s:textfield name="bean.depth_water" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
			
			<td><g:Fieldlabel text="Distance From Fairway Buoy" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.fairway_buoy" />
				<s:textfield name="bean.fairway_buoy" maxlength="6" size="7" cssClass="rightToLeft"/> 				 
			</td>	
			
		</tr>
		<!-- 4.6 -->
		<!-- 5--> <!-- pRIYANKA sTARTS -->
		<tr>
				<td><g:Fieldlabel text="Draught Forward (Mtr)" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.draught_fwd" /> 
					<s:textfield name="bean.draught_fwd" size="17" />     						
				</td>
				<td><g:Fieldlabel text="Draught Aft (Mtr)" isRequired="true" /></td>
				<td>
				<s:fielderror fieldName="bean.draught_aft" /> 
					<s:textfield name="bean.draught_aft" size="17" />     						
		</tr>
				
		<!-- 5 --><!-- pRIYANKA eNDS -->
		<!-- 6 -->
		<tr>
			
			
			<td><g:Fieldlabel text="Remark" isRequired="false" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.remark" />
				
				<s:textarea name="bean.remark" rows="3" cols="15"/>				 
			</td>	
		</tr>
		<!-- 6 -->
	</table>
	</div>
	<table width="100%">
		<tr>			
			<td align="center">
					<g:SubmitButton buttonId="vessel.transaction.vesselArrival.add.save" classStyle="button_example"
									buttonLabel="Save"/>
			</td>
		</tr>
		</table>	
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Vessel Arrival Show" 
						     linkAccessId="vessel.transaction.vesselArrival.show"
						     task="show" />	          
			</td>
		</tr>
		</table>
		
		<br>
		<g:Grid tableLabel="Vessel Arrival added by this user after his/her last login:"
					detailLinkAccessID="vessel.transaction.vesselArrival.show.grid.hyperlink"
			        fieldNames="vessel_no,anchorage_dt_s,lattitude,longitude,bearing_from_lthouse,vessel_speed"
					columnNames="Vessel No,Anchorage Date,Latitude,Longitude,Distance From Lighthouse,Vessel Speed"
					columnLengths="15,15,10,10,10,10"
					hyperLinkdField="vessel_no" 
					primaryKeys="vessel_no"
					actionName="VesselArrivalAction.action" 
					task="edit" 
					tableHeightInPx="150" 						
					
			/>
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
</body>

</html>
