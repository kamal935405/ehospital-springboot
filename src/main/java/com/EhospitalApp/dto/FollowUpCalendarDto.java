package com.EhospitalApp.dto;
import java.time.LocalDate;
import java.util.Objects;

public class FollowUpCalendarDto {
	
	
	private int flag;
    private String onMouse;
    private LocalDate appDate;
    private String appDate_; // dd/MM/yyyy
    private String mon_; // MM
    private String day_; // dd
    private String yr_; // yyyy

    public FollowUpCalendarDto() {}

    public FollowUpCalendarDto(int flag, String onMouse, LocalDate appDate) {
        this.flag = flag;
        this.onMouse = onMouse;
        this.appDate = appDate;
        this.appDate_ = appDate == null ? null : appDate.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        this.mon_ = appDate == null ? null : String.format("%02d", appDate.getMonthValue());
        this.day_ = appDate == null ? null : String.format("%02d", appDate.getDayOfMonth());
        this.yr_ = appDate == null ? null : String.valueOf(appDate.getYear());
    }

	public int getFlag() {
		return flag;
	}

	public void setFlag(int flag) {
		this.flag = flag;
	}

	public String getOnMouse() {
		return onMouse;
	}

	public void setOnMouse(String onMouse) {
		this.onMouse = onMouse;
	}

	public LocalDate getAppDate() {
		return appDate;
	}

	public void setAppDate(LocalDate appDate) {
		this.appDate = appDate;
	}

	public String getAppDate_() {
		return appDate_;
	}

	public void setAppDate_(String appDate_) {
		this.appDate_ = appDate_;
	}

	public String getMon_() {
		return mon_;
	}

	public void setMon_(String mon_) {
		this.mon_ = mon_;
	}

	public String getDay_() {
		return day_;
	}

	public void setDay_(String day_) {
		this.day_ = day_;
	}

	public String getYr_() {
		return yr_;
	}

	public void setYr_(String yr_) {
		this.yr_ = yr_;
	}

	public FollowUpCalendarDto(int flag, String onMouse, LocalDate appDate, String appDate_, String mon_, String day_,
			String yr_) {
		super();
		this.flag = flag;
		this.onMouse = onMouse;
		this.appDate = appDate;
		this.appDate_ = appDate_;
		this.mon_ = mon_;
		this.day_ = day_;
		this.yr_ = yr_;
	}

	@Override
	public int hashCode() {
		return Objects.hash(appDate, appDate_, day_, flag, mon_, onMouse, yr_);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FollowUpCalendarDto other = (FollowUpCalendarDto) obj;
		return Objects.equals(appDate, other.appDate) && Objects.equals(appDate_, other.appDate_)
				&& Objects.equals(day_, other.day_) && flag == other.flag && Objects.equals(mon_, other.mon_)
				&& Objects.equals(onMouse, other.onMouse) && Objects.equals(yr_, other.yr_);
	}
    
	
    
    

}
