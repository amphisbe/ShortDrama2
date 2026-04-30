package com.google.android.flexbox;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.widget.CompoundButtonCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int[] f26392I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final com.google.android.flexbox.IL1Iii f26393IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean[] f26394ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public long[] f26395Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public long[] f6352IL;

    /* JADX INFO: renamed from: com.google.android.flexbox.I1I$I1I, reason: collision with other inner class name */
    public static class C0379I1I implements Comparable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public int f6353ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public int f6354;

        public C0379I1I() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compareTo(C0379I1I c0379i1i) {
            int i = this.f6354;
            int i2 = c0379i1i.f6354;
            return i != i2 ? i - i2 : this.f6353ill - c0379i1i.f6353ill;
        }

        public String toString() {
            return "Order{order=" + this.f6354 + ", index=" + this.f6353ill + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public List f26396IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public int f26397ILil;

        public void IL1Iii() {
            this.f26396IL1Iii = null;
            this.f26397ILil = 0;
        }
    }

    public void I1I(ILil iLil, int i, int i2) {
        ILil(iLil, i, i2, Integer.MAX_VALUE, 0, -1, null);
    }

    public final List ILL(List list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.ILil iLil = new com.google.android.flexbox.ILil();
        iLil.f6360iILLL1 = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(iLil);
            }
            arrayList.add((com.google.android.flexbox.ILil) list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(iLil);
            }
        }
        return arrayList;
    }

    public void Ilil(ILil iLil, int i, int i2, int i3, int i4, List list) {
        ILil(iLil, i, i2, i3, 0, i4, list);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5613IL(ILil iLil, int i, int i2, int i3, int i4, List list) {
        ILil(iLil, i, i2, i3, i4, -1, list);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m5614IiL(ILil iLil, int i, int i2, int i3, int i4, List list) {
        ILil(iLil, i2, i, i3, 0, i4, list);
    }

    public long LLL(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    public void LlLI1(int i, int i2) {
        m5631llL1ii(i, i2, 0);
    }

    public void iIilII1() {
        i1(0);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m5624iILLL1(ILil iLil, int i, int i2, int i3, int i4, List list) {
        ILil(iLil, i2, i, i3, i4, -1, list);
    }

    public int llliI(long j) {
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m5632lLi1LL(ILil iLil, int i, int i2) {
        ILil(iLil, i2, i, Integer.MAX_VALUE, 0, -1, null);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public int m5638l(long j) {
        return (int) j;
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final boolean m5642(int i, int i2, com.google.android.flexbox.ILil iLil) {
        return i == i2 - 1 && iLil.I1I() != 0;
    }

    public final void I11L(int i, int i2, com.google.android.flexbox.ILil iLil, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        float f3 = iLil.f6365il;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = iLil.f26402Ilil)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        iLil.f26402Ilil = i4 + iLil.f6364lLi1LL;
        if (!z) {
            iLil.f6360iILLL1 = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < iLil.f6357IiL) {
            int i8 = iLil.f26403Lil + i6;
            View viewIlil = this.f26393IL1Iii.Ilil(i8);
            if (viewIlil == null || viewIlil.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                FlexItem flexItem = (FlexItem) viewIlil.getLayoutParams();
                int flexDirection = this.f26393IL1Iii.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    f2 = f5;
                    boolean z3 = z2;
                    int measuredWidth = viewIlil.getMeasuredWidth();
                    long[] jArr = this.f26395Ilil;
                    if (jArr != null) {
                        measuredWidth = m5638l(jArr[i8]);
                    }
                    int measuredHeight = viewIlil.getMeasuredHeight();
                    long[] jArr2 = this.f26395Ilil;
                    if (jArr2 != null) {
                        measuredHeight = llliI(jArr2[i8]);
                    }
                    if (this.f26394ILil[i8] || flexItem.mo5526LlLLL() <= f) {
                        z2 = z3;
                    } else {
                        float fMo5526LlLLL = measuredWidth + (flexItem.mo5526LlLLL() * f2);
                        if (i6 == iLil.f6357IiL - 1) {
                            fMo5526LlLLL += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fMo5526LlLLL);
                        if (iRound > flexItem.mo5522IIi()) {
                            iRound = flexItem.mo5522IIi();
                            this.f26394ILil[i8] = true;
                            iLil.f6365il -= flexItem.mo5526LlLLL();
                            z2 = true;
                        } else {
                            f6 += fMo5526LlLLL - iRound;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d = d3 + 1.0d;
                                }
                                z2 = z3;
                            }
                            f6 = (float) d;
                            z2 = z3;
                        }
                        int iM56411 = m56411(i2, flexItem, iLil.f6361lIiI);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewIlil.measure(iMakeMeasureSpec, iM56411);
                        int measuredWidth2 = viewIlil.getMeasuredWidth();
                        int measuredHeight2 = viewIlil.getMeasuredHeight();
                        m5625ili11(i8, iMakeMeasureSpec, iM56411, viewIlil);
                        this.f26393IL1Iii.mo5537L11I(i8, viewIlil);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + flexItem.mo5523IL() + flexItem.Lil() + this.f26393IL1Iii.mo5534IL(viewIlil));
                    iLil.f26402Ilil += measuredWidth + flexItem.mo5520IIiI() + flexItem.mo5527lliiI1();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewIlil.getMeasuredHeight();
                    long[] jArr3 = this.f26395Ilil;
                    if (jArr3 != null) {
                        measuredHeight3 = llliI(jArr3[i8]);
                    }
                    int measuredWidth3 = viewIlil.getMeasuredWidth();
                    long[] jArr4 = this.f26395Ilil;
                    f2 = f5;
                    boolean z4 = z2;
                    if (jArr4 != null) {
                        measuredWidth3 = m5638l(jArr4[i8]);
                    }
                    if (this.f26394ILil[i8] || flexItem.mo5526LlLLL() <= f) {
                        z2 = z4;
                    } else {
                        float fMo5526LlLLL2 = measuredHeight3 + (flexItem.mo5526LlLLL() * f2);
                        if (i6 == iLil.f6357IiL - 1) {
                            fMo5526LlLLL2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fMo5526LlLLL2);
                        if (iRound2 > flexItem.mo5521ILLIi()) {
                            iRound2 = flexItem.mo5521ILLIi();
                            this.f26394ILil[i8] = true;
                            iLil.f6365il -= flexItem.mo5526LlLLL();
                            z2 = true;
                        } else {
                            f6 += fMo5526LlLLL2 - iRound2;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d2 = d4 + 1.0d;
                                }
                                z2 = z4;
                            }
                            f6 = (float) d2;
                            z2 = z4;
                        }
                        int iM5622LlLLL = m5622LlLLL(i, flexItem, iLil.f6361lIiI);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewIlil.measure(iM5622LlLLL, iMakeMeasureSpec2);
                        int measuredWidth4 = viewIlil.getMeasuredWidth();
                        int measuredHeight4 = viewIlil.getMeasuredHeight();
                        m5625ili11(i8, iM5622LlLLL, iMakeMeasureSpec2, viewIlil);
                        this.f26393IL1Iii.mo5537L11I(i8, viewIlil);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + flexItem.mo5520IIiI() + flexItem.mo5527lliiI1() + this.f26393IL1Iii.mo5534IL(viewIlil));
                    iLil.f26402Ilil += measuredHeight3 + flexItem.mo5523IL() + flexItem.Lil();
                }
                iLil.f6360iILLL1 = Math.max(iLil.f6360iILLL1, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == iLil.f26402Ilil) {
            return;
        }
        I11L(i, i2, iLil, i3, i4, true);
    }

    public void I11li1(int i) {
        long[] jArr = this.f26395Ilil;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f26395Ilil = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f26395Ilil = Arrays.copyOf(jArr, i);
        }
    }

    public final void IL1Iii(List list, com.google.android.flexbox.ILil iLil, int i, int i2) {
        iLil.f6361lIiI = i2;
        this.f26393IL1Iii.mo5535IiL(iLil);
        iLil.f26404LlLI1 = i;
        list.add(iLil);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ILil(ILil iLil, int i, int i2, int i3, int i4, int i5, List list) {
        int i6;
        ILil iLil2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iMo5539iILLL1;
        int i12;
        int i13;
        com.google.android.flexbox.ILil iLil3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i;
        boolean zMo5544il = this.f26393IL1Iii.mo5544il();
        int mode = View.MeasureSpec.getMode(i19);
        int size = View.MeasureSpec.getSize(i19);
        List arrayList = list == null ? new ArrayList() : list;
        iLil.f26396IL1Iii = arrayList;
        boolean z = i5 == -1;
        int iM5612IIi = m5612IIi(zMo5544il);
        int iM5620L1l = m5620L1l(zMo5544il);
        int iM5635iILLl = m5635iILLl(zMo5544il);
        int iM5627l1IIi1 = m5627l1IIi1(zMo5544il);
        com.google.android.flexbox.ILil iLil4 = new com.google.android.flexbox.ILil();
        int i20 = i4;
        iLil4.f26403Lil = i20;
        int i21 = iM5612IIi + iM5620L1l;
        iLil4.f26402Ilil = i21;
        int flexItemCount = this.f26393IL1Iii.getFlexItemCount();
        boolean z2 = z;
        com.google.android.flexbox.ILil iLil5 = iLil4;
        int i22 = Integer.MIN_VALUE;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (true) {
            if (i20 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                iLil2 = iLil;
                break;
            }
            View viewIlil = this.f26393IL1Iii.Ilil(i20);
            if (viewIlil != null) {
                i7 = i21;
                if (viewIlil.getVisibility() != 8) {
                    if (viewIlil instanceof CompoundButton) {
                        m5637lL((CompoundButton) viewIlil);
                    }
                    FlexItem flexItem = (FlexItem) viewIlil.getLayoutParams();
                    int i25 = flexItemCount;
                    if (flexItem.iIi1() == 4) {
                        iLil5.f6355ILl.add(Integer.valueOf(i20));
                    }
                    int iLlI = llI(flexItem, zMo5544il);
                    if (flexItem.mo5524L111() != -1.0f && mode == 1073741824) {
                        iLlI = Math.round(size * flexItem.mo5524L111());
                    }
                    if (zMo5544il) {
                        i9 = mode;
                        iMo5539iILLL1 = this.f26393IL1Iii.mo5539iILLL1(i19, i7 + m5640LLlI1(flexItem, true) + LL1IL(flexItem, true), iLlI);
                        i8 = size;
                        i10 = i23;
                        int iI1I = this.f26393IL1Iii.I1I(i2, iM5635iILLl + iM5627l1IIi1 + m5616L111(flexItem, true) + m5629lIII(flexItem, true) + i23, m5639(flexItem, true));
                        viewIlil.measure(iMo5539iILLL1, iI1I);
                        m5625ili11(i20, iMo5539iILLL1, iI1I, viewIlil);
                        i11 = 0;
                    } else {
                        i8 = size;
                        i9 = mode;
                        i10 = i23;
                        i11 = 0;
                        int iMo5539iILLL12 = this.f26393IL1Iii.mo5539iILLL1(i2, iM5635iILLl + iM5627l1IIi1 + m5616L111(flexItem, false) + m5629lIII(flexItem, false) + i10, m5639(flexItem, false));
                        int iI1I2 = this.f26393IL1Iii.I1I(i19, i7 + m5640LLlI1(flexItem, false) + LL1IL(flexItem, false), iLlI);
                        viewIlil.measure(iMo5539iILLL12, iI1I2);
                        m5625ili11(i20, iMo5539iILLL12, iI1I2, viewIlil);
                        iMo5539iILLL1 = iI1I2;
                    }
                    this.f26393IL1Iii.mo5537L11I(i20, viewIlil);
                    m5621L11I(viewIlil, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewIlil.getMeasuredState());
                    int i26 = i11;
                    i12 = i20;
                    int i27 = iMo5539iILLL1;
                    com.google.android.flexbox.ILil iLil6 = iLil5;
                    int i28 = i24;
                    i13 = i10;
                    size = i8;
                    if (m5618LlIl(viewIlil, i9, size, iLil5.f26402Ilil, m5626ill(viewIlil, zMo5544il) + m5640LLlI1(flexItem, zMo5544il) + LL1IL(flexItem, zMo5544il), flexItem, i12, i28, arrayList.size())) {
                        if (iLil6.I1I() > 0) {
                            IL1Iii(arrayList, iLil6, i12 > 0 ? i12 - 1 : i26, i13);
                            i18 = i13 + iLil6.f6360iILLL1;
                        } else {
                            i18 = i13;
                        }
                        if (zMo5544il) {
                            if (flexItem.getHeight() == -1) {
                                com.google.android.flexbox.IL1Iii iL1Iii = this.f26393IL1Iii;
                                viewIlil.measure(i27, iL1Iii.I1I(i2, iL1Iii.getPaddingTop() + this.f26393IL1Iii.getPaddingBottom() + flexItem.mo5523IL() + flexItem.Lil() + i18, flexItem.getHeight()));
                                m5621L11I(viewIlil, i12);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            com.google.android.flexbox.IL1Iii iL1Iii2 = this.f26393IL1Iii;
                            viewIlil.measure(iL1Iii2.mo5539iILLL1(i2, iL1Iii2.getPaddingLeft() + this.f26393IL1Iii.getPaddingRight() + flexItem.mo5520IIiI() + flexItem.mo5527lliiI1() + i18, flexItem.getWidth()), i27);
                            m5621L11I(viewIlil, i12);
                        }
                        com.google.android.flexbox.ILil iLil7 = new com.google.android.flexbox.ILil();
                        iLil7.f6357IiL = 1;
                        i14 = i7;
                        iLil7.f26402Ilil = i14;
                        iLil7.f26403Lil = i12;
                        i13 = i18;
                        i16 = Integer.MIN_VALUE;
                        iLil3 = iLil7;
                        i15 = i26;
                    } else {
                        iLil3 = iLil6;
                        i14 = i7;
                        iLil3.f6357IiL++;
                        i15 = i28 + 1;
                        i16 = i22;
                    }
                    iLil3.f6363llL1ii = (iLil3.f6363llL1ii ? 1 : 0) | (flexItem.mo5526LlLLL() != 0.0f ? 1 : i26);
                    iLil3.f6362lIlii = (iLil3.f6362lIlii ? 1 : 0) | (flexItem.I11li1() != 0.0f ? 1 : i26);
                    int[] iArr = this.f26392I1I;
                    if (iArr != null) {
                        iArr[i12] = arrayList.size();
                    }
                    iLil3.f26402Ilil += m5626ill(viewIlil, zMo5544il) + m5640LLlI1(flexItem, zMo5544il) + LL1IL(flexItem, zMo5544il);
                    iLil3.f6365il += flexItem.mo5526LlLLL();
                    iLil3.f26400ILL += flexItem.I11li1();
                    this.f26393IL1Iii.IL1Iii(viewIlil, i12, i15, iLil3);
                    int iMax = Math.max(i16, m5617LIll(viewIlil, zMo5544il) + m5616L111(flexItem, zMo5544il) + m5629lIII(flexItem, zMo5544il) + this.f26393IL1Iii.mo5534IL(viewIlil));
                    iLil3.f6360iILLL1 = Math.max(iLil3.f6360iILLL1, iMax);
                    if (zMo5544il) {
                        if (this.f26393IL1Iii.getFlexWrap() != 2) {
                            iLil3.f6358Ll1 = Math.max(iLil3.f6358Ll1, viewIlil.getBaseline() + flexItem.mo5523IL());
                        } else {
                            iLil3.f6358Ll1 = Math.max(iLil3.f6358Ll1, (viewIlil.getMeasuredHeight() - viewIlil.getBaseline()) + flexItem.Lil());
                        }
                    }
                    i17 = i25;
                    if (m5642(i12, i17, iLil3)) {
                        IL1Iii(arrayList, iLil3, i12, i13);
                        i13 += iLil3.f6360iILLL1;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        if (((com.google.android.flexbox.ILil) arrayList.get(arrayList.size() - 1)).f26404LlLI1 >= i5 && i12 >= i5 && !z2) {
                            i13 = -iLil3.IL1Iii();
                            z2 = true;
                        }
                    }
                    if (i13 > i3 && z2) {
                        iLil2 = iLil;
                        i6 = iCombineMeasuredStates;
                        break;
                    }
                    i24 = i15;
                    i22 = iMax;
                    flexItemCount = i17;
                    i20 = i12 + 1;
                    i21 = i14;
                    iLil5 = iLil3;
                    i23 = i13;
                    mode = i9;
                    i19 = i;
                } else {
                    iLil5.f6359L11I++;
                    iLil5.f6357IiL++;
                    if (m5642(i20, flexItemCount, iLil5)) {
                        IL1Iii(arrayList, iLil5, i20, i23);
                    }
                }
            } else {
                if (m5642(i20, flexItemCount, iLil5)) {
                    IL1Iii(arrayList, iLil5, i20, i23);
                }
                i7 = i21;
            }
            i12 = i20;
            i9 = mode;
            i17 = flexItemCount;
            i13 = i23;
            i14 = i7;
            iLil3 = iLil5;
            flexItemCount = i17;
            i20 = i12 + 1;
            i21 = i14;
            iLil5 = iLil3;
            i23 = i13;
            mode = i9;
            i19 = i;
        }
        iLil2.f26397ILil = i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public int[] m5611ILl(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f26393IL1Iii.getFlexItemCount();
        List listM5619Ll1 = m5619Ll1(flexItemCount);
        C0379I1I c0379i1i = new C0379I1I();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            c0379i1i.f6354 = 1;
        } else {
            c0379i1i.f6354 = ((FlexItem) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= this.f26393IL1Iii.getFlexItemCount()) {
            c0379i1i.f6353ill = flexItemCount;
        } else {
            c0379i1i.f6353ill = i;
            while (i < flexItemCount) {
                ((C0379I1I) listM5619Ll1.get(i)).f6353ill++;
                i++;
            }
        }
        listM5619Ll1.add(c0379i1i);
        return m5608I1L11L(flexItemCount + 1, listM5619Ll1, sparseIntArray);
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public final int m5612IIi(boolean z) {
        return z ? this.f26393IL1Iii.getPaddingStart() : this.f26393IL1Iii.getPaddingTop();
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean m5615L11(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f26393IL1Iii.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewILil = this.f26393IL1Iii.ILil(i);
            if (viewILil != null && ((FlexItem) viewILil.getLayoutParams()).getOrder() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final int m5616L111(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo5523IL() : flexItem.mo5520IIiI();
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public final int m5617LIll(View view, boolean z) {
        return z ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    public final int LL1IL(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo5527lliiI1() : flexItem.Lil();
    }

    public void Lil(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.f26393IL1Iii.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<com.google.android.flexbox.ILil> flexLinesInternal = this.f26393IL1Iii.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f26393IL1Iii.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f6360iILLL1 = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f26393IL1Iii.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    com.google.android.flexbox.ILil iLil = new com.google.android.flexbox.ILil();
                    iLil.f6360iILLL1 = i5;
                    flexLinesInternal.add(0, iLil);
                    return;
                }
                if (alignContent == 2) {
                    this.f26393IL1Iii.setFlexLines(ILL(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f = 0.0f;
                    while (i4 < size4) {
                        arrayList.add(flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.ILil iLil2 = new com.google.android.flexbox.ILil();
                            if (i4 == flexLinesInternal.size() - 2) {
                                iLil2.f6360iILLL1 = Math.round(f + size3);
                                f = 0.0f;
                            } else {
                                iLil2.f6360iILLL1 = Math.round(size3);
                            }
                            int i6 = iLil2.f6360iILLL1;
                            f += size3 - i6;
                            if (f > 1.0f) {
                                iLil2.f6360iILLL1 = i6 + 1;
                                f -= 1.0f;
                            } else if (f < -1.0f) {
                                iLil2.f6360iILLL1 = i6 - 1;
                                f += 1.0f;
                            }
                            arrayList.add(iLil2);
                        }
                        i4++;
                    }
                    this.f26393IL1Iii.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f26393IL1Iii.setFlexLines(ILL(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.ILil iLil3 = new com.google.android.flexbox.ILil();
                    iLil3.f6360iILLL1 = size5;
                    for (com.google.android.flexbox.ILil iLil4 : flexLinesInternal) {
                        arrayList2.add(iLil3);
                        arrayList2.add(iLil4);
                        arrayList2.add(iLil3);
                    }
                    this.f26393IL1Iii.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        com.google.android.flexbox.ILil iLil5 = flexLinesInternal.get(i4);
                        float f3 = iLil5.f6360iILLL1 + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        iLil5.f6360iILLL1 = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final boolean m5618LlIl(View view, int i, int i2, int i3, int i4, FlexItem flexItem, int i5, int i6, int i7) {
        if (this.f26393IL1Iii.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo5525L1l()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f26393IL1Iii.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iMo5543lLi1LL = this.f26393IL1Iii.mo5543lLi1LL(view, i5, i6);
        if (iMo5543lLi1LL > 0) {
            i4 += iMo5543lLi1LL;
        }
        return i2 < i3 + i4;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final List m5619Ll1(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.f26393IL1Iii.ILil(i2).getLayoutParams();
            C0379I1I c0379i1i = new C0379I1I();
            c0379i1i.f6354 = flexItem.getOrder();
            c0379i1i.f6353ill = i2;
            arrayList.add(c0379i1i);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public final int m5620L1l(boolean z) {
        return z ? this.f26393IL1Iii.getPaddingEnd() : this.f26393IL1Iii.getPaddingBottom();
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final int m5622LlLLL(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.IL1Iii iL1Iii = this.f26393IL1Iii;
        int iMo5539iILLL1 = iL1Iii.mo5539iILLL1(i, iL1Iii.getPaddingLeft() + this.f26393IL1Iii.getPaddingRight() + flexItem.mo5520IIiI() + flexItem.mo5527lliiI1() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(iMo5539iILLL1);
        return size > flexItem.mo5522IIi() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo5522IIi(), View.MeasureSpec.getMode(iMo5539iILLL1)) : size < flexItem.ILil() ? View.MeasureSpec.makeMeasureSpec(flexItem.ILil(), View.MeasureSpec.getMode(iMo5539iILLL1)) : iMo5539iILLL1;
    }

    public void i1(int i) {
        View viewIlil;
        if (i >= this.f26393IL1Iii.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f26393IL1Iii.getFlexDirection();
        if (this.f26393IL1Iii.getAlignItems() != 4) {
            for (com.google.android.flexbox.ILil iLil : this.f26393IL1Iii.getFlexLinesInternal()) {
                for (Integer num : iLil.f6355ILl) {
                    View viewIlil2 = this.f26393IL1Iii.Ilil(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m5634li11(viewIlil2, iLil.f6360iILLL1, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m5610ILLIi(viewIlil2, iLil.f6360iILLL1, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f26392I1I;
        List<com.google.android.flexbox.ILil> flexLinesInternal = this.f26393IL1Iii.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            com.google.android.flexbox.ILil iLil2 = flexLinesInternal.get(i2);
            int i3 = iLil2.f6357IiL;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = iLil2.f26403Lil + i4;
                if (i4 < this.f26393IL1Iii.getFlexItemCount() && (viewIlil = this.f26393IL1Iii.Ilil(i5)) != null && viewIlil.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewIlil.getLayoutParams();
                    if (flexItem.iIi1() == -1 || flexItem.iIi1() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m5634li11(viewIlil, iLil2.f6360iILLL1, i5);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            m5610ILLIi(viewIlil, iLil2.f6360iILLL1, i5);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public final void m5623iI1iI(int i, int i2, com.google.android.flexbox.ILil iLil, int i3, int i4, boolean z) {
        float f;
        float f2;
        int iMax;
        int iILil;
        int i5 = iLil.f26402Ilil;
        float f3 = iLil.f26400ILL;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 > i5) {
            return;
        }
        float f5 = (i5 - i3) / f3;
        iLil.f26402Ilil = i4 + iLil.f6364lLi1LL;
        if (!z) {
            iLil.f6360iILLL1 = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < iLil.f6357IiL) {
            int i8 = iLil.f26403Lil + i6;
            View viewIlil = this.f26393IL1Iii.Ilil(i8);
            if (viewIlil == null || viewIlil.getVisibility() == 8) {
                f = f4;
                f2 = f5;
            } else {
                FlexItem flexItem = (FlexItem) viewIlil.getLayoutParams();
                int flexDirection = this.f26393IL1Iii.getFlexDirection();
                f = f4;
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewIlil.getMeasuredWidth();
                    long[] jArr = this.f26395Ilil;
                    if (jArr != null) {
                        measuredWidth = m5638l(jArr[i8]);
                    }
                    int measuredHeight = viewIlil.getMeasuredHeight();
                    long[] jArr2 = this.f26395Ilil;
                    f2 = f5;
                    if (jArr2 != null) {
                        measuredHeight = llliI(jArr2[i8]);
                    }
                    if (!this.f26394ILil[i8] && flexItem.I11li1() > f) {
                        float fI11li1 = measuredWidth - (f2 * flexItem.I11li1());
                        if (i6 == iLil.f6357IiL - 1) {
                            fI11li1 += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fI11li1);
                        if (iRound < flexItem.ILil()) {
                            iILil = flexItem.ILil();
                            this.f26394ILil[i8] = true;
                            iLil.f26400ILL -= flexItem.I11li1();
                            z2 = true;
                        } else {
                            f6 += fI11li1 - iRound;
                            double d = f6;
                            if (d > 1.0d) {
                                iILil = iRound + 1;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                iILil = iRound - 1;
                                f6 += 1.0f;
                            } else {
                                iILil = iRound;
                            }
                        }
                        int iM56411 = m56411(i2, flexItem, iLil.f6361lIiI);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iILil, 1073741824);
                        viewIlil.measure(iMakeMeasureSpec, iM56411);
                        int measuredWidth2 = viewIlil.getMeasuredWidth();
                        int measuredHeight2 = viewIlil.getMeasuredHeight();
                        m5625ili11(i8, iMakeMeasureSpec, iM56411, viewIlil);
                        this.f26393IL1Iii.mo5537L11I(i8, viewIlil);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, measuredHeight + flexItem.mo5523IL() + flexItem.Lil() + this.f26393IL1Iii.mo5534IL(viewIlil));
                    iLil.f26402Ilil += measuredWidth + flexItem.mo5520IIiI() + flexItem.mo5527lliiI1();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewIlil.getMeasuredHeight();
                    long[] jArr3 = this.f26395Ilil;
                    if (jArr3 != null) {
                        measuredHeight3 = llliI(jArr3[i8]);
                    }
                    int measuredWidth3 = viewIlil.getMeasuredWidth();
                    long[] jArr4 = this.f26395Ilil;
                    if (jArr4 != null) {
                        measuredWidth3 = m5638l(jArr4[i8]);
                    }
                    if (!this.f26394ILil[i8] && flexItem.I11li1() > f) {
                        float fI11li12 = measuredHeight3 - (flexItem.I11li1() * f5);
                        if (i6 == iLil.f6357IiL - 1) {
                            fI11li12 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fI11li12);
                        if (iRound2 < flexItem.LLL()) {
                            iRound2 = flexItem.LLL();
                            this.f26394ILil[i8] = true;
                            iLil.f26400ILL -= flexItem.I11li1();
                            z2 = true;
                        } else {
                            f6 += fI11li12 - iRound2;
                            double d2 = f6;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f6 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f6 += 1.0f;
                            }
                        }
                        int iM5622LlLLL = m5622LlLLL(i, flexItem, iLil.f6361lIiI);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewIlil.measure(iM5622LlLLL, iMakeMeasureSpec2);
                        int measuredWidth4 = viewIlil.getMeasuredWidth();
                        int measuredHeight4 = viewIlil.getMeasuredHeight();
                        m5625ili11(i8, iM5622LlLLL, iMakeMeasureSpec2, viewIlil);
                        this.f26393IL1Iii.mo5537L11I(i8, viewIlil);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, measuredWidth3 + flexItem.mo5520IIiI() + flexItem.mo5527lliiI1() + this.f26393IL1Iii.mo5534IL(viewIlil));
                    iLil.f26402Ilil += measuredHeight3 + flexItem.mo5523IL() + flexItem.Lil();
                    f2 = f5;
                }
                iLil.f6360iILLL1 = Math.max(iLil.f6360iILLL1, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == iLil.f26402Ilil) {
            return;
        }
        m5623iI1iI(i, i2, iLil, i3, i4, true);
    }

    public void iIi1(int i) {
        int[] iArr = this.f26392I1I;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f26392I1I = new int[i];
        } else if (iArr.length < i) {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f26392I1I = Arrays.copyOf(iArr, i);
        }
    }

    public void iIlLiL(int i) {
        long[] jArr = this.f6352IL;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f6352IL = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f6352IL = Arrays.copyOf(jArr, i);
        }
    }

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final void m5625ili11(int i, int i2, int i3, View view) {
        long[] jArr = this.f6352IL;
        if (jArr != null) {
            jArr[i] = LLL(i2, i3);
        }
        long[] jArr2 = this.f26395Ilil;
        if (jArr2 != null) {
            jArr2[i] = LLL(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final int m5626ill(View view, boolean z) {
        return z ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final int m5627l1IIi1(boolean z) {
        return z ? this.f26393IL1Iii.getPaddingBottom() : this.f26393IL1Iii.getPaddingEnd();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int[] m5628lIiI(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f26393IL1Iii.getFlexItemCount();
        return m5608I1L11L(flexItemCount, m5619Ll1(flexItemCount), sparseIntArray);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final int m5629lIII(FlexItem flexItem, boolean z) {
        return z ? flexItem.Lil() : flexItem.mo5527lliiI1();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final void m5630lIlii(int i) {
        boolean[] zArr = this.f26394ILil;
        if (zArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.f26394ILil = new boolean[i];
        } else {
            if (zArr.length >= i) {
                Arrays.fill(zArr, false);
                return;
            }
            int length = zArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.f26394ILil = new boolean[i];
        }
    }

    public final int llI(FlexItem flexItem, boolean z) {
        return z ? flexItem.getWidth() : flexItem.getHeight();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m5631llL1ii(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        m5630lIlii(this.f26393IL1Iii.getFlexItemCount());
        if (i3 >= this.f26393IL1Iii.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f26393IL1Iii.getFlexDirection();
        int flexDirection2 = this.f26393IL1Iii.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.f26393IL1Iii.getLargestMainSize();
            if (mode != 1073741824 && largestMainSize <= size) {
                size = largestMainSize;
            }
            paddingLeft = this.f26393IL1Iii.getPaddingLeft();
            paddingRight = this.f26393IL1Iii.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f26393IL1Iii.getLargestMainSize();
            }
            paddingLeft = this.f26393IL1Iii.getPaddingTop();
            paddingRight = this.f26393IL1Iii.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = size;
        int[] iArr = this.f26392I1I;
        int i8 = iArr != null ? iArr[i3] : 0;
        List<com.google.android.flexbox.ILil> flexLinesInternal = this.f26393IL1Iii.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            com.google.android.flexbox.ILil iLil = flexLinesInternal.get(i8);
            int i9 = iLil.f26402Ilil;
            if (i9 >= i7 || !iLil.f6363llL1ii) {
                i4 = i;
                i5 = i2;
                if (i9 > i7 && iLil.f6362lIlii) {
                    m5623iI1iI(i4, i5, iLil, i7, i6, false);
                }
            } else {
                i4 = i;
                i5 = i2;
                I11L(i4, i5, iLil, i7, i6, false);
            }
            i8++;
            i = i4;
            i2 = i5;
        }
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl, reason: contains not printable characters */
    public final int m5635iILLl(boolean z) {
        return z ? this.f26393IL1Iii.getPaddingTop() : this.f26393IL1Iii.getPaddingStart();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m5636il(List list, int i) {
        int i2 = this.f26392I1I[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.f26392I1I;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.f6352IL;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final int m5639(FlexItem flexItem, boolean z) {
        return z ? flexItem.getHeight() : flexItem.getWidth();
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final int m5640LLlI1(FlexItem flexItem, boolean z) {
        return z ? flexItem.mo5520IIiI() : flexItem.mo5523IL();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final int m56411(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.IL1Iii iL1Iii = this.f26393IL1Iii;
        int iI1I = iL1Iii.I1I(i, iL1Iii.getPaddingTop() + this.f26393IL1Iii.getPaddingBottom() + flexItem.mo5523IL() + flexItem.Lil() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iI1I);
        return size > flexItem.mo5521ILLIi() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo5521ILLIi(), View.MeasureSpec.getMode(iI1I)) : size < flexItem.LLL() ? View.MeasureSpec.makeMeasureSpec(flexItem.LLL(), View.MeasureSpec.getMode(iI1I)) : iI1I;
    }

    public I1I(com.google.android.flexbox.IL1Iii iL1Iii) {
        this.f26393IL1Iii = iL1Iii;
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final int[] m5608I1L11L(int i, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C0379I1I c0379i1i = (C0379I1I) it.next();
            int i3 = c0379i1i.f6353ill;
            iArr[i2] = i3;
            sparseIntArray.append(i3, c0379i1i.f6354);
            i2++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public void m5609IIiI(View view, com.google.android.flexbox.ILil iLil, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f26393IL1Iii.getAlignItems();
        if (flexItem.iIi1() != -1) {
            alignItems = flexItem.iIi1();
        }
        int i5 = iLil.f6360iILLL1;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (this.f26393IL1Iii.getFlexWrap() != 2) {
                        int iMax = Math.max(iLil.f6358Ll1 - view.getBaseline(), flexItem.mo5523IL());
                        view.layout(i, i2 + iMax, i3, i4 + iMax);
                        return;
                    } else {
                        int iMax2 = Math.max((iLil.f6358Ll1 - view.getMeasuredHeight()) + view.getBaseline(), flexItem.Lil());
                        view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                        return;
                    }
                } else {
                    int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.mo5523IL()) - flexItem.Lil()) / 2;
                    if (this.f26393IL1Iii.getFlexWrap() != 2) {
                        int i6 = i2 + measuredHeight;
                        view.layout(i, i6, i3, view.getMeasuredHeight() + i6);
                        return;
                    } else {
                        int i7 = i2 - measuredHeight;
                        view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                        return;
                    }
                }
            } else if (this.f26393IL1Iii.getFlexWrap() != 2) {
                int i8 = i2 + i5;
                view.layout(i, (i8 - view.getMeasuredHeight()) - flexItem.Lil(), i3, i8 - flexItem.Lil());
                return;
            } else {
                view.layout(i, (i2 - i5) + view.getMeasuredHeight() + flexItem.mo5523IL(), i3, (i4 - i5) + view.getMeasuredHeight() + flexItem.mo5523IL());
                return;
            }
        }
        if (this.f26393IL1Iii.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.mo5523IL(), i3, i4 + flexItem.mo5523IL());
        } else {
            view.layout(i, i2 - flexItem.Lil(), i3, i4 - flexItem.Lil());
        }
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public final void m5610ILLIi(View view, int i, int i2) {
        int measuredHeight;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.mo5520IIiI()) - flexItem.mo5527lliiI1()) - this.f26393IL1Iii.mo5534IL(view), flexItem.ILil()), flexItem.mo5522IIi());
        long[] jArr = this.f26395Ilil;
        if (jArr != null) {
            measuredHeight = llliI(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m5625ili11(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f26393IL1Iii.mo5537L11I(i2, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m5621L11I(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.ILil()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.ILil()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.mo5522IIi()
            if (r1 <= r3) goto L26
            int r1 = r0.mo5522IIi()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.LLL()
            if (r2 >= r5) goto L32
            int r2 = r0.LLL()
            goto L3e
        L32:
            int r5 = r0.mo5521ILLIi()
            if (r2 <= r5) goto L3d
            int r2 = r0.mo5521ILLIi()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.m5625ili11(r8, r1, r0, r7)
            com.google.android.flexbox.IL1Iii r0 = r6.f26393IL1Iii
            r0.mo5537L11I(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.I1I.m5621L11I(android.view.View, int):void");
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m5633lliiI1(View view, com.google.android.flexbox.ILil iLil, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f26393IL1Iii.getAlignItems();
        if (flexItem.iIi1() != -1) {
            alignItems = flexItem.iIi1();
        }
        int i5 = iLil.f6360iILLL1;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int measuredWidth = (((i5 - view.getMeasuredWidth()) + MarginLayoutParamsCompat.getMarginStart(marginLayoutParams)) - MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams)) / 2;
                    if (!z) {
                        view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                        return;
                    } else {
                        view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                        return;
                    }
                }
            } else if (!z) {
                view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.mo5527lliiI1(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.mo5527lliiI1(), i4);
                return;
            } else {
                view.layout((i - i5) + view.getMeasuredWidth() + flexItem.mo5520IIiI(), i2, (i3 - i5) + view.getMeasuredWidth() + flexItem.mo5520IIiI(), i4);
                return;
            }
        }
        if (!z) {
            view.layout(i + flexItem.mo5520IIiI(), i2, i3 + flexItem.mo5520IIiI(), i4);
        } else {
            view.layout(i - flexItem.mo5527lliiI1(), i2, i3 - flexItem.mo5527lliiI1(), i4);
        }
    }

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public final void m5634li11(View view, int i, int i2) {
        int measuredWidth;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - flexItem.mo5523IL()) - flexItem.Lil()) - this.f26393IL1Iii.mo5534IL(view), flexItem.LLL()), flexItem.mo5521ILLIi());
        long[] jArr = this.f26395Ilil;
        if (jArr != null) {
            measuredWidth = m5638l(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m5625ili11(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f26393IL1Iii.mo5537L11I(i2, view);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m5637lL(CompoundButton compoundButton) {
        int minimumWidth;
        FlexItem flexItem = (FlexItem) compoundButton.getLayoutParams();
        int iILil = flexItem.ILil();
        int iLLL = flexItem.LLL();
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(compoundButton);
        int minimumHeight = 0;
        if (buttonDrawable == null) {
            minimumWidth = 0;
        } else {
            minimumWidth = buttonDrawable.getMinimumWidth();
        }
        if (buttonDrawable != null) {
            minimumHeight = buttonDrawable.getMinimumHeight();
        }
        if (iILil == -1) {
            iILil = minimumWidth;
        }
        flexItem.mo5529(iILil);
        if (iLLL == -1) {
            iLLL = minimumHeight;
        }
        flexItem.mo5528l(iLLL);
    }
}
