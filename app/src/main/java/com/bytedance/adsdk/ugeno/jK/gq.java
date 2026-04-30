package com.bytedance.adsdk.ugeno.jK;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
class gq {
    static final /* synthetic */ boolean ax = true;
    private long[] cHk;
    int[] gb;
    private final com.bytedance.adsdk.ugeno.jK.gb gq;
    private boolean[] jK;
    long[] pFY;

    public static class gb {
        List<ax> gb;
        int pFY;

        public void gb() {
            this.gb = null;
            this.pFY = 0;
        }
    }

    public static class pFY implements Comparable<pFY> {
        int gb;
        int pFY;

        private pFY() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: gb, reason: merged with bridge method [inline-methods] */
        public int compareTo(pFY pfy) {
            int i = this.pFY;
            int i2 = pfy.pFY;
            return i != i2 ? i - i2 : this.gb - pfy.gb;
        }

        public String toString() {
            return "Order{order=" + this.pFY + ", index=" + this.gb + AbstractJsonLexerKt.END_OBJ;
        }
    }

    private int ax(boolean z) {
        return z ? this.gq.getPaddingTop() : this.gq.getPaddingStart();
    }

    private int gq(boolean z) {
        return z ? this.gq.getPaddingBottom() : this.gq.getPaddingEnd();
    }

    public int gb(long j) {
        return (int) j;
    }

    public int pFY(long j) {
        return (int) (j >> 32);
    }

    private int cHk(com.bytedance.adsdk.ugeno.jK.pFY pfy, boolean z) {
        return z ? pfy.YM() : pfy.kf();
    }

    private int jK(com.bytedance.adsdk.ugeno.jK.pFY pfy, boolean z) {
        return z ? pfy.pn() : pfy.Db();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] gb(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.gq.getFlexItemCount();
        List<pFY> listPFY = pFY(flexItemCount);
        pFY pfy = new pFY();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.jK.pFY)) {
            pfy.pFY = 1;
        } else {
            pfy.pFY = ((com.bytedance.adsdk.ugeno.jK.pFY) layoutParams).ax();
        }
        if (i == -1 || i == flexItemCount || i >= this.gq.getFlexItemCount()) {
            pfy.gb = flexItemCount;
        } else {
            pfy.gb = i;
            while (i < flexItemCount) {
                listPFY.get(i).gb++;
                i++;
            }
        }
        listPFY.add(pfy);
        return gb(flexItemCount + 1, listPFY, sparseIntArray);
    }

    public long pFY(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    public gq(com.bytedance.adsdk.ugeno.jK.gb gbVar) {
        this.gq = gbVar;
    }

    private int ax(com.bytedance.adsdk.ugeno.jK.pFY pfy, boolean z) {
        if (z) {
            return pfy.Db();
        }
        return pfy.pn();
    }

    private int gq(com.bytedance.adsdk.ugeno.jK.pFY pfy, boolean z) {
        if (z) {
            return pfy.kf();
        }
        return pfy.YM();
    }

    private List<pFY> pFY(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) this.gq.gb(i2).getLayoutParams();
            pFY pfy2 = new pFY();
            pfy2.pFY = pfy.ax();
            pfy2.gb = i2;
            arrayList.add(pfy2);
        }
        return arrayList;
    }

    private void ax(int i) {
        boolean[] zArr = this.jK;
        if (zArr == null) {
            this.jK = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.jK = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean pFY(SparseIntArray sparseIntArray) {
        int flexItemCount = this.gq.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewGb = this.gq.gb(i);
            if (viewGb != null && ((com.bytedance.adsdk.ugeno.jK.pFY) viewGb.getLayoutParams()).ax() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    public void pFY(gb gbVar, int i, int i2) {
        gb(gbVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<ax>) null);
    }

    private int pFY(boolean z) {
        if (z) {
            return this.gq.getPaddingEnd();
        }
        return this.gq.getPaddingBottom();
    }

    public int[] gb(SparseIntArray sparseIntArray) {
        int flexItemCount = this.gq.getFlexItemCount();
        return gb(flexItemCount, pFY(flexItemCount), sparseIntArray);
    }

    private int pFY(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] gb(int i, List<pFY> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (pFY pfy : list) {
            int i3 = pfy.gb;
            iArr[i2] = i3;
            sparseIntArray.append(i3, pfy.pFY);
            i2++;
        }
        return iArr;
    }

    private int pFY(com.bytedance.adsdk.ugeno.jK.pFY pfy, boolean z) {
        if (z) {
            return pfy.pFY();
        }
        return pfy.gb();
    }

    private void pFY(int i, int i2, ax axVar, int i3, int i4, boolean z) {
        float f;
        float f2;
        int iMax;
        int iCzi;
        int i5 = axVar.jK;
        float f3 = axVar.Is;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 > i5) {
            return;
        }
        float f5 = (i5 - i3) / f3;
        axVar.jK = i4 + axVar.cHk;
        if (!z) {
            axVar.Czi = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < axVar.Ofk) {
            int i8 = axVar.kf + i6;
            View viewPFY = this.gq.pFY(i8);
            if (viewPFY == null || viewPFY.getVisibility() == 8) {
                f = f4;
                f2 = f5;
            } else {
                com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) viewPFY.getLayoutParams();
                int flexDirection = this.gq.getFlexDirection();
                f = f4;
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewPFY.getMeasuredHeight();
                    long[] jArr = this.cHk;
                    if (jArr != null) {
                        measuredHeight = pFY(jArr[i8]);
                    }
                    int measuredWidth = viewPFY.getMeasuredWidth();
                    long[] jArr2 = this.cHk;
                    if (jArr2 != null) {
                        measuredWidth = gb(jArr2[i8]);
                    }
                    if (!this.jK[i8] && pfy.jK() > f) {
                        float fJK = measuredHeight - (pfy.jK() * f5);
                        if (i6 == axVar.Ofk - 1) {
                            fJK += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fJK);
                        if (iRound < pfy.Ofk()) {
                            iRound = pfy.Ofk();
                            this.jK[i8] = true;
                            axVar.Is -= pfy.jK();
                            z2 = true;
                        } else {
                            f6 += fJK - iRound;
                            double d = f6;
                            if (d > 1.0d) {
                                iRound++;
                                f6 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f6 += 1.0f;
                            }
                        }
                        int iGb = gb(i, pfy, axVar.Db);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewPFY.measure(iGb, iMakeMeasureSpec);
                        int measuredWidth2 = viewPFY.getMeasuredWidth();
                        int measuredHeight2 = viewPFY.getMeasuredHeight();
                        gb(i8, iGb, iMakeMeasureSpec, viewPFY);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i7, measuredWidth + pfy.Db() + pfy.kf() + this.gq.gb(viewPFY));
                    axVar.jK += measuredHeight + pfy.pn() + pfy.YM();
                    f2 = f5;
                } else {
                    int measuredWidth3 = viewPFY.getMeasuredWidth();
                    long[] jArr3 = this.cHk;
                    if (jArr3 != null) {
                        measuredWidth3 = gb(jArr3[i8]);
                    }
                    int measuredHeight3 = viewPFY.getMeasuredHeight();
                    long[] jArr4 = this.cHk;
                    f2 = f5;
                    if (jArr4 != null) {
                        measuredHeight3 = pFY(jArr4[i8]);
                    }
                    if (!this.jK[i8] && pfy.jK() > f) {
                        float fJK2 = measuredWidth3 - (f2 * pfy.jK());
                        if (i6 == axVar.Ofk - 1) {
                            fJK2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fJK2);
                        if (iRound2 < pfy.Czi()) {
                            iCzi = pfy.Czi();
                            this.jK[i8] = true;
                            axVar.Is -= pfy.jK();
                            z2 = true;
                        } else {
                            f6 += fJK2 - iRound2;
                            double d2 = f6;
                            if (d2 > 1.0d) {
                                iCzi = iRound2 + 1;
                                f6 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iCzi = iRound2 - 1;
                                f6 += 1.0f;
                            } else {
                                iCzi = iRound2;
                            }
                        }
                        int iPFY = pFY(i2, pfy, axVar.Db);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iCzi, 1073741824);
                        viewPFY.measure(iMakeMeasureSpec2, iPFY);
                        int measuredWidth4 = viewPFY.getMeasuredWidth();
                        int measuredHeight4 = viewPFY.getMeasuredHeight();
                        gb(i8, iMakeMeasureSpec2, iPFY, viewPFY);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i7, measuredHeight3 + pfy.pn() + pfy.YM() + this.gq.gb(viewPFY));
                    axVar.jK += measuredWidth3 + pfy.Db() + pfy.kf();
                    iMax = iMax2;
                }
                axVar.Czi = Math.max(axVar.Czi, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == axVar.jK) {
            return;
        }
        pFY(i, i2, axVar, i3, i4, true);
    }

    public void gb(gb gbVar, int i, int i2) {
        gb(gbVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<ax>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void gb(gb gbVar, int i, int i2, int i3, int i4, int i5, List<ax> list) {
        int i6;
        gb gbVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iGb;
        int i12;
        int i13;
        ax axVar;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i;
        boolean zGb = this.gq.gb();
        int mode = View.MeasureSpec.getMode(i19);
        int size = View.MeasureSpec.getSize(i19);
        List<ax> arrayList = list == null ? new ArrayList() : list;
        gbVar.gb = arrayList;
        boolean z = i5 == -1;
        int iGb2 = gb(zGb);
        int iPFY = pFY(zGb);
        int iAx = ax(zGb);
        int iGq = gq(zGb);
        ax axVar2 = new ax();
        int i20 = i4;
        axVar2.kf = i20;
        int i21 = iGb2 + iPFY;
        axVar2.jK = i21;
        int flexItemCount = this.gq.getFlexItemCount();
        boolean z2 = z;
        ax axVar3 = axVar2;
        int i22 = Integer.MIN_VALUE;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (true) {
            if (i20 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                gbVar2 = gbVar;
                break;
            }
            View viewPFY = this.gq.pFY(i20);
            if (viewPFY == null) {
                if (gb(i20, flexItemCount, axVar3)) {
                    gb(arrayList, axVar3, i20, i23);
                }
                i7 = i21;
            } else {
                i7 = i21;
                if (viewPFY.getVisibility() == 8) {
                    axVar3.id++;
                    axVar3.Ofk++;
                    if (gb(i20, flexItemCount, axVar3)) {
                        gb(arrayList, axVar3, i20, i23);
                    }
                } else {
                    if (viewPFY instanceof CompoundButton) {
                        gb((CompoundButton) viewPFY);
                    }
                    com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) viewPFY.getLayoutParams();
                    int i25 = flexItemCount;
                    if (pfy.cHk() == 4) {
                        axVar3.pn.add(Integer.valueOf(i20));
                    }
                    int iGb3 = gb(pfy, zGb);
                    if (pfy.Rct() != -1.0f && mode == 1073741824) {
                        iGb3 = Math.round(size * pfy.Rct());
                    }
                    if (zGb) {
                        i9 = mode;
                        iGb = this.gq.gb(i19, i7 + ax(pfy, true) + gq(pfy, true), iGb3);
                        i8 = size;
                        i10 = i23;
                        int iPFY2 = this.gq.pFY(i2, iAx + iGq + jK(pfy, true) + cHk(pfy, true) + i23, pFY(pfy, true));
                        viewPFY.measure(iGb, iPFY2);
                        gb(i20, iGb, iPFY2, viewPFY);
                        i11 = 0;
                    } else {
                        i8 = size;
                        i9 = mode;
                        i10 = i23;
                        i11 = 0;
                        int iGb4 = this.gq.gb(i2, iAx + iGq + jK(pfy, false) + cHk(pfy, false) + i10, pFY(pfy, false));
                        int iPFY3 = this.gq.pFY(i19, i7 + ax(pfy, false) + gq(pfy, false), iGb3);
                        viewPFY.measure(iGb4, iPFY3);
                        gb(i20, iGb4, iPFY3, viewPFY);
                        iGb = iPFY3;
                    }
                    gb(viewPFY, i20);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewPFY.getMeasuredState());
                    int i26 = i11;
                    i12 = i20;
                    int i27 = iGb;
                    ax axVar4 = axVar3;
                    int i28 = i24;
                    i13 = i10;
                    size = i8;
                    if (gb(viewPFY, i9, size, axVar3.jK, gb(viewPFY, zGb) + ax(pfy, zGb) + gq(pfy, zGb), pfy, i12, i28, arrayList.size())) {
                        if (axVar4.pFY() > 0) {
                            gb(arrayList, axVar4, i12 > 0 ? i12 - 1 : i26, i13);
                            i18 = i13 + axVar4.Czi;
                        } else {
                            i18 = i13;
                        }
                        if (zGb) {
                            if (pfy.pFY() == -1) {
                                com.bytedance.adsdk.ugeno.jK.gb gbVar3 = this.gq;
                                viewPFY.measure(i27, gbVar3.pFY(i2, gbVar3.getPaddingTop() + this.gq.getPaddingBottom() + pfy.pn() + pfy.YM() + i18, pfy.pFY()));
                                gb(viewPFY, i12);
                            }
                        } else if (pfy.gb() == -1) {
                            com.bytedance.adsdk.ugeno.jK.gb gbVar4 = this.gq;
                            viewPFY.measure(gbVar4.gb(i2, gbVar4.getPaddingLeft() + this.gq.getPaddingRight() + pfy.Db() + pfy.kf() + i18, pfy.gb()), i27);
                            gb(viewPFY, i12);
                        }
                        ax axVar5 = new ax();
                        axVar5.Ofk = 1;
                        i14 = i7;
                        axVar5.jK = i14;
                        axVar5.kf = i12;
                        i13 = i18;
                        i16 = Integer.MIN_VALUE;
                        axVar = axVar5;
                        i15 = i26;
                    } else {
                        axVar = axVar4;
                        i14 = i7;
                        axVar.Ofk++;
                        i15 = i28 + 1;
                        i16 = i22;
                    }
                    axVar.ZMn = (axVar.ZMn ? 1 : 0) | (pfy.gq() != 0.0f ? 1 : i26);
                    axVar.fw = (axVar.fw ? 1 : 0) | (pfy.jK() != 0.0f ? 1 : i26);
                    int[] iArr = this.gb;
                    if (iArr != null) {
                        iArr[i12] = arrayList.size();
                    }
                    axVar.jK += gb(viewPFY, zGb) + ax(pfy, zGb) + gq(pfy, zGb);
                    axVar.LQ += pfy.gq();
                    axVar.Is += pfy.jK();
                    this.gq.gb(viewPFY, i12, i15, axVar);
                    int iMax = Math.max(i16, pFY(viewPFY, zGb) + jK(pfy, zGb) + cHk(pfy, zGb) + this.gq.gb(viewPFY));
                    axVar.Czi = Math.max(axVar.Czi, iMax);
                    if (zGb) {
                        if (this.gq.getFlexWrap() != 2) {
                            axVar.Rct = Math.max(axVar.Rct, viewPFY.getBaseline() + pfy.pn());
                        } else {
                            axVar.Rct = Math.max(axVar.Rct, (viewPFY.getMeasuredHeight() - viewPFY.getBaseline()) + pfy.YM());
                        }
                    }
                    i17 = i25;
                    if (gb(i12, i17, axVar)) {
                        gb(arrayList, axVar, i12, i13);
                        i13 += axVar.Czi;
                    }
                    if (i5 != -1 && arrayList.size() > 0) {
                        if (arrayList.get(arrayList.size() - 1).YM >= i5 && i12 >= i5 && !z2) {
                            i13 = -axVar.gb();
                            z2 = true;
                        }
                    }
                    if (i13 > i3 && z2) {
                        gbVar2 = gbVar;
                        i6 = iCombineMeasuredStates;
                        break;
                    }
                    i24 = i15;
                    i22 = iMax;
                    flexItemCount = i17;
                    i20 = i12 + 1;
                    i21 = i14;
                    axVar3 = axVar;
                    i23 = i13;
                    mode = i9;
                    i19 = i;
                }
            }
            i12 = i20;
            i9 = mode;
            i17 = flexItemCount;
            i13 = i23;
            i14 = i7;
            axVar = axVar3;
            flexItemCount = i17;
            i20 = i12 + 1;
            i21 = i14;
            axVar3 = axVar;
            i23 = i13;
            mode = i9;
            i19 = i;
        }
        gbVar2.pFY = i6;
    }

    private int pFY(int i, com.bytedance.adsdk.ugeno.jK.pFY pfy, int i2) {
        com.bytedance.adsdk.ugeno.jK.gb gbVar = this.gq;
        int iPFY = gbVar.pFY(i, gbVar.getPaddingTop() + this.gq.getPaddingBottom() + pfy.pn() + pfy.YM() + i2, pfy.pFY());
        int size = View.MeasureSpec.getSize(iPFY);
        if (size > pfy.LQ()) {
            return View.MeasureSpec.makeMeasureSpec(pfy.LQ(), View.MeasureSpec.getMode(iPFY));
        }
        return size < pfy.Ofk() ? View.MeasureSpec.makeMeasureSpec(pfy.Ofk(), View.MeasureSpec.getMode(iPFY)) : iPFY;
    }

    public void pFY(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.gq.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        }
        List<ax> flexLinesInternal = this.gq.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.gq.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).Czi = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.gq.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    ax axVar = new ax();
                    axVar.Czi = i5;
                    flexLinesInternal.add(0, axVar);
                    return;
                }
                if (alignContent == 2) {
                    this.gq.setFlexLines(gb(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                ax axVar2 = new ax();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    axVar2.Czi = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    axVar2.Czi = Math.round(size3);
                                }
                                int i6 = axVar2.Czi;
                                f += size3 - i6;
                                if (f > 1.0f) {
                                    axVar2.Czi = i6 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    axVar2.Czi = i6 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(axVar2);
                            }
                            i4++;
                        }
                        this.gq.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.gq.setFlexLines(gb(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    ax axVar3 = new ax();
                    axVar3.Czi = size5;
                    for (ax axVar4 : flexLinesInternal) {
                        arrayList2.add(axVar3);
                        arrayList2.add(axVar4);
                        arrayList2.add(axVar3);
                    }
                    this.gq.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        ax axVar5 = flexLinesInternal.get(i4);
                        float f3 = axVar5.Czi + size6;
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
                        axVar5.Czi = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    private void gb(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) compoundButton.getLayoutParams();
        int iCzi = pfy.Czi();
        int iOfk = pfy.Ofk();
        Drawable drawableGb = com.bytedance.adsdk.ugeno.Czi.jK.gb(compoundButton);
        int minimumWidth = drawableGb == null ? 0 : drawableGb.getMinimumWidth();
        int minimumHeight = drawableGb != null ? drawableGb.getMinimumHeight() : 0;
        if (iCzi == -1) {
            iCzi = minimumWidth;
        }
        pfy.gb(iCzi);
        if (iOfk == -1) {
            iOfk = minimumHeight;
        }
        pfy.pFY(iOfk);
    }

    private int gb(boolean z) {
        if (z) {
            return this.gq.getPaddingStart();
        }
        return this.gq.getPaddingTop();
    }

    private int gb(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void pFY(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - pfy.Db()) - pfy.kf()) - this.gq.gb(view), pfy.Czi()), pfy.id());
        long[] jArr = this.cHk;
        if (jArr != null) {
            measuredHeight = pFY(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        gb(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int gb(com.bytedance.adsdk.ugeno.jK.pFY pfy, boolean z) {
        if (z) {
            return pfy.gb();
        }
        return pfy.pFY();
    }

    private boolean gb(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.jK.pFY pfy, int i5, int i6, int i7) {
        if (this.gq.getFlexWrap() == 0) {
            return false;
        }
        if (pfy.Is()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.gq.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iGb = this.gq.gb(view, i5, i6);
        if (iGb > 0) {
            i4 += iGb;
        }
        return i2 < i3 + i4;
    }

    private boolean gb(int i, int i2, ax axVar) {
        return i == i2 - 1 && axVar.pFY() != 0;
    }

    private void gb(List<ax> list, ax axVar, int i, int i2) {
        axVar.Db = i2;
        this.gq.gb(axVar);
        axVar.YM = i;
        list.add(axVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void gb(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.bytedance.adsdk.ugeno.jK.pFY r0 = (com.bytedance.adsdk.ugeno.jK.pFY) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.Czi()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.Czi()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.id()
            if (r1 <= r3) goto L26
            int r1 = r0.id()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.Ofk()
            if (r2 >= r5) goto L32
            int r2 = r0.Ofk()
            goto L3e
        L32:
            int r5 = r0.LQ()
            if (r2 <= r5) goto L3d
            int r2 = r0.LQ()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L50
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.gb(r8, r1, r0, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.jK.gq.gb(android.view.View, int):void");
    }

    public void gb(int i, int i2) {
        gb(i, i2, 0);
    }

    public void gb(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        ax(this.gq.getFlexItemCount());
        if (i3 >= this.gq.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.gq.getFlexDirection();
        int flexDirection2 = this.gq.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.gq.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.gq.getPaddingLeft();
            paddingRight = this.gq.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.gq.getLargestMainSize();
            }
            paddingLeft = this.gq.getPaddingTop();
            paddingRight = this.gq.getPaddingBottom();
        }
        int i6 = paddingLeft + paddingRight;
        int i7 = size;
        int[] iArr = this.gb;
        int i8 = iArr != null ? iArr[i3] : 0;
        List<ax> flexLinesInternal = this.gq.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            ax axVar = flexLinesInternal.get(i8);
            int i9 = axVar.jK;
            if (i9 < i7 && axVar.ZMn) {
                i4 = i;
                i5 = i2;
                gb(i4, i5, axVar, i7, i6, false);
            } else {
                i4 = i;
                i5 = i2;
                if (i9 > i7 && axVar.fw) {
                    pFY(i4, i5, axVar, i7, i6, false);
                }
            }
            i8++;
            i = i4;
            i2 = i5;
        }
    }

    private void gb(int i, int i2, ax axVar, int i3, int i4, boolean z) {
        int i5;
        float f;
        float f2;
        int iMax;
        double d;
        double d2;
        float f3 = axVar.LQ;
        float f4 = 0.0f;
        if (f3 <= 0.0f || i3 < (i5 = axVar.jK)) {
            return;
        }
        float f5 = (i3 - i5) / f3;
        axVar.jK = i4 + axVar.cHk;
        if (!z) {
            axVar.Czi = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f6 = 0.0f;
        while (i6 < axVar.Ofk) {
            int i8 = axVar.kf + i6;
            View viewPFY = this.gq.pFY(i8);
            if (viewPFY == null || viewPFY.getVisibility() == 8) {
                f = f4;
                f2 = f5;
                z2 = z2;
            } else {
                com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) viewPFY.getLayoutParams();
                int flexDirection = this.gq.getFlexDirection();
                f = f4;
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewPFY.getMeasuredHeight();
                    long[] jArr = this.cHk;
                    if (jArr != null) {
                        measuredHeight = pFY(jArr[i8]);
                    }
                    int measuredWidth = viewPFY.getMeasuredWidth();
                    long[] jArr2 = this.cHk;
                    f2 = f5;
                    boolean z3 = z2;
                    if (jArr2 != null) {
                        measuredWidth = gb(jArr2[i8]);
                    }
                    if (this.jK[i8] || pfy.gq() <= f) {
                        z2 = z3;
                    } else {
                        float fGq = measuredHeight + (pfy.gq() * f2);
                        if (i6 == axVar.Ofk - 1) {
                            fGq += f6;
                            f6 = f;
                        }
                        int iRound = Math.round(fGq);
                        if (iRound > pfy.LQ()) {
                            iRound = pfy.LQ();
                            this.jK[i8] = true;
                            axVar.LQ -= pfy.gq();
                            z2 = true;
                        } else {
                            f6 += fGq - iRound;
                            double d3 = f6;
                            if (d3 > 1.0d) {
                                iRound++;
                                d2 = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d2 = d3 + 1.0d;
                                }
                                z2 = z3;
                            }
                            f6 = (float) d2;
                            z2 = z3;
                        }
                        int iGb = gb(i, pfy, axVar.Db);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewPFY.measure(iGb, iMakeMeasureSpec);
                        int measuredWidth2 = viewPFY.getMeasuredWidth();
                        int measuredHeight2 = viewPFY.getMeasuredHeight();
                        gb(i8, iGb, iMakeMeasureSpec, viewPFY);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i7, measuredWidth + pfy.Db() + pfy.kf() + this.gq.gb(viewPFY));
                    axVar.jK += measuredHeight + pfy.pn() + pfy.YM();
                } else {
                    f2 = f5;
                    boolean z4 = z2;
                    int measuredWidth3 = viewPFY.getMeasuredWidth();
                    long[] jArr3 = this.cHk;
                    if (jArr3 != null) {
                        measuredWidth3 = gb(jArr3[i8]);
                    }
                    int measuredHeight3 = viewPFY.getMeasuredHeight();
                    long[] jArr4 = this.cHk;
                    if (jArr4 != null) {
                        measuredHeight3 = pFY(jArr4[i8]);
                    }
                    if (this.jK[i8] || pfy.gq() <= f) {
                        z2 = z4;
                    } else {
                        float fGq2 = measuredWidth3 + (pfy.gq() * f2);
                        if (i6 == axVar.Ofk - 1) {
                            fGq2 += f6;
                            f6 = f;
                        }
                        int iRound2 = Math.round(fGq2);
                        if (iRound2 > pfy.id()) {
                            iRound2 = pfy.id();
                            this.jK[i8] = true;
                            axVar.LQ -= pfy.gq();
                            z2 = true;
                        } else {
                            f6 += fGq2 - iRound2;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d = d4 + 1.0d;
                                }
                                z2 = z4;
                            }
                            f6 = (float) d;
                            z2 = z4;
                        }
                        int iPFY = pFY(i2, pfy, axVar.Db);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewPFY.measure(iMakeMeasureSpec2, iPFY);
                        int measuredWidth4 = viewPFY.getMeasuredWidth();
                        int measuredHeight4 = viewPFY.getMeasuredHeight();
                        gb(i8, iMakeMeasureSpec2, iPFY, viewPFY);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i7, measuredHeight3 + pfy.pn() + pfy.YM() + this.gq.gb(viewPFY));
                    axVar.jK += measuredWidth3 + pfy.Db() + pfy.kf();
                    iMax = iMax2;
                }
                axVar.Czi = Math.max(axVar.Czi, iMax);
                i7 = iMax;
            }
            i6++;
            f5 = f2;
            f4 = f;
        }
        if (!z2 || i5 == axVar.jK) {
            return;
        }
        gb(i, i2, axVar, i3, i4, true);
    }

    private int gb(int i, com.bytedance.adsdk.ugeno.jK.pFY pfy, int i2) {
        com.bytedance.adsdk.ugeno.jK.gb gbVar = this.gq;
        int iGb = gbVar.gb(i, gbVar.getPaddingLeft() + this.gq.getPaddingRight() + pfy.Db() + pfy.kf() + i2, pfy.gb());
        int size = View.MeasureSpec.getSize(iGb);
        if (size > pfy.id()) {
            return View.MeasureSpec.makeMeasureSpec(pfy.id(), View.MeasureSpec.getMode(iGb));
        }
        return size < pfy.Czi() ? View.MeasureSpec.makeMeasureSpec(pfy.Czi(), View.MeasureSpec.getMode(iGb)) : iGb;
    }

    private List<ax> gb(List<ax> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        ax axVar = new ax();
        axVar.Czi = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(axVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(axVar);
            }
        }
        return arrayList;
    }

    public void gb() {
        gb(0);
    }

    public void gb(int i) {
        View viewPFY;
        if (i >= this.gq.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.gq.getFlexDirection();
        if (this.gq.getAlignItems() == 4) {
            int[] iArr = this.gb;
            List<ax> flexLinesInternal = this.gq.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                ax axVar = flexLinesInternal.get(i2);
                int i3 = axVar.Ofk;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = axVar.kf + i4;
                    if (i4 < this.gq.getFlexItemCount() && (viewPFY = this.gq.pFY(i5)) != null && viewPFY.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) viewPFY.getLayoutParams();
                        if (pfy.cHk() == -1 || pfy.cHk() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                pFY(viewPFY, axVar.Czi, i5);
                            } else {
                                gb(viewPFY, axVar.Czi, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (ax axVar2 : this.gq.getFlexLinesInternal()) {
            for (Integer num : axVar2.pn) {
                View viewPFY2 = this.gq.pFY(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    pFY(viewPFY2, axVar2.Czi, num.intValue());
                } else {
                    gb(viewPFY2, axVar2.Czi, num.intValue());
                }
            }
        }
    }

    private void gb(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - pfy.pn()) - pfy.YM()) - this.gq.gb(view), pfy.Ofk()), pfy.LQ());
        long[] jArr = this.cHk;
        if (jArr != null) {
            measuredWidth = gb(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        gb(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    public void gb(View view, ax axVar, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) view.getLayoutParams();
        int alignItems = this.gq.getAlignItems();
        if (pfy.cHk() != -1) {
            alignItems = pfy.cHk();
        }
        int i5 = axVar.Czi;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.gq.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - pfy.YM(), i3, i6 - pfy.YM());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + pfy.pn(), i3, (i4 - i5) + view.getMeasuredHeight() + pfy.pn());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + pfy.pn()) - pfy.YM()) / 2;
                if (this.gq.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.gq.getFlexWrap() != 2) {
                    int iMax = Math.max(axVar.Rct - view.getBaseline(), pfy.pn());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((axVar.Rct - view.getMeasuredHeight()) + view.getBaseline(), pfy.YM());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.gq.getFlexWrap() != 2) {
            view.layout(i, i2 + pfy.pn(), i3, i4 + pfy.pn());
        } else {
            view.layout(i, i2 - pfy.YM(), i3, i4 - pfy.YM());
        }
    }

    public void gb(View view, ax axVar, boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.jK.pFY pfy = (com.bytedance.adsdk.ugeno.jK.pFY) view.getLayoutParams();
        int alignItems = this.gq.getAlignItems();
        if (pfy.cHk() != -1) {
            alignItems = pfy.cHk();
        }
        int i5 = axVar.Czi;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - pfy.kf(), i2, ((i3 + i5) - view.getMeasuredWidth()) - pfy.kf(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + pfy.Db(), i2, (i3 - i5) + view.getMeasuredWidth() + pfy.Db(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.Czi.cHk.gb(marginLayoutParams)) - com.bytedance.adsdk.ugeno.Czi.cHk.pFY(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + pfy.Db(), i2, i3 + pfy.Db(), i4);
        } else {
            view.layout(i - pfy.kf(), i2, i3 - pfy.kf(), i4);
        }
    }

    private void gb(int i, int i2, int i3, View view) {
        long[] jArr = this.pFY;
        if (jArr != null) {
            jArr[i] = pFY(i2, i3);
        }
        long[] jArr2 = this.cHk;
        if (jArr2 != null) {
            jArr2[i] = pFY(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
