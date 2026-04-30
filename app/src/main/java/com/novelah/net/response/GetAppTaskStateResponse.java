package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class GetAppTaskStateResponse implements Serializable {
    private String adcolonyFlag;
    private String adcolonyGold;
    public int hideLog;
    private String isViewTime;
    private String taskRedPointState = "0";
    private String taskState;
    private String ttl;
    public long ttlSecond;

    public class IL1Iii extends iiLIL.IL1Iii<List<GetAppTaskStateResponse>> {
    }

    public static List<GetAppTaskStateResponse> getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            I1I i1i = new I1I();
            new ArrayList();
            return (List) i1i.m6856lIiI(str, new IL1Iii().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static GetAppTaskStateResponse getclazz2(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetAppTaskStateResponse) new I1I().m6853Ll1(str, GetAppTaskStateResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getAdcolonyFlag() {
        return this.adcolonyFlag;
    }

    public String getAdcolonyGold() {
        return this.adcolonyGold;
    }

    public String getIsViewTime() {
        return this.isViewTime;
    }

    public String getTaskRedPointState() {
        return this.taskRedPointState;
    }

    public String getTaskState() {
        return this.taskState;
    }

    public String getTtl() {
        return this.ttl;
    }

    public void setAdcolonyFlag(String str) {
        this.adcolonyFlag = str;
    }

    public void setAdcolonyGold(String str) {
        this.adcolonyGold = str;
    }

    public void setIsViewTime(String str) {
        this.isViewTime = str;
    }

    public void setTaskRedPointState(String str) {
        this.taskRedPointState = str;
    }

    public void setTaskState(String str) {
        this.taskState = str;
    }

    public void setTtl(String str) {
        this.ttl = str;
    }

    public String toString() {
        return "GetAppTaskStateResponse{taskState='" + this.taskState + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
