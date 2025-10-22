package com.jxufe.travel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PageController {

    // 忽略项目logo
    @RequestMapping("favicon.ico")
    @ResponseBody
    void returnNoFavicon() {}

    // 访问后台页面
    @RequestMapping("/backstage/{page}")
    public String showPageBackstage(@PathVariable String page) {
        return "/backstage/" + page;
    }

    // 访问前台界面
    @RequestMapping("/frontdesk/{page}")
    public String showPageFrontDesk(@PathVariable String page) {
        return "/frontdesk/" + page;
    }

}
