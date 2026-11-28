package org.jeecg.modules.wms.config;

/**
 * @author Mr.M
 * @version 1.0
 * @description Warehouse dictionary values
 * @date 2025/5/20 18:01
 */
public enum WarehouseDictEnum {

 
    STATUS_CREATED("CREATED", "Create"),
    STATUS_ACTIVE("ACTIVE", "Enable"),
    STATUS_INACTIVE("INACTIVE", "Disable"),

 
    OUTBOUND_CREATED("CREATED", "Created"),
    OUTBOUND_SUBMIT_AUDIT("SUBMITTED", "Submitted forreview"),
    OUTBOUND_APPROVED("APPROVED", "Audited"),
    OUTBOUND_REJECTED("REJECTED", "Auditfailed"),
    OUTBOUND_ALLOCATED("ALLOCATED", "Distribution"),
    OUTBOUND_FAILED("ALLOCATED_FAILED", "DistributionFailed"),
    OUTBOUND_PICKING("PICKING", "In thepick-up."),
    OUTBOUND_PICKED("PICKED", "Quick,clear."),

 
 
    OUTBOUND_PACKED("PACKED", "Packed"),
    OUTBOUND_SHIPPED("SHIPPED", "Delivery"),
    OUTBOUND_CANCELED("CANCELED", "Canceled"),

 
    OUTBOUND_DETAIL_CREATED("CREATED", "Created"),
    OUTBOUND_DETAIL_ALLOCATED("ALLOCATED", "Distribution"),
 
    OUTBOUND_DETAIL_FAILED("ALLOCATED_FAILED", "DistributionFailed"),
    OUTBOUND_DETAIL_PICKING("PICKING", "In thepick-up."),
    OUTBOUND_DETAIL_PICKED("PICKED", "Quick,clear."),
 
 
    OUTBOUND_DETAIL_PACKED("PACKED", "Packed"),
    OUTBOUND_DETAIL_SHIPPED("SHIPPED", "Delivery"),
    OUTBOUND_DETAIL_CANCELED("CANCELED", "Canceled"),

 
    INBOUND_INITIAL("INITIAL", "Initial"),
    INBOUND_SUBMIT_AUDIT("SUBMITTED", "Submitted forreview"),
    INBOUND_APPROVED("APPROVED", "Audited"),
    INBOUND_REJECTED("REJECTED", "Auditfailed"),
    INBOUND_RECEIVING("RECEIVING", "Inreceipt."),
    INBOUND_RECEIVED("RECEIVED", "Repossessioncomplete."),
    INBOUND_PUTAWAYING("PUTAWAYING", "Up theshelf."),
    INBOUND_PUTAWAYED("PUTAWAYED", "Upboardcomplete."),
    INBOUND_CLOSED("CLOSED", "Closed"),
    INBOUND_CANCELED("CANCELED", "Cancelled"),

 
    INBOUND_DETAIL_INITIAL("INITIAL", "Initial"),
    INBOUND_DETAIL_RECEIVING("RECEIVING", "Inreceipt."),
    INBOUND_DETAIL_RECEIVED("RECEIVED", "Repossessioncomplete."),
 
    INBOUND_DETAIL_PUTAWAYED("PUTAWAYED", "Upboardcomplete."),
    INBOUND_DETAIL_CLOSED("CLOSED", "Closed"),
    INBOUND_DETAIL_CANCELED("CANCELED", "Cancelled"),

 
    AREA_TEMPORARY("TEMPORARY_AREA", "Retention"),
    AREA_STORAGE("STORAGE_AREA", "Storage"),
    AREA_PICKING("PICKING_AREA", "Selection"),

 
    WAREHOUSE_FINISHED_GOODS("FINISHED_GOODS", "Thefinishedwarehouse."),
    WAREHOUSE_RAW_MATERIAL("RAW_MATERIAL", "Rawmaterialwarehouse"),
    WAREHOUSE_SEMI_FINISHED("SEMI_FINISHED", "Half-finishedwarehouse."),


 
    LOCATION_GROUND("GROUND_LOCATION", "Thepool."),
    LOCATION_LIGHT_SHELF("LIGHT_SHELF", "Lightshelf"),
    LOCATION_HEAVY_SHELF("HEAVY_SHELF", "Heavyshelf"),

 
    LOCATION_TYPE_RECEIVING("RECEIVING_LOC", "Repository"),
    LOCATION_TYPE_STORAGE("STORAGE_LOC", "Storage"),
    LOCATION_TYPE_PICKING("PICKING_LOC", "Selection"),
    LOCATION_TYPE_EXCEPTION("EXCEPTION_LOC", "Abnormalposition"),

 
    INBOUND_TYPE_PURCHASE("PURCHASE_IN", "ProcurementTreasury"),
    INBOUND_TYPE_FBA_RETURN("FBA_RETURN_IN", "FBARefund to thevault."),
    INBOUND_TYPE_OTHER("OTHER_IN", "OtherLibrary"),

 
    RECEIVING_GOOD("GOOD_PRODUCT", "Goodstuff."),
    RECEIVING_DEFECTIVE("DEFECTIVE_PRODUCT", "Badstuff."),
    RECEIVING_SAMPLE("SAMPLE_PRODUCT", "Samples"),
 
    INVENTORY_ATTRIBUTE_GOOD("GOOD_PRODUCT", "Goodstuff."),
    INVENTORY_ATTRIBUTE_DEFECTIVE("DEFECTIVE_PRODUCT", "Badstuff."),

 
    TASK_TYPE_RECEIVING("RECEIVING_TASK", "ReceivingTasks"),
    TASK_TYPE_PUTAWAY("PUTAWAY_TASK", "Upload"),
    TASK_TYPE_PICKING("PICKING_TASK", "sortTasks"),
    TASK_TYPE_PACKING("PACKING_TASK", "Packing up thetask."),

 
    TASK_STATUS_CREATED("CREATED", "Created"),
    TASK_STATUS_ASSIGNED("ASSIGNED", "Assigned"),
    TASK_STATUS_EXECUTING("EXECUTING", "Underimplementation"),
    TASK_STATUS_COMPLETED("COMPLETED", "Completed"),
    TASK_STATUS_CANCELED("CANCELED", "Dismissed"),

 
    INVENTORY_RECEIVING("RECEIVING", "Receipt"),
    INVENTORY_PUTAWAY("PUTAWAY", "Up!"),
    INVENTORY_ALLOCATION("ALLOCATION", "Allocation"),
    INVENTORY_PICKING("PICKING", "Picking."),
    INVENTORY_OUTBOUND("OUTBOUND", "Out of thelibrary."),
    INVENTORY_ADJUSTMENT("ADJUSTMENT", "Adjustment"),
    INVENTORY_TRANSFER("TRANSFER", "Redeployment"),










    WAVE_CREATED("CREATED", "Created"),
 
    WAVE_PICKING("PICKING", "In thepick-up."),
    WAVE_PICKED("PICKED", "Picking iscomplete."),
 
 
    WAVE_PACKED("PACKED", "Packingsdone."),
 
    WAVE_SHIPPED("SHIPPED", "Delivery"),
    WAVE_COMPLETED("COMPLETED", "Completed"),
    WAVE_CANCELED("CANCELED", "Canceled"),




    WAVESKU_PICKING("PICKING", "In thepick-up."),
    WAVESKU_PICKED("PICKED", "Picking iscomplete."),









    PACKAGE_STATUS_CREATED("CREATED", "Created"),
    PACKAGE_STATUS_PACKED("PACKED", "Packed"),
    PACKAGE_STATUS_SHIPPED("SHIPPED", "Delivery"),
    PACKAGE_STATUS_DELIVERED("DELIVERED", "Signed andreceived"),
    PACKAGE_STATUS_CANCELED("CANCELED", "Canceled"),





    PACKAGE_TYPE_STANDARD("STANDARD", "Standard"),
    PACKAGE_TYPE_BULK("BULK", "Big");


    private final String code;
    private final String desc;

    WarehouseDictEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static WarehouseDictEnum fromCode(String code) {
        for (WarehouseDictEnum value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        throw new IllegalArgumentException("UnknownEncoding: " + code);
    }

    // Getters
    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    @Override
    public String toString() {
        return code + ":" + desc;
    }
}
