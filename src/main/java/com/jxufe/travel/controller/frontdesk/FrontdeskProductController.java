package com.jxufe.travel.controller.frontdesk;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jxufe.travel.pojo.Member;
import com.jxufe.travel.pojo.Product;
import com.jxufe.travel.service.FavoriteService;
import com.jxufe.travel.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
@RequestMapping("/frontdesk/product")
public class FrontdeskProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private FavoriteService favoriteService;

    @RequestMapping("/routeList")
    public ModelAndView findProduct(@RequestParam(required = false) Integer cid,  // 允许为空
                                    @RequestParam(required = false) String productName,  // 允许为空
                                    @RequestParam(defaultValue = "1") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        ModelAndView modelAndView = new ModelAndView();
        Page<Product> productPage = productService.findProduct(cid, productName, page, size);
        modelAndView.addObject("productPage", productPage);
        modelAndView.addObject("cid", cid);
        modelAndView.addObject("productName", productName);
        modelAndView.setViewName("frontdesk/route_list");
        return modelAndView;
    }

    @RequestMapping("/routeDetail")
    public ModelAndView findOne(Integer pid, HttpSession session) {
        ModelAndView modelAndView = new ModelAndView();
        Product product = productService.findOne(pid);
        // 查询用户是否收藏该线路
        Object member = session.getAttribute("member");
        if (member == null) {
            modelAndView.addObject("favorite", false);
        } else {
            Member memberM = (Member) member;
            boolean favorite = favoriteService.findFavorite(pid, memberM.getMid());
            modelAndView.addObject("favorite", favorite);
        }
        modelAndView.addObject("product", product);
        modelAndView.setViewName("frontdesk/route_detail");
        return modelAndView;
    }

}
