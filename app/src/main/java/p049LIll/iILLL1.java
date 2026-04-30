package p049LIll;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.IOException;
import java.io.InputStream;
import p005IIiI.L11I;
import p005IIiI.Ll1;
import p049LIll.Lil;

/* JADX INFO: renamed from: LI丨丨l丨l.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class iILLL1 implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22617IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f22618ILil;

    /* JADX INFO: renamed from: LI丨丨l丨l.iI丨LLL1$I1I */
    public static final class I1I implements LlLI1, lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f22619IL1Iii;

        @Override // p049LIll.iILLL1.lLi1LL
        public Class IL1Iii() {
            return InputStream.class;
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new iILLL1(this.f22619IL1Iii, this);
        }

        public I1I(Context context) {
            this.f22619IL1Iii = context;
        }

        @Override // p049LIll.iILLL1.lLi1LL
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void ILil(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // p049LIll.iILLL1.lLi1LL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public InputStream I1I(Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResource(i);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.iI丨LLL1$IL1Iii */
    public static final class IL1Iii implements LlLI1, lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f22620IL1Iii;

        @Override // p049LIll.iILLL1.lLi1LL
        public Class IL1Iii() {
            return AssetFileDescriptor.class;
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new iILLL1(this.f22620IL1Iii, this);
        }

        public IL1Iii(Context context) {
            this.f22620IL1Iii = context;
        }

        @Override // p049LIll.iILLL1.lLi1LL
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void ILil(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // p049LIll.iILLL1.lLi1LL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public AssetFileDescriptor I1I(Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResourceFd(i);
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.iI丨LLL1$ILil */
    public static final class ILil implements LlLI1, lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f22621IL1Iii;

        @Override // p049LIll.iILLL1.lLi1LL
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public void ILil(Drawable drawable) {
        }

        @Override // p049LIll.iILLL1.lLi1LL
        public Class IL1Iii() {
            return Drawable.class;
        }

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new iILLL1(this.f22621IL1Iii, this);
        }

        @Override // p049LIll.iILLL1.lLi1LL
        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Drawable I1I(Resources.Theme theme, Resources resources, int i) {
            return L11I.IL1Iii(this.f22621IL1Iii, i, theme);
        }

        public ILil(Context context) {
            this.f22621IL1Iii = context;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.iI丨LLL1$I丨L, reason: invalid class name */
    public static final class IL implements com.bumptech.glide.load.data.IL {

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public Object f1460IIiI;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final lLi1LL f1461L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final int f1462LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Resources.Theme f1463ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Resources f1464;

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return this.f1461L11.IL1Iii();
        }

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
            Object obj = this.f1460IIiI;
            if (obj != null) {
                try {
                    this.f1461L11.ILil(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            try {
                Object objI1I = this.f1461L11.I1I(this.f1463ill, this.f1464, this.f1462LlIl);
                this.f1460IIiI = objI1I;
                iL1Iii.Ilil(objI1I);
            } catch (Resources.NotFoundException e) {
                iL1Iii.mo2105lLi1LL(e);
            }
        }

        public IL(Resources.Theme theme, Resources resources, lLi1LL lli1ll, int i) {
            this.f1463ill = theme;
            this.f1464 = resources;
            this.f1461L11 = lli1ll;
            this.f1462LlIl = i;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.iI丨LLL1$l丨Li1LL, reason: invalid class name */
    public interface lLi1LL {
        Object I1I(@Nullable Resources.Theme theme, Resources resources, int i);

        Class<Object> IL1Iii();

        void ILil(Object obj) throws IOException;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Integer num) {
        return true;
    }

    public static LlLI1 I1I(Context context) {
        return new IL1Iii(context);
    }

    public static LlLI1 Ilil(Context context) {
        return new ILil(context);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static LlLI1 m2097iILLL1(Context context) {
        return new I1I(context);
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Integer num, int i, int i2, p266.lLi1LL lli1ll) {
        Resources.Theme theme = (Resources.Theme) lli1ll.I1I(Ll1.f21224ILil);
        return new Lil.IL1Iii(new p121ili11.IL(num), new IL(theme, theme != null ? theme.getResources() : this.f22617IL1Iii.getResources(), this.f22618ILil, num.intValue()));
    }

    public iILLL1(Context context, lLi1LL lli1ll) {
        this.f22617IL1Iii = context.getApplicationContext();
        this.f22618ILil = lli1ll;
    }
}
