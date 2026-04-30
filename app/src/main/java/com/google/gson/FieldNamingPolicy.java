package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;
import org.apache.commons.io.FilenameUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class FieldNamingPolicy implements com.google.gson.ILil {
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES;
    public static final FieldNamingPolicy IDENTITY;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS;
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES;
    public static final FieldNamingPolicy UPPER_CASE_WITH_UNDERSCORES;

    private FieldNamingPolicy(String str, int i) {
    }

    @Override // com.google.gson.ILil
    public abstract /* synthetic */ String translateName(Field field);

    public enum IL1Iii extends FieldNamingPolicy {
        public IL1Iii(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
        public String translateName(Field field) {
            return field.getName();
        }
    }

    static {
        IL1Iii iL1Iii = new IL1Iii("IDENTITY", 0);
        IDENTITY = iL1Iii;
        FieldNamingPolicy fieldNamingPolicy = new FieldNamingPolicy("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.FieldNamingPolicy.ILil
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
            public String translateName(Field field) {
                return FieldNamingPolicy.upperCaseFirstLetter(field.getName());
            }
        };
        UPPER_CAMEL_CASE = fieldNamingPolicy;
        FieldNamingPolicy fieldNamingPolicy2 = new FieldNamingPolicy("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.FieldNamingPolicy.I1I
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
            public String translateName(Field field) {
                return FieldNamingPolicy.upperCaseFirstLetter(FieldNamingPolicy.separateCamelCase(field.getName(), ' '));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = fieldNamingPolicy2;
        FieldNamingPolicy fieldNamingPolicy3 = new FieldNamingPolicy("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.FieldNamingPolicy.I丨L
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
            public String translateName(Field field) {
                return FieldNamingPolicy.separateCamelCase(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        UPPER_CASE_WITH_UNDERSCORES = fieldNamingPolicy3;
        FieldNamingPolicy fieldNamingPolicy4 = new FieldNamingPolicy("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: com.google.gson.FieldNamingPolicy.l丨Li1LL
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
            public String translateName(Field field) {
                return FieldNamingPolicy.separateCamelCase(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = fieldNamingPolicy4;
        FieldNamingPolicy fieldNamingPolicy5 = new FieldNamingPolicy("LOWER_CASE_WITH_DASHES", 5) { // from class: com.google.gson.FieldNamingPolicy.iI丨LLL1
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
            public String translateName(Field field) {
                return FieldNamingPolicy.separateCamelCase(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = fieldNamingPolicy5;
        FieldNamingPolicy fieldNamingPolicy6 = new FieldNamingPolicy("LOWER_CASE_WITH_DOTS", 6) { // from class: com.google.gson.FieldNamingPolicy.I丨iL
            {
                IL1Iii iL1Iii2 = null;
            }

            @Override // com.google.gson.FieldNamingPolicy, com.google.gson.ILil
            public String translateName(Field field) {
                return FieldNamingPolicy.separateCamelCase(field.getName(), FilenameUtils.EXTENSION_SEPARATOR).toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = fieldNamingPolicy6;
        $VALUES = new FieldNamingPolicy[]{iL1Iii, fieldNamingPolicy, fieldNamingPolicy2, fieldNamingPolicy3, fieldNamingPolicy4, fieldNamingPolicy5, fieldNamingPolicy6};
    }

    public /* synthetic */ FieldNamingPolicy(String str, int i, IL1Iii iL1Iii) {
        this(str, i);
    }

    public static String separateCamelCase(String str, char c) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static FieldNamingPolicy valueOf(String str) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, str);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    public static String upperCaseFirstLetter(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                if (!Character.isUpperCase(cCharAt)) {
                    char upperCase = Character.toUpperCase(cCharAt);
                    if (i == 0) {
                        return upperCase + str.substring(1);
                    }
                    return str.substring(0, i) + upperCase + str.substring(i + 1);
                }
            } else {
                i++;
            }
        }
        return str;
    }
}
