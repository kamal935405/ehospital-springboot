package com.EhospitalApp.dto;

public class ReceiptItem {
	
	 private String serviceName;
	    private String quantity;
	    private String rate;
	    private String gst;
	    private String netAmount;
		public String getServiceName() {
			return serviceName;
		}
		public void setServiceName(String serviceName) {
			this.serviceName = serviceName;
		}
		public String getQuantity() {
			return quantity;
		}
		public void setQuantity(String quantity) {
			this.quantity = quantity;
		}
		public String getRate() {
			return rate;
		}
		public void setRate(String rate) {
			this.rate = rate;
		}
		public String getGst() {
			return gst;
		}
		public void setGst(String gst) {
			this.gst = gst;
		}
		public String getNetAmount() {
			return netAmount;
		}
		public void setNetAmount(String netAmount) {
			this.netAmount = netAmount;
		}
	    
	    
	    

}
