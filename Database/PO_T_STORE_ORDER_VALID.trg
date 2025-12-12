CREATE OR REPLACE TRIGGER EPISVOC."PO_T_STORE_ORDER_VALID" before insert or update ON EPISVOC.PO_T_STORE_ORDER for each row
DECLARE
l_so_qty           number(12,3):=0;
l_IAEA_qty         number(12,3):=0;
l_logsheet_qty     number(12,3):=0;
l_cargo_block      number(1):=0;
EX_QTY_ERROR1      EXCEPTION;
EX_QTY_ERROR2      EXCEPTION;

PRAGMA AUTONOMOUS_TRANSACTION;
begin
     begin
     select count(*)
     into l_cargo_block
     from PO_T_CARGO_BLOCK_TR
     where IA_EA_NO=:new.IA_EA_NO
     and :new.STORE_ORDER_DATE between BLOCKING_FROM_DT and BLOCKING_TO_DT;
     exception when no_data_found then
     l_cargo_block:=0;
     end;
     if  l_cargo_block > 0
     then raise EX_QTY_ERROR2;
     end if;
     
     begin
     select NVL(QUANTITY_WEIGHT,0) 
     into l_IAEA_qty
     from PO_TD_IA_EA_CONV_CARGO a
     where IA_EA_NO=:new.IA_EA_NO
     and ITEM_NO=:new.ITEM_NO;
     exception when no_data_found then
     l_IAEA_qty:=0;
     end;
     
     begin
     select SUM(NVL(QTY,0)) 
     into l_logsheet_qty
     from PO_TD_LOGSHEET_CAR_TR a
     where IA_EA_NO=:new.IA_EA_NO
     and ITEM_NO=:new.ITEM_NO;
     exception when no_data_found then
     l_logsheet_qty:=0;
     end;
 
     if inserting then
        begin
        select SUM(NVL(QUANTITY,0)) 
        into l_so_qty
        from PO_T_STORE_ORDER a
        where IA_EA_NO=:new.IA_EA_NO
        and ITEM_NO=:new.ITEM_NO;
        exception when no_data_found then
        l_so_qty:=0;
        end;
     end if;
 
     if updating then
         begin
         select SUM(NVL(QUANTITY,0)) 
         into l_so_qty
         from PO_T_STORE_ORDER a
         where IA_EA_NO=:new.IA_EA_NO
         and ITEM_NO=:new.ITEM_NO
         and STORE_ORDER_ID<>:old.STORE_ORDER_ID;
         exception when no_data_found then
         l_so_qty:=0;
         end;
     end if;

     if :new.QUANTITY > greatest(nvl(l_IAEA_qty,0),nvl(l_logsheet_qty,0))-nvl(l_so_qty,0) then
     raise EX_QTY_ERROR1;
     --raise_application_error(-20000,'Error Qty is greater than store order qty');
     end if;
EXCEPTION 
WHEN EX_QTY_ERROR1 THEN
raise_application_error(-20000,'Store Order QTY should not be greater than IA-EA QTY or Logsheet QTY');
WHEN EX_QTY_ERROR2 THEN
raise_application_error(-20000,'Import Application Is blocked By Custom');
end;
/

ALTER TRIGGER EPISVOC.PO_T_STORE_ORDER_VALID DISABLE
/




