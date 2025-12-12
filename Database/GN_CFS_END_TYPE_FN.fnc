CREATE OR REPLACE function EPISVOC.gn_cfs_end_type_fn (p_ass_type varchar2)
return varchar2
is
l_end_type   varchar2 (3);
begin
    begin
        select END_TYPE into l_end_type from GN_M_SERVICE_CFS_END 
        where CFS_TYPE = p_ass_type;
        exception when no_data_found then
        l_end_type := null;
    end;
return (l_end_type); 
end; 
/

