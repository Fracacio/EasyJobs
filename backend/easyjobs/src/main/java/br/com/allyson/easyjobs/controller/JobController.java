package br.com.allyson.easyjobs.controller;

import br.com.allyson.easyjobs.model.JobData;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/job")
public class JobController {

    @PostMapping("/search")
    public void searchJob(@RequestBody JobData json){
        System.out.println(json);
    }
}
