package org.greenrobot.greendao.gradle;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.greendao.codemodifier.FormattingOptions;
import org.greenrobot.greendao.codemodifier.Tabulation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001a\u0010\r\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lorg/greenrobot/greendao/gradle/FormattingExtension;", "", "()V", "data", "Lorg/greenrobot/greendao/codemodifier/FormattingOptions;", "getData$greendao_gradle_plugin", "()Lorg/greenrobot/greendao/codemodifier/FormattingOptions;", "setData$greendao_gradle_plugin", "(Lorg/greenrobot/greendao/codemodifier/FormattingOptions;)V", "lineWidth", "", "width", "", "tabulation", "spec", "", "", "greendao-gradle-plugin"}, k = 1, mv = {1, 1, 15})
public final class FormattingExtension {

    @NotNull
    private FormattingOptions data = new FormattingOptions(null, null);

    @NotNull
    /* JADX INFO: renamed from: getData$greendao_gradle_plugin, reason: from getter */
    public final FormattingOptions getData() {
        return this.data;
    }

    public final void lineWidth(int width) {
        if (!(width > 0)) {
            throw new IllegalArgumentException("Width should be greater than 0");
        }
        this.data.setLineWidth(Integer.valueOf(width));
    }

    public final void setData$greendao_gradle_plugin(@NotNull FormattingOptions formattingOptions) {
        this.data = formattingOptions;
    }

    public final void tabulation(@NotNull Map<String, ? extends Object> spec) {
        boolean z;
        Tabulation tabulation;
        if (spec.size() > 0) {
            String str = (String) ((Map.Entry) CollectionsKt.first(spec.entrySet())).getKey();
            Object obj = spec.get(str);
            if (obj != null) {
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    FormattingOptions formattingOptions = this.data;
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                        int iHashCode = lowerCase.hashCode();
                        if (iHashCode != 114581) {
                            if (iHashCode == 109637894 && lowerCase.equals("space")) {
                                tabulation = new Tabulation(' ', iIntValue);
                                formattingOptions.setTabulation(tabulation);
                                return;
                            }
                            throw new IllegalArgumentException("greendao formatting: Unsupported tab char. Use 'space' or 'tab'");
                        }
                        if (lowerCase.equals("tab")) {
                            tabulation = new Tabulation('\t', iIntValue);
                            formattingOptions.setTabulation(tabulation);
                            return;
                        }
                        throw new IllegalArgumentException("greendao formatting: Unsupported tab char. Use 'space' or 'tab'");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                throw new IllegalArgumentException("greendao formatting: tabulation size should be greater than 0");
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }
}
