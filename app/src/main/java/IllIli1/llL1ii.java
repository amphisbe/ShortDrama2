package IllIli1;

import freemarker.template.utility.UndeclaredThrowableException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: IllIli1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class llL1ii implements IL, ILil {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Method f644IL = ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final boolean f21841I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ReferenceQueue f21842IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f21843ILil;

    /* JADX INFO: renamed from: IllIli1.ll丨L1ii$IL1Iii */
    public static final class IL1Iii extends SoftReference {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Object f21844IL1Iii;

        public Object IL1Iii() {
            return this.f21844IL1Iii;
        }

        public IL1Iii(Object obj, Object obj2, ReferenceQueue referenceQueue) {
            super(obj2, referenceQueue);
            this.f21844IL1Iii = obj;
        }
    }

    public llL1ii() {
        this(new ConcurrentHashMap());
    }

    public llL1ii(Map map) {
        this.f21842IL1Iii = new ReferenceQueue();
        this.f21843ILil = map;
        this.f21841I1I = map instanceof ConcurrentMap;
    }

    public static Method ILil() {
        try {
            return ConcurrentMap.class.getMethod("remove", Object.class, Object.class);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    public final void I1I() {
        while (true) {
            IL1Iii iL1Iii = (IL1Iii) this.f21842IL1Iii.poll();
            if (iL1Iii == null) {
                return;
            }
            Object objIL1Iii = iL1Iii.IL1Iii();
            if (this.f21841I1I) {
                try {
                    f644IL.invoke(this.f21843ILil, objIL1Iii, iL1Iii);
                } catch (IllegalAccessException e) {
                    throw new UndeclaredThrowableException(e);
                } catch (InvocationTargetException e2) {
                    throw new UndeclaredThrowableException(e2);
                }
            } else if (this.f21843ILil.get(objIL1Iii) == iL1Iii) {
                this.f21843ILil.remove(objIL1Iii);
            }
        }
    }

    @Override // IllIli1.IL
    public boolean IL1Iii() {
        return this.f21841I1I;
    }

    @Override // IllIli1.ILil
    public void clear() {
        this.f21843ILil.clear();
        I1I();
    }

    @Override // IllIli1.ILil
    public Object get(Object obj) {
        I1I();
        Reference reference = (Reference) this.f21843ILil.get(obj);
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    @Override // IllIli1.ILil
    public void put(Object obj, Object obj2) {
        I1I();
        this.f21843ILil.put(obj, new IL1Iii(obj, obj2, this.f21842IL1Iii));
    }
}
