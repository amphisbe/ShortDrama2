package com.novelah.net.response;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ShortVideoBean implements Serializable {
    private static final long serialVersionUID = 1;
    public Long playletId;
    public Long updateTime;

    public ShortVideoBean() {
    }

    public ShortVideoBean(Long l, Long l2) {
        this.playletId = l;
        this.updateTime = l2;
    }

    public Long getPlayletId() {
        return this.playletId;
    }

    public Long getUpdateTime() {
        return this.updateTime;
    }

    public void setPlayletId(Long l) {
        this.playletId = l;
    }

    public void setUpdateTime(Long l) {
        this.updateTime = l;
    }
}
