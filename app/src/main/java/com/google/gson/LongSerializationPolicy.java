package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class LongSerializationPolicy {
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES;
    public static final LongSerializationPolicy DEFAULT;
    public static final LongSerializationPolicy STRING;

    public enum IL1Iii extends LongSerializationPolicy {
        public IL1Iii(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public IiL serialize(Long l) {
            return l == null ? L11I.f7634ill : new Ll1(l);
        }
    }

    private LongSerializationPolicy(String str, int i) {
    }

    public abstract IiL serialize(Long l);

    static {
        IL1Iii iL1Iii = new IL1Iii("DEFAULT", 0);
        DEFAULT = iL1Iii;
        LongSerializationPolicy longSerializationPolicy = new LongSerializationPolicy("STRING", 1) { // from class: com.google.gson.LongSerializationPolicy.ILil
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.LongSerializationPolicy
            public IiL serialize(Long l) {
                return l == null ? L11I.f7634ill : new Ll1(l.toString());
            }
        };
        STRING = longSerializationPolicy;
        $VALUES = new LongSerializationPolicy[]{iL1Iii, longSerializationPolicy};
    }

    public /* synthetic */ LongSerializationPolicy(String str, int i, IL1Iii iL1Iii) {
        this(str, i);
    }

    public static LongSerializationPolicy valueOf(String str) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, str);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }
}
