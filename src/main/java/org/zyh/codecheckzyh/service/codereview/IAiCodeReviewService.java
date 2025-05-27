package org.zyh.codecheckzyh.service.codereview;

import org.zyh.codecheckzyh.dto.git.GitDiffReq;

public interface IAiCodeReviewService {
    void exec(GitDiffReq gitDiffReq);
}
