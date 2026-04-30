package Li1iLi;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: renamed from: Li1iLi.lI丨II, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class ExecutorC1275lIII implements Executor {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final Logger f1725lliiI1 = Logger.getLogger(ExecutorC1275lIII.class.getName());

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Executor f1729ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final Deque f1730 = new ArrayDeque();

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public I1I f1727L11 = I1I.IDLE;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f1728LlIl = 0;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final ILil f1726IIiI = new ILil(this, null);

    /* JADX INFO: renamed from: Li1iLi.lI丨II$I1I */
    public enum I1I {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    /* JADX INFO: renamed from: Li1iLi.lI丨II$IL1Iii */
    public class IL1Iii implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Runnable f1731ill;

        public IL1Iii(Runnable runnable) {
            this.f1731ill = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1731ill.run();
        }

        public String toString() {
            return this.f1731ill.toString();
        }
    }

    /* JADX INFO: renamed from: Li1iLi.lI丨II$ILil */
    public final class ILil implements Runnable {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public Runnable f1733ill;

        public ILil() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f1733ill.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            Li1iLi.ExecutorC1275lIII.f1725lliiI1.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f1733ill, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f1733ill = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IL1Iii() {
            /*
                r8 = this;
                r0 = 0
                r1 = r0
            L2:
                Li1iLi.lI丨II r2 = Li1iLi.ExecutorC1275lIII.this     // Catch: java.lang.Throwable -> L58
                java.util.Deque r2 = Li1iLi.ExecutorC1275lIII.IL1Iii(r2)     // Catch: java.lang.Throwable -> L58
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
                if (r0 != 0) goto L2d
                Li1iLi.lI丨II r0 = Li1iLi.ExecutorC1275lIII.this     // Catch: java.lang.Throwable -> L20
                Li1iLi.lI丨II$I1I r0 = Li1iLi.ExecutorC1275lIII.ILil(r0)     // Catch: java.lang.Throwable -> L20
                Li1iLi.lI丨II$I1I r3 = Li1iLi.ExecutorC1275lIII.I1I.RUNNING     // Catch: java.lang.Throwable -> L20
                if (r0 != r3) goto L22
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
            L18:
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
                goto L48
            L20:
                r0 = move-exception
                goto L7d
            L22:
                Li1iLi.lI丨II r0 = Li1iLi.ExecutorC1275lIII.this     // Catch: java.lang.Throwable -> L20
                Li1iLi.ExecutorC1275lIII.m2297IL(r0)     // Catch: java.lang.Throwable -> L20
                Li1iLi.lI丨II r0 = Li1iLi.ExecutorC1275lIII.this     // Catch: java.lang.Throwable -> L20
                Li1iLi.ExecutorC1275lIII.I1I(r0, r3)     // Catch: java.lang.Throwable -> L20
                r0 = 1
            L2d:
                Li1iLi.lI丨II r3 = Li1iLi.ExecutorC1275lIII.this     // Catch: java.lang.Throwable -> L20
                java.util.Deque r3 = Li1iLi.ExecutorC1275lIII.IL1Iii(r3)     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L20
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L20
                r8.f1733ill = r3     // Catch: java.lang.Throwable -> L20
                if (r3 != 0) goto L49
                Li1iLi.lI丨II r0 = Li1iLi.ExecutorC1275lIII.this     // Catch: java.lang.Throwable -> L20
                Li1iLi.lI丨II$I1I r3 = Li1iLi.ExecutorC1275lIII.I1I.IDLE     // Catch: java.lang.Throwable -> L20
                Li1iLi.ExecutorC1275lIII.I1I(r0, r3)     // Catch: java.lang.Throwable -> L20
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                if (r1 == 0) goto L48
                goto L18
            L48:
                return
            L49:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.f1733ill     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
                r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            L55:
                r8.f1733ill = r2     // Catch: java.lang.Throwable -> L58
                goto L2
            L58:
                r0 = move-exception
                goto L7f
            L5a:
                r0 = move-exception
                goto L7a
            L5c:
                r3 = move-exception
                java.util.logging.Logger r4 = Li1iLi.ExecutorC1275lIII.Ilil()     // Catch: java.lang.Throwable -> L5a
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
                r6.<init>()     // Catch: java.lang.Throwable -> L5a
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.Runnable r7 = r8.f1733ill     // Catch: java.lang.Throwable -> L5a
                r6.append(r7)     // Catch: java.lang.Throwable -> L5a
                java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
                r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
                goto L55
            L7a:
                r8.f1733ill = r2     // Catch: java.lang.Throwable -> L58
                throw r0     // Catch: java.lang.Throwable -> L58
            L7d:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
                throw r0     // Catch: java.lang.Throwable -> L58
            L7f:
                if (r1 == 0) goto L88
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                r1.interrupt()
            L88:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Li1iLi.ExecutorC1275lIII.ILil.IL1Iii():void");
        }

        public /* synthetic */ ILil(ExecutorC1275lIII executorC1275lIII, IL1Iii iL1Iii) {
            this();
        }

        public String toString() {
            Runnable runnable = this.f1733ill;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + ExecutorC1275lIII.this.f1727L11 + "}";
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                IL1Iii();
            } catch (Error e) {
                synchronized (ExecutorC1275lIII.this.f1730) {
                    ExecutorC1275lIII.this.f1727L11 = I1I.IDLE;
                    throw e;
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ long m2297IL(ExecutorC1275lIII executorC1275lIII) {
        long j = executorC1275lIII.f1728LlIl;
        executorC1275lIII.f1728LlIl = 1 + j;
        return j;
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f1729ill + "}";
    }

    public ExecutorC1275lIII(Executor executor) {
        this.f1729ill = (Executor) Preconditions.checkNotNull(executor);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void execute(java.lang.Runnable r8) {
        /*
            r7 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r8)
            java.util.Deque r0 = r7.f1730
            monitor-enter(r0)
            Li1iLi.lI丨II$I1I r1 = r7.f1727L11     // Catch: java.lang.Throwable -> L6d
            Li1iLi.lI丨II$I1I r2 = Li1iLi.ExecutorC1275lIII.I1I.RUNNING     // Catch: java.lang.Throwable -> L6d
            if (r1 == r2) goto L6f
            Li1iLi.lI丨II$I1I r2 = Li1iLi.ExecutorC1275lIII.I1I.QUEUED     // Catch: java.lang.Throwable -> L6d
            if (r1 != r2) goto L11
            goto L6f
        L11:
            long r3 = r7.f1728LlIl     // Catch: java.lang.Throwable -> L6d
            Li1iLi.lI丨II$IL1Iii r1 = new Li1iLi.lI丨II$IL1Iii     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L6d
            java.util.Deque r8 = r7.f1730     // Catch: java.lang.Throwable -> L6d
            r8.add(r1)     // Catch: java.lang.Throwable -> L6d
            Li1iLi.lI丨II$I1I r8 = Li1iLi.ExecutorC1275lIII.I1I.QUEUING     // Catch: java.lang.Throwable -> L6d
            r7.f1727L11 = r8     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            java.util.concurrent.Executor r0 = r7.f1729ill     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            Li1iLi.lI丨II$ILil r5 = r7.f1726IIiI     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            r0.execute(r5)     // Catch: java.lang.Error -> L44 java.lang.RuntimeException -> L46
            Li1iLi.lI丨II$I1I r0 = r7.f1727L11
            if (r0 == r8) goto L2e
            return
        L2e:
            java.util.Deque r0 = r7.f1730
            monitor-enter(r0)
            long r5 = r7.f1728LlIl     // Catch: java.lang.Throwable -> L3e
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L40
            Li1iLi.lI丨II$I1I r1 = r7.f1727L11     // Catch: java.lang.Throwable -> L3e
            if (r1 != r8) goto L40
            r7.f1727L11 = r2     // Catch: java.lang.Throwable -> L3e
            goto L40
        L3e:
            r8 = move-exception
            goto L42
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            return
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3e
            throw r8
        L44:
            r8 = move-exception
            goto L47
        L46:
            r8 = move-exception
        L47:
            java.util.Deque r2 = r7.f1730
            monitor-enter(r2)
            Li1iLi.lI丨II$I1I r0 = r7.f1727L11     // Catch: java.lang.Throwable -> L55
            Li1iLi.lI丨II$I1I r3 = Li1iLi.ExecutorC1275lIII.I1I.IDLE     // Catch: java.lang.Throwable -> L55
            if (r0 == r3) goto L57
            Li1iLi.lI丨II$I1I r3 = Li1iLi.ExecutorC1275lIII.I1I.QUEUING     // Catch: java.lang.Throwable -> L55
            if (r0 != r3) goto L61
            goto L57
        L55:
            r8 = move-exception
            goto L6b
        L57:
            java.util.Deque r0 = r7.f1730     // Catch: java.lang.Throwable -> L55
            boolean r0 = r0.removeLastOccurrence(r1)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L61
            r0 = 1
            goto L62
        L61:
            r0 = 0
        L62:
            boolean r1 = r8 instanceof java.util.concurrent.RejectedExecutionException     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L6a
            if (r0 != 0) goto L6a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            return
        L6a:
            throw r8     // Catch: java.lang.Throwable -> L55
        L6b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L55
            throw r8
        L6d:
            r8 = move-exception
            goto L76
        L6f:
            java.util.Deque r1 = r7.f1730     // Catch: java.lang.Throwable -> L6d
            r1.add(r8)     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            return
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6d
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Li1iLi.ExecutorC1275lIII.execute(java.lang.Runnable):void");
    }
}
