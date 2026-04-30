package org.greenrobot.eclipse.core.commands;

import org.greenrobot.eclipse.core.commands.common.CommandException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class ExecutionException extends CommandException {
    private static final long serialVersionUID = 3258130262767448120L;

    public ExecutionException(String str) {
        super(str);
    }

    public ExecutionException(String str, Throwable th) {
        super(str, th);
    }
}
