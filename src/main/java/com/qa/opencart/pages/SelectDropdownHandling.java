package com.qa.opencart.pages;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.SelectOption;
import com.qa.opencart.Utilities.ElementUtil;

import java.util.List;

public class SelectDropdownHandling {
    ElementUtil elementUtil;

    private String drodpownOption= "//select[@name='how_did_you_hear_about_us_']";

    public static void main(String[] args) {
        //html tag = select
        // select class in selenium and playwright
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext br1 = browser.newContext();
        Page p1 = br1.newPage();
        p1.navigate("https://www.practiceqaautomation.com/widgets/selects-autocomplete");
        String drodpownOption= "//select[@data-testid='multi-select']";
//        ElementUtil elementUtil = new ElementUtil(p1);
//        //elementUtil.scrollToBottom();
//        //Select By Index
//        elementUtil.doSelectByIndex(drodpownOption, 3);
//
//        // Select By Visible Text
//        elementUtil.doSelectByVisbleText(drodpownOption,"LinkedIn");
//
//        // Select By Value
//        elementUtil.doSelectByValue(drodpownOption,"Recruitment Sites");
//
//        // to fetch all the dropdwon options
//        int optionCount=elementUtil.getDropDownOptionsCount(drodpownOption);
//        List<String> optionText=elementUtil.getDropDownOptionsTextList(drodpownOption);
//        System.out.println("option count:"+optionCount);
//        System.out.println("option text:"+optionText);


        // multiple dropdown selection
        p1.locator(drodpownOption).selectOption(new String[]{"Delhi","Mumbai"});
        p1.locator(drodpownOption).selectOption(new String[0]);
        //br1.close();
        //playwright.close();



    }
}
