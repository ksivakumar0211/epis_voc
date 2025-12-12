CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_TYPE_OF_OP_ZONEB_VW
(TYPE_ID, TYPE, OPERATION_ID)
AS 
select rownum type_id,type,OPERATION_ID from 
(select distinct type , OPERATION_ID from CHLP_MANSCALE_FOR_ZONEB 
where type is not null)
/



