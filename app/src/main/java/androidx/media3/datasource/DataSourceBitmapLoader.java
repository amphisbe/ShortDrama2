package androidx.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.IL;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import com.google.common.util.concurrent.l;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import p016IiL.lL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final lL DEFAULT_EXECUTOR_SERVICE = p016IiL.I11L.IL1Iii(new lL() { // from class: androidx.media3.datasource.l丨Li1LL
        @Override // p016IiL.lL
        public final Object get() {
            return l.ILil(Executors.newSingleThreadExecutor());
        }
    });
    private final DataSource.Factory dataSourceFactory;
    private final com.google.common.util.concurrent.llliI listeningExecutorService;
    private final int maximumOutputDimension;

    @Nullable
    private final BitmapFactory.Options options;

    public DataSourceBitmapLoader(Context context) {
        this((com.google.common.util.concurrent.llliI) Assertions.checkStateNotNull((com.google.common.util.concurrent.llliI) DEFAULT_EXECUTOR_SERVICE.get()), new DefaultDataSource.Factory(context));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public /* synthetic */ com.google.common.util.concurrent.lL loadBitmapFromMetadata(MediaMetadata mediaMetadata) {
        return IL.IL1Iii(this, mediaMetadata);
    }

    public DataSourceBitmapLoader(com.google.common.util.concurrent.llliI lllii, DataSource.Factory factory) {
        this(lllii, factory, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap load(DataSource dataSource, Uri uri, @Nullable BitmapFactory.Options options, int i) throws IOException {
        try {
            dataSource.open(new DataSpec(uri));
            byte[] toEnd = DataSourceUtil.readToEnd(dataSource);
            return BitmapUtil.decode(toEnd, toEnd.length, options, i);
        } finally {
            dataSource.close();
        }
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.lL decodeBitmap(final byte[] bArr) {
        return this.listeningExecutorService.submit(new Callable() { // from class: androidx.media3.datasource.iI丨LLL1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return DataSourceBitmapLoader.IL1Iii(this.f2738ill, bArr);
            }
        });
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.lL loadBitmap(final Uri uri) {
        return this.listeningExecutorService.submit(new Callable() { // from class: androidx.media3.datasource.I丨iL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DataSourceBitmapLoader dataSourceBitmapLoader = this.f2736ill;
                return DataSourceBitmapLoader.load(dataSourceBitmapLoader.dataSourceFactory.createDataSource(), uri, dataSourceBitmapLoader.options, dataSourceBitmapLoader.maximumOutputDimension);
            }
        });
    }

    public DataSourceBitmapLoader(com.google.common.util.concurrent.llliI lllii, DataSource.Factory factory, @Nullable BitmapFactory.Options options) {
        this(lllii, factory, options, -1);
    }

    public static /* synthetic */ Bitmap IL1Iii(DataSourceBitmapLoader dataSourceBitmapLoader, byte[] bArr) {
        dataSourceBitmapLoader.getClass();
        return BitmapUtil.decode(bArr, bArr.length, dataSourceBitmapLoader.options, dataSourceBitmapLoader.maximumOutputDimension);
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }

    public DataSourceBitmapLoader(com.google.common.util.concurrent.llliI lllii, DataSource.Factory factory, @Nullable BitmapFactory.Options options, int i) {
        this.listeningExecutorService = lllii;
        this.dataSourceFactory = factory;
        this.options = options;
        this.maximumOutputDimension = i;
    }
}
