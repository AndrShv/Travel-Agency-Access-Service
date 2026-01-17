package com.example.project.controller.custom;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        Object exception = request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
        Object message = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);

        log.error("Error occurred - Status: {}, Exception: {}, Message: {}",
                status, exception, message);

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());

            switch (statusCode) {
                case 404:
                    model.addAttribute("message", "Page not found");
                    break;
                case 500:
                    model.addAttribute("message", "Internal server error");
                    break;
                case 403:
                    model.addAttribute("message", "Access denied");
                    break;
                case 401:
                    model.addAttribute("message", "Unauthorized access");
                    break;
                default:
                    model.addAttribute("message", "An error occurred: " + statusCode);
            }
        } else {
            model.addAttribute("message", "An unexpected error occurred");
        }

        return "error";
    }
}