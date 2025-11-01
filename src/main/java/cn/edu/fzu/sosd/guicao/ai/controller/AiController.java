package cn.edu.fzu.sosd.guicao.ai.controller;

import cn.edu.fzu.sosd.guicao.ai.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Autowired
    private AiService aiService;

    @GetMapping("/generate")
    public String generate(@RequestParam String req) {
        return aiService.generate(req);
    }
}
