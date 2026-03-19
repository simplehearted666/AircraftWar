package edu.hitsz.application;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;

public class MusicThread extends Thread {

    //音频文件名
    private String filename;
    private AudioFormat audioFormat;
    private byte[] samples;

    // 新增：控制循环播放和停止
    private boolean isLoop = false;           // 是否循环播放
    private volatile boolean isStop = false;  // 是否停止播放
    private SourceDataLine dataLine = null;   // 保存数据行引用，用于停止

    public MusicThread(String filename) {
        //初始化filename
        this.filename = filename;
        reverseMusic();
    }

    // 新增：支持循环播放的构造函数
    public MusicThread(String filename, boolean isLoop) {
        this.filename = filename;
        this.isLoop = isLoop;
        reverseMusic();
    }

    public void reverseMusic() {
        try {
            //定义一个AudioInputStream用于接收输入的音频数据，使用AudioSystem来获取音频的音频输入流
            AudioInputStream stream = AudioSystem.getAudioInputStream(new File(filename));
            //用AudioFormat来获取AudioInputStream的格式
            audioFormat = stream.getFormat();
            samples = getSamples(stream);
        } catch (UnsupportedAudioFileException e) {
            System.err.println("不支持的音频文件格式: " + filename);
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("读取音频文件失败: " + filename);
            System.err.println("请检查文件路径是否正确");
            e.printStackTrace();
        }
    }

    public byte[] getSamples(AudioInputStream stream) {
        int size = (int) (stream.getFrameLength() * audioFormat.getFrameSize());
        byte[] samples = new byte[size];
        DataInputStream dataInputStream = new DataInputStream(stream);
        try {
            dataInputStream.readFully(samples);
        } catch (IOException e) {
            System.err.println("读取音频流数据失败");
            e.printStackTrace();
        }
        return samples;
    }

    public void play(InputStream source) {
        int size = (int) (audioFormat.getFrameSize() * audioFormat.getSampleRate());
        byte[] buffer = new byte[size];
        //源数据行SoureDataLine是可以写入数据的数据行
        dataLine = null;
        //获取受数据行支持的音频格式DataLine.info
        DataLine.Info info = new DataLine.Info(SourceDataLine.class, audioFormat);
        try {
            dataLine = (SourceDataLine) AudioSystem.getLine(info);
            dataLine.open(audioFormat, size);
        } catch (LineUnavailableException e) {
            System.err.println("音频线路不可用，无法播放音频");
            System.err.println("可能原因：音频设备被占用或不存在");
            e.printStackTrace();
            return;  // 无法获取音频线路，直接返回
        }

        dataLine.start();
        try {
            int numBytesRead = 0;
            // 修改：添加停止检查
            while (numBytesRead != -1 && !isStop) {
                //从音频流读取指定的最大数量的数据字节，并将其放入缓冲区中
                numBytesRead = source.read(buffer, 0, buffer.length);
                //通过此源数据行将数据写入混频器
                if (numBytesRead != -1) {
                    dataLine.write(buffer, 0, numBytesRead);
                }
            }
        } catch (IOException ex) {
            System.err.println("播放音频时发生IO错误");
            ex.printStackTrace();
        } finally {
            // 确保资源被正确释放
            if (dataLine != null) {
                dataLine.drain();
                dataLine.close();
            }
        }
    }

    @Override
    public void run() {
        // 检查音频数据是否加载成功
        if (samples == null || samples.length == 0) {
            System.err.println("音频数据为空，无法播放: " + filename);
            return;
        }

        try {
            // 原有逻辑：单次播放
            if (!isLoop) {
                InputStream stream = new ByteArrayInputStream(samples);
                play(stream);
            }
            // 新增：循环播放
            else {
                while (!isStop) {
                    InputStream stream = new ByteArrayInputStream(samples);
                    play(stream);

                    // 如果需要停止，退出循环
                    if (isStop) {
                        break;
                    }

                    // 短暂延迟，避免过快重复
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        System.out.println("音频播放线程被中断: " + filename);
                        isStop = true;
                        break;
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("播放音频时发生未知错误: " + filename);
            e.printStackTrace();
        }
    }

    // 新增：停止播放
    public void stopMusic() {
        isStop = true;
        if (dataLine != null && dataLine.isRunning()) {
            dataLine.stop();
            dataLine.close();
        }
        // 中断线程
        this.interrupt();
    }
}