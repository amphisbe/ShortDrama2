package org.greenrobot.greendao.codemodifier;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Formatting;", "", "tabulation", "Lorg/greenrobot/greendao/codemodifier/Tabulation;", "lineWidth", "", "(Lorg/greenrobot/greendao/codemodifier/Tabulation;I)V", "getLineWidth", "()I", "getTabulation", "()Lorg/greenrobot/greendao/codemodifier/Tabulation;", "component1", "component2", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "Companion", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
public final /* data */ class Formatting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int lineWidth;

    @NotNull
    private final Tabulation tabulation;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bJ$\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¨\u0006\u000f"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/Formatting$Companion;", "", "()V", "detect", "Lorg/greenrobot/greendao/codemodifier/Formatting;", "text", "", "options", "Lorg/greenrobot/greendao/codemodifier/FormattingOptions;", "detectTabLength", "", "tabLengths", "", "defaultLength", "min", "greendao-code-modifier"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public final int detectTabLength(@NotNull final List<Integer> tabLengths, int defaultLength, final int min) {
            Integer num = (Integer) FunsKt.mostPopular(SequencesKt.filter(SequencesKt.mapIndexed(CollectionsKt.asSequence(tabLengths), new Function2<Integer, Integer, Integer>() { // from class: org.greenrobot.greendao.codemodifier.Formatting$Companion$detectTabLength$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Integer num2, Integer num3) {
                    return Integer.valueOf(invoke(num2.intValue(), num3.intValue()));
                }

                public final int invoke(int i, int i2) {
                    return i == 0 ? i2 : i2 - ((Number) tabLengths.get(i - 1)).intValue();
                }
            }), new Function1<Integer, Boolean>() { // from class: org.greenrobot.greendao.codemodifier.Formatting$Companion$detectTabLength$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Integer num2) {
                    return Boolean.valueOf(invoke(num2.intValue()));
                }

                public final boolean invoke(int i) {
                    return i >= min;
                }
            }));
            return num != null ? num.intValue() : defaultLength;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Formatting detect$default(Companion companion, String str, FormattingOptions formattingOptions, int i, Object obj) {
            if ((i & 2) != 0) {
                formattingOptions = null;
            }
            return companion.detect(str, formattingOptions);
        }

        @NotNull
        public final Formatting detect(@NotNull String text, @Nullable FormattingOptions options) {
            int iIntValue;
            int iMax;
            int i;
            Tabulation tabulation;
            Integer lineWidth;
            List<String> listLines = StringsKt.lines(text);
            int i2 = 0;
            if (options != null && (lineWidth = options.getLineWidth()) != null) {
                iMax = lineWidth.intValue();
            } else {
                Integer num = (Integer) SequencesKt.max(SequencesKt.map(CollectionsKt.asSequence(listLines), new Function1<String, Integer>() { // from class: org.greenrobot.greendao.codemodifier.Formatting$Companion$detect$lineWidth$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Integer invoke(String str) {
                        return Integer.valueOf(invoke2(str));
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final int invoke2(@NotNull String str) {
                        return str.length();
                    }
                }));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                iMax = Math.max(80, Math.round(iIntValue / 10.0f) * 10);
            }
            if (options == null || (tabulation = options.getTabulation()) == null) {
                List<String> list = listLines;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String strSubstring : list) {
                    int length = strSubstring.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            break;
                        }
                        if (strSubstring.charAt(i3) == ' ') {
                            i3++;
                        } else {
                            strSubstring = strSubstring.substring(0, i3);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            break;
                        }
                    }
                    arrayList.add(Integer.valueOf(strSubstring.length()));
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((Number) obj).intValue() > 1) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (String strSubstring2 : list) {
                    int length2 = strSubstring2.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            break;
                        }
                        if (strSubstring2.charAt(i4) == '\t') {
                            i4++;
                        } else {
                            strSubstring2 = strSubstring2.substring(0, i4);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            break;
                        }
                    }
                    arrayList3.add(Integer.valueOf(strSubstring2.length()));
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (((Number) obj2).intValue() > 0) {
                        arrayList4.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = arrayList2.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((Number) it.next()).intValue() > 0 && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        if (((Number) it2.next()).intValue() > 0 && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                if (i > i2) {
                    tabulation = new Tabulation(' ', detectTabLength(arrayList2, 4, 2));
                } else {
                    tabulation = new Tabulation('\t', detectTabLength(arrayList4, 1, 1));
                }
            }
            return new Formatting(tabulation, iMax);
        }
    }

    public static /* synthetic */ Formatting copy$default(Formatting formatting, Tabulation tabulation, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tabulation = formatting.tabulation;
        }
        if ((i2 & 2) != 0) {
            i = formatting.lineWidth;
        }
        return formatting.copy(tabulation, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Tabulation getTabulation() {
        return this.tabulation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLineWidth() {
        return this.lineWidth;
    }

    @NotNull
    public final Formatting copy(@NotNull Tabulation tabulation, int lineWidth) {
        return new Formatting(tabulation, lineWidth);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Formatting)) {
            return false;
        }
        Formatting formatting = (Formatting) other;
        return Intrinsics.areEqual(this.tabulation, formatting.tabulation) && this.lineWidth == formatting.lineWidth;
    }

    public int hashCode() {
        Tabulation tabulation = this.tabulation;
        return ((tabulation != null ? tabulation.hashCode() : 0) * 31) + this.lineWidth;
    }

    @NotNull
    public String toString() {
        return "Formatting(tabulation=" + this.tabulation + ", lineWidth=" + this.lineWidth + ")";
    }

    public final int getLineWidth() {
        return this.lineWidth;
    }

    @NotNull
    public final Tabulation getTabulation() {
        return this.tabulation;
    }

    public Formatting(@NotNull Tabulation tabulation, int i) {
        this.tabulation = tabulation;
        this.lineWidth = i;
    }
}
