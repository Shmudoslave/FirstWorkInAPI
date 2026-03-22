package com.mytasks.wishlist.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
public class HelpController
{
    @GetMapping("/help")
    public String getHelp()
    {
        return "Here by help";
    }

}
