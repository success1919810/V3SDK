package yocal.success.request;

import com.google.gson.Gson;
import yocal.success.response.BaseResponse;

/**
 * @author: success
 * @date: 2025/9/12 16:24
 * @version: v1.0.0
 * @description: TODO
 **/
public class AccountTransQuery extends BaseRequest<BaseResponse> {
    private String associatedInfo;
    private String idList;
    private String startDate;
    private String endDate;
    private String startDateTime;
    private String endDateTime;
    private String orgCodeList;
    private String orgNameList;
    private String bankCodeList;
    private String accountNumberList;
    private Integer pageNo;
    private Integer pageSize;
    private String startCreatedTime;
    private String endCreatedTime;
    private String startUpdateTime;
    private String endUpdateTime;
    private String transWay;
    private String deletedState;
    private String auditStateList;

    public AccountTransQuery() {

    }

    public void setAssociatedInfo(String associatedInfo) {
        this.associatedInfo = associatedInfo;
    }

    public void setIdList(String idList) {
        this.idList = idList;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setStartDateTime(String startDateTime) {
        this.startDateTime = startDateTime;
    }

    public void setEndDateTime(String endDateTime) {
        this.endDateTime = endDateTime;
    }

    public void setOrgCodeList(String orgCodeList) {
        this.orgCodeList = orgCodeList;
    }

    public void setOrgNameList(String orgNameList) {
        this.orgNameList = orgNameList;
    }

    public void setBankCodeList(String bankCodeList) {
        this.bankCodeList = bankCodeList;
    }

    public void setAccountNumberList(String accountNumberList) {
        this.accountNumberList = accountNumberList;
    }

    public void setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public void setStartCreatedTime(String startCreatedTime) {
        this.startCreatedTime = startCreatedTime;
    }

    public void setEndCreatedTime(String endCreatedTime) {
        this.endCreatedTime = endCreatedTime;
    }

    public void setStartUpdateTime(String startUpdateTime) {
        this.startUpdateTime = startUpdateTime;
    }

    public void setEndUpdateTime(String endUpdateTime) {
        this.endUpdateTime = endUpdateTime;
    }

    public void setTransWay(String transWay) {
        this.transWay = transWay;
    }

    public void setDeletedState(String deletedState) {
        this.deletedState = deletedState;
    }

    public void setAuditStateList(String auditStateList) {
        this.auditStateList = auditStateList;
    }

    @Override
    public void buildBizContent() {
        Gson gson = new Gson();
        java.util.Map<String, Object> bizMap = new java.util.HashMap<>();

        // 添加所有字段到Map中，包括null值，以保持与可工作代码的一致性
        bizMap.put("associated_info", associatedInfo);
        bizMap.put("id_list", idList);
        bizMap.put("start_date", startDate);
        bizMap.put("end_date", endDate);
        bizMap.put("start_date_time", startDateTime);
        bizMap.put("end_date_time", endDateTime);
        bizMap.put("org_code_list", orgCodeList);
        bizMap.put("org_name_list", orgNameList);
        bizMap.put("bank_code_list", bankCodeList);
        bizMap.put("account_number_list", accountNumberList);
        bizMap.put("page_no", pageNo);
        bizMap.put("page_size", pageSize);
        bizMap.put("start_created_time", startCreatedTime);
        bizMap.put("end_created_time", endCreatedTime);
        bizMap.put("start_update_time", startUpdateTime);
        bizMap.put("end_update_time", endUpdateTime);
        bizMap.put("trans_way", transWay);
        bizMap.put("deleted_state", deletedState);
        bizMap.put("audit_state_list", auditStateList);

        this.bizContent = gson.toJson(bizMap);
    }

    @Override
    public Class<BaseResponse> getResponseClass() {
        return BaseResponse.class;
    }

    @Override
    public String getAddress() {
        return "/v3/account/trans/query";
    }

    @Override
    public String getMethod() {
        return "POST";
    }
}
