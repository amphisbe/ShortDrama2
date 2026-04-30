package p143l1IIi1;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ILL f30919IL1Iii = new IL1Iii();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final ILL f30920ILil = new ILil();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final ILL f30918I1I = new I1I();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final ILL f16769IL = new IL();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final ILL f30921Ilil = new lLi1LL();

    public class I1I extends ILL {
        @Override // p143l1IIi1.ILL
        public boolean IL1Iii() {
            return true;
        }

        @Override // p143l1IIi1.ILL
        public boolean ILil() {
            return false;
        }

        @Override // p143l1IIi1.ILL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo12784IL(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }

        @Override // p143l1IIi1.ILL
        public boolean I1I(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class IL1Iii extends ILL {
        @Override // p143l1IIi1.ILL
        public boolean IL1Iii() {
            return true;
        }

        @Override // p143l1IIi1.ILL
        public boolean ILil() {
            return true;
        }

        @Override // p143l1IIi1.ILL
        public boolean I1I(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // p143l1IIi1.ILL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo12784IL(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    public class ILil extends ILL {
        @Override // p143l1IIi1.ILL
        public boolean I1I(DataSource dataSource) {
            return false;
        }

        @Override // p143l1IIi1.ILL
        public boolean IL1Iii() {
            return false;
        }

        @Override // p143l1IIi1.ILL
        public boolean ILil() {
            return false;
        }

        @Override // p143l1IIi1.ILL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo12784IL(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.ILL$I丨L, reason: invalid class name */
    public class IL extends ILL {
        @Override // p143l1IIi1.ILL
        public boolean I1I(DataSource dataSource) {
            return false;
        }

        @Override // p143l1IIi1.ILL
        public boolean IL1Iii() {
            return false;
        }

        @Override // p143l1IIi1.ILL
        public boolean ILil() {
            return true;
        }

        @Override // p143l1IIi1.ILL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo12784IL(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: l1IIi1丨.ILL$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends ILL {
        @Override // p143l1IIi1.ILL
        public boolean IL1Iii() {
            return true;
        }

        @Override // p143l1IIi1.ILL
        public boolean ILil() {
            return true;
        }

        @Override // p143l1IIi1.ILL
        public boolean I1I(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // p143l1IIi1.ILL
        /* JADX INFO: renamed from: I丨L */
        public boolean mo12784IL(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean I1I(DataSource dataSource);

    public abstract boolean IL1Iii();

    public abstract boolean ILil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract boolean mo12784IL(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
