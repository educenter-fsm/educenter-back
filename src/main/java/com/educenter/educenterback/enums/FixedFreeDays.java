package com.educenter.educenterback.enums;

public enum FixedFreeDays {
	
	 
	FIRST_JANUARY("01","01"),FIRST_MAY("01","05"), EIGHT_MAY("08","05"), FOURTEEN_JULY("14","07"), FIFTEEN_AOUT("15","08"), 
	FIRST_NOVEMBER("01","11"), ELEVEN_NOVEMBER("11","11"), NOEL("25","12"); 
	
	
	String days, month;
	
	FixedFreeDays(String days, String month)
	{
		this.days= days;
		this.month = month;
	}
	
	public String getDays()
	{
		return this.days;
	}
	
	public String getMonth()
	{
		return this.month;
	}
	
	public String toString()
	{
		return this.month+"-"+this.days;
	}
}
