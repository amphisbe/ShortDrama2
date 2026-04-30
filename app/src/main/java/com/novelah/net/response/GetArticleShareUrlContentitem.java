package com.novelah.net.response;

import com.google.gson.I1I;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class GetArticleShareUrlContentitem implements Serializable {
    private static final long serialVersionUID = 1;
    private String words;

    public class IL1Iii extends iiLIL.IL1Iii<List<GetArticleShareUrlContentitem>> {
    }

    public static long getSerialVersionUID() {
        return 1L;
    }

    public static GetArticleShareUrlContentitem getclazz(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (GetArticleShareUrlContentitem) new I1I().m6853Ll1(str, GetArticleShareUrlContentitem.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static List<GetArticleShareUrlContentitem> getclazz2(String str) {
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

    public String getWords() {
        return this.words;
    }

    public void setWords(String str) {
        this.words = str;
    }

    public String toString() {
        return "GetArticleShareUrlContentitem{words='" + this.words + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
