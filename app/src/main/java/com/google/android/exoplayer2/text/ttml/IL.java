package com.google.android.exoplayer2.text.ttml;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Map;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: com.google.android.exoplayer2.text.ttml.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL {
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static TtmlStyle m5348lLi1LL(TtmlStyle ttmlStyle, String[] strArr, Map map) {
        int i = 0;
        if (ttmlStyle == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (TtmlStyle) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle ttmlStyle2 = new TtmlStyle();
                int length = strArr.length;
                while (i < length) {
                    ttmlStyle2.IL1Iii((TtmlStyle) map.get(strArr[i]));
                    i++;
                }
                return ttmlStyle2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return ttmlStyle.IL1Iii((TtmlStyle) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    ttmlStyle.IL1Iii((TtmlStyle) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return ttmlStyle;
    }

    public static String ILil(String str) {
        return str.replaceAll(IOUtils.LINE_SEPARATOR_WINDOWS, IOUtils.LINE_SEPARATOR_UNIX).replaceAll(" *\n *", IOUtils.LINE_SEPARATOR_UNIX).replaceAll(IOUtils.LINE_SEPARATOR_UNIX, " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    public static ILil Ilil(ILil iLil, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(iLil);
        while (!arrayDeque.isEmpty()) {
            ILil iLil2 = (ILil) arrayDeque.pop();
            TtmlStyle ttmlStyleM5348lLi1LL = m5348lLi1LL(iLil2.f5969lLi1LL, iLil2.m5341Ll1(), map);
            if (ttmlStyleM5348lLi1LL != null && ttmlStyleM5348lLi1LL.m5366il() == 3) {
                return iLil2;
            }
            for (int iM5343iILLL1 = iLil2.m5343iILLL1() - 1; iM5343iILLL1 >= 0; iM5343iILLL1--) {
                arrayDeque.push(iLil2.m5345lLi1LL(iM5343iILLL1));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m5347IL(ILil iLil, Map map) {
        while (iLil != null) {
            TtmlStyle ttmlStyleM5348lLi1LL = m5348lLi1LL(iLil.f5969lLi1LL, iLil.m5341Ll1(), map);
            if (ttmlStyleM5348lLi1LL != null && ttmlStyleM5348lLi1LL.m5366il() == 1) {
                return iLil;
            }
            iLil = iLil.f5970il;
        }
        return null;
    }

    public static void I1I(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    public static void IL1Iii(Spannable spannable, int i, int i2, TtmlStyle ttmlStyle, ILil iLil, Map map, int i3) {
        ILil Ilil2;
        int iM5356L11I;
        TtmlStyle ttmlStyleM5348lLi1LL;
        int i4;
        if (ttmlStyle.m5354Ll1() != -1) {
            spannable.setSpan(new StyleSpan(ttmlStyle.m5354Ll1()), i, i2, 33);
        }
        if (ttmlStyle.iIi1()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (ttmlStyle.iIlLiL()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (ttmlStyle.m5363llL1ii()) {
            SpanUtil.addOrReplaceSpan(spannable, new ForegroundColorSpan(ttmlStyle.I1I()), i, i2, 33);
        }
        if (ttmlStyle.LlLI1()) {
            SpanUtil.addOrReplaceSpan(spannable, new BackgroundColorSpan(ttmlStyle.ILil()), i, i2, 33);
        }
        if (ttmlStyle.m5351IL() != null) {
            SpanUtil.addOrReplaceSpan(spannable, new TypefaceSpan(ttmlStyle.m5351IL()), i, i2, 33);
        }
        if (ttmlStyle.Lil() != null) {
            TextEmphasis textEmphasis = (TextEmphasis) Assertions.checkNotNull(ttmlStyle.Lil());
            int i5 = textEmphasis.f26200IL1Iii;
            if (i5 == -1) {
                if (i3 != 2 && i3 != 1) {
                    i5 = 1;
                } else {
                    i5 = 3;
                }
                i4 = 1;
            } else {
                i4 = textEmphasis.f26201ILil;
            }
            int i6 = textEmphasis.f26199I1I;
            if (i6 == -2) {
                i6 = 1;
            }
            SpanUtil.addOrReplaceSpan(spannable, new TextEmphasisSpan(i5, i4, i6), i, i2, 33);
        }
        int iM5366il = ttmlStyle.m5366il();
        if (iM5366il != 2) {
            if (iM5366il == 3 || iM5366il == 4) {
                spannable.setSpan(new IL1Iii(), i, i2, 33);
            }
        } else {
            ILil iLilM5347IL = m5347IL(iLil, map);
            if (iLilM5347IL != null && (Ilil2 = Ilil(iLilM5347IL, map)) != null) {
                if (Ilil2.m5343iILLL1() == 1 && Ilil2.m5345lLi1LL(0).f26196ILil != null) {
                    String str = (String) Util.castNonNull(Ilil2.m5345lLi1LL(0).f26196ILil);
                    TtmlStyle ttmlStyleM5348lLi1LL2 = m5348lLi1LL(Ilil2.f5969lLi1LL, Ilil2.m5341Ll1(), map);
                    if (ttmlStyleM5348lLi1LL2 != null) {
                        iM5356L11I = ttmlStyleM5348lLi1LL2.m5356L11I();
                    } else {
                        iM5356L11I = -1;
                    }
                    if (iM5356L11I == -1 && (ttmlStyleM5348lLi1LL = m5348lLi1LL(iLilM5347IL.f5969lLi1LL, iLilM5347IL.m5341Ll1(), map)) != null) {
                        iM5356L11I = ttmlStyleM5348lLi1LL.m5356L11I();
                    }
                    spannable.setSpan(new RubySpan(str, iM5356L11I), i, i2, 33);
                } else {
                    Log.i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                }
            }
        }
        if (ttmlStyle.m5349ILl()) {
            SpanUtil.addOrReplaceSpan(spannable, new HorizontalTextInVerticalContextSpan(), i, i2, 33);
        }
        int iM5364lLi1LL = ttmlStyle.m5364lLi1LL();
        if (iM5364lLi1LL != 1) {
            if (iM5364lLi1LL != 2) {
                if (iM5364lLi1LL != 3) {
                    return;
                }
                SpanUtil.addOrReplaceSpan(spannable, new RelativeSizeSpan(ttmlStyle.Ilil() / 100.0f), i, i2, 33);
                return;
            }
            SpanUtil.addOrReplaceSpan(spannable, new RelativeSizeSpan(ttmlStyle.Ilil()), i, i2, 33);
            return;
        }
        SpanUtil.addOrReplaceSpan(spannable, new AbsoluteSizeSpan((int) ttmlStyle.Ilil(), true), i, i2, 33);
    }
}
