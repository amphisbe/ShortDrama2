package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class GetMyApprenticeNumResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private int totalnum = 0;
    private String isShowRedHot = "0";

    public class IL1Iii extends iiLIL.IL1Iii<List<GetMyApprenticeNumResponse>> {
    }

    public static GetMyApprenticeNumResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetMyApprenticeNumResponse) new I1I().m6853Ll1(str, GetMyApprenticeNumResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<GetMyApprenticeNumResponse> getclazz2(String str) {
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

    public String getIsShowRedHot() {
        return this.isShowRedHot;
    }

    public int getTotalnum() {
        return this.totalnum;
    }

    public void setIsShowRedHot(String str) {
        this.isShowRedHot = str;
    }

    public void setTotalnum(int i) {
        this.totalnum = i;
    }

    public String toString() {
        return "GetMyApprenticeNumResponse{totalnum='" + this.totalnum + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
