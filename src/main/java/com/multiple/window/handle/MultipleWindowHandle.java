package com.multiple.window.handle;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MultipleWindowHandle {
	static WebDriver wd;

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		chromeOptions.addArguments("--disable-notifications");

		wd = new ChromeDriver(chromeOptions);
		wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		Thread.sleep(5000);
		wd.findElement(By.xpath("//a[contains(@href,\"linkedin\") and @target=\"_blank\"]")).click();
		wd.findElement(By.xpath("//a[contains(@href,\"facebook\") and @target=\"_blank\"]")).click();
		wd.findElement(By.xpath("//a[contains(@href,\"twitter\") and @target=\"_blank\"]")).click();
		wd.findElement(By.xpath("//a[contains(@href,\"youtube\") and @target=\"_blank\"]")).click();

		String firstWindow = wd.getWindowHandle();

		Set<String> listof = wd.getWindowHandles();
		List<String> lis = new ArrayList<String>(listof);
		if (checkonWindows("YouTube", lis)) {
			System.out.println();
		}

		Thread.sleep(3000);

		wd.switchTo().window(firstWindow);
	}

	private static final boolean checkonWindows(String s, List<String> lis) {
		for (String s1 : lis) {
			String names = wd.switchTo().window(s1).getTitle();
			if (names.contains(s)) {
				System.out.println("found");
				return true;
			}
		}

		return false;

	}
}
