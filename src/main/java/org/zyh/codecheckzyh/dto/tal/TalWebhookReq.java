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
    private Text markdown;

    public static class Text {
        private String title;
        private String image;
        private String text;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    public String getMsgtype() {
        return msgtype;
    }

    public void setMsgtype(String msgtype) {
        this.msgtype = msgtype;
    }

    public Text getMarkdown() {
        return markdown;
    }

    public void setMarkdown(Text markkdown) {
        this.markdown = markkdown;
    }
}