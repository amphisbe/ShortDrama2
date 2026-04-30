package com.novelah.widget.discretescrollview.transform;

import android.view.View;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class Pivot {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f29058IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f29059ILil;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class X {
        private static final /* synthetic */ X[] $VALUES = $values();
        public static final X CENTER;
        public static final X LEFT;
        public static final X RIGHT;

        public enum I1I extends X {
            public I1I(String str, int i) {
                super(str, i);
            }

            @Override // com.novelah.widget.discretescrollview.transform.Pivot.X
            public Pivot create() {
                return new Pivot(0, -2);
            }
        }

        public enum IL1Iii extends X {
            public IL1Iii(String str, int i) {
                super(str, i);
            }

            @Override // com.novelah.widget.discretescrollview.transform.Pivot.X
            public Pivot create() {
                return new Pivot(0, 0);
            }
        }

        public enum ILil extends X {
            public ILil(String str, int i) {
                super(str, i);
            }

            @Override // com.novelah.widget.discretescrollview.transform.Pivot.X
            public Pivot create() {
                return new Pivot(0, -1);
            }
        }

        private static /* synthetic */ X[] $values() {
            return new X[]{LEFT, CENTER, RIGHT};
        }

        public abstract Pivot create();

        static {
            LEFT = new IL1Iii("LEFT", 0);
            CENTER = new ILil("CENTER", 1);
            RIGHT = new I1I("RIGHT", 2);
        }

        private X(String str, int i) {
        }

        public static X valueOf(String str) {
            return (X) Enum.valueOf(X.class, str);
        }

        public static X[] values() {
            return (X[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class Y {
        private static final /* synthetic */ Y[] $VALUES = $values();
        public static final Y BOTTOM;
        public static final Y CENTER;
        public static final Y TOP;

        public enum I1I extends Y {
            public I1I(String str, int i) {
                super(str, i);
            }

            @Override // com.novelah.widget.discretescrollview.transform.Pivot.Y
            public Pivot create() {
                return new Pivot(1, -2);
            }
        }

        public enum IL1Iii extends Y {
            public IL1Iii(String str, int i) {
                super(str, i);
            }

            @Override // com.novelah.widget.discretescrollview.transform.Pivot.Y
            public Pivot create() {
                return new Pivot(1, 0);
            }
        }

        public enum ILil extends Y {
            public ILil(String str, int i) {
                super(str, i);
            }

            @Override // com.novelah.widget.discretescrollview.transform.Pivot.Y
            public Pivot create() {
                return new Pivot(1, -1);
            }
        }

        private static /* synthetic */ Y[] $values() {
            return new Y[]{TOP, CENTER, BOTTOM};
        }

        public abstract Pivot create();

        static {
            TOP = new IL1Iii("TOP", 0);
            CENTER = new ILil("CENTER", 1);
            BOTTOM = new I1I("BOTTOM", 2);
        }

        private Y(String str, int i) {
        }

        public static Y valueOf(String str) {
            return (Y) Enum.valueOf(Y.class, str);
        }

        public static Y[] values() {
            return (Y[]) $VALUES.clone();
        }
    }

    public void IL1Iii(View view) {
        int i = this.f29058IL1Iii;
        if (i == 0) {
            int i2 = this.f29059ILil;
            if (i2 == -2) {
                view.setPivotX(view.getWidth());
                return;
            } else if (i2 != -1) {
                view.setPivotX(i2);
                return;
            } else {
                view.setPivotX(view.getWidth() * 0.5f);
                return;
            }
        }
        if (i == 1) {
            int i3 = this.f29059ILil;
            if (i3 == -2) {
                view.setPivotY(view.getHeight());
            } else if (i3 != -1) {
                view.setPivotY(i3);
            } else {
                view.setPivotY(view.getHeight() * 0.5f);
            }
        }
    }

    public Pivot(int i, int i2) {
        this.f29058IL1Iii = i;
        this.f29059ILil = i2;
    }
}
