package com.example.memo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.memo.dto.MemoDTO;
import com.example.memo.service.MemoService;

@RequiredArgsConstructor
@RequestMapping("/memo")
@Log4j2
@Controller
public class MemoController {
    

    private final MemoService memoService;


    @GetMapping("/list")
    public void getList(Model model) {
        log.info("전체 메모 요청");
        List<MemoDTO> list = memoService.readAll();
        model.addAttribute("list", list);
    }


    @GetMapping({"/read","/modify"})
    public void getRead(@RequestParam Long id,Model model) {
        log.info("memo id {}",id);

        MemoDTO dto = memoService.read(id);
        model.addAttribute("dto", dto);

        // /memo/read?id=1
        // /memo/modify?id=1
    }


    
    
}
