package com.safedk.android.utils;

import android.util.Base64;
import com.safedk.android.analytics.reporters.CrashReporter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class i {
    private static final String a = "SerializingUtils";

    public static String a(Object obj) {
        Closeable closeable;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        String strEncodeToString = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (IOException e) {
                    e = e;
                    byteArrayOutputStream = null;
                    objectOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = null;
                    closeable = null;
                }
                try {
                    objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                } catch (IOException e2) {
                    e = e2;
                    objectOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = null;
                    n.a(closeable);
                    n.a((Closeable) byteArrayOutputStream);
                    throw th;
                }
                try {
                    synchronized (obj) {
                        objectOutputStream.writeObject(obj);
                    }
                    objectOutputStream.flush();
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    n.a((Closeable) objectOutputStream);
                } catch (IOException e3) {
                    e = e3;
                    Logger.d(a, "failed during serialization object: ", obj, " : ", e.getMessage(), e);
                    n.a((Closeable) objectOutputStream);
                }
                n.a((Closeable) byteArrayOutputStream);
                return strEncodeToString;
            } catch (Throwable th3) {
                Logger.d(a, "failed during serializing object : ", th3.getMessage(), " for object : ", obj, th3);
                new CrashReporter().caughtException(th3);
                return null;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static Object a(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 2));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    n.a((Closeable) objectInputStream);
                    n.a((Closeable) byteArrayInputStream);
                    return object;
                } catch (Throwable th2) {
                    th = th2;
                    n.a((Closeable) objectInputStream);
                    n.a((Closeable) byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th = th4;
            objectInputStream = null;
        }
    }
}
