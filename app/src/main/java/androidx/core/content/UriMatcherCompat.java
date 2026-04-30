package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.core.util.Ll1;
import androidx.core.util.Predicate;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class UriMatcherCompat {
    public static Predicate<Uri> asPredicate(final UriMatcher uriMatcher) {
        return new Predicate() { // from class: androidx.core.content.丨l丨
            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate and(Predicate predicate) {
                return Ll1.IL1Iii(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate negate() {
                return Ll1.ILil(this);
            }

            @Override // androidx.core.util.Predicate
            public /* synthetic */ Predicate or(Predicate predicate) {
                return Ll1.I1I(this, predicate);
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return UriMatcherCompat.IL1Iii(uriMatcher, (Uri) obj);
            }
        };
    }

    private UriMatcherCompat() {
    }

    public static /* synthetic */ boolean IL1Iii(UriMatcher uriMatcher, Uri uri) {
        if (uriMatcher.match(uri) != -1) {
            return true;
        }
        return false;
    }
}
