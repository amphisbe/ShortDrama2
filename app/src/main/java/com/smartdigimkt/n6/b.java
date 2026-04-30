package com.smartdigimkt.n6;

import android.os.Bundle;
import com.smartdigimkt.sdk.core.bridge.entity.BaseInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.BiddingResultInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.DataField;
import com.smartdigimkt.sdk.core.bridge.entity.OfferInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.RequestInfoEntity;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class b {
    private static final String a = "EntityParser";
    private static final Map<Class<?>, List<a>> b = new ConcurrentHashMap();

    public static Bundle a(Object obj) {
        Bundle bundle = new Bundle();
        try {
            for (a aVar : a(obj.getClass())) {
                try {
                    Object obj2 = aVar.a.get(obj);
                    if (obj2 != null) {
                        a(bundle, aVar.b, obj2);
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
        return bundle;
    }

    public static class a {
        final Field a;
        final String b;

        public a(Field field, String str) {
            this.a = field;
            this.b = str;
        }
    }

    public static <T extends BaseInfoEntity> T a(Bundle bundle, Class<T> cls) {
        try {
            T tNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            for (a aVar : a((Class<?>) cls)) {
                Object objA = a(bundle, aVar.b, aVar.a.getType());
                if (objA != null) {
                    try {
                        if (objA instanceof Bundle) {
                            objA = a((Bundle) objA, aVar.a.getType());
                        }
                        aVar.a.set(tNewInstance, objA);
                    } catch (Throwable unused) {
                    }
                }
            }
            return tNewInstance;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static List<a> a(Class<?> cls) {
        List<a> list = b.get(cls);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            DataField dataField = (DataField) field.getAnnotation(DataField.class);
            if (dataField != null) {
                field.setAccessible(true);
                arrayList.add(new a(field, dataField.value()));
            }
        }
        b.put(cls, arrayList);
        return arrayList;
    }

    private static void a(Bundle bundle, String str, Object obj) {
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return;
        }
        if (obj instanceof String[]) {
            bundle.putStringArray(str, (String[]) obj);
            return;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Byte) {
            bundle.putByte(str, ((Byte) obj).byteValue());
        } else if (obj instanceof Short) {
            bundle.putShort(str, ((Short) obj).shortValue());
        } else if (obj instanceof Bundle) {
            bundle.putBundle(str, (Bundle) obj);
        }
    }

    private static Object a(Bundle bundle, String str, Class<?> cls) {
        if (cls == String.class) {
            return bundle.getString(str);
        }
        if (cls == String[].class) {
            return bundle.getStringArray(str);
        }
        if (cls != Integer.TYPE && cls != Integer.class) {
            if (cls != Boolean.TYPE && cls != Boolean.class) {
                if (cls != Long.TYPE && cls != Long.class) {
                    if (cls != Double.TYPE && cls != Double.class) {
                        if (cls != Float.TYPE && cls != Float.class) {
                            if (cls != Byte.TYPE && cls != Byte.class) {
                                if (cls != Short.TYPE && cls != Short.class) {
                                    if (cls != Bundle.class && cls != RequestInfoEntity.class && cls != OfferInfoEntity.class) {
                                        if (cls == BiddingResultInfoEntity.class) {
                                            return bundle.getBundle(str);
                                        }
                                        Objects.toString(cls);
                                        return null;
                                    }
                                    return bundle.getBundle(str);
                                }
                                return Short.valueOf(bundle.getShort(str));
                            }
                            return Byte.valueOf(bundle.getByte(str));
                        }
                        return Float.valueOf(bundle.getFloat(str));
                    }
                    return Double.valueOf(bundle.getDouble(str));
                }
                return Long.valueOf(bundle.getLong(str));
            }
            return Boolean.valueOf(bundle.getBoolean(str));
        }
        return Integer.valueOf(bundle.getInt(str));
    }
}
