CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_DESG_VW
(DESIGNATION_ID, DESIGNATION_NAME, SHORT_DESG)
AS 
select distinct desig.designation_id,desig.designation_name,desig.short_desg from chlp_m_designation desig,chlp_m_department d, chlp_m_employee e
where desig.act_deact_flag = 'N'
and d.department_id IN (select value  from system_parameters where description = 'CHLP DEPERTMENT ID')
and d.department_id = e.department_id
and desig.designation_id = e.designation_id
and desig.short_desg IN ('OBS','TC','MAI','WM','SM','MAZ')
order by decode(desig.short_desg,'OBS',1,'TC',2,'MAI',3,'WM',4,'SM',5,'MAZ',6,7)
/



