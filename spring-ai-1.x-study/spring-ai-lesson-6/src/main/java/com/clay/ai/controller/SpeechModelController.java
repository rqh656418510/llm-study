package com.clay.ai.controller;

import com.alibaba.cloud.ai.dashscope.audio.DashScopeSpeechSynthesisModel;
import com.alibaba.cloud.ai.dashscope.audio.DashScopeSpeechSynthesisOptions;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisPrompt;
import com.alibaba.cloud.ai.dashscope.audio.synthesis.SpeechSynthesisResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/**
 * Spring AI Alibaba 语音合成模型使用
 */
@RestController
public class SpeechModelController {

    @Autowired
    private DashScopeSpeechSynthesisModel speechSynthesisModel;

    private static final String FILE_PATH = "output/mp3";

    private static final String TEXT = "床前明月光， 疑是地上霜。 举头望明月， 低头思故乡。";

    @GetMapping("/ai/tts")
    public void tts() throws IOException {

        // 使用构建器模式创建语音合成参数
        DashScopeSpeechSynthesisOptions options = DashScopeSpeechSynthesisOptions.builder()
                // 设置模型
                .withModel("sambert-zhichu-v1")
                // 设置音色
                .withVoice("longhua")
                // 设置语速
                .withSpeed(1.0)
                // 设置音调
                .withPitch(0.9)
                // 设置音量
                .withVolume(60).build();

        // 调用语音合成模型
        SpeechSynthesisResponse response = speechSynthesisModel.call(new SpeechSynthesisPrompt(TEXT, options));

        // 创建输出目录
        File dir = new File(FILE_PATH);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("Failed to create output directory: " + dir);
        }

        // 创建 MP3 文件
        File file = new File(dir, "output.mp3");

        // 写入音频数据
        ByteBuffer byteBuffer = response.getResult().getOutput().getAudio();

        ByteBuffer buffer = byteBuffer.asReadOnlyBuffer();
        byte[] audioBytes = new byte[buffer.remaining()];
        buffer.get(audioBytes);

        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(audioBytes);
        }

        // 打印最终 MP3 文件绝对路径
        System.out.println("MP3 file saved successfully: " + file.getAbsolutePath());
    }
}
