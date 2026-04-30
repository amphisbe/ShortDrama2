package org.checkerframework.checker.i18nformatter.qual;

import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;
import p011ILiiIi.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public enum I18nConversionCategory {
    UNUSED(null, null),
    GENERAL(null, null),
    DATE(new Class[]{Date.class, Number.class}, new String[]{"date", "time"}),
    NUMBER(new Class[]{Number.class}, new String[]{"number", "choice"});

    private static final I18nConversionCategory[] conversionCategoriesForIntersect;
    private static final I18nConversionCategory[] namedCategories;
    public final String[] strings;
    public final Class<?>[] types;

    static {
        I18nConversionCategory i18nConversionCategory = DATE;
        I18nConversionCategory i18nConversionCategory2 = NUMBER;
        namedCategories = new I18nConversionCategory[]{i18nConversionCategory, i18nConversionCategory2};
        conversionCategoriesForIntersect = new I18nConversionCategory[]{i18nConversionCategory, i18nConversionCategory2};
    }

    private static <E> Set<E> arrayToSet(E[] eArr) {
        return new HashSet(Arrays.asList(eArr));
    }

    public static I18nConversionCategory intersect(I18nConversionCategory i18nConversionCategory, I18nConversionCategory i18nConversionCategory2) {
        I18nConversionCategory i18nConversionCategory3 = UNUSED;
        if (i18nConversionCategory != i18nConversionCategory3) {
            if (i18nConversionCategory2 != i18nConversionCategory3) {
                I18nConversionCategory i18nConversionCategory4 = GENERAL;
                if (i18nConversionCategory != i18nConversionCategory4) {
                    if (i18nConversionCategory2 != i18nConversionCategory4) {
                        Set setArrayToSet = arrayToSet(i18nConversionCategory.types);
                        setArrayToSet.retainAll(arrayToSet(i18nConversionCategory2.types));
                        for (I18nConversionCategory i18nConversionCategory5 : conversionCategoriesForIntersect) {
                            if (arrayToSet(i18nConversionCategory5.types).equals(setArrayToSet)) {
                                return i18nConversionCategory5;
                            }
                        }
                        throw new RuntimeException();
                    }
                }
            }
            return i18nConversionCategory;
        }
        return i18nConversionCategory2;
    }

    public static I18nConversionCategory union(I18nConversionCategory i18nConversionCategory, I18nConversionCategory i18nConversionCategory2) {
        I18nConversionCategory i18nConversionCategory3 = UNUSED;
        return (i18nConversionCategory == i18nConversionCategory3 || i18nConversionCategory2 == i18nConversionCategory3 || i18nConversionCategory == (i18nConversionCategory3 = GENERAL) || i18nConversionCategory2 == i18nConversionCategory3 || i18nConversionCategory == (i18nConversionCategory3 = DATE) || i18nConversionCategory2 == i18nConversionCategory3) ? i18nConversionCategory3 : NUMBER;
    }

    public boolean isAssignableFrom(Class<?> cls) {
        Class<?>[] clsArr = this.types;
        if (clsArr == null || cls == Void.TYPE) {
            return true;
        }
        for (Class<?> cls2 : clsArr) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = new StringBuilder(name());
        if (this.types == null) {
            sb.append(" conversion category (all types)");
        } else {
            StringJoiner stringJoinerIL1Iii = ILil.IL1Iii(", ", " conversion category (one of: ", ")");
            for (Class<?> cls : this.types) {
                stringJoinerIL1Iii.add(cls.getCanonicalName());
            }
            sb.append(stringJoinerIL1Iii);
        }
        return sb.toString();
    }

    I18nConversionCategory(Class[] clsArr, String[] strArr) {
        this.types = clsArr;
        this.strings = strArr;
    }

    public static boolean isSubsetOf(I18nConversionCategory i18nConversionCategory, I18nConversionCategory i18nConversionCategory2) {
        if (intersect(i18nConversionCategory, i18nConversionCategory2) == i18nConversionCategory) {
            return true;
        }
        return false;
    }

    public static I18nConversionCategory stringToI18nConversionCategory(String str) {
        String lowerCase = str.toLowerCase();
        for (I18nConversionCategory i18nConversionCategory : namedCategories) {
            for (String str2 : i18nConversionCategory.strings) {
                if (str2.equals(lowerCase)) {
                    return i18nConversionCategory;
                }
            }
        }
        throw new IllegalArgumentException("Invalid format type " + lowerCase);
    }
}
