package p030IIiI;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class I1I {
    private static final /* synthetic */ I1I[] $VALUES = IL1Iii();
    public static final I1I END;
    public static final I1I START;

    public enum IL1Iii extends I1I {
        public IL1Iii(String str, int i) {
            super(str, i);
        }

        @Override // p030IIiI.I1I
        public int applyTo(int i) {
            return i * (-1);
        }

        @Override // p030IIiI.I1I
        public I1I reverse() {
            return I1I.END;
        }

        @Override // p030IIiI.I1I
        public boolean sameAs(int i) {
            return i < 0;
        }
    }

    public enum ILil extends I1I {
        @Override // p030IIiI.I1I
        public int applyTo(int i) {
            return i;
        }

        public ILil(String str, int i) {
            super(str, i);
        }

        @Override // p030IIiI.I1I
        public I1I reverse() {
            return I1I.START;
        }

        @Override // p030IIiI.I1I
        public boolean sameAs(int i) {
            return i > 0;
        }
    }

    public static /* synthetic */ I1I[] IL1Iii() {
        return new I1I[]{START, END};
    }

    public abstract int applyTo(int i);

    public abstract I1I reverse();

    public abstract boolean sameAs(int i);

    static {
        START = new IL1Iii("START", 0);
        END = new ILil("END", 1);
    }

    public I1I(String str, int i) {
    }

    public static I1I fromDelta(int i) {
        return i > 0 ? END : START;
    }

    public static I1I valueOf(String str) {
        return (I1I) Enum.valueOf(I1I.class, str);
    }

    public static I1I[] values() {
        return (I1I[]) $VALUES.clone();
    }
}
