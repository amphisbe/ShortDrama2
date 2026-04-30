package org.htmlcleaner;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.safedk.android.analytics.brandsafety.m;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: org.htmlcleaner.Ll丨1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class Ll1 implements LlLI1 {

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public static final Ll1 f18949 = new Ll1();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ConcurrentMap f18950ill = new ConcurrentHashMap();

    public void I1I(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.inline;
        m15404IiL("abbr", new I11li1("abbr", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("acronym", new I11li1("acronym", contentType, belongsTo, false, false, false, closeTag, display));
        Display display2 = Display.block;
        I11li1 i11li12 = new I11li1("address", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("address", i11li12);
        I11li1 i11li13 = new I11li1("b", contentType, belongsTo, false, false, false, closeTag, display);
        i11li13.m15334iILLL1("u,i,tt,sub,sup,big,small,strike,blink,s");
        m15404IiL("b", i11li13);
        m15404IiL("bdo", new I11li1("bdo", contentType, belongsTo, false, false, false, closeTag, display));
        I11li1 i11li14 = new I11li1("blockquote", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li14.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li14.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("blockquote", i11li14);
        m15404IiL("cite", new I11li1("cite", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("q", new I11li1("q", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("code", new I11li1("code", contentType, belongsTo, false, false, false, closeTag, display));
        Display display3 = Display.any;
        m15404IiL("ins", new I11li1("ins", contentType, belongsTo, false, false, false, closeTag, display3));
        I11li1 i11li15 = new I11li1("i", contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.m15334iILLL1("b,u,tt,sub,sup,big,small,strike,blink,s");
        m15404IiL("i", i11li15);
        I11li1 i11li16 = new I11li1("u", contentType, belongsTo, true, false, false, closeTag, display);
        i11li16.m15334iILLL1("b,i,tt,sub,sup,big,small,strike,blink,s");
        m15404IiL("u", i11li16);
        I11li1 i11li17 = new I11li1("tt", contentType, belongsTo, false, false, false, closeTag, display);
        i11li17.m15334iILLL1("b,u,i,sub,sup,big,small,strike,blink,s");
        m15404IiL("tt", i11li17);
        I11li1 i11li18 = new I11li1(AuthenticationTokenClaims.JSON_KEY_SUB, contentType, belongsTo, false, false, false, closeTag, display);
        i11li18.m15334iILLL1("b,u,i,tt,sup,big,small,strike,blink,s");
        m15404IiL(AuthenticationTokenClaims.JSON_KEY_SUB, i11li18);
        I11li1 i11li19 = new I11li1("sup", contentType, belongsTo, false, false, false, closeTag, display);
        i11li19.m15334iILLL1("b,u,i,tt,sub,big,small,strike,blink,s");
        m15404IiL("sup", i11li19);
        I11li1 i11li110 = new I11li1("big", contentType, belongsTo, false, false, false, closeTag, display);
        i11li110.m15334iILLL1("b,u,i,tt,sub,sup,small,strike,blink,s");
        m15404IiL("big", i11li110);
        I11li1 i11li111 = new I11li1("small", contentType, belongsTo, false, false, false, closeTag, display);
        i11li111.m15334iILLL1("b,u,i,tt,sub,sup,big,strike,blink,s");
        m15404IiL("small", i11li111);
        I11li1 i11li112 = new I11li1("strike", contentType, belongsTo, true, false, false, closeTag, display);
        i11li112.m15334iILLL1("b,u,i,tt,sub,sup,big,small,blink,s");
        m15404IiL("strike", i11li112);
        I11li1 i11li113 = new I11li1("blink", contentType, belongsTo, false, false, false, closeTag, display);
        i11li113.m15334iILLL1("b,u,i,tt,sub,sup,big,small,strike,s");
        m15404IiL("blink", i11li113);
        I11li1 i11li114 = new I11li1("marquee", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li114.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li114.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("marquee", i11li114);
        I11li1 i11li115 = new I11li1(CmcdData.STREAMING_FORMAT_SS, contentType, belongsTo, true, false, false, closeTag, display);
        i11li115.m15334iILLL1("b,u,i,tt,sub,sup,big,small,strike,blink");
        m15404IiL(CmcdData.STREAMING_FORMAT_SS, i11li115);
        m15404IiL("font", new I11li1("font", contentType, belongsTo, true, false, false, closeTag, display));
        ContentType contentType2 = ContentType.none;
        CloseTag closeTag2 = CloseTag.forbidden;
        Display display4 = Display.none;
        m15404IiL("basefont", new I11li1("basefont", contentType2, belongsTo, true, false, false, closeTag2, display4));
        I11li1 i11li116 = new I11li1("center", contentType, belongsTo, true, false, false, closeTag, display2);
        i11li116.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li116.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("center", i11li116);
        m15404IiL("del", new I11li1("del", contentType, belongsTo, false, false, false, closeTag, display3));
        m15404IiL("dfn", new I11li1("dfn", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("kbd", new I11li1("kbd", contentType, belongsTo, false, false, false, closeTag, display));
        I11li1 i11li117 = new I11li1(m.a, contentType, belongsTo, false, false, false, closeTag, display2);
        i11li117.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li117.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL(m.a, i11li117);
        m15404IiL("samp", new I11li1("samp", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("strong", new I11li1("strong", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL(UserDataStore.EMAIL, new I11li1(UserDataStore.EMAIL, contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("var", new I11li1("var", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("wbr", new I11li1("wbr", contentType2, belongsTo, false, false, false, closeTag2, display4));
    }

    public void IL1Iii(I11li1 i11li1) {
        ContentType contentType = ContentType.text;
        BelongsTo belongsTo = BelongsTo.HEAD;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.none;
        m15404IiL("title", new I11li1("title", contentType, belongsTo, false, true, false, closeTag, display));
        ContentType contentType2 = ContentType.all;
        BelongsTo belongsTo2 = BelongsTo.BODY;
        Display display2 = Display.block;
        I11li1 i11li12 = new I11li1("h1", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("h1", i11li12);
        I11li1 i11li13 = new I11li1("h2", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li13.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li13.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("h2", i11li13);
        I11li1 i11li14 = new I11li1("h3", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li14.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li14.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("h3", i11li14);
        I11li1 i11li15 = new I11li1("h4", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li15.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li15.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("h4", i11li15);
        I11li1 i11li16 = new I11li1("h5", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li16.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li16.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("h5", i11li16);
        I11li1 i11li17 = new I11li1("h6", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li17.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li17.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("h6", i11li17);
        I11li1 i11li18 = new I11li1("p", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li18.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li18.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("p", i11li18);
        ContentType contentType3 = ContentType.none;
        CloseTag closeTag2 = CloseTag.forbidden;
        m15404IiL("br", new I11li1("br", contentType3, belongsTo2, false, false, false, closeTag2, display));
        I11li1 i11li19 = new I11li1("hr", contentType3, belongsTo2, false, false, false, closeTag2, display2);
        i11li19.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li19.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("hr", i11li19);
        I11li1 i11li110 = new I11li1("div", contentType2, belongsTo2, false, false, false, closeTag, display2);
        i11li110.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li110.m15339lLi1LL("p,details,summary,menuitem,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("div", i11li110);
    }

    public void ILL(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("table", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.m15329IL("tr,tbody,thead,tfoot,colgroup,caption");
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("tr,thead,tbody,tfoot,caption,colgroup,table,p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("table", i11li12);
        CloseTag closeTag2 = CloseTag.optional;
        I11li1 i11li13 = new I11li1("tr", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li13.m15330IiL("table");
        i11li13.ILL("tbody");
        i11li13.m15329IL("td,th");
        i11li13.m15340il("thead,tfoot");
        i11li13.m15339lLi1LL("tr,td,th,caption,colgroup");
        m15404IiL("tr", i11li13);
        I11li1 i11li14 = new I11li1("td", contentType, belongsTo, false, false, false, closeTag, display);
        i11li14.m15330IiL("table");
        i11li14.ILL("tr");
        i11li14.m15339lLi1LL("td,th,caption,colgroup");
        m15404IiL("td", i11li14);
        I11li1 i11li15 = new I11li1("th", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li15.m15330IiL("table");
        i11li15.ILL("tr");
        i11li15.m15339lLi1LL("td,th,caption,colgroup");
        m15404IiL("th", i11li15);
        I11li1 i11li16 = new I11li1("tbody", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li16.m15330IiL("table");
        i11li16.m15329IL("tr,form");
        i11li16.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15404IiL("tbody", i11li16);
        I11li1 i11li17 = new I11li1("thead", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li17.m15330IiL("table");
        i11li17.m15329IL("tr,form");
        i11li17.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15404IiL("thead", i11li17);
        I11li1 i11li18 = new I11li1("tfoot", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li18.m15330IiL("table");
        i11li18.m15329IL("tr,form");
        i11li18.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15404IiL("tfoot", i11li18);
        I11li1 i11li19 = new I11li1("col", ContentType.none, belongsTo, false, false, false, CloseTag.forbidden, display);
        i11li19.m15330IiL("colgroup");
        m15404IiL("col", i11li19);
        I11li1 i11li110 = new I11li1("colgroup", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li110.m15330IiL("table");
        i11li110.m15329IL("col");
        i11li110.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15404IiL("colgroup", i11li110);
        I11li1 i11li111 = new I11li1("caption", contentType, belongsTo, false, false, false, closeTag, Display.inline);
        i11li111.m15330IiL("table");
        i11li111.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15404IiL("caption", i11li111);
    }

    public void ILil(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("form", contentType, belongsTo, false, false, true, closeTag, display);
        i11li12.m15332L11I("form");
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("option,optgroup,textarea,select,fieldset,p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("form", i11li12);
        ContentType contentType2 = ContentType.none;
        CloseTag closeTag2 = CloseTag.forbidden;
        Display display2 = Display.inline;
        I11li1 i11li13 = new I11li1("input", contentType2, belongsTo, false, false, false, closeTag2, display2);
        i11li13.m15339lLi1LL("select,optgroup,option");
        m15404IiL("input", i11li13);
        I11li1 i11li14 = new I11li1("textarea", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li14.m15339lLi1LL("select,optgroup,option");
        m15404IiL("textarea", i11li14);
        I11li1 i11li15 = new I11li1("select", contentType, belongsTo, false, false, true, closeTag, display2);
        i11li15.m15329IL("option,optgroup");
        i11li15.m15339lLi1LL("option,optgroup,select");
        m15404IiL("select", i11li15);
        I11li1 i11li16 = new I11li1("option", ContentType.text, belongsTo, false, false, true, CloseTag.optional, display2);
        i11li16.m15330IiL("select");
        i11li16.m15339lLi1LL("option");
        m15404IiL("option", i11li16);
        I11li1 i11li17 = new I11li1("optgroup", contentType, belongsTo, false, false, true, closeTag, display2);
        i11li17.m15330IiL("select");
        i11li17.m15329IL("option");
        i11li17.m15339lLi1LL("optgroup");
        m15404IiL("optgroup", i11li17);
        I11li1 i11li18 = new I11li1("button", contentType, belongsTo, false, false, false, closeTag, Display.any);
        i11li18.m15339lLi1LL("select,optgroup,option");
        m15404IiL("button", i11li18);
        m15404IiL("label", new I11li1("label", contentType, belongsTo, false, false, false, closeTag, display2));
        I11li1 i11li19 = new I11li1("legend", contentType, belongsTo, false, false, false, closeTag, display);
        i11li19.m15329IL("a,abbr,area,b,bdi,bdo,br,button,canvas,cite,code,command,data,datalist,del,dfn,em,embed,i,iframe,img,input,ins,kbd,keygen,label,link,map,mark,math,meta,meter,noscript,object,output,progress,q,s,samp,script,select,small,span,strong,sub,sup,svg,template,text,textarea,time,u,var,wbr");
        m15404IiL("legend", i11li19);
        I11li1 i11li110 = new I11li1("fieldset", contentType, belongsTo, false, false, false, closeTag, display);
        i11li110.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li110.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("fieldset", i11li110);
    }

    public void Ilil(I11li1 i11li1) {
        m15404IiL("link", new I11li1("link", ContentType.none, BelongsTo.HEAD, false, false, false, CloseTag.forbidden, Display.none));
        I11li1 i11li12 = new I11li1("a", ContentType.all, BelongsTo.BODY, false, false, false, CloseTag.required, Display.inline);
        i11li12.m15339lLi1LL("a");
        m15404IiL("a", i11li12);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15403IL(I11li1 i11li1) {
        ContentType contentType = ContentType.none;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.forbidden;
        m15404IiL(m.t, new I11li1(m.t, contentType, belongsTo, false, false, false, closeTag, Display.inline));
        I11li1 i11li12 = new I11li1("area", contentType, belongsTo, false, false, false, closeTag, Display.none);
        i11li12.m15330IiL("map");
        i11li12.m15339lLi1LL("area");
        m15404IiL("area", i11li12);
        I11li1 i11li13 = new I11li1("map", ContentType.all, belongsTo, false, false, false, CloseTag.required, Display.any);
        i11li13.m15339lLi1LL("map");
        m15404IiL("map", i11li13);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m15404IiL(String str, I11li1 i11li1) {
        this.f18950ill.put(str, i11li1);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15405L11I(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.HEAD_AND_BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.none;
        m15404IiL("script", new I11li1("script", contentType, belongsTo, false, false, false, closeTag, display));
        m15404IiL("noscript", new I11li1("noscript", contentType, belongsTo, false, false, false, closeTag, Display.block));
        BelongsTo belongsTo2 = BelongsTo.BODY;
        Display display2 = Display.any;
        m15404IiL("applet", new I11li1("applet", contentType, belongsTo2, true, false, false, closeTag, display2));
        m15404IiL("object", new I11li1("object", contentType, belongsTo2, false, false, false, closeTag, display2));
        I11li1 i11li12 = new I11li1("param", ContentType.none, belongsTo2, false, false, false, CloseTag.forbidden, display);
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("param", i11li12);
    }

    @Override // org.htmlcleaner.LlLI1
    public I11li1 getTagInfo(String str) {
        if (str == null) {
            return null;
        }
        return (I11li1) this.f18950ill.get(str.toLowerCase());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15406iILLL1(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("listing", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("listing", i11li12);
        Display display2 = Display.inline;
        I11li1 i11li13 = new I11li1("nobr", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li13.m15339lLi1LL("nobr");
        m15404IiL("nobr", i11li13);
        m15404IiL("xmp", new I11li1("xmp", ContentType.text, belongsTo, false, false, false, closeTag, display2));
        Display display3 = Display.none;
        m15404IiL("xml", new I11li1("xml", contentType, belongsTo, false, false, false, closeTag, display3));
        I11li1 i11li14 = new I11li1("isindex", ContentType.none, belongsTo, true, false, false, CloseTag.forbidden, display);
        i11li14.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li14.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("isindex", i11li14);
        m15404IiL("comment", new I11li1("comment", contentType, belongsTo, false, false, false, closeTag, display3));
        m15404IiL("server", new I11li1("server", contentType, belongsTo, false, false, false, closeTag, display3));
        m15404IiL("iframe", new I11li1("iframe", contentType, belongsTo, false, false, false, closeTag, Display.any));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15407lLi1LL(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("ul", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li12.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("ul", i11li12);
        I11li1 i11li13 = new I11li1("ol", contentType, belongsTo, false, false, false, closeTag, display);
        i11li13.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li13.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("ol", i11li13);
        CloseTag closeTag2 = CloseTag.optional;
        I11li1 i11li14 = new I11li1("li", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li14.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li14.m15339lLi1LL("li,p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("li", i11li14);
        I11li1 i11li15 = new I11li1(CmcdConfiguration.KEY_DEADLINE, contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li15.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL(CmcdConfiguration.KEY_DEADLINE, i11li15);
        I11li1 i11li16 = new I11li1("dt", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li16.m15339lLi1LL("dt,dd");
        m15404IiL("dt", i11li16);
        I11li1 i11li17 = new I11li1("dd", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li17.m15339lLi1LL("dt,dd");
        m15404IiL("dd", i11li17);
        I11li1 i11li18 = new I11li1("menu", contentType, belongsTo, true, false, false, closeTag, display);
        i11li18.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li18.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("menu", i11li18);
        I11li1 i11li19 = new I11li1("dir", contentType, belongsTo, true, false, false, closeTag, display);
        i11li19.Ilil("bdo,strong,em,q,b,i,u,tt,sub,sup,big,small,strike,s,font");
        i11li19.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15404IiL("dir", i11li19);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15408il(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        m15404IiL("span", new I11li1("span", contentType, belongsTo, false, false, false, closeTag, Display.inline));
        ContentType contentType2 = ContentType.text;
        BelongsTo belongsTo2 = BelongsTo.HEAD;
        Display display = Display.none;
        m15404IiL("style", new I11li1("style", contentType2, belongsTo2, false, false, false, closeTag, display));
        ContentType contentType3 = ContentType.none;
        CloseTag closeTag2 = CloseTag.forbidden;
        m15404IiL("bgsound", new I11li1("bgsound", contentType3, belongsTo2, false, false, false, closeTag2, display));
        m15404IiL("meta", new I11li1("meta", contentType3, belongsTo2, false, false, false, closeTag2, display));
        m15404IiL(TtmlNode.RUBY_BASE, new I11li1(TtmlNode.RUBY_BASE, contentType3, belongsTo2, false, false, false, closeTag2, display));
    }

    public Ll1() {
        IL1Iii(null);
        I1I(null);
        ILil(null);
        m15403IL(null);
        m15407lLi1LL(null);
        Ilil(null);
        ILL(null);
        m15408il(null);
        m15406iILLL1(null);
        m15405L11I(null);
    }
}
