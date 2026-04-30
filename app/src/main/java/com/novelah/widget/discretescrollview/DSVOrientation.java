package com.novelah.widget.discretescrollview;

import android.graphics.Point;
import android.view.View;
import p030IIiI.iILLL1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class DSVOrientation {
    private static final /* synthetic */ DSVOrientation[] $VALUES = $values();
    public static final DSVOrientation HORIZONTAL;
    public static final DSVOrientation VERTICAL;

    public interface I1I {
        void I1I(Point point, int i, Point point2);

        int IL1Iii(int i, int i2);

        int ILL(int i, int i2);

        boolean ILil(DiscreteScrollLayoutManager discreteScrollLayoutManager);

        int Ilil(int i);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        void mo8805IL(int i, iILLL1 iilll1);

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        boolean mo8806IiL(Point point, int i, int i2, int i3, int i4);

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        boolean mo8807Ll1();

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        void mo8808L11I(p030IIiI.I1I i1i, int i, Point point);

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        int mo8809iILLL1(int i);

        /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
        boolean mo8810lIiI();

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        float mo8811lLi1LL(Point point, float f, float f2);

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        int mo8812il(int i, int i2);
    }

    public enum IL1Iii extends DSVOrientation {
        public IL1Iii(String str, int i) {
            super(str, i);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation
        public I1I createHelper() {
            return new IL();
        }
    }

    public enum ILil extends DSVOrientation {
        public ILil(String str, int i) {
            super(str, i);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation
        public I1I createHelper() {
            return new lLi1LL();
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.discretescrollview.DSVOrientation$I丨L, reason: invalid class name */
    public static class IL implements I1I {
        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public int IL1Iii(int i, int i2) {
            return i;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public int ILL(int i, int i2) {
            return i;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public int Ilil(int i) {
            return 0;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: Ll丨1 */
        public boolean mo8807Ll1() {
            return false;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: iI丨LLL1 */
        public int mo8809iILLL1(int i) {
            return i;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: lIi丨I */
        public boolean mo8810lIiI() {
            return true;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: 丨il */
        public int mo8812il(int i, int i2) {
            return i;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public void I1I(Point point, int i, Point point2) {
            point2.set(point.x - i, point.y);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: I丨iL */
        public boolean mo8806IiL(Point point, int i, int i2, int i3, int i4) {
            int i5 = point.x;
            return i5 - i < i3 + i4 && i5 + i > (-i4);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public void mo8808L11I(p030IIiI.I1I i1i, int i, Point point) {
            point.set(point.x + i1i.applyTo(i), point.y);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: l丨Li1LL */
        public float mo8811lLi1LL(Point point, float f, float f2) {
            return f - point.x;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public boolean ILil(DiscreteScrollLayoutManager discreteScrollLayoutManager) {
            boolean z;
            boolean z2;
            View viewI11L = discreteScrollLayoutManager.I11L();
            View viewM8837l = discreteScrollLayoutManager.m8837l();
            int i = -discreteScrollLayoutManager.m8836lL();
            int width = discreteScrollLayoutManager.getWidth() + discreteScrollLayoutManager.m8836lL();
            if (discreteScrollLayoutManager.getDecoratedLeft(viewI11L) > i && discreteScrollLayoutManager.getPosition(viewI11L) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (discreteScrollLayoutManager.getDecoratedRight(viewM8837l) < width && discreteScrollLayoutManager.getPosition(viewM8837l) < discreteScrollLayoutManager.getItemCount() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                return false;
            }
            return true;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo8805IL(int i, iILLL1 iilll1) {
            iilll1.Lil(i);
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.discretescrollview.DSVOrientation$l丨Li1LL, reason: invalid class name */
    public static class lLi1LL implements I1I {
        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public int IL1Iii(int i, int i2) {
            return i2;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public int ILL(int i, int i2) {
            return i2;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public int Ilil(int i) {
            return i;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: Ll丨1 */
        public boolean mo8807Ll1() {
            return true;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: iI丨LLL1 */
        public int mo8809iILLL1(int i) {
            return 0;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: lIi丨I */
        public boolean mo8810lIiI() {
            return false;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: 丨il */
        public int mo8812il(int i, int i2) {
            return i2;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public void I1I(Point point, int i, Point point2) {
            point2.set(point.x, point.y - i);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: I丨iL */
        public boolean mo8806IiL(Point point, int i, int i2, int i3, int i4) {
            int i5 = point.y;
            return i5 - i2 < i3 + i4 && i5 + i2 > (-i4);
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: L丨1丨1丨I */
        public void mo8808L11I(p030IIiI.I1I i1i, int i, Point point) {
            point.set(point.x, point.y + i1i.applyTo(i));
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: l丨Li1LL */
        public float mo8811lLi1LL(Point point, float f, float f2) {
            return f2 - point.y;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        public boolean ILil(DiscreteScrollLayoutManager discreteScrollLayoutManager) {
            boolean z;
            boolean z2;
            View viewI11L = discreteScrollLayoutManager.I11L();
            View viewM8837l = discreteScrollLayoutManager.m8837l();
            int i = -discreteScrollLayoutManager.m8836lL();
            int height = discreteScrollLayoutManager.getHeight() + discreteScrollLayoutManager.m8836lL();
            if (discreteScrollLayoutManager.getDecoratedTop(viewI11L) > i && discreteScrollLayoutManager.getPosition(viewI11L) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (discreteScrollLayoutManager.getDecoratedBottom(viewM8837l) < height && discreteScrollLayoutManager.getPosition(viewM8837l) < discreteScrollLayoutManager.getItemCount() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z && !z2) {
                return false;
            }
            return true;
        }

        @Override // com.novelah.widget.discretescrollview.DSVOrientation.I1I
        /* JADX INFO: renamed from: I丨L */
        public void mo8805IL(int i, iILLL1 iilll1) {
            iilll1.LlLI1(i);
        }
    }

    private static /* synthetic */ DSVOrientation[] $values() {
        return new DSVOrientation[]{HORIZONTAL, VERTICAL};
    }

    public abstract I1I createHelper();

    static {
        HORIZONTAL = new IL1Iii("HORIZONTAL", 0);
        VERTICAL = new ILil("VERTICAL", 1);
    }

    private DSVOrientation(String str, int i) {
    }

    public static DSVOrientation valueOf(String str) {
        return (DSVOrientation) Enum.valueOf(DSVOrientation.class, str);
    }

    public static DSVOrientation[] values() {
        return (DSVOrientation[]) $VALUES.clone();
    }
}
