package org.zyh.codecheckzyh.dto.tal;   // 解决package
// 默认导入lombok，方便日志打印

/**
 * {
 *   "msgtype": "text",
 *   "text": {
 *     "content": "{{block_output_111369.output}}"
 *   }
 * }
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/27 22:28
 * @Version: 1.0
 */
public class TalWebhookReq {
    private String msgtype;
    private Text text;

    public static class Text {
        private String content;

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

    }

    public String getMsgtype() {
        return msgtype;
    }

    public void setMsgtype(String msgtype) {
        this.msgtype = msgtype;
    }

    public Text getText() {
        return text;
    }

    public void setText(Text text) {
        this.text = text;
    }
}