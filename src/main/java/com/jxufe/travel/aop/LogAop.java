package com.jxufe.travel.aop;

import com.jxufe.travel.bean.Log;
import jakarta.servlet.http.HttpServletRequest;
import lombok.val;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@Aspect
public class LogAop {

    @Autowired
    private HttpServletRequest request;

    private final static Logger logger = LoggerFactory.getLogger(LogAop.class);

    @Pointcut("execution(* com.jxufe.travel.controller.backstage.*.*(..))")
    public void pointCut() {
    }

    @Before("pointCut()")
    public void doBefore(JoinPoint joinPoint) {
        Date date = new Date();
        request.setAttribute("visitTime", date);
    }

    @After("pointCut()")
    public void doAfter(JoinPoint joinPoint) {
        Log log = new Log();

        Date visitTime = (Date) request.getAttribute("visitTime");
        log.setVisitTime(visitTime);

        Date now = new Date();
        Integer executionTime = (int) (now.getTime() - visitTime.getTime());
        log.setExecutionTime(executionTime);

        String ip = request.getRemoteAddr();
        log.setIp(ip);

        String url = request.getRequestURL().toString();
        log.setUrl(url);

        Object user = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (user instanceof User) {
            String username = ((User) user).getUsername();
            log.setUsername(username);
        }

        logger.info(log.toString());
    }

    @AfterThrowing(pointcut = "pointCut()",throwing = "ex")
    public void doAfterThrowing(JoinPoint joinPoint, Exception ex) {
        Log log = new Log();

        Date visitTime = (Date) request.getAttribute("visitTime");
        log.setVisitTime(visitTime);

        Date now = new Date();
        Integer executionTime = (int) (now.getTime() - visitTime.getTime());
        log.setExecutionTime(executionTime);

        String ip = request.getRemoteAddr();
        log.setIp(ip);

        String url = request.getRequestURL().toString();
        log.setUrl(url);

        Object user = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (user instanceof User) {
            String username = ((User) user).getUsername();
            log.setUsername(username);
        }

        String exceptionMessage = ex.getMessage();
        log.setExceptionMessage(exceptionMessage);

        logger.info(log.toString());
    }

}
