package org.htmlcleaner;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.appevents.UserDataStore;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.cast.MediaTrack;
import com.safedk.android.analytics.brandsafety.m;
import com.smartdigimkt.x.g;
import com.smartdigimkt.x.j;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: org.htmlcleaner.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class lIiI implements LlLI1 {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public static final lIiI f18955L11 = new lIiI();

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ConcurrentMap f18956ill = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public llL1ii f18957;

    public void I1I(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("div", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li12.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("div", i11li12);
        I11li1 i11li13 = new I11li1("figure", contentType, belongsTo, false, false, false, closeTag, display);
        i11li13.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li13.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("figure", i11li13);
        I11li1 i11li14 = new I11li1("figcaption", contentType, belongsTo, false, false, false, closeTag, Display.any);
        i11li14.ILL("figure");
        m15418IiL("figcaption", i11li14);
        I11li1 i11li15 = new I11li1("p", contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li15.m15339lLi1LL("p,address,summary,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,time");
        m15418IiL("p", i11li15);
        I11li1 i11li16 = new I11li1(m.a, contentType, belongsTo, false, false, false, closeTag, display);
        i11li16.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li16.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL(m.a, i11li16);
        I11li1 i11li17 = new I11li1("ul", contentType, belongsTo, false, false, false, closeTag, display);
        i11li17.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li17.m15339lLi1LL("dl,p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li17.m15329IL("li,ul,ol,div");
        i11li17.LL1IL("li");
        m15418IiL("ul", i11li17);
        I11li1 i11li18 = new I11li1("ol", contentType, belongsTo, false, false, false, closeTag, display);
        i11li18.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li18.m15339lLi1LL("dl,p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li18.m15329IL("li,ul,ol,div");
        i11li18.LL1IL("li");
        m15418IiL("ol", i11li18);
        CloseTag closeTag2 = CloseTag.optional;
        I11li1 i11li19 = new I11li1("li", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li19.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li19.m15339lLi1LL("li,p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li19.ILL("ol,menu,ul");
        m15418IiL("li", i11li19);
        I11li1 i11li110 = new I11li1(CmcdConfiguration.KEY_DEADLINE, contentType, belongsTo, false, false, false, closeTag, display);
        i11li110.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li110.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li110.m15329IL("dt,dd");
        m15418IiL(CmcdConfiguration.KEY_DEADLINE, i11li110);
        I11li1 i11li111 = new I11li1("dt", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li111.m15339lLi1LL("dt,dd");
        i11li111.ILL(CmcdConfiguration.KEY_DEADLINE);
        m15418IiL("dt", i11li111);
        I11li1 i11li112 = new I11li1("dd", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li112.m15339lLi1LL("dt,dd");
        i11li112.ILL(CmcdConfiguration.KEY_DEADLINE);
        m15418IiL("dd", i11li112);
        I11li1 i11li113 = new I11li1("hr", ContentType.none, belongsTo, false, false, false, CloseTag.forbidden, display);
        i11li113.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li113.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("hr", i11li113);
        I11li1 i11li114 = new I11li1("blockquote", contentType, belongsTo, false, false, false, closeTag, display);
        i11li114.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li114.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("blockquote", i11li114);
    }

    public void IL1Iii(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.any;
        m15418IiL("ins", new I11li1("ins", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("del", new I11li1("del", contentType, belongsTo, false, false, false, closeTag, display));
    }

    public void ILL(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("table", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.m15329IL("tr,tbody,thead,tfoot,col,colgroup,caption");
        i11li12.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li12.m15339lLi1LL("tr,thead,tbody,tfoot,caption,colgroup,table,p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("table", i11li12);
        CloseTag closeTag2 = CloseTag.optional;
        I11li1 i11li13 = new I11li1("tr", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li13.m15330IiL("table");
        i11li13.ILL("tbody");
        i11li13.m15329IL("td,th");
        i11li13.LL1IL("td");
        i11li13.m15340il("thead,tfoot");
        i11li13.m15339lLi1LL("tr,td,th,caption,colgroup");
        m15418IiL("tr", i11li13);
        I11li1 i11li14 = new I11li1("td", contentType, belongsTo, false, false, false, closeTag, display);
        i11li14.m15330IiL("table");
        i11li14.ILL("tr");
        i11li14.m15340il("tr");
        i11li14.m15339lLi1LL("td,th,caption,colgroup");
        m15418IiL("td", i11li14);
        I11li1 i11li15 = new I11li1("th", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li15.m15330IiL("table");
        i11li15.ILL("tr");
        i11li15.m15339lLi1LL("td,th,caption,colgroup");
        m15418IiL("th", i11li15);
        I11li1 i11li16 = new I11li1("tbody", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li16.m15330IiL("table");
        i11li16.m15329IL("tr,form");
        i11li16.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15418IiL("tbody", i11li16);
        I11li1 i11li17 = new I11li1("thead", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li17.m15330IiL("table");
        i11li17.m15329IL("tr,form");
        i11li17.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15418IiL("thead", i11li17);
        I11li1 i11li18 = new I11li1("tfoot", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li18.m15330IiL("table");
        i11li18.m15329IL("tr,form");
        i11li18.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15418IiL("tfoot", i11li18);
        I11li1 i11li19 = new I11li1("col", ContentType.none, belongsTo, false, false, false, CloseTag.forbidden, display);
        i11li19.m15330IiL("colgroup");
        m15418IiL("col", i11li19);
        I11li1 i11li110 = new I11li1("colgroup", contentType, belongsTo, false, false, false, closeTag2, display);
        i11li110.m15330IiL("table");
        i11li110.m15329IL("col");
        i11li110.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15418IiL("colgroup", i11li110);
        I11li1 i11li111 = new I11li1("caption", contentType, belongsTo, false, false, false, closeTag, Display.inline);
        i11li111.m15330IiL("table");
        i11li111.m15339lLi1LL("td,th,tr,tbody,thead,tfoot,caption,colgroup");
        m15418IiL("caption", i11li111);
    }

    public void ILil(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.inline;
        I11li1 i11li12 = new I11li1("meter", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        i11li12.m15339lLi1LL("meter");
        m15418IiL("meter", i11li12);
        Display display2 = Display.block;
        I11li1 i11li13 = new I11li1("form", contentType, belongsTo, false, false, true, closeTag, display2);
        i11li13.m15332L11I("form");
        i11li13.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li13.m15339lLi1LL("option,optgroup,textarea,select,fieldset,p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("form", i11li13);
        ContentType contentType2 = ContentType.none;
        CloseTag closeTag2 = CloseTag.forbidden;
        I11li1 i11li14 = new I11li1("input", contentType2, belongsTo, false, false, false, closeTag2, display);
        i11li14.m15339lLi1LL("select,optgroup,option");
        m15418IiL("input", i11li14);
        I11li1 i11li15 = new I11li1("textarea", contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.m15339lLi1LL("select,optgroup,option");
        m15418IiL("textarea", i11li15);
        I11li1 i11li16 = new I11li1("select", contentType, belongsTo, false, false, true, closeTag, display);
        i11li16.m15329IL("option,optgroup");
        i11li16.m15339lLi1LL("option,optgroup,select");
        m15418IiL("select", i11li16);
        I11li1 i11li17 = new I11li1("option", ContentType.text, belongsTo, false, false, true, CloseTag.optional, display);
        i11li17.m15330IiL("select,datalist");
        i11li17.m15339lLi1LL("option");
        m15418IiL("option", i11li17);
        I11li1 i11li18 = new I11li1("optgroup", contentType, belongsTo, false, false, true, closeTag, display);
        i11li18.m15330IiL("select");
        i11li18.m15329IL("option");
        i11li18.m15339lLi1LL("optgroup");
        m15418IiL("optgroup", i11li18);
        Display display3 = Display.any;
        I11li1 i11li19 = new I11li1("button", contentType, belongsTo, false, false, false, closeTag, display3);
        i11li19.m15339lLi1LL("select,optgroup,option");
        m15418IiL("button", i11li19);
        m15418IiL("label", new I11li1("label", contentType, belongsTo, false, false, false, closeTag, display));
        I11li1 i11li110 = new I11li1("legend", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li110.ILL("fieldset");
        i11li110.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL("legend", i11li110);
        I11li1 i11li111 = new I11li1("fieldset", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li111.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li111.m15339lLi1LL("p,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("fieldset", i11li111);
        I11li1 i11li112 = new I11li1("progress", contentType, belongsTo, false, false, false, closeTag, display3);
        i11li112.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        i11li112.m15339lLi1LL("progress");
        m15418IiL("progress", i11li112);
        I11li1 i11li113 = new I11li1("datalist", contentType, belongsTo, false, false, false, closeTag, display3);
        i11li113.m15329IL("option");
        i11li113.m15339lLi1LL("datalist");
        m15418IiL("datalist", i11li113);
        m15418IiL("keygen", new I11li1("keygen", contentType, belongsTo, false, false, false, closeTag2, display3));
        I11li1 i11li114 = new I11li1("output", contentType, belongsTo, false, false, false, closeTag, display3);
        i11li114.m15339lLi1LL("output,p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("output", i11li114);
    }

    public void Ilil(I11li1 i11li1) {
        ContentType contentType = ContentType.none;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.forbidden;
        m15418IiL(m.t, new I11li1(m.t, contentType, belongsTo, false, false, false, closeTag, Display.inline));
        ContentType contentType2 = ContentType.all;
        CloseTag closeTag2 = CloseTag.required;
        Display display = Display.any;
        m15418IiL("iframe", new I11li1("iframe", contentType2, belongsTo, false, false, false, closeTag2, display));
        I11li1 i11li12 = new I11li1("embed", contentType, belongsTo, false, false, false, closeTag, Display.block);
        i11li12.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li12.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("embed", i11li12);
        m15418IiL("object", new I11li1("object", contentType2, belongsTo, false, false, false, closeTag2, display));
        Display display2 = Display.none;
        I11li1 i11li13 = new I11li1("param", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li13.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li13.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li13.ILL("object");
        m15418IiL("param", i11li13);
        I11li1 i11li14 = new I11li1("audio", contentType2, belongsTo, false, false, false, closeTag2, display);
        i11li14.m15334iILLL1("audio,video,object,source");
        m15418IiL("audio", i11li14);
        I11li1 i11li15 = new I11li1("picture", contentType2, belongsTo, false, false, false, closeTag2, display);
        i11li15.m15334iILLL1("audio,video,object,source");
        m15418IiL("picture", i11li15);
        I11li1 i11li16 = new I11li1("video", contentType2, belongsTo, false, false, false, closeTag2, display);
        i11li16.m15334iILLL1("audio,video,object,source");
        m15418IiL("video", i11li16);
        I11li1 i11li17 = new I11li1(ShareConstants.FEED_SOURCE_PARAM, contentType, belongsTo, false, false, false, closeTag, display);
        i11li17.ILL("audio,video,object");
        m15418IiL(ShareConstants.FEED_SOURCE_PARAM, i11li17);
        I11li1 i11li18 = new I11li1("track", contentType, belongsTo, false, false, false, closeTag, display);
        i11li18.ILL("audio,video,object,source");
        m15418IiL("track", i11li18);
        m15418IiL("canvas", new I11li1("canvas", contentType2, belongsTo, false, false, false, closeTag2, display));
        I11li1 i11li19 = new I11li1("area", contentType, belongsTo, false, false, false, closeTag, display2);
        i11li19.m15330IiL("map");
        i11li19.m15339lLi1LL("area");
        m15418IiL("area", i11li19);
        I11li1 i11li110 = new I11li1("map", contentType2, belongsTo, false, false, false, closeTag2, display);
        i11li110.m15339lLi1LL("map");
        i11li110.m15329IL("area");
        m15418IiL("map", i11li110);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m15417IL(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("details", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li12.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("details", i11li12);
        I11li1 i11li13 = new I11li1("summary", contentType, belongsTo, false, false, false, closeTag, display);
        i11li13.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li13.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li13.ILL("details");
        i11li13.m15332L11I("summary");
        m15418IiL("summary", i11li13);
        I11li1 i11li14 = new I11li1("command", contentType, belongsTo, false, false, false, closeTag, display);
        i11li14.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li14.m15332L11I("command");
        i11li14.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("command", i11li14);
        I11li1 i11li15 = new I11li1("menu", contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li15.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li15.m15329IL("menuitem,li");
        m15418IiL("menu", i11li15);
        I11li1 i11li16 = new I11li1("menuitem", contentType, belongsTo, false, false, false, closeTag, display);
        i11li16.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li16.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li16.ILL("menu");
        m15418IiL("menuitem", i11li16);
        I11li1 i11li17 = new I11li1("dialog", contentType, belongsTo, false, false, false, closeTag, Display.any);
        i11li17.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("dialog", i11li17);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m15418IiL(String str, I11li1 i11li1) {
        this.f18956ill.put(str, i11li1);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m15419L11I(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.HEAD_AND_BODY;
        CloseTag closeTag = CloseTag.required;
        m15418IiL("script", new I11li1("script", contentType, belongsTo, false, false, false, closeTag, Display.none));
        m15418IiL("noscript", new I11li1("noscript", contentType, belongsTo, false, false, false, closeTag, Display.block));
    }

    @Override // org.htmlcleaner.LlLI1
    public I11li1 getTagInfo(String str) {
        if (str == null) {
            return null;
        }
        return (I11li1) this.f18956ill.get(str.toLowerCase());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m15420iILLL1(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.inline;
        m15418IiL(UserDataStore.EMAIL, new I11li1(UserDataStore.EMAIL, contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("strong", new I11li1("strong", contentType, belongsTo, false, false, false, closeTag, display));
        I11li1 i11li12 = new I11li1("small", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.m15334iILLL1("b,u,i,sub,sup,blink,s");
        m15418IiL("small", i11li12);
        I11li1 i11li13 = new I11li1(CmcdData.STREAMING_FORMAT_SS, contentType, belongsTo, false, false, false, closeTag, display);
        i11li13.m15334iILLL1("b,u,i,sub,sup,small,blink");
        m15418IiL(CmcdData.STREAMING_FORMAT_SS, i11li13);
        I11li1 i11li14 = new I11li1("a", contentType, belongsTo, false, false, false, closeTag, display);
        i11li14.m15339lLi1LL("a");
        m15418IiL("a", i11li14);
        ContentType contentType2 = ContentType.none;
        CloseTag closeTag2 = CloseTag.forbidden;
        Display display2 = Display.none;
        m15418IiL("wbr", new I11li1("wbr", contentType2, belongsTo, false, false, false, closeTag2, display2));
        I11li1 i11li15 = new I11li1(j.l0, contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL(j.l0, i11li15);
        I11li1 i11li16 = new I11li1("bdi", contentType, belongsTo, false, false, false, closeTag, display);
        i11li16.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL("bdi", i11li16);
        I11li1 i11li17 = new I11li1("time", contentType, belongsTo, false, false, false, closeTag, display);
        i11li17.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL("time", i11li17);
        I11li1 i11li18 = new I11li1("data", contentType, belongsTo, false, false, false, closeTag, display);
        i11li18.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("data", i11li18);
        m15418IiL("cite", new I11li1("cite", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("q", new I11li1("q", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("code", new I11li1("code", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("span", new I11li1("span", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("bdo", new I11li1("bdo", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("dfn", new I11li1("dfn", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("kbd", new I11li1("kbd", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("abbr", new I11li1("abbr", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("var", new I11li1("var", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("samp", new I11li1("samp", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("br", new I11li1("br", contentType2, belongsTo, false, false, false, closeTag2, display2));
        I11li1 i11li19 = new I11li1(AuthenticationTokenClaims.JSON_KEY_SUB, contentType, belongsTo, false, false, false, closeTag, display);
        i11li19.m15334iILLL1("b,u,i,sup,small,blink,s");
        m15418IiL(AuthenticationTokenClaims.JSON_KEY_SUB, i11li19);
        I11li1 i11li110 = new I11li1("sup", contentType, belongsTo, false, false, false, closeTag, display);
        i11li110.m15334iILLL1("b,u,i,sub,small,blink,s");
        m15418IiL("sup", i11li110);
        I11li1 i11li111 = new I11li1("b", contentType, belongsTo, false, false, false, closeTag, display);
        i11li111.m15334iILLL1("u,i,sub,sup,small,blink,s");
        m15418IiL("b", i11li111);
        I11li1 i11li112 = new I11li1("i", contentType, belongsTo, false, false, false, closeTag, display);
        i11li112.m15334iILLL1("b,u,sub,sup,small,blink,s");
        m15418IiL("i", i11li112);
        I11li1 i11li113 = new I11li1("u", contentType, belongsTo, true, false, false, closeTag, display);
        i11li113.m15334iILLL1("b,i,sub,sup,small,blink,s");
        m15418IiL("u", i11li113);
        I11li1 i11li114 = new I11li1(TtmlNode.ATTR_TTS_RUBY, contentType, belongsTo, false, false, false, closeTag, display);
        i11li114.m15329IL("rt,rp,rb,rtc");
        m15418IiL(TtmlNode.ATTR_TTS_RUBY, i11li114);
        CloseTag closeTag3 = CloseTag.optional;
        I11li1 i11li115 = new I11li1("rtc", contentType, belongsTo, false, false, false, closeTag3, display);
        i11li115.ILL(TtmlNode.ATTR_TTS_RUBY);
        i11li115.m15329IL("rt,a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL("rtc", i11li115);
        I11li1 i11li116 = new I11li1("rb", contentType, belongsTo, false, false, false, closeTag3, display);
        i11li116.ILL(TtmlNode.ATTR_TTS_RUBY);
        m15418IiL("rb", i11li116);
        ContentType contentType3 = ContentType.text;
        I11li1 i11li117 = new I11li1("rt", contentType3, belongsTo, false, false, false, closeTag3, display);
        i11li117.ILL(TtmlNode.ATTR_TTS_RUBY);
        i11li117.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL("rt", i11li117);
        I11li1 i11li118 = new I11li1("rp", contentType3, belongsTo, false, false, false, closeTag3, display);
        i11li118.ILL(TtmlNode.ATTR_TTS_RUBY);
        i11li118.m15329IL("a,abbr,area,audio,b,bdi,bdo,br,button,canvas,cite,code,command,datalist,del,dfn,em,i,input,ins,kbd,keygen,label,link,map,mark,meta,meter,noscript,output,progress,p,ruby,samp,s,script,select,small,span,strong,sub,sup,template,textarea,time,u,var,wbr");
        m15418IiL("rp", i11li118);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m15421lLi1LL(I11li1 i11li1) {
        ContentType contentType = ContentType.none;
        BelongsTo belongsTo = BelongsTo.HEAD_AND_BODY;
        CloseTag closeTag = CloseTag.forbidden;
        Display display = Display.none;
        m15418IiL("meta", new I11li1("meta", contentType, belongsTo, false, false, false, closeTag, display));
        m15418IiL("link", new I11li1("link", contentType, belongsTo, false, false, false, closeTag, display));
        ContentType contentType2 = ContentType.text;
        BelongsTo belongsTo2 = BelongsTo.HEAD;
        CloseTag closeTag2 = CloseTag.required;
        m15418IiL("title", new I11li1("title", contentType2, belongsTo2, false, true, false, closeTag2, display));
        m15418IiL("style", new I11li1("style", contentType2, belongsTo, false, false, false, closeTag2, display));
        m15418IiL(TtmlNode.RUBY_BASE, new I11li1(TtmlNode.RUBY_BASE, contentType, belongsTo2, false, false, false, closeTag, display));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m15422il(I11li1 i11li1) {
        ContentType contentType = ContentType.all;
        BelongsTo belongsTo = BelongsTo.BODY;
        CloseTag closeTag = CloseTag.required;
        Display display = Display.block;
        I11li1 i11li12 = new I11li1("math", contentType, belongsTo, false, false, false, closeTag, display);
        i11li12.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li12.m15339lLi1LL("math,p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("math", i11li12);
        I11li1 i11li13 = new I11li1("section", contentType, belongsTo, false, false, false, closeTag, display);
        i11li13.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li13.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("section", i11li13);
        I11li1 i11li14 = new I11li1("nav", contentType, belongsTo, false, false, false, closeTag, display);
        i11li14.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li14.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL("nav", i11li14);
        I11li1 i11li15 = new I11li1("article", contentType, belongsTo, false, false, false, closeTag, display);
        i11li15.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li15.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li15.m15332L11I("menu");
        m15418IiL("article", i11li15);
        I11li1 i11li16 = new I11li1("aside", contentType, belongsTo, false, false, false, closeTag, display);
        i11li16.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li16.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li16.m15332L11I("menu");
        i11li16.m15332L11I("address");
        m15418IiL("aside", i11li16);
        I11li1 i11li17 = new I11li1("h1", contentType, belongsTo, false, false, false, closeTag, display);
        i11li17.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li17.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,h1,h2,h3,h4,h5,h6");
        m15418IiL("h1", i11li17);
        I11li1 i11li18 = new I11li1("h2", contentType, belongsTo, false, false, false, closeTag, display);
        i11li18.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li18.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,h1,h2,h3,h4,h5,h6");
        m15418IiL("h2", i11li18);
        I11li1 i11li19 = new I11li1("h3", contentType, belongsTo, false, false, false, closeTag, display);
        i11li19.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li19.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,h1,h2,h3,h4,h5,h6");
        m15418IiL("h3", i11li19);
        I11li1 i11li110 = new I11li1("h4", contentType, belongsTo, false, false, false, closeTag, display);
        i11li110.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li110.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,h1,h2,h3,h4,h5,h6");
        m15418IiL("h4", i11li110);
        I11li1 i11li111 = new I11li1("h5", contentType, belongsTo, false, false, false, closeTag, display);
        i11li111.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li111.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,h1,h2,h3,h4,h5,h6");
        m15418IiL("h5", i11li111);
        I11li1 i11li112 = new I11li1("h6", contentType, belongsTo, false, false, false, closeTag, display);
        i11li112.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li112.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml,h1,h2,h3,h4,h5,h6");
        m15418IiL("h6", i11li112);
        I11li1 i11li113 = new I11li1("hgroup", contentType, belongsTo, false, false, false, closeTag, display);
        i11li113.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li113.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li113.m15329IL("h1,h2,h3,h4,h5,h6");
        m15418IiL("hgroup", i11li113);
        I11li1 i11li114 = new I11li1(g.B, contentType, belongsTo, false, false, false, closeTag, display);
        i11li114.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li114.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li114.m15332L11I("menu,header,footer");
        m15418IiL(g.B, i11li114);
        I11li1 i11li115 = new I11li1("footer", contentType, belongsTo, false, false, false, closeTag, display);
        i11li115.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li115.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li115.m15332L11I("menu,header,footer");
        m15418IiL("footer", i11li115);
        I11li1 i11li116 = new I11li1(MediaTrack.ROLE_MAIN, contentType, belongsTo, false, false, false, closeTag, display);
        i11li116.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li116.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        m15418IiL(MediaTrack.ROLE_MAIN, i11li116);
        I11li1 i11li117 = new I11li1("address", contentType, belongsTo, false, false, false, closeTag, display);
        i11li117.Ilil("bdo,strong,em,q,b,i,sub,sup,small,s");
        i11li117.m15339lLi1LL("p,summary,address,label,abbr,acronym,dfn,kbd,samp,var,cite,code,param,xml");
        i11li117.m15332L11I("address");
        m15418IiL("address", i11li117);
    }

    public lIiI() {
        m15422il(null);
        m15417IL(null);
        I1I(null);
        m15420iILLL1(null);
        Ilil(null);
        IL1Iii(null);
        ILil(null);
        ILL(null);
        m15421lLi1LL(null);
        m15419L11I(null);
        this.f18957 = new llL1ii(null, this.f18956ill);
    }
}
