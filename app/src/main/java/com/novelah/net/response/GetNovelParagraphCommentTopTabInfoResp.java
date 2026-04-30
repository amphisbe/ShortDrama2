package com.novelah.net.response;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class GetNovelParagraphCommentTopTabInfoResp implements Serializable {
    public CommentInfo commentInfo;
    public ForbiddenInfo forbiddenInfo;
    public VoteInfo voteInfo;

    public class CommentInfo implements Serializable {
        public int commentNum;

        public CommentInfo() {
        }
    }

    public class ForbiddenInfo implements Serializable {
        public long forbiddenEndTime;
        public String forbiddenMsg = "";
        public int forbiddenRemainTime;
        public int forbiddenState;

        public ForbiddenInfo() {
        }
    }

    public class VoteInfo implements Serializable {
        public boolean isAllowVote;
        public int voteNum;

        public VoteInfo() {
        }
    }
}
