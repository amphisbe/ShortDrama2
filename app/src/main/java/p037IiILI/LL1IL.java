package p037IiILI;

import com.google.android.play.core.splitinstall.internal.zzbl;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class LL1IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Class f21997I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f21998IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Field f21999ILil;

    public final void I1I(Object obj) {
        try {
            this.f21999ILil.set(this.f21998IL1Iii, obj);
        } catch (Exception e) {
            throw new zzbl(String.format("Failed to set value of field %s of type %s on object of type %s", this.f21999ILil.getName(), this.f21998IL1Iii.getClass().getName(), this.f21997I1I.getName()), e);
        }
    }

    public final Object IL1Iii() {
        try {
            return this.f21997I1I.cast(this.f21999ILil.get(this.f21998IL1Iii));
        } catch (Exception e) {
            throw new zzbl(String.format("Failed to get value of field %s of type %s on object of type %s", this.f21999ILil.getName(), this.f21998IL1Iii.getClass().getName(), this.f21997I1I.getName()), e);
        }
    }

    public final Field ILil() {
        return this.f21999ILil;
    }

    public LL1IL(Object obj, Field field, Class cls) {
        this.f21998IL1Iii = obj;
        this.f21999ILil = field;
        this.f21997I1I = cls;
    }
}
