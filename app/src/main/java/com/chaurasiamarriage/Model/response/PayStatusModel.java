package com.chaurasiamarriage.Model.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class PayStatusModel {
    @SerializedName("status")
    @Expose
    private Boolean status;
    @SerializedName("message")
    @Expose
    private String message;
    @SerializedName("trans")
    @Expose
    private Trans trans;

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Trans getTrans() {
        return trans;
    }

    public void setTrans(Trans trans) {
        this.trans = trans;
    }

    public class Trans {

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("token")
        @Expose
        private String token;
        @SerializedName("package_id")
        @Expose
        private String packageId;
        @SerializedName("amount")
        @Expose
        private String amount;
        @SerializedName("order_id")
        @Expose
        private String orderId;
        @SerializedName("trans_id")
        @Expose
        private String transId;
        @SerializedName("traking_id")
        @Expose
        private String trakingId;
        @SerializedName("bank_ref_no")
        @Expose
        private String bankRefNo;
        @SerializedName("order_status")
        @Expose
        private String orderStatus;
        @SerializedName("status")
        @Expose
        private String status;
        @SerializedName("pay_mode")
        @Expose
        private String payMode;
        @SerializedName("mobile")
        @Expose
        private String mobile;
        @SerializedName("remark")
        @Expose
        private String remark;
        @SerializedName("created_at")
        @Expose
        private String createdAt;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getToken() {
            return token;
        }

        public void setToken(String token) {
            this.token = token;
        }

        public String getPackageId() {
            return packageId;
        }

        public void setPackageId(String packageId) {
            this.packageId = packageId;
        }

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getTransId() {
            return transId;
        }

        public void setTransId(String transId) {
            this.transId = transId;
        }

        public String getTrakingId() {
            return trakingId;
        }

        public void setTrakingId(String trakingId) {
            this.trakingId = trakingId;
        }

        public String getBankRefNo() {
            return bankRefNo;
        }

        public void setBankRefNo(String bankRefNo) {
            this.bankRefNo = bankRefNo;
        }

        public String getOrderStatus() {
            return orderStatus;
        }

        public void setOrderStatus(String orderStatus) {
            this.orderStatus = orderStatus;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getPayMode() {
            return payMode;
        }

        public void setPayMode(String payMode) {
            this.payMode = payMode;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
        }

    }
}
