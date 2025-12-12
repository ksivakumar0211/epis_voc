CREATE OR REPLACE TRIGGER EPISVOC."PO_T_LOAD_LIST_VALID" before insert or update ON EPISVOC.PO_T_LOAD_LIST for each row
DECLARE
l_load_qty      number(12,3):=0;
l_dc_qty        number(12,3):=0;
l_cargo_block   number(1):=0;
EX_QTY_ERROR1   EXCEPTION;
EX_QTY_ERROR2   EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin
    begin
     select count(*)
     into l_cargo_block
     from PO_T_CARGO_BLOCK_TR
     where IA_EA_NO=:new.IA_EA_NO
     and :new.CREATED_ON between BLOCKING_FROM_DT and BLOCKING_TO_DT;
     exception when no_data_found then
     l_cargo_block:=0;
     end;
     if  l_cargo_block > 0
     then raise EX_QTY_ERROR2;
     end if;
     
     begin
     select SUM(NVL(DC_QTY,0)) 
     into l_dc_qty
     from PO_T_DOCK_CHALLAN_TR a
     where EA_NO=:new.IA_EA_NO
     and ITEM_NO=:new.ITEM_NO
     and SB_NO=:new.SB_NO
     and SB_DATE=:new.SB_DT;
     exception when no_data_found then
     l_dc_qty:=0;
     end;

     if inserting then
        begin
        select SUM(NVL(QTY,0)) 
        into l_load_qty
        from PO_T_LOAD_LIST a
        where IA_EA_NO=:new.IA_EA_NO
        and ITEM_NO=:new.ITEM_NO;
        exception when no_data_found then
        l_load_qty:=0;
        end;
     end if;
 
     if updating then
         begin
         select SUM(NVL(QTY,0)) 
         into l_load_qty
         from PO_T_LOAD_LIST a
         where IA_EA_NO=:new.IA_EA_NO
         and ITEM_NO=:new.ITEM_NO
         and LOAD_LIST_ID<>:old.LOAD_LIST_ID;
         exception when no_data_found then
         l_load_qty:=0;
         end;
     end if;

     if :new.QTY > nvl(l_dc_qty,0)-nvl(l_load_qty,0) then
     raise EX_QTY_ERROR1;
     --raise_application_error(-20000,'Error Qty is greater than store order qty');
     end if;
EXCEPTION 
WHEN EX_QTY_ERROR1 THEN
raise_application_error(-20000,'Load list QTY should not be greater than cargo received dock chit QTY ');
WHEN EX_QTY_ERROR2 THEN
raise_application_error(-20000,'Import Application Is blocked By Custom');
end;
/




