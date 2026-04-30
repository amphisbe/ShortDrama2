package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class OpenScreenAdvResponse implements Serializable {
    private static final long serialVersionUID = 1;
    String begintime;
    String endtime;
    private String extra;
    private int morePopup;
    private int mustJumpTo;
    private int openScreenReplayTime;
    private int openScreenShowTime;
    private String popcontent;
    String popid;
    long poprate;
    String popurl;
    String proptype;

    public class IL1Iii extends iiLIL.IL1Iii<List<OpenScreenAdvResponse>> {
    }

    public static long getSerialVersionUID() {
        return 1L;
    }

    public static OpenScreenAdvResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (OpenScreenAdvResponse) new I1I().m6853Ll1(str, OpenScreenAdvResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<OpenScreenAdvResponse> getclazz2(String str) {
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

    public OpenScreenAdvResponse setPoprate(long j) {
        this.poprate = j;
        return this;
    }

    public String getBegintime() {
        return this.begintime;
    }

    public String getEndtime() {
        return this.endtime;
    }

    public String getExtra() {
        return this.extra;
    }

    public int getMorePopup() {
        return this.morePopup;
    }

    public int getMustJumpTo() {
        return this.mustJumpTo;
    }

    public int getOpenScreenReplayTime() {
        return this.openScreenReplayTime;
    }

    public int getOpenScreenShowTime() {
        return this.openScreenShowTime;
    }

    public String getPopcontent() {
        return this.popcontent;
    }

    public String getPopid() {
        return this.popid;
    }

    public long getPoprate() {
        return this.poprate;
    }

    public String getPopurl() {
        return this.popurl;
    }

    public String getProptype() {
        return this.proptype;
    }

    public void setBegintime(String str) {
        this.begintime = str;
    }

    public void setEndtime(String str) {
        this.endtime = str;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public OpenScreenAdvResponse setMorePopup(int i) {
        this.morePopup = i;
        return this;
    }

    public OpenScreenAdvResponse setMustJumpTo(int i) {
        this.mustJumpTo = i;
        return this;
    }

    public OpenScreenAdvResponse setOpenScreenReplayTime(int i) {
        this.openScreenReplayTime = i;
        return this;
    }

    public OpenScreenAdvResponse setOpenScreenShowTime(int i) {
        this.openScreenShowTime = i;
        return this;
    }

    public void setPopcontent(String str) {
        this.popcontent = str;
    }

    public void setPopid(String str) {
        this.popid = str;
    }

    public void setPoprate(int i) {
        this.poprate = i;
    }

    public void setPopurl(String str) {
        this.popurl = str;
    }

    public void setProptype(String str) {
        this.proptype = str;
    }

    public String toString() {
        return "AppPopupResponse{popid='" + this.popid + "', popcontent='" + this.popcontent + "', proptype='" + this.proptype + "', popurl='" + this.popurl + "', poprate=" + this.poprate + ", begintime='" + this.begintime + "', endtime='" + this.endtime + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
