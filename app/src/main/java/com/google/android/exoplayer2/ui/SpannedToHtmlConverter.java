package com.google.android.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.ui.SpannedToHtmlConverter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class SpannedToHtmlConverter {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Pattern f26264IL1Iii = Pattern.compile("(&#13;)?&#10;");

    public static class HtmlAndCss {
        public final Map<String, String> cssRuleSets;
        public final String html;

        private HtmlAndCss(String str, Map<String, String> map) {
            this.html = str;
            this.cssRuleSets = map;
        }
    }

    public static final class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final List f26265IL1Iii = new ArrayList();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final List f26266ILil = new ArrayList();
    }

    public static final class ILil {

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final Comparator f26267Ilil = new Comparator() { // from class: com.google.android.exoplayer2.ui.lIi丨I
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SpannedToHtmlConverter.ILil.IL1Iii((SpannedToHtmlConverter.ILil) obj, (SpannedToHtmlConverter.ILil) obj2);
            }
        };

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final Comparator f6071lLi1LL = new Comparator() { // from class: com.google.android.exoplayer2.ui.IL丨丨l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SpannedToHtmlConverter.ILil.ILil((SpannedToHtmlConverter.ILil) obj, (SpannedToHtmlConverter.ILil) obj2);
            }
        };

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f26268I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final int f26269IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26270ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final String f6072IL;

        public ILil(int i, int i2, String str, String str2) {
            this.f26269IL1Iii = i;
            this.f26270ILil = i2;
            this.f26268I1I = str;
            this.f6072IL = str2;
        }

        public static /* synthetic */ int IL1Iii(ILil iLil, ILil iLil2) {
            int iCompare = Integer.compare(iLil2.f26270ILil, iLil.f26270ILil);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = iLil.f26268I1I.compareTo(iLil2.f26268I1I);
            return iCompareTo != 0 ? iCompareTo : iLil.f6072IL.compareTo(iLil2.f6072IL);
        }

        public static /* synthetic */ int ILil(ILil iLil, ILil iLil2) {
            int iCompare = Integer.compare(iLil2.f26269IL1Iii, iLil.f26269IL1Iii);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = iLil2.f26268I1I.compareTo(iLil.f26268I1I);
            return iCompareTo != 0 ? iCompareTo : iLil2.f6072IL.compareTo(iLil.f6072IL);
        }
    }

    public static HtmlAndCss IL1Iii(CharSequence charSequence, float f) {
        int i = 0;
        if (charSequence == null) {
            return new HtmlAndCss("", ImmutableMap.of());
        }
        if (!(charSequence instanceof Spanned)) {
            return new HtmlAndCss(ILil(charSequence), ImmutableMap.of());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            StringBuilder sb = new StringBuilder(14);
            sb.append("bg_");
            sb.append(iIntValue);
            map.put(iILLL1.IL1Iii(sb.toString()), Util.formatInvariant("background-color:%s;", iILLL1.ILil(iIntValue)));
        }
        SparseArray sparseArrayI1I = I1I(spanned, f);
        StringBuilder sb2 = new StringBuilder(spanned.length());
        int i2 = 0;
        while (i < sparseArrayI1I.size()) {
            int iKeyAt = sparseArrayI1I.keyAt(i);
            sb2.append(ILil(spanned.subSequence(i2, iKeyAt)));
            I1I i1i = (I1I) sparseArrayI1I.get(iKeyAt);
            Collections.sort(i1i.f26266ILil, ILil.f6071lLi1LL);
            Iterator it2 = i1i.f26266ILil.iterator();
            while (it2.hasNext()) {
                sb2.append(((ILil) it2.next()).f6072IL);
            }
            Collections.sort(i1i.f26265IL1Iii, ILil.f26267Ilil);
            Iterator it3 = i1i.f26265IL1Iii.iterator();
            while (it3.hasNext()) {
                sb2.append(((ILil) it3.next()).f26268I1I);
            }
            i++;
            i2 = iKeyAt;
        }
        sb2.append(ILil(spanned.subSequence(i2, spanned.length())));
        return new HtmlAndCss(sb2.toString(), map);
    }

    public static String Ilil(Object obj, float f) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return Util.formatInvariant("<span style='color:%s;'>", iILLL1.ILil(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return Util.formatInvariant("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof HorizontalTextInVerticalContextSpan) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            return Util.formatInvariant("<span style='font-size:%.2fpx;'>", Float.valueOf(((AbsoluteSizeSpan) obj).getDip() ? r4.getSize() : r4.getSize() / f));
        }
        if (obj instanceof RelativeSizeSpan) {
            return Util.formatInvariant("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return Util.formatInvariant("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof RubySpan)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof TextEmphasisSpan)) {
                return null;
            }
            TextEmphasisSpan textEmphasisSpan = (TextEmphasisSpan) obj;
            return Util.formatInvariant("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m5395IiL(textEmphasisSpan.markShape, textEmphasisSpan.markFill), m5396iILLL1(textEmphasisSpan.position));
        }
        int i = ((RubySpan) obj).position;
        if (i == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m5396iILLL1(int i) {
        return i != 2 ? "over right" : "under left";
    }

    public static SparseArray I1I(Spanned spanned, float f) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strIlil = Ilil(obj, f);
            String strM5394IL = m5394IL(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strIlil != null) {
                Assertions.checkNotNull(strM5394IL);
                ILil iLil = new ILil(spanStart, spanEnd, strIlil, strM5394IL);
                m5397lLi1LL(sparseArray, spanStart).f26265IL1Iii.add(iLil);
                m5397lLi1LL(sparseArray, spanEnd).f26266ILil.add(iLil);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static String m5394IL(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof HorizontalTextInVerticalContextSpan) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof TextEmphasisSpan)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof RubySpan) {
                String strILil = ILil(((RubySpan) obj).rubyText);
                StringBuilder sb = new StringBuilder(String.valueOf(strILil).length() + 16);
                sb.append("<rt>");
                sb.append(strILil);
                sb.append("</rt></ruby>");
                return sb.toString();
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m5395IiL(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        if (i2 == 1) {
            sb.append("filled ");
        } else if (i2 == 2) {
            sb.append("open ");
        }
        if (i == 0) {
            sb.append("none");
        } else if (i == 1) {
            sb.append(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        } else if (i == 2) {
            sb.append(TtmlNode.TEXT_EMPHASIS_MARK_DOT);
        } else if (i != 3) {
            sb.append("unset");
        } else {
            sb.append(TtmlNode.TEXT_EMPHASIS_MARK_SESAME);
        }
        return sb.toString();
    }

    public static String ILil(CharSequence charSequence) {
        return f26264IL1Iii.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static I1I m5397lLi1LL(SparseArray sparseArray, int i) {
        I1I i1i = (I1I) sparseArray.get(i);
        if (i1i == null) {
            I1I i1i2 = new I1I();
            sparseArray.put(i, i1i2);
            return i1i2;
        }
        return i1i;
    }
}
