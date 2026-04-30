package org.greenrobot.greendao.codemodifier;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0005H\u0086\b¢\u0006\u0002\u0010\u0006\u001a\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0003\u001a\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b*\u00020\f\u001a\u001d\u0010\r\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u0011"}, d2 = {"logTime", "T", "action", "", "block", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "parseIndexSpec", "", "Lorg/greenrobot/greendao/codemodifier/OrderProperty;", "spec", "getJavaClassNames", "Ljava/io/File;", "mostPopular", "Lkotlin/sequences/Sequence;", "(Lkotlin/sequences/Sequence;)Ljava/lang/Object;", "nullIfBlank", "greendao-code-modifier"}, k = 2, mv = {1, 1, 15})
public final class FunsKt {
    @NotNull
    public static final List<OrderProperty> parseIndexSpec(@NotNull String str) {
        OrderProperty orderProperty;
        if (StringsKt.isBlank(str)) {
            throw new IllegalArgumentException("Index spec should not be empty");
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        for (String str2 : listSplit$default) {
            if (str2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            arrayList.add(StringsKt.trim((CharSequence) str2).toString());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (String str3 : arrayList) {
            if (!(str3.length() > 0)) {
                throw new IllegalArgumentException(("Wrong index spec: " + str).toString());
            }
            List listSplit$default2 = StringsKt.split$default((CharSequence) str3, new char[]{' '}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() == 1) {
                orderProperty = new OrderProperty((String) listSplit$default2.get(0), Order.ASC);
            } else {
                String str4 = (String) listSplit$default2.get(0);
                String str5 = (String) listSplit$default2.get(1);
                if (str5 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String upperCase = str5.toUpperCase();
                Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
                orderProperty = new OrderProperty(str4, Order.valueOf(upperCase));
            }
            arrayList2.add(orderProperty);
        }
        return arrayList2;
    }

    @Nullable
    public static final <T> T mostPopular(@NotNull Sequence<? extends T> sequence) {
        T next;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : sequence) {
            Object obj = linkedHashMap.get(t);
            if (obj == null) {
                obj = 0;
            }
            linkedHashMap.put(t, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        Iterator<T> it = MapsKt.asSequence(linkedHashMap).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
                do {
                    T next2 = it.next();
                    int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (T) entry.getKey();
        }
        return null;
    }

    @NotNull
    public static final List<String> getJavaClassNames(@NotNull File file) {
        if (file.isDirectory()) {
            String[] list = file.list();
            Intrinsics.checkExpressionValueIsNotNull(list, "list()");
            ArrayList arrayList = new ArrayList();
            for (String it : list) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (StringsKt.endsWith(it, ".java", true)) {
                    arrayList.add(it);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new File(file, (String) it2.next()));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((File) obj).isFile()) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(FilesKt.getNameWithoutExtension((File) it3.next()));
            }
            return arrayList4;
        }
        throw new IllegalArgumentException("The file should be a directory");
    }

    public static final <T> T logTime(@NotNull String str, @NotNull Function0<? extends T> function0) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        T tInvoke = function0.invoke();
        System.out.println((Object) (str + " took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms"));
        return tInvoke;
    }

    @Nullable
    public static final String nullIfBlank(@NotNull String str) {
        if (StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }
}
