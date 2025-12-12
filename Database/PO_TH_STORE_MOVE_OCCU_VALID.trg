CREATE OR REPLACE TRIGGER EPISVOC."PO_TH_STORE_MOVE_OCCU_VALID" before insert or update on PO_TH_STORE_MOVE_OCCU
for each row
DECLARE
l_so_qty      number(12,3):=0;
l_occu_qty    number(12,3):=0;
l_CRO_qty     number(12,3):=0;
l_release_qty  number(12,3):=0;
EX_QTY_ERROR1  EXCEPTION;
EX_QTY_ERROR2  EXCEPTION;
PRAGMA AUTONOMOUS_TRANSACTION;
begin
 if :new.OPERATION_TYPE = 'CO' THEN
     begin
     select QUANTITY 
     into l_so_qty
     from PO_T_STORE_ORDER a
     where STORE_ORDER_ID=:new.STORE_ORDER_ID
     and ORDER_TYPE in ('R','S');
     exception when no_data_found then
     l_so_qty:=0;
     end;
 
     if inserting then
         begin
         select sum(QUANTITY) 
         into l_occu_qty
         from PO_TH_STORE_MOVE_OCCU
         where STORE_ORDER_ID=:new.STORE_ORDER_ID 
         and OPERATION_TYPE = 'CO';  
        exception when no_data_found then
        l_occu_qty:=0;
        end;   
     end if;
 
     if updating then
         begin
         select sum(QUANTITY) 
         into l_occu_qty
         from PO_TH_STORE_MOVE_OCCU
         where STORE_ORDER_ID=:new.STORE_ORDER_ID
         and OCCUPANCY_ID <> :old.OCCUPANCY_ID
         and OPERATION_TYPE = 'CO';
         exception when no_data_found then
         l_occu_qty:=0;
         end;
     end if;

     if :new.QUANTITY > nvl(l_so_qty,0)-nvl(l_occu_qty,0) then
     raise EX_QTY_ERROR1;
     --raise_application_error(-20000,'Error Qty is greater than store order qty');
     end if;
 elsif :new.OPERATION_TYPE = 'CR' THEN 
     begin
     select SUM(NVL(QUANTITY,0)) 
     into l_CRO_qty
     from PO_T_CARGO_RELEASE_TR a
     where STORE_ORDER_ID=:new.STORE_ORDER_ID;
     exception when no_data_found then
     l_CRO_qty:=0;
     end;
 
     if inserting then
         begin
         select sum(NVL(QUANTITY,0)) 
         into l_release_qty
         from PO_TH_STORE_MOVE_OCCU
         where STORE_ORDER_ID=:new.STORE_ORDER_ID
         and OPERATION_TYPE = 'CR';
         exception when no_data_found then
         l_release_qty:=0;
         end;     
     end if;
 
     if updating then
         begin
         select sum(NVL(QUANTITY,0)) 
         into l_release_qty
         from PO_TH_STORE_MOVE_OCCU
         where STORE_ORDER_ID=:new.STORE_ORDER_ID
         and OCCUPANCY_ID <> :old.OCCUPANCY_ID
         and OPERATION_TYPE = 'CR';
        exception when no_data_found then
        l_release_qty:=0;
        end;
     end if;
--RAISE_application_error(-20000,'CRO '||l_CRO_qty||'-CR-'||l_release_qty||'-new-'||:new.QUANTITY);
     if :new.QUANTITY > nvl(l_CRO_qty,0)-NVL(l_release_qty,0) then
     raise EX_QTY_ERROR2;
     --raise_application_error(-20000,'Error Qty is greater than store order qty');
     end if;  
 end if;
EXCEPTION 
WHEN EX_QTY_ERROR1 THEN
raise_application_error(-20000,'Occupancy QTY should not be greater than Store order QTY');
WHEN EX_QTY_ERROR2 THEN
 RAISE_application_error(-20000,'Release QTY should not be greater than Release order QTY');
end;
/

ALTER TRIGGER EPISVOC.PO_TH_STORE_MOVE_OCCU_VALID DISABLE
/




