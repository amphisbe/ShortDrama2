package p221LIL1li;

import android.os.AsyncTask;
import androidx.credentials.IL1Iii;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: 丨LIL1li.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Executor f33392IL1Iii = TaskExecutors.MAIN_THREAD;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Executor f33393ILil = new IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Executor f33391I1I = new L11I(4, AsyncTask.THREAD_POOL_EXECUTOR);
}
