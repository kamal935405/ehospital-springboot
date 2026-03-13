package com.EhospitalApp.dto;

public interface ReceiptItemProjection {

	Integer getServiceCode();

	String getServiceName();

	Double getQuantity();

	Double getRate();

	Double getGst();

	Double getAmount();

}
