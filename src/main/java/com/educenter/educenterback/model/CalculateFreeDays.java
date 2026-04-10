package com.educenter.educenterback.model;

import java.time.LocalDate;

public class CalculateFreeDays {
	
	public static LocalDate paques(int year) {
		if (year < 1583) {
			throw new IllegalStateException();
		}
		int n = year % 19;
		int c = year / 100;
		int u = year % 100;
		int s = c / 4;
		int t = c % 4;
		int p = (c + 8) / 25;
		int q = (c - p + 1) / 3;
		int e = (19 * n + c - s - q + 15) % 30;
		int b = u / 4;
		int d = u % 4;
		int L = (32 + 2 * t + 2 * b - e - d) % 7;
		int h = (n + 11 * e + 22 * L) / 451;
		int m = (e + L - 7 * h + 114) / 31;
		int j = (e + L - 7 * h + 114) % 31;
 
		return LocalDate.of(year, m, j + 1) ; 
	}
	
	public static LocalDate ascensionDate(int year)
	{
		return paques(year).plusDays(39);
	}
	
	public static LocalDate pentecote(int year)
	{
		return paques(year).plusDays(50);
	}

}
