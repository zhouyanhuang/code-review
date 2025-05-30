package org.zyh.codecheckzyh.dto.git;   // 解决package
// 默认导入lombok，方便日志打印

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description:
 * @author: zhouyanhuang
 * @date: 2025/5/27 21:28
 * @Version: 1.0
 */
@Slf4j
public class GitDiffReq {
    private String owner;

    private String repo;

    private String beforeSha;

    private String afterSha;

    private String branch;

    private String commitMsg;


    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getRepo() {
        return repo;
    }

    public void setRepo(String repo) {
        this.repo = repo;
    }

    public String getAfterSha() {
        return afterSha;
    }

    public void setAfterSha(String afterSha) {
        this.afterSha = afterSha;
    }

    public String getBeforeSha() {
        return beforeSha;
    }

    public void setBeforeSha(String beforeSha) {
        this.beforeSha = beforeSha;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getCommitMsg() {
        return commitMsg;
    }

    public void setCommitMsg(String commitMsg) {
        this.commitMsg = commitMsg;
    }
}