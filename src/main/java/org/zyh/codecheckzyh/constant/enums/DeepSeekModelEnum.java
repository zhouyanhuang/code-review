package org.zyh.codecheckzyh.constant.enums;

public enum DeepSeekModelEnum {

    V3("deepseek-chat"),
    R1("deepseek-reasoner");


    String model;

    DeepSeekModelEnum(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

}
