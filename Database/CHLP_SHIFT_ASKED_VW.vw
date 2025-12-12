CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_SHIFT_ASKED_VW
(SRLNO, SHIFT_ID, SHIFT_NAME)
AS 
select srlno,SHIFT_ID, SHIFT_NAME from  
( 
select 1 srlno,SHIFT_ID, SHIFT_NAME from CHLP_M_SHIFT 
union 
select 2 srlno,SHIFT_ID||','||(select shift_id from CHLP_M_SHIFT where shift_id = 2) shift_id,  
SHIFT_NAME||'-'||(select shift_name from CHLP_M_SHIFT where shift_id = 2) shift_name  
from CHLP_M_SHIFT where shift_id = 1 
union 
select 2 srlno,SHIFT_ID||','||(select shift_id from CHLP_M_SHIFT where shift_id = 3) shift_id,  
SHIFT_NAME||'-'||(select shift_name from CHLP_M_SHIFT where shift_id = 3) shift_name  
from CHLP_M_SHIFT where shift_id = 2 
union 
select 2 srlno,SHIFT_ID||','||(select shift_id from CHLP_M_SHIFT where shift_id = 1) shift_id,  
SHIFT_NAME||'-'||(select shift_name from CHLP_M_SHIFT where shift_id = 1) shift_name  
from CHLP_M_SHIFT where shift_id = 3 
union 
select 3 srlno,SHIFT_ID||','||(select shift_id from CHLP_M_SHIFT where shift_id = 2)||','||(select shift_id from CHLP_M_SHIFT where shift_id = 3) shift_id,  
SHIFT_NAME||'-'||(select shift_name from CHLP_M_SHIFT where shift_id = 2)||'-'||(select shift_name from CHLP_M_SHIFT where shift_id = 3) shift_name  
from CHLP_M_SHIFT where shift_id = 1 
) 
order by 1
/



