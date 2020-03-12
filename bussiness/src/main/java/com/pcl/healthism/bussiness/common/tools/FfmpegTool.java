package com.pcl.healthism.bussiness.common.tools;

import com.google.common.base.Strings;
import com.pcl.healthism.bussiness.common.config.RobotConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.Charset;

@Component
public class FfmpegTool {

    //ffmpeg 程序路径
    private static String ffmpegPath = "/usr/bin/ffmpeg";
    private final static Logger LOG = LoggerFactory.getLogger(FfmpegTool.class);


    @Autowired
    private void init(RobotConfig config) {
        if (ffmpegExist(ffmpegPath)) {
            return;
        }
        String path = config.getFfmpeg();
        if(!Strings.isNullOrEmpty(path)) {
            ffmpegPath = path;
        }
        if (ffmpegExist(ffmpegPath)) {
            return;
        }
        //throw new IllegalStateException("找不到ffmpeg, 请安装到如下位置/usr/bin/ffmpeg");
    }

    private boolean ffmpegExist(String path) {
        return new File(path).exists();
    }

    public static boolean wavToMp3(String srcWavFile, String targetMp3File) {
        try {
            executeCommand(buildWavToMp3Command(srcWavFile, targetMp3File));
        } catch (Exception e) {
            LOG.error("extract audio from video error", e);
            return false;
        }
        return true;
    }

    /**
     * 从视频提取出音频，采用16K码率，文件编码默认为wav格式
     */
    public static boolean extractAudio(String videoFile, String targetAudioFile) {
        try {
            executeCommand(buildExtractAudioCommand(videoFile, targetAudioFile));
        } catch (Exception e) {
            LOG.error("extract audio from video error", e);
            return false;
        }
        return true;
    }

    /**
     * 转化音频文件码率到16K
     */
    public static boolean normalRate(String srcPath, String targetPath) {
        try {
            executeCommand(buildNormalRateCommand(srcPath, targetPath));
        } catch (Exception e) {
            LOG.error("normal audio rate error", e);
            return false;
        }
        return true;
    }

    private static void executeCommand(String[] command) throws Exception {
        ProcessBuilder processBuilder = new ProcessBuilder(command);
        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();
        InputStream in = process.getInputStream();
        String cmdString = StreamUtils.copyToString(in, Charset.forName("UTF-8"));
        LOG.debug("execute ffmpeg,cmdInfo={}", cmdString);
        in.close();
        if(process.isAlive()) {
            process.waitFor();
        }
    }

    private static String[]buildWavToMp3Command(String srcWavFile, String targetMp3File) {
        return new String[]{ffmpegPath, "-i", srcWavFile, "-f", "mp3", "-acodec", "libmp3lame", "-y", targetMp3File};
    }

    private static String[] buildExtractAudioCommand(String srcPath, String targetPath) {
        return new String[]{ffmpegPath, "-i", srcPath, "-f", "wav", "-ar", "16000", targetPath};
    }

    private static String[] buildNormalRateCommand(String srcPath, String targetPath) {
        return new String[]{ffmpegPath, "-i", srcPath, "-ac",
                "1", "-f", "s16le", "-ar", "16000",
                "-acodec", "pcm_s16le", targetPath};
    }

}
