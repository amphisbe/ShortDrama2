package com.google.android.exoplayer2.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class ILil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f26193I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f26194IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final HashMap f26195ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26196ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final long f26197Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f5963IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f5964IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final HashMap f5965Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String f5966L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String[] f5967iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public List f5968lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final TtmlStyle f5969lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final ILil f5970il;

    public static ILil I1I(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2, String str3, ILil iLil) {
        return new ILil(str, null, j, j2, ttmlStyle, strArr, str2, str3, iLil);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILil m5338IL(String str) {
        return new ILil(null, IL.ILil(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public void IL1Iii(ILil iLil) {
        if (this.f5968lIiI == null) {
            this.f5968lIiI = new ArrayList();
        }
        this.f5968lIiI.add(iLil);
    }

    public final void ILil(Map map, Cue.Builder builder, int i, int i2, int i3) {
        TtmlStyle ttmlStyleM5348lLi1LL = IL.m5348lLi1LL(this.f5969lLi1LL, this.f5967iILLL1, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.getText();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            builder.setText(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (ttmlStyleM5348lLi1LL != null) {
            IL.IL1Iii(spannableStringBuilder2, i, i2, ttmlStyleM5348lLi1LL, this.f5970il, map, i3);
            if ("p".equals(this.f26194IL1Iii)) {
                if (ttmlStyleM5348lLi1LL.ILL() != Float.MAX_VALUE) {
                    builder.setShearDegrees((ttmlStyleM5348lLi1LL.ILL() * (-90.0f)) / 100.0f);
                }
                if (ttmlStyleM5348lLi1LL.m5360lIiI() != null) {
                    builder.setTextAlignment(ttmlStyleM5348lLi1LL.m5360lIiI());
                }
                if (ttmlStyleM5348lLi1LL.m5352IiL() != null) {
                    builder.setMultiRowAlignment(ttmlStyleM5348lLi1LL.m5352IiL());
                }
            }
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m5339ILl(long j, String str, List list) {
        if (!"".equals(this.f5964IiL)) {
            str = this.f5964IiL;
        }
        if (m5344lIiI(j) && "div".equals(this.f26194IL1Iii) && this.f5966L11I != null) {
            list.add(new Pair(str, this.f5966L11I));
            return;
        }
        for (int i = 0; i < m5343iILLL1(); i++) {
            m5345lLi1LL(i).m5339ILl(j, str, list);
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public List m5340IiL(long j, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        m5339ILl(j, this.f5964IiL, arrayList);
        TreeMap treeMap = new TreeMap();
        LlLI1(j, false, this.f5964IiL, treeMap);
        Lil(j, map, map2, this.f5964IiL, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                I1I i1i = (I1I) Assertions.checkNotNull((I1I) map2.get(pair.first));
                arrayList2.add(new Cue.Builder().setBitmap(bitmapDecodeByteArray).setPosition(i1i.f26191ILil).setPositionAnchor(0).setLine(i1i.f26189I1I, 0).setLineAnchor(i1i.f26192Ilil).setSize(i1i.f5961lLi1LL).setBitmapHeight(i1i.f5960iILLL1).setVerticalType(i1i.f5962il).build());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            I1I i1i2 = (I1I) Assertions.checkNotNull((I1I) map2.get(entry.getKey()));
            Cue.Builder builder = (Cue.Builder) entry.getValue();
            Ilil((SpannableStringBuilder) Assertions.checkNotNull(builder.getText()));
            builder.setLine(i1i2.f26189I1I, i1i2.f5957IL);
            builder.setLineAnchor(i1i2.f26192Ilil);
            builder.setPosition(i1i2.f26191ILil);
            builder.setSize(i1i2.f5961lLi1LL);
            builder.setTextSize(i1i2.f5959L11I, i1i2.f5958IiL);
            builder.setVerticalType(i1i2.f5962il);
            arrayList2.add(builder.build());
        }
        return arrayList2;
    }

    public final void LlLI1(long j, boolean z, String str, Map map) {
        boolean z2;
        Map map2;
        long j2;
        this.f26195ILL.clear();
        this.f5965Ll1.clear();
        if ("metadata".equals(this.f26194IL1Iii)) {
            return;
        }
        if (!"".equals(this.f5964IiL)) {
            str = this.f5964IiL;
        }
        String str2 = str;
        if (this.f26193I1I && z) {
            ILL(str2, map).append((CharSequence) Assertions.checkNotNull(this.f26196ILil));
            return;
        }
        if ("br".equals(this.f26194IL1Iii) && z) {
            ILL(str2, map).append('\n');
            return;
        }
        if (m5344lIiI(j)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f26195ILL.put((String) entry.getKey(), Integer.valueOf(((CharSequence) Assertions.checkNotNull(((Cue.Builder) entry.getValue()).getText())).length()));
            }
            boolean zEquals = "p".equals(this.f26194IL1Iii);
            int i = 0;
            while (i < m5343iILLL1()) {
                ILil iLilM5345lLi1LL = m5345lLi1LL(i);
                if (z || zEquals) {
                    z2 = true;
                    map2 = map;
                    j2 = j;
                } else {
                    z2 = false;
                    j2 = j;
                    map2 = map;
                }
                iLilM5345lLi1LL.LlLI1(j2, z2, str2, map2);
                i++;
                j = j2;
                map = map2;
            }
            Map map3 = map;
            if (zEquals) {
                IL.I1I(ILL(str2, map3));
            }
            for (Map.Entry entry2 : map3.entrySet()) {
                this.f5965Ll1.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.checkNotNull(((Cue.Builder) entry2.getValue()).getText())).length()));
            }
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public String[] m5341Ll1() {
        return this.f5967iILLL1;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m5342L11I(TreeSet treeSet, boolean z) {
        boolean zEquals = "p".equals(this.f26194IL1Iii);
        boolean zEquals2 = "div".equals(this.f26194IL1Iii);
        if (z || zEquals || (zEquals2 && this.f5966L11I != null)) {
            long j = this.f5963IL;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f26197Ilil;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f5968lIiI == null) {
            return;
        }
        for (int i = 0; i < this.f5968lIiI.size(); i++) {
            ((ILil) this.f5968lIiI.get(i)).m5342L11I(treeSet, z || zEquals);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m5343iILLL1() {
        List list = this.f5968lIiI;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m5344lIiI(long j) {
        long j2 = this.f5963IL;
        if (j2 == -9223372036854775807L && this.f26197Ilil == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && this.f26197Ilil == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= this.f26197Ilil) {
            return j2 <= j && j < this.f26197Ilil;
        }
        return true;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ILil m5345lLi1LL(int i) {
        List list = this.f5968lIiI;
        if (list != null) {
            return (ILil) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public long[] m5346il() {
        TreeSet treeSet = new TreeSet();
        int i = 0;
        m5342L11I(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    public ILil(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3, String str4, ILil iLil) {
        boolean z;
        this.f26194IL1Iii = str;
        this.f26196ILil = str2;
        this.f5966L11I = str4;
        this.f5969lLi1LL = ttmlStyle;
        this.f5967iILLL1 = strArr;
        if (str2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.f26193I1I = z;
        this.f5963IL = j;
        this.f26197Ilil = j2;
        this.f5964IiL = (String) Assertions.checkNotNull(str3);
        this.f5970il = iLil;
        this.f26195ILL = new HashMap();
        this.f5965Ll1 = new HashMap();
    }

    public static SpannableStringBuilder ILL(String str, Map map) {
        if (!map.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.setText(new SpannableStringBuilder());
            map.put(str, builder);
        }
        return (SpannableStringBuilder) Assertions.checkNotNull(((Cue.Builder) map.get(str)).getText());
    }

    public static void Ilil(SpannableStringBuilder spannableStringBuilder) {
        for (IL1Iii iL1Iii : (IL1Iii[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), IL1Iii.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(iL1Iii), spannableStringBuilder.getSpanEnd(iL1Iii), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
    }

    public final void Lil(long j, Map map, Map map2, String str, Map map3) {
        String str2;
        if (m5344lIiI(j)) {
            if ("".equals(this.f5964IiL)) {
                str2 = str;
            } else {
                str2 = this.f5964IiL;
            }
            Iterator it = this.f5965Ll1.entrySet().iterator();
            while (true) {
                int iIntValue = 0;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                if (this.f26195ILL.containsKey(str3)) {
                    iIntValue = ((Integer) this.f26195ILL.get(str3)).intValue();
                }
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    ILil(map, (Cue.Builder) Assertions.checkNotNull((Cue.Builder) map3.get(str3)), iIntValue, iIntValue2, ((I1I) Assertions.checkNotNull((I1I) map2.get(str2))).f5962il);
                }
            }
            for (int i = 0; i < m5343iILLL1(); i++) {
                m5345lLi1LL(i).Lil(j, map, map2, str2, map3);
            }
        }
    }
}
