CREATE OR REPLACE FUNCTION EPISVOC.GN_ADDITIONAL_CFS_FUNC (p_endorse_no varchar2) RETURN VARCHAR2 is
CURSOR c_cfs is select distinct cfs_no from gn_end_additional_cfs_hist where endorsement_no = p_endorse_no order by cfs_no;
l_cfs_str     varchar2 (400);
begin
for i in c_cfs
loop
l_cfs_str := l_cfs_str ||','||i.cfs_no;
end loop;
l_cfs_str := substr( l_cfs_str,2);
return (l_cfs_str);
end; 
/

