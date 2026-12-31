package com.clay.ai.controller;

import com.alibaba.cloud.ai.dashscope.api.DashScopeImageApi;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageModel;
import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URI;
import java.net.URL;

/**
 * Spring AI Alibaba 图像模型使用
 */
@RestController
public class ImageModelController {

    @Autowired
    private DashScopeImageModel imageModel;

    @GetMapping("/ai/image")
    public void getImageabli(@RequestParam(name = "msg", defaultValue = "生成一只小猫") String msg, HttpServletResponse res) {
        ImageResponse response = imageModel.call(new ImagePrompt(msg, DashScopeImageOptions.builder()
                // 使用的图像生成模型
                .withModel(DashScopeImageApi.DEFAULT_IMAGE_MODEL)
                // 生成的图像数量，必须介于 1 和 10 之间。
                .withN(1)
                // 生成的图像高度
                .withHeight(1024)
                // 生成的图像宽度
                .withWidth(1024).build()));

        // 获取生成的图像地址
        String imageUrl = response.getResult().getOutput().getUrl();

        try {
            // 获取远程图片输入流
            URL url = URI.create(imageUrl).toURL();

            try (InputStream in = url.openStream()) {
                // 设置响应类型
                res.setContentType(MediaType.IMAGE_PNG_VALUE);

                // 将图片数据写入 HTTP 响应
                in.transferTo(res.getOutputStream());

                res.flushBuffer();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
