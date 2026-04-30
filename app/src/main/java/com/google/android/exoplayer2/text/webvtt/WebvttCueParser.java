package com.google.android.exoplayer2.text.webvtt;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.smartdigimkt.q0.b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class WebvttCueParser {
    private static final char CHAR_AMPERSAND = '&';
    private static final char CHAR_GREATER_THAN = '>';
    private static final char CHAR_LESS_THAN = '<';
    private static final char CHAR_SEMI_COLON = ';';
    private static final char CHAR_SLASH = '/';
    private static final char CHAR_SPACE = ' ';
    public static final Pattern CUE_HEADER_PATTERN = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern CUE_SETTING_PATTERN = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map<String, Integer> DEFAULT_BACKGROUND_COLORS;
    static final float DEFAULT_POSITION = 0.5f;
    private static final Map<String, Integer> DEFAULT_TEXT_COLORS;
    private static final String ENTITY_AMPERSAND = "amp";
    private static final String ENTITY_GREATER_THAN = "gt";
    private static final String ENTITY_LESS_THAN = "lt";
    private static final String ENTITY_NON_BREAK_SPACE = "nbsp";
    private static final int STYLE_BOLD = 1;
    private static final int STYLE_ITALIC = 2;
    private static final String TAG = "WebvttCueParser";
    private static final String TAG_BOLD = "b";
    private static final String TAG_CLASS = "c";
    private static final String TAG_ITALIC = "i";
    private static final String TAG_LANG = "lang";
    private static final String TAG_RUBY = "ruby";
    private static final String TAG_RUBY_TEXT = "rt";
    private static final String TAG_UNDERLINE = "u";
    private static final String TAG_VOICE = "v";
    private static final int TEXT_ALIGNMENT_CENTER = 2;
    private static final int TEXT_ALIGNMENT_END = 3;
    private static final int TEXT_ALIGNMENT_LEFT = 4;
    private static final int TEXT_ALIGNMENT_RIGHT = 5;
    private static final int TEXT_ALIGNMENT_START = 1;

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f26220I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f26221IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26222ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final Set f5993IL;

        public static I1I ILil() {
            return new I1I("", 0, "", Collections.EMPTY_SET);
        }

        public I1I(String str, int i, String str2, Set set) {
            this.f26222ILil = i;
            this.f26221IL1Iii = str;
            this.f26220I1I = str2;
            this.f5993IL = set;
        }

        public static I1I IL1Iii(String str, int i) {
            String str2;
            String strTrim = str.trim();
            Assertions.checkArgument(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(" ");
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrSplit = Util.split(strTrim, "\\.");
            String str3 = strArrSplit[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                hashSet.add(strArrSplit[i2]);
            }
            return new I1I(str3, i, str2, hashSet);
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final Comparator f26223I1I = new Comparator() { // from class: com.google.android.exoplayer2.text.webvtt.I1I
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((WebvttCueParser.ILil) obj).f26224IL1Iii.f26222ILil, ((WebvttCueParser.ILil) obj2).f26224IL1Iii.f26222ILil);
            }
        };

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final I1I f26224IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final int f26225ILil;

        public ILil(I1I i1i, int i) {
            this.f26224IL1Iii = i1i;
            this.f26225ILil = i;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.text.webvtt.WebvttCueParser$I丨L, reason: invalid class name */
    public static final class IL implements Comparable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f5994ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final WebvttCssStyle f5995;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compareTo(IL il2) {
            return Integer.compare(this.f5994ill, il2.f5994ill);
        }

        public IL(int i, WebvttCssStyle webvttCssStyle) {
            this.f5994ill = i;
            this.f5995 = webvttCssStyle;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.text.webvtt.WebvttCueParser$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public CharSequence f26226I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f26227IL1Iii = 0;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public long f26229ILil = 0;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public int f5996IL = 2;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public float f26230Ilil = -3.4028235E38f;

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public int f6000lLi1LL = 1;

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public int f5999iILLL1 = 0;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public float f5997IiL = -3.4028235E38f;

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public int f5998L11I = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public float f6001il = 1.0f;

        /* JADX INFO: renamed from: ILL, reason: collision with root package name */
        public int f26228ILL = Integer.MIN_VALUE;

        public static Layout.Alignment I1I(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb = new StringBuilder(34);
                            sb.append("Unknown textAlignment: ");
                            sb.append(i);
                            Log.w(WebvttCueParser.TAG, sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        public static float ILil(float f, int i) {
            if (f == -3.4028235E38f || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return f != -3.4028235E38f ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        public static float Ilil(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static int m5383lLi1LL(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static float m5382IL(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }

        public WebvttCueInfo IL1Iii() {
            return new WebvttCueInfo(m5384iILLL1().build(), this.f26227IL1Iii, this.f26229ILil);
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public Cue.Builder m5384iILLL1() {
            float fIlil = this.f5997IiL;
            if (fIlil == -3.4028235E38f) {
                fIlil = Ilil(this.f5996IL);
            }
            int iM5383lLi1LL = this.f5998L11I;
            if (iM5383lLi1LL == Integer.MIN_VALUE) {
                iM5383lLi1LL = m5383lLi1LL(this.f5996IL);
            }
            Cue.Builder verticalType = new Cue.Builder().setTextAlignment(I1I(this.f5996IL)).setLine(ILil(this.f26230Ilil, this.f6000lLi1LL), this.f6000lLi1LL).setLineAnchor(this.f5999iILLL1).setPosition(fIlil).setPositionAnchor(iM5383lLi1LL).setSize(Math.min(this.f6001il, m5382IL(iM5383lLi1LL, fIlil))).setVerticalType(this.f26228ILL);
            CharSequence charSequence = this.f26226I1I;
            if (charSequence != null) {
                verticalType.setText(charSequence);
            }
            return verticalType;
        }
    }

    private static void applySpansForTag(@Nullable String str, I1I i1i, List<ILil> list, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list2) {
        int i;
        int length;
        i = i1i.f26222ILil;
        length = spannableStringBuilder.length();
        String str2 = i1i.f26221IL1Iii;
        str2.getClass();
        switch (str2) {
            case "":
            case "v":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case "c":
                applyDefaultColors(spannableStringBuilder, i1i.f5993IL, i, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case "ruby":
                applyRubySpans(spannableStringBuilder, str, i1i, list, list2);
                break;
            default:
                return;
        }
        List<IL> applicableStyles = getApplicableStyles(list2, str, i1i);
        for (int i2 = 0; i2 < applicableStyles.size(); i2++) {
            applyStyleToText(spannableStringBuilder, applicableStyles.get(i2).f5995, i, length);
        }
    }

    private static int firstKnownRubyPosition(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        throw new IllegalArgumentException();
    }

    private static boolean isSupportedTag(String str) {
        str.getClass();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    @Nullable
    public static WebvttCueInfo parseCue(ParsableByteArray parsableByteArray, List<WebvttCssStyle> list) {
        String line = parsableByteArray.readLine();
        if (line == null) {
            return null;
        }
        Pattern pattern = CUE_HEADER_PATTERN;
        Matcher matcher = pattern.matcher(line);
        if (matcher.matches()) {
            return parseCue(null, matcher, parsableByteArray, list);
        }
        String line2 = parsableByteArray.readLine();
        if (line2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(line2);
        if (matcher2.matches()) {
            return parseCue(line.trim(), matcher2, parsableByteArray, list);
        }
        return null;
    }

    public static Cue.Builder parseCueSettingsList(String str) {
        lLi1LL lli1ll = new lLi1LL();
        parseCueSettingsList(str, lli1ll);
        return lli1ll.m5384iILLL1();
    }

    private static int parseLineAnchor(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                Log.w(TAG, str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static int parsePositionAnchor(String str) {
        str.getClass();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                Log.w(TAG, str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    private static int parseTextAlignment(String str) {
        str.getClass();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                Log.w(TAG, str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        DEFAULT_TEXT_COLORS = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        DEFAULT_BACKGROUND_COLORS = Collections.unmodifiableMap(map2);
    }

    private static void applyStyleToText(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i, int i2) {
        if (webvttCssStyle == null) {
            return;
        }
        if (webvttCssStyle.getStyle() != -1) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new StyleSpan(webvttCssStyle.getStyle()), i, i2, 33);
        }
        if (webvttCssStyle.isLinethrough()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (webvttCssStyle.isUnderline()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (webvttCssStyle.hasFontColor()) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(webvttCssStyle.getFontColor()), i, i2, 33);
        }
        if (webvttCssStyle.hasBackgroundColor()) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(webvttCssStyle.getBackgroundColor()), i, i2, 33);
        }
        if (webvttCssStyle.getFontFamily() != null) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(webvttCssStyle.getFontFamily()), i, i2, 33);
        }
        int fontSizeUnit = webvttCssStyle.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) webvttCssStyle.getFontSize(), true), i, i2, 33);
        } else if (fontSizeUnit == 2) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.getFontSize()), i, i2, 33);
        } else if (fontSizeUnit == 3) {
            SpanUtil.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(webvttCssStyle.getFontSize() / 100.0f), i, i2, 33);
        }
        if (webvttCssStyle.getCombineUpright()) {
            spannableStringBuilder.setSpan(new HorizontalTextInVerticalContextSpan(), i, i2, 33);
        }
    }

    private static int findEndOfTag(String str, int i) {
        int iIndexOf = str.indexOf(62, i);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static List<IL> getApplicableStyles(List<WebvttCssStyle> list, @Nullable String str, I1I i1i) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            WebvttCssStyle webvttCssStyle = list.get(i);
            int specificityScore = webvttCssStyle.getSpecificityScore(str, i1i.f26221IL1Iii, i1i.f5993IL, i1i.f26220I1I);
            if (specificityScore > 0) {
                arrayList.add(new IL(specificityScore, webvttCssStyle));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static Cue newCueForText(CharSequence charSequence) {
        lLi1LL lli1ll = new lLi1LL();
        lli1ll.f26226I1I = charSequence;
        return lli1ll.m5384iILLL1().build();
    }

    public static SpannedString parseCueText(@Nullable String str, String str2, List<WebvttCssStyle> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '&') {
                i++;
                int iIndexOf = str2.indexOf(59, i);
                int iIndexOf2 = str2.indexOf(32, i);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    applyEntity(str2.substring(i, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i++;
            } else {
                int iFindEndOfTag = i + 1;
                if (iFindEndOfTag < str2.length()) {
                    boolean z = str2.charAt(iFindEndOfTag) == '/';
                    iFindEndOfTag = findEndOfTag(str2, iFindEndOfTag);
                    int i2 = iFindEndOfTag - 2;
                    boolean z2 = str2.charAt(i2) == '/';
                    int i3 = i + (z ? 2 : 1);
                    if (!z2) {
                        i2 = iFindEndOfTag - 1;
                    }
                    String strSubstring = str2.substring(i3, i2);
                    if (!strSubstring.trim().isEmpty()) {
                        String tagName = getTagName(strSubstring);
                        if (isSupportedTag(tagName)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    I1I i1i = (I1I) arrayDeque.pop();
                                    applySpansForTag(str, i1i, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new ILil(i1i, spannableStringBuilder.length()));
                                    }
                                    if (i1i.f26221IL1Iii.equals(tagName)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(I1I.IL1Iii(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = iFindEndOfTag;
            }
        }
        while (!arrayDeque.isEmpty()) {
            applySpansForTag(str, (I1I) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        applySpansForTag(str, I1I.ILil(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static void parseLineAttribute(String str, lLi1LL lli1ll) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            lli1ll.f5999iILLL1 = parseLineAnchor(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            lli1ll.f26230Ilil = WebvttParserUtil.parsePercentage(str);
            lli1ll.f6000lLi1LL = 0;
        } else {
            lli1ll.f26230Ilil = Integer.parseInt(str);
            lli1ll.f6000lLi1LL = 1;
        }
    }

    private static void parsePositionAttribute(String str, lLi1LL lli1ll) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            lli1ll.f5998L11I = parsePositionAnchor(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        lli1ll.f5997IiL = WebvttParserUtil.parsePercentage(str);
    }

    private static void applyDefaultColors(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i, int i2) {
        for (String str : set) {
            Map<String, Integer> map = DEFAULT_TEXT_COLORS;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i, i2, 33);
            } else {
                Map<String, Integer> map2 = DEFAULT_BACKGROUND_COLORS;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i, i2, 33);
                }
            }
        }
    }

    private static void applyEntity(String str, SpannableStringBuilder spannableStringBuilder) {
        str.getClass();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(CHAR_SPACE);
                break;
            default:
                StringBuilder sb = new StringBuilder(str.length() + 33);
                sb.append("ignoring unsupported entity: '&");
                sb.append(str);
                sb.append(";'");
                Log.w(TAG, sb.toString());
                break;
        }
    }

    private static void applyRubySpans(SpannableStringBuilder spannableStringBuilder, @Nullable String str, I1I i1i, List<ILil> list, List<WebvttCssStyle> list2) {
        int rubyPosition = getRubyPosition(list2, str, i1i);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, ILil.f26223I1I);
        int i = i1i.f26222ILil;
        int length = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (TAG_RUBY_TEXT.equals(((ILil) arrayList.get(i2)).f26224IL1Iii.f26221IL1Iii)) {
                ILil iLil = (ILil) arrayList.get(i2);
                int iFirstKnownRubyPosition = firstKnownRubyPosition(getRubyPosition(list2, str, iLil.f26224IL1Iii), rubyPosition, 1);
                int i3 = iLil.f26224IL1Iii.f26222ILil - length;
                int i4 = iLil.f26225ILil - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i3, i4);
                spannableStringBuilder.delete(i3, i4);
                spannableStringBuilder.setSpan(new RubySpan(charSequenceSubSequence.toString(), iFirstKnownRubyPosition), i, i3, 33);
                length += charSequenceSubSequence.length();
                i = i3;
            }
        }
    }

    private static int getRubyPosition(List<WebvttCssStyle> list, @Nullable String str, I1I i1i) {
        List<IL> applicableStyles = getApplicableStyles(list, str, i1i);
        for (int i = 0; i < applicableStyles.size(); i++) {
            WebvttCssStyle webvttCssStyle = applicableStyles.get(i).f5995;
            if (webvttCssStyle.getRubyPosition() != -1) {
                return webvttCssStyle.getRubyPosition();
            }
        }
        return -1;
    }

    private static String getTagName(String str) {
        String strTrim = str.trim();
        Assertions.checkArgument(!strTrim.isEmpty());
        return Util.splitAtFirst(strTrim, "[ \\.]")[0];
    }

    private static int parseVerticalAttribute(String str) {
        String str2;
        str.getClass();
        if (!str.equals("lr")) {
            if (!str.equals("rl")) {
                if (str.length() != 0) {
                    str2 = "Invalid 'vertical' value: ".concat(str);
                } else {
                    str2 = new String("Invalid 'vertical' value: ");
                }
                Log.w(TAG, str2);
                return Integer.MIN_VALUE;
            }
            return 1;
        }
        return 2;
    }

    private static void parseCueSettingsList(String str, lLi1LL lli1ll) {
        Matcher matcher = CUE_SETTING_PATTERN.matcher(str);
        while (matcher.find()) {
            String str2 = (String) Assertions.checkNotNull(matcher.group(1));
            String str3 = (String) Assertions.checkNotNull(matcher.group(2));
            try {
                if (PAGMConst.ADN_NAME_LINE.equals(str2)) {
                    parseLineAttribute(str3, lli1ll);
                } else if ("align".equals(str2)) {
                    lli1ll.f5996IL = parseTextAlignment(str3);
                } else if (b.b0.equals(str2)) {
                    parsePositionAttribute(str3, lli1ll);
                } else if ("size".equals(str2)) {
                    lli1ll.f6001il = WebvttParserUtil.parsePercentage(str3);
                } else if ("vertical".equals(str2)) {
                    lli1ll.f26228ILL = parseVerticalAttribute(str3);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(":");
                    sb.append(str3);
                    Log.w(TAG, sb.toString());
                }
            } catch (NumberFormatException unused) {
                String strValueOf = String.valueOf(matcher.group());
                Log.w(TAG, strValueOf.length() != 0 ? "Skipping bad cue setting: ".concat(strValueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    @Nullable
    private static WebvttCueInfo parseCue(@Nullable String str, Matcher matcher, ParsableByteArray parsableByteArray, List<WebvttCssStyle> list) {
        lLi1LL lli1ll = new lLi1LL();
        try {
            lli1ll.f26227IL1Iii = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(1)));
            lli1ll.f26229ILil = WebvttParserUtil.parseTimestampUs((String) Assertions.checkNotNull(matcher.group(2)));
            parseCueSettingsList((String) Assertions.checkNotNull(matcher.group(3)), lli1ll);
            StringBuilder sb = new StringBuilder();
            String line = parsableByteArray.readLine();
            while (!TextUtils.isEmpty(line)) {
                if (sb.length() > 0) {
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                sb.append(line.trim());
                line = parsableByteArray.readLine();
            }
            lli1ll.f26226I1I = parseCueText(str, sb.toString(), list);
            return lli1ll.IL1Iii();
        } catch (NumberFormatException unused) {
            String strValueOf = String.valueOf(matcher.group());
            Log.w(TAG, strValueOf.length() != 0 ? "Skipping cue with bad header: ".concat(strValueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }
}
