package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class GetShareInfoResponse implements Serializable {
    private static final long serialVersionUID = 1;
    private String code;
    private String name;
    private String state = "";
    private String sharecontenttype = "-1";
    public List<GetShareInfoItemBean> item = new ArrayList();

    public class IL1Iii extends iiLIL.IL1Iii<List<GetShareInfoResponse>> {
    }

    public GetShareInfoResponse() {
    }

    public static long getSerialVersionUID() {
        return 1L;
    }

    public static GetShareInfoResponse getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetShareInfoResponse) new I1I().m6853Ll1(str, GetShareInfoResponse.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<GetShareInfoResponse> getclazz2(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (List) new I1I().m6856lIiI(str, new IL1Iii().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getCode() {
        return this.code;
    }

    public List<GetShareInfoItemBean> getItme() {
        return this.item;
    }

    public String getName() {
        return this.name;
    }

    public String getSharecontenttype() {
        return this.sharecontenttype;
    }

    public String getState() {
        return this.state;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setItme(List<GetShareInfoItemBean> list) {
        this.item = list;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSharecontenttype(String str) {
        this.sharecontenttype = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public String toString() {
        return "GetShareInfoResponse{code='" + this.code + "', name='" + this.name + "', state='" + this.state + "', sharecontenttype='" + this.sharecontenttype + "', item=" + this.item + AbstractJsonLexerKt.END_OBJ;
    }

    public GetShareInfoResponse(String str, String str2) {
        this.code = str;
        this.name = str2;
    }
}
