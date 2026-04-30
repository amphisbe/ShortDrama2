package com.novelah.widget.discretescrollview;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class DSVScrollConfig {
    private static final /* synthetic */ DSVScrollConfig[] $VALUES = $values();
    public static final DSVScrollConfig BACKWARD_ONLY;
    public static final DSVScrollConfig DISABLED;
    public static final DSVScrollConfig ENABLED;
    public static final DSVScrollConfig FORWARD_ONLY;

    public enum I1I extends DSVScrollConfig {
        public I1I(String str, int i) {
            super(str, i);
        }

        @Override // com.novelah.widget.discretescrollview.DSVScrollConfig
        public boolean isScrollBlocked(p030IIiI.I1I i1i) {
            return i1i == p030IIiI.I1I.END;
        }
    }

    public enum IL1Iii extends DSVScrollConfig {
        @Override // com.novelah.widget.discretescrollview.DSVScrollConfig
        public boolean isScrollBlocked(p030IIiI.I1I i1i) {
            return false;
        }

        public IL1Iii(String str, int i) {
            super(str, i);
        }
    }

    public enum ILil extends DSVScrollConfig {
        public ILil(String str, int i) {
            super(str, i);
        }

        @Override // com.novelah.widget.discretescrollview.DSVScrollConfig
        public boolean isScrollBlocked(p030IIiI.I1I i1i) {
            return i1i == p030IIiI.I1I.START;
        }
    }

    /* JADX INFO: renamed from: com.novelah.widget.discretescrollview.DSVScrollConfig$I丨L, reason: invalid class name */
    public enum IL extends DSVScrollConfig {
        @Override // com.novelah.widget.discretescrollview.DSVScrollConfig
        public boolean isScrollBlocked(p030IIiI.I1I i1i) {
            return true;
        }

        public IL(String str, int i) {
            super(str, i);
        }
    }

    private static /* synthetic */ DSVScrollConfig[] $values() {
        return new DSVScrollConfig[]{ENABLED, FORWARD_ONLY, BACKWARD_ONLY, DISABLED};
    }

    public abstract boolean isScrollBlocked(p030IIiI.I1I i1i);

    static {
        ENABLED = new IL1Iii("ENABLED", 0);
        FORWARD_ONLY = new ILil("FORWARD_ONLY", 1);
        BACKWARD_ONLY = new I1I("BACKWARD_ONLY", 2);
        DISABLED = new IL("DISABLED", 3);
    }

    private DSVScrollConfig(String str, int i) {
    }

    public static DSVScrollConfig valueOf(String str) {
        return (DSVScrollConfig) Enum.valueOf(DSVScrollConfig.class, str);
    }

    public static DSVScrollConfig[] values() {
        return (DSVScrollConfig[]) $VALUES.clone();
    }
}
