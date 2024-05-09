package com.ruoyi.web.message;

import com.alibaba.druid.support.json.JSONUtils;
import com.ruoyi.framework.websocket.WebSocketServer;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.ISysNoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@EnableScheduling
public class TimerSocketMessage {
    @Autowired
    private ISysNoticeService noticeService;

    /**
     * 推送消息到前台
     */
    @Scheduled(cron = "*/5 * * * * * ")
    public void SocketMessage() throws IOException {
        // 获取当前时间前20秒的时间戳
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime twentySecondsAgo = now.minusSeconds(20);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String twentySecondsAgoFormatted = formatter.format(twentySecondsAgo);
        SysNotice sysNotice = new SysNotice();
        sysNotice.setMessageTime(twentySecondsAgoFormatted);
        List<SysNotice> sysNotices = noticeService.selectNoticeList(sysNotice);
        if (sysNotices.size() > 0) {
            SysNotice notice = sysNotices.get(0);
            Map<String, Object> maps = new HashMap<>();
            maps.put("type", "sendMessage");
            maps.put("data", notice.getNoticeTitle() + "。【" + notice.getNoticeContent() + "】");
            WebSocketServer.sendInfo(JSONUtils.toJSONString(maps), null);
        } else {
            Map<String, Object> maps = new HashMap<>();
            maps.put("type", "noMessage");
            maps.put("data", "无数据");
            WebSocketServer.sendInfo(JSONUtils.toJSONString(maps), null);
        }
    }
}
