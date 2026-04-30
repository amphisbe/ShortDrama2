package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;
import p016IiL.LlLI1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class CaseFormat {
    public static final CaseFormat LOWER_CAMEL;
    public static final CaseFormat LOWER_UNDERSCORE;
    public static final CaseFormat UPPER_CAMEL;
    public static final CaseFormat UPPER_UNDERSCORE;
    private final p016IiL.IL wordBoundary;
    private final String wordSeparator;
    public static final CaseFormat LOWER_HYPHEN = new IL1Iii("LOWER_HYPHEN", 0, p016IiL.IL.m403lLi1LL('-'), "-");
    private static final /* synthetic */ CaseFormat[] $VALUES = $values();

    public enum IL1Iii extends CaseFormat {
        public IL1Iii(String str, int i, p016IiL.IL il2, String str2) {
            super(str, i, il2, str2, null);
        }

        @Override // com.google.common.base.CaseFormat
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_UNDERSCORE ? str.replace('-', '_') : caseFormat == CaseFormat.UPPER_UNDERSCORE ? p016IiL.I1I.m392iILLL1(str.replace('-', '_')) : super.convert(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        public String normalizeWord(String str) {
            return p016IiL.I1I.Ilil(str);
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.CaseFormat$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends p016IiL.iILLL1 implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final CaseFormat f6447L11;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final CaseFormat f6448;

        @Override // p016IiL.iILLL1
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public String I1I(String str) {
            return this.f6448.to(this.f6447L11, str);
        }

        @Override // p016IiL.L11I
        public boolean equals(Object obj) {
            if (obj instanceof iILLL1) {
                iILLL1 iilll1 = (iILLL1) obj;
                if (this.f6448.equals(iilll1.f6448) && this.f6447L11.equals(iilll1.f6447L11)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f6448.hashCode() ^ this.f6447L11.hashCode();
        }

        public String toString() {
            return this.f6448 + ".converterTo(" + this.f6447L11 + ")";
        }

        public iILLL1(CaseFormat caseFormat, CaseFormat caseFormat2) {
            this.f6448 = (CaseFormat) LlLI1.m416llL1ii(caseFormat);
            this.f6447L11 = (CaseFormat) LlLI1.m416llL1ii(caseFormat2);
        }
    }

    private static /* synthetic */ CaseFormat[] $values() {
        return new CaseFormat[]{LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE};
    }

    public /* synthetic */ CaseFormat(String str, int i, p016IiL.IL il2, String str2, IL1Iii iL1Iii) {
        this(str, i, il2, str2);
    }

    public String convert(CaseFormat caseFormat, String str) {
        StringBuilder sb = null;
        int length = 0;
        int iIlil = -1;
        while (true) {
            iIlil = this.wordBoundary.Ilil(str, iIlil + 1);
            if (iIlil == -1) {
                break;
            }
            if (length == 0) {
                sb = new StringBuilder(str.length() + (caseFormat.wordSeparator.length() * 4));
                sb.append(caseFormat.normalizeFirstWord(str.substring(length, iIlil)));
            } else {
                Objects.requireNonNull(sb);
                sb.append(caseFormat.normalizeWord(str.substring(length, iIlil)));
            }
            sb.append(caseFormat.wordSeparator);
            length = this.wordSeparator.length() + iIlil;
        }
        if (length == 0) {
            return caseFormat.normalizeFirstWord(str);
        }
        Objects.requireNonNull(sb);
        sb.append(caseFormat.normalizeWord(str.substring(length)));
        return sb.toString();
    }

    public abstract String normalizeWord(String str);

    static {
        String str = "_";
        LOWER_UNDERSCORE = new CaseFormat("LOWER_UNDERSCORE", 1, p016IiL.IL.m403lLi1LL('_'), str) { // from class: com.google.common.base.CaseFormat.ILil
            {
                IL1Iii iL1Iii = null;
            }

            @Override // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat, String str2) {
                return caseFormat == CaseFormat.LOWER_HYPHEN ? str2.replace('_', '-') : caseFormat == CaseFormat.UPPER_UNDERSCORE ? p016IiL.I1I.m392iILLL1(str2) : super.convert(caseFormat, str2);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str2) {
                return p016IiL.I1I.Ilil(str2);
            }
        };
        String str2 = "";
        LOWER_CAMEL = new CaseFormat("LOWER_CAMEL", 2, p016IiL.IL.m401IL('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.I1I
            {
                IL1Iii iL1Iii = null;
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeFirstWord(String str3) {
                return p016IiL.I1I.Ilil(str3);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str3) {
                return CaseFormat.firstCharOnlyToUpper(str3);
            }
        };
        UPPER_CAMEL = new CaseFormat("UPPER_CAMEL", 3, p016IiL.IL.m401IL('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.I丨L
            {
                IL1Iii iL1Iii = null;
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str3) {
                return CaseFormat.firstCharOnlyToUpper(str3);
            }
        };
        UPPER_UNDERSCORE = new CaseFormat("UPPER_UNDERSCORE", 4, p016IiL.IL.m403lLi1LL('_'), str) { // from class: com.google.common.base.CaseFormat.l丨Li1LL
            {
                IL1Iii iL1Iii = null;
            }

            @Override // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat, String str3) {
                return caseFormat == CaseFormat.LOWER_HYPHEN ? p016IiL.I1I.Ilil(str3.replace('_', '-')) : caseFormat == CaseFormat.LOWER_UNDERSCORE ? p016IiL.I1I.Ilil(str3) : super.convert(caseFormat, str3);
            }

            @Override // com.google.common.base.CaseFormat
            public String normalizeWord(String str3) {
                return p016IiL.I1I.m392iILLL1(str3);
            }
        };
    }

    private CaseFormat(String str, int i, p016IiL.IL il2, String str2) {
        this.wordBoundary = il2;
        this.wordSeparator = str2;
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) $VALUES.clone();
    }

    public p016IiL.iILLL1 converterTo(CaseFormat caseFormat) {
        return new iILLL1(this, caseFormat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return p016IiL.I1I.m393lLi1LL(str.charAt(0)) + p016IiL.I1I.Ilil(str.substring(1));
    }

    public String normalizeFirstWord(String str) {
        return normalizeWord(str);
    }

    public final String to(CaseFormat caseFormat, String str) {
        LlLI1.m416llL1ii(caseFormat);
        LlLI1.m416llL1ii(str);
        if (caseFormat == this) {
            return str;
        }
        return convert(caseFormat, str);
    }
}
