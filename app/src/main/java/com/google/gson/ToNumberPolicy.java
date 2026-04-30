package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ToNumberPolicy implements InterfaceC2072ILl {
    private static final /* synthetic */ ToNumberPolicy[] $VALUES;
    public static final ToNumberPolicy BIG_DECIMAL;
    public static final ToNumberPolicy DOUBLE;
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER;
    public static final ToNumberPolicy LONG_OR_DOUBLE;

    public enum IL1Iii extends ToNumberPolicy {
        public IL1Iii(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC2072ILl
        public Double readNumber(p028IILLI.IL1Iii iL1Iii) throws IOException {
            return Double.valueOf(iL1Iii.I11li1());
        }
    }

    private ToNumberPolicy(String str, int i) {
    }

    @Override // com.google.gson.InterfaceC2072ILl
    public abstract /* synthetic */ Number readNumber(p028IILLI.IL1Iii iL1Iii) throws IOException;

    static {
        IL1Iii iL1Iii = new IL1Iii("DOUBLE", 0);
        DOUBLE = iL1Iii;
        ToNumberPolicy toNumberPolicy = new ToNumberPolicy("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.ToNumberPolicy.ILil
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC2072ILl
            public Number readNumber(p028IILLI.IL1Iii iL1Iii2) throws IOException {
                return new LazilyParsedNumber(iL1Iii2.mo1130LLlI1());
            }
        };
        LAZILY_PARSED_NUMBER = toNumberPolicy;
        ToNumberPolicy toNumberPolicy2 = new ToNumberPolicy("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.ToNumberPolicy.I1I
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC2072ILl
            public Number readNumber(p028IILLI.IL1Iii iL1Iii2) throws JsonParseException, IOException {
                String strMo1130LLlI1 = iL1Iii2.mo1130LLlI1();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strMo1130LLlI1));
                    } catch (NumberFormatException e) {
                        throw new JsonParseException("Cannot parse " + strMo1130LLlI1 + "; at path " + iL1Iii2.mo1112ILl(), e);
                    }
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(strMo1130LLlI1);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!iL1Iii2.LlLI1()) {
                            throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + iL1Iii2.mo1112ILl());
                        }
                    }
                    return dValueOf;
                }
            }
        };
        LONG_OR_DOUBLE = toNumberPolicy2;
        ToNumberPolicy toNumberPolicy3 = new ToNumberPolicy("BIG_DECIMAL", 3) { // from class: com.google.gson.ToNumberPolicy.I丨L
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.ToNumberPolicy, com.google.gson.InterfaceC2072ILl
            public BigDecimal readNumber(p028IILLI.IL1Iii iL1Iii2) throws IOException {
                String strMo1130LLlI1 = iL1Iii2.mo1130LLlI1();
                try {
                    return new BigDecimal(strMo1130LLlI1);
                } catch (NumberFormatException e) {
                    throw new JsonParseException("Cannot parse " + strMo1130LLlI1 + "; at path " + iL1Iii2.mo1112ILl(), e);
                }
            }
        };
        BIG_DECIMAL = toNumberPolicy3;
        $VALUES = new ToNumberPolicy[]{iL1Iii, toNumberPolicy, toNumberPolicy2, toNumberPolicy3};
    }

    public /* synthetic */ ToNumberPolicy(String str, int i, IL1Iii iL1Iii) {
        this(str, i);
    }

    public static ToNumberPolicy valueOf(String str) {
        return (ToNumberPolicy) Enum.valueOf(ToNumberPolicy.class, str);
    }

    public static ToNumberPolicy[] values() {
        return (ToNumberPolicy[]) $VALUES.clone();
    }
}
