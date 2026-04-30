package androidx.media3.session;

import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaSession;
import com.google.common.util.concurrent.IiL;

/* JADX INFO: renamed from: androidx.media3.session.li丨1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract /* synthetic */ class AbstractC1628li1 {
    public static com.google.common.util.concurrent.lL I1I(MediaLibraryService.MediaLibrarySession.Callback callback, MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, MediaLibraryService.LibraryParams libraryParams) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6));
    }

    public static com.google.common.util.concurrent.lL IL1Iii(MediaLibraryService.MediaLibrarySession.Callback callback, MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, String str, int i, int i2, MediaLibraryService.LibraryParams libraryParams) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6));
    }

    public static com.google.common.util.concurrent.lL ILil(MediaLibraryService.MediaLibrarySession.Callback callback, MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, String str) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6));
    }

    public static com.google.common.util.concurrent.lL Ilil(MediaLibraryService.MediaLibrarySession.Callback callback, MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, String str, MediaLibraryService.LibraryParams libraryParams) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static com.google.common.util.concurrent.lL m3605IL(MediaLibraryService.MediaLibrarySession.Callback callback, MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, String str, int i, int i2, MediaLibraryService.LibraryParams libraryParams) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(-6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static /* synthetic */ com.google.common.util.concurrent.lL m3606IiL(MediaSession.ControllerInfo controllerInfo, MediaLibraryService.MediaLibrarySession mediaLibrarySession, String str, MediaLibraryService.LibraryParams libraryParams, LibraryResult libraryResult) {
        V v;
        if (libraryResult.resultCode == 0 && (v = libraryResult.value) != 0 && ((MediaItem) v).mediaMetadata.isBrowsable != null && ((MediaItem) v).mediaMetadata.isBrowsable.booleanValue()) {
            if (controllerInfo.getControllerVersion() != 0) {
                mediaLibrarySession.notifyChildrenChanged(controllerInfo, str, Integer.MAX_VALUE, libraryParams);
            }
            return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofVoid());
        }
        int i = libraryResult.resultCode;
        if (i == 0) {
            i = -3;
        }
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofError(i));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static com.google.common.util.concurrent.lL m3607iILLL1(MediaLibraryService.MediaLibrarySession.Callback callback, MediaLibraryService.MediaLibrarySession mediaLibrarySession, MediaSession.ControllerInfo controllerInfo, String str) {
        return com.google.common.util.concurrent.LlLI1.m6408IL(LibraryResult.ofVoid());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static com.google.common.util.concurrent.lL m3608lLi1LL(MediaLibraryService.MediaLibrarySession.Callback callback, final MediaLibraryService.MediaLibrarySession mediaLibrarySession, final MediaSession.ControllerInfo controllerInfo, final String str, final MediaLibraryService.LibraryParams libraryParams) {
        return Util.transformFutureAsync(callback.onGetItem(mediaLibrarySession, controllerInfo, str), new IiL() { // from class: androidx.media3.session.i11LI
            @Override // com.google.common.util.concurrent.IiL
            public final com.google.common.util.concurrent.lL apply(Object obj) {
                return AbstractC1628li1.m3606IiL(controllerInfo, mediaLibrarySession, str, libraryParams, (LibraryResult) obj);
            }
        });
    }
}
