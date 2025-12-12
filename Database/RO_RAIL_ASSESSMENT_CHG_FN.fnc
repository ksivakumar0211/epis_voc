CREATE OR REPLACE FUNCTION "RO_RAIL_ASSESSMENT_CHG_FN" (
p_private_flag                          varchar2,
p_loco_flag                              varchar2,
p_cargo_cont_flag                   varchar2,
p_cargo_cd                           varchar2,
p_cargo_qty                           varchar2 default null,
p_no_loaded_20                       number default null,
p_no_loaded_above_20               number default null,
p_no_empty_20                       number default null,
p_no_empty_above_20                   number default null,
p_agent_cd                           varchar2
)
return number IS
l_val                                 number:=0;
l_no_loaded_20_val                number:=0;
l_no_loaded_above_20_val          number:=0;
l_no_empty_20_val                    number:=0;
l_no_empty_above_20_val          number:=0;
l_rate_value                       number:=0;
l_loaded_20_rate_value            number:=0;
l_empty_20_rate_value            number:=0;
l_loaded_above_20_rate_value    number:=0;
l_empty_above_20_rate_value     number:=0;
l_pval                            TC_GN_M_SYSTEMPARAMS.PVAL%type;
BEGIN
    begin
     select pval into l_pval from TC_GN_M_SYSTEMPARAMS
     where pkey = 'ro.ass.agentCd';
     exception
     when no_data_found then
      raise_application_error(-20001,'Agent Code is not present in the System Parameters...');
    end;

    if l_pval = p_agent_cd then
         begin
             select DISTINCT RATE_AMT/nvl(CARGO_UNIT,1) into l_rate_value
             from RO_M_SIDING_CHARGE e
             where e.CARGO_CONT_FLAG = p_cargo_cont_flag
             --and e.LOCO_FLAG = p_loco_flag
             AND e.PRIVATE_FLAG = p_private_flag
             and e.AGENT_CD is not null
             and e.DEL_FLAG = 'N'
             and e.EFF_TO_DT is null;
         exception
           when no_data_found then
              raise_application_error(-20001,'Rate is not present in the Rate Master...');
           when too_many_rows then
              raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
         end;
        l_val := p_cargo_qty * l_rate_value;

    else

        if p_private_flag = 'Y' then
           begin
                select DISTINCT RATE_AMT/nvl(CARGO_UNIT,1) into l_rate_value
                from RO_M_SIDING_CHARGE e
                where e.PRIVATE_FLAG = p_private_flag
                --AND e.LOCO_FLAG = p_loco_flag
                and e.AGENT_CD is null
                and e.DEL_FLAG = 'N'
                and e.EFF_TO_DT is null;
            exception
              when no_data_found then
                 raise_application_error(-20001,'Rate is not present in the Rate Master...');
              when too_many_rows then
                 raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
            end;
            l_val := p_cargo_qty * l_rate_value;

        elsif p_private_flag = 'N' then
            if p_cargo_cont_flag = 'C' then
                    begin
                        select RATE_AMT/nvl(CARGO_UNIT,1) into l_rate_value
                        from RO_M_SIDING_CHARGE e
                        where e.CARGO_CONT_FLAG = p_cargo_cont_flag
                        and e.LOCO_FLAG = p_loco_flag
                        and e.PRIVATE_FLAG = p_private_flag
                        and e.AGENT_CD is null
                        and e.DEL_FLAG = 'N'
                        and e.EFF_TO_DT is null;
                    exception
                      when no_data_found then
                         raise_application_error(-20001,'Rate is not present in the Rate Master...');
                      when too_many_rows then
                         raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
                    end;
                l_val := p_cargo_qty * l_rate_value;
            elsif p_cargo_cont_flag = 'T' then

                      if p_no_loaded_20 is not null then

                        begin
                            select RATE_AMT/nvl(CARGO_UNIT,1) into l_loaded_20_rate_value
                            from RO_M_SIDING_CHARGE e
                            where e.CARGO_CONT_FLAG = p_cargo_cont_flag
                            and e.LOCO_FLAG = p_loco_flag
                            and e.PRIVATE_FLAG = p_private_flag
                            and e.LOAD_EMPTY_FLAG = 'L'
                            and e.CONT_SIZE_FLAG  = 'T'
                            and e.DEL_FLAG = 'N'
                            and e.EFF_TO_DT is null;
                        exception
                          when no_data_found then
                             raise_application_error(-20001,'Rate is not present in the Rate Master...');
                          when too_many_rows then
                             raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
                        end;
                    else
                         l_loaded_20_rate_value := 0;
                    end if;
                    if p_no_loaded_above_20 is not null then

                        begin
                            select RATE_AMT/nvl(CARGO_UNIT,1) into l_loaded_above_20_rate_value
                            from RO_M_SIDING_CHARGE e
                            where e.CARGO_CONT_FLAG = p_cargo_cont_flag
                            and e.LOCO_FLAG = p_loco_flag
                            and e.PRIVATE_FLAG = p_private_flag
                            and e.LOAD_EMPTY_FLAG = 'L'
                            and e.CONT_SIZE_FLAG  = 'F'
                            and e.DEL_FLAG = 'N'
                            and e.EFF_TO_DT is null;
                        exception
                          when no_data_found then
                             raise_application_error(-20001,'Rate is not present in the Rate Master...');
                          when too_many_rows then
                             raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
                        end;
                    else
                         l_loaded_above_20_rate_value := 0;
                    end if;
                    if p_no_empty_20 is not null then
                        begin
                            select RATE_AMT/nvl(CARGO_UNIT,1) into l_empty_20_rate_value
                            from RO_M_SIDING_CHARGE e
                            where e.CARGO_CONT_FLAG = p_cargo_cont_flag
                            and e.LOCO_FLAG = p_loco_flag
                            and e.PRIVATE_FLAG = p_private_flag
                            and e.LOAD_EMPTY_FLAG = 'E'
                            and e.CONT_SIZE_FLAG  = 'T'
                            and e.DEL_FLAG = 'N'
                            and e.EFF_TO_DT is null;
                        exception
                          when no_data_found then
                             raise_application_error(-20001,'Rate is not present in the Rate Master...');
                          when too_many_rows then
                             raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
                        end;
                    else
                         l_empty_20_rate_value := 0;
                    end if;
                    if p_no_empty_above_20 is not null then
                        begin
                            select RATE_AMT/nvl(CARGO_UNIT,1) into l_empty_above_20_rate_value
                            from RO_M_SIDING_CHARGE e
                            where e.CARGO_CONT_FLAG = p_cargo_cont_flag
                            and e.LOCO_FLAG = p_loco_flag
                            and e.PRIVATE_FLAG = p_private_flag
                            and e.LOAD_EMPTY_FLAG = 'E'
                            and e.CONT_SIZE_FLAG  = 'F'
                            and e.DEL_FLAG = 'N'
                            and e.EFF_TO_DT is null;
                        exception
                          when no_data_found then
                             raise_application_error(-20001,'Rate is not present in the Rate Master...');
                          when too_many_rows then
                             raise_application_error(-20001,'Rate is present in the Rate Master, but in duplicate manner...');
                        end;
                    else
                         l_empty_above_20_rate_value := 0;
                    end if;

                    l_val := nvl(p_no_loaded_20,0) * l_loaded_20_rate_value +
                                nvl(p_no_loaded_above_20,0) * l_loaded_above_20_rate_value +
                             nvl(p_no_empty_20,0) * l_empty_20_rate_value +
                             nvl(p_no_empty_above_20,0) * l_empty_above_20_rate_value ;

                end if;
        end if;
    end if;
  return (l_val);
END; 
/

