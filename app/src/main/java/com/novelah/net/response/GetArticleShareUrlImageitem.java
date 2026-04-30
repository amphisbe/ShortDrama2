package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class GetArticleShareUrlImageitem implements Serializable {
    private static final long serialVersionUID = 1;
    private String image;

    public class IL1Iii extends iiLIL.IL1Iii<List<GetArticleShareUrlImageitem>> {
    }

    public static long getSerialVersionUID() {
        return 1L;
    }

    public static GetArticleShareUrlImageitem getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetArticleShareUrlImageitem) new I1I().m6853Ll1(str, GetArticleShareUrlImageitem.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<GetArticleShareUrlImageitem> getclazz2(String str) {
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

    public String getImage() {
        return this.image;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public String toString() {
        return "GetArticleShareUrlImageitem{image='" + this.image + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
