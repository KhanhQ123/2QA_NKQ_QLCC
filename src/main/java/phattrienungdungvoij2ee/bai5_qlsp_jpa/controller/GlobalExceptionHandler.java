package phattrienungdungvoij2ee.bai5_qlsp_jpa.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ModelAndView handleException(Exception ex) {
        ex.printStackTrace(); // In loi ra console
        
        // Find root cause
        Throwable rootCause = ex;
        while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
            rootCause = rootCause.getCause();
        }
        
        ModelAndView mav = new ModelAndView();
        mav.addObject("exception", ex);
        mav.addObject("rootCauseMsg", rootCause.getMessage());
        mav.addObject("rootCauseType", rootCause.getClass().getName());
        mav.addObject("url", "Lỗi server");
        mav.setViewName("error_test");
        return mav;
    }
}
