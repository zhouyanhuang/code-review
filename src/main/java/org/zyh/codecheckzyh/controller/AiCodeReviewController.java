package org.zyh.codecheckzyh.controller;   // 解决package
// 默认导入lombok，方便日志打印

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.zyh.codecheckzyh.dto.ResponseEntity;
import org.zyh.codecheckzyh.service.codereview.AiCodeReviewNormalService;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/23 15:49
 * @Version: 1.0
 */
@Slf4j
@RequestMapping("/code/review")
@RestController
public class AiCodeReviewController {
    @Autowired
    private AiCodeReviewNormalService aiCodeReviewNormalService;

    @RequestMapping("/java/normal")
    public ResponseEntity<Object> javaNormal(String code) {
//        log.info("javaNormal");
//        return "javaNormal";
        aiCodeReviewNormalService.exec();
        return null;
    }
}